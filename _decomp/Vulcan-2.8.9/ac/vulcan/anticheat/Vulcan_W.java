// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.math.BigDecimal;
import java.math.BigInteger;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vulcan_W
{
    public static final Long Vulcan_o;
    public static final Long Vulcan_Q;
    public static final Long Vulcan_B;
    public static final Integer Vulcan_x;
    public static final Integer Vulcan_a;
    public static final Integer Vulcan__;
    public static final Short Vulcan_G;
    public static final Short Vulcan_I;
    public static final Short Vulcan_N;
    public static final Byte Vulcan_t;
    public static final Byte Vulcan_P;
    public static final Byte Vulcan_Y;
    public static final Double Vulcan_k;
    public static final Double Vulcan_b;
    public static final Double Vulcan_q;
    public static final Float Vulcan_T;
    public static final Float Vulcan_V;
    public static final Float Vulcan_p;
    private static final long a;
    private static final String[] b;
    
    public static int Vulcan_H(final Object[] array) {
        return Vulcan_K(new Object[] { new Long(Vulcan_W.a ^ (long)array[0] ^ 0x544F44B5CB8DL), array[1] });
    }
    
    public static int Vulcan_K(final Object[] array) {
        return Vulcan_W(new Object[] { new Long(Vulcan_W.a ^ (long)array[0] ^ 0x287863D699F1L), array[1], new Integer(0) });
    }
    
    public static int Vulcan_V(final Object[] array) {
        return Vulcan_W(new Object[] { new Long(Vulcan_W.a ^ (long)array[0] ^ 0x1C8A7DE0675CL), array[1], new Integer((int)array[2]) });
    }
    
    public static int Vulcan_W(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0064: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    break Label_0064;
                }
                if (s2 == null) {
                    return intValue;
                }
                break Label_0064;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return intValue;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
            try {
                final String s3 = s;
                return Integer.parseInt(s3);
            }
            catch (final NumberFormatException ex3) {
                return intValue;
            }
        }
    }
    
    public static long Vulcan_z(final Object[] array) {
        return Vulcan_q(new Object[] { new Long(Vulcan_W.a ^ (long)array[0] ^ 0x67C1CCA64044L), array[1], new Long(0L) });
    }
    
    public static long Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long longValue2 = (long)array[2];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0064: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    break Label_0064;
                }
                if (s2 == null) {
                    return longValue2;
                }
                break Label_0064;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return longValue2;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
            try {
                final String s3 = s;
                return Long.parseLong(s3);
            }
            catch (final NumberFormatException ex3) {
                return longValue2;
            }
        }
    }
    
    public static float Vulcan_a(final Object[] array) {
        return Vulcan_Y(new Object[] { array[1], new Float(0.0f), new Long(Vulcan_W.a ^ (long)array[0] ^ 0x1B050782DC8EL) });
    }
    
    public static float Vulcan_Y(final Object[] array) {
        final String s = (String)array[0];
        final float floatValue = (float)array[1];
        final long n = Vulcan_W.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0064: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    break Label_0064;
                }
                if (s2 == null) {
                    return floatValue;
                }
                break Label_0064;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return floatValue;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
            try {
                final String s3 = s;
                return Float.parseFloat(s3);
            }
            catch (final NumberFormatException ex3) {
                return floatValue;
            }
        }
    }
    
    public static double Vulcan_x(final Object[] array) {
        return Vulcan_E(new Object[] { array[0], new Double(0.0), new Long(Vulcan_W.a ^ (long)array[1] ^ 0x29CD4E5355E1L) });
    }
    
    public static double Vulcan_E(final Object[] array) {
        final String s = (String)array[0];
        final double doubleValue = (double)array[1];
        final long n = Vulcan_W.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0064: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    break Label_0064;
                }
                if (s2 == null) {
                    return doubleValue;
                }
                break Label_0064;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return doubleValue;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
            try {
                final String s3 = s;
                return Double.parseDouble(s3);
            }
            catch (final NumberFormatException ex3) {
                return doubleValue;
            }
        }
    }
    
    public static byte Vulcan_E(final Object[] array) {
        return Vulcan_u(new Object[] { new Long(((long)(int)array[0] << 48 | (long)array[1] << 16 >>> 16) ^ Vulcan_W.a ^ 0x30BFCA7A5E5FL), array[2], new Integer(0) });
    }
    
    public static byte Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0064: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    break Label_0064;
                }
                if (s2 == null) {
                    return (byte)intValue;
                }
                break Label_0064;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return (byte)intValue;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
            try {
                final String s3 = s;
                return Byte.parseByte(s3);
            }
            catch (final NumberFormatException ex3) {
                return (byte)intValue;
            }
        }
    }
    
    public static short Vulcan_S(final Object[] array) {
        return Vulcan_Y(new Object[] { new Long(Vulcan_W.a ^ (long)array[1] ^ 0x4B7D8A141946L), array[0], new Integer(0) });
    }
    
    public static short Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final int intValue = (int)array[2];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0062: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    break Label_0062;
                }
                if (s2 == null) {
                    return (short)intValue;
                }
                break Label_0062;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return (short)intValue;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
            try {
                final String s3 = s;
                return Short.parseShort(s3);
            }
            catch (final NumberFormatException ex3) {
                return (short)intValue;
            }
        }
    }
    
    public static Number Vulcan_y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          128023583481571
        //    30: lxor           
        //    31: lstore          4
        //    33: dup2           
        //    34: ldc2_w          12552143901537
        //    37: lxor           
        //    38: lstore          6
        //    40: dup2           
        //    41: ldc2_w          80625548970469
        //    44: lxor           
        //    45: lstore          8
        //    47: dup2           
        //    48: ldc2_w          74977666488277
        //    51: lxor           
        //    52: lstore          10
        //    54: dup2           
        //    55: ldc2_w          14166372466072
        //    58: lxor           
        //    59: lstore          12
        //    61: dup2           
        //    62: ldc2_w          133715171108838
        //    65: lxor           
        //    66: lstore          14
        //    68: dup2           
        //    69: ldc2_w          48526426444756
        //    72: lxor           
        //    73: lstore          16
        //    75: dup2           
        //    76: ldc2_w          15948144805086
        //    79: lxor           
        //    80: lstore          18
        //    82: dup2           
        //    83: ldc2_w          66693464698154
        //    86: lxor           
        //    87: lstore          20
        //    89: pop2           
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    93: astore          22
        //    95: aload_1        
        //    96: aload           22
        //    98: ifnonnull       118
        //   101: ifnonnull       117
        //   104: goto            111
        //   107: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: aconst_null    
        //   112: areturn        
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: aload_1        
        //   118: lload           6
        //   120: iconst_2       
        //   121: anewarray       Ljava/lang/Object;
        //   124: dup_x2         
        //   125: dup_x2         
        //   126: pop            
        //   127: new             Ljava/lang/Long;
        //   130: dup_x2         
        //   131: dup_x2         
        //   132: pop            
        //   133: invokespecial   java/lang/Long.<init>:(J)V
        //   136: iconst_1       
        //   137: swap           
        //   138: aastore        
        //   139: dup_x1         
        //   140: swap           
        //   141: iconst_0       
        //   142: swap           
        //   143: aastore        
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_N:([Ljava/lang/Object;)Z
        //   147: aload           22
        //   149: lload_2        
        //   150: lconst_0       
        //   151: lcmp           
        //   152: ifle            206
        //   155: ifnonnull       198
        //   158: ifeq            185
        //   161: goto            168
        //   164: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: new             Ljava/lang/NumberFormatException;
        //   171: dup            
        //   172: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //   175: iconst_2       
        //   176: aaload         
        //   177: invokespecial   java/lang/NumberFormatException.<init>:(Ljava/lang/String;)V
        //   180: athrow         
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: aload_1        
        //   186: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //   189: astore          32
        //   191: aload           32
        //   193: iconst_4       
        //   194: aaload         
        //   195: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   198: lload_2        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: iflt            247
        //   204: aload           22
        //   206: ifnonnull       247
        //   209: ifeq            225
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aconst_null    
        //   220: areturn        
        //   221: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: aload_1        
        //   226: aload           22
        //   228: ifnonnull       289
        //   231: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //   234: bipush          8
        //   236: aaload         
        //   237: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   240: goto            247
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: lload_2        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: ifle            266
        //   253: ifne            288
        //   256: aload_1        
        //   257: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //   260: bipush          10
        //   262: aaload         
        //   263: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   266: aload           22
        //   268: ifnonnull       331
        //   271: goto            278
        //   274: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   277: athrow         
        //   278: ifeq            321
        //   281: goto            288
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: aload_1        
        //   289: lload           16
        //   291: dup2_x1        
        //   292: pop2           
        //   293: iconst_2       
        //   294: anewarray       Ljava/lang/Object;
        //   297: dup_x1         
        //   298: swap           
        //   299: iconst_1       
        //   300: swap           
        //   301: aastore        
        //   302: dup_x2         
        //   303: dup_x2         
        //   304: pop            
        //   305: new             Ljava/lang/Long;
        //   308: dup_x2         
        //   309: dup_x2         
        //   310: pop            
        //   311: invokespecial   java/lang/Long.<init>:(J)V
        //   314: iconst_0       
        //   315: swap           
        //   316: aastore        
        //   317: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_I:([Ljava/lang/Object;)Ljava/lang/Integer;
        //   320: areturn        
        //   321: aload_1        
        //   322: aload_1        
        //   323: invokevirtual   java/lang/String.length:()I
        //   326: iconst_1       
        //   327: isub           
        //   328: invokevirtual   java/lang/String.charAt:(I)C
        //   331: istore          23
        //   333: aload_1        
        //   334: bipush          46
        //   336: invokevirtual   java/lang/String.indexOf:(I)I
        //   339: istore          27
        //   341: aload_1        
        //   342: bipush          101
        //   344: invokevirtual   java/lang/String.indexOf:(I)I
        //   347: aload_1        
        //   348: bipush          69
        //   350: invokevirtual   java/lang/String.indexOf:(I)I
        //   353: iadd           
        //   354: iconst_1       
        //   355: iadd           
        //   356: istore          28
        //   358: iload           27
        //   360: iconst_m1      
        //   361: aload           22
        //   363: lload_2        
        //   364: lconst_0       
        //   365: lcmp           
        //   366: ifle            567
        //   369: ifnonnull       559
        //   372: if_icmple       549
        //   375: goto            382
        //   378: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: iload           28
        //   384: iconst_m1      
        //   385: aload           22
        //   387: lload_2        
        //   388: lconst_0       
        //   389: lcmp           
        //   390: iflt            432
        //   393: ifnonnull       424
        //   396: goto            403
        //   399: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: if_icmple       519
        //   406: goto            413
        //   409: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: iload           28
        //   415: iload           27
        //   417: goto            424
        //   420: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   423: athrow         
        //   424: lload_2        
        //   425: lconst_0       
        //   426: lcmp           
        //   427: iflt            458
        //   430: aload           22
        //   432: ifnonnull       458
        //   435: if_icmplt       461
        //   438: goto            445
        //   441: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   444: athrow         
        //   445: iload           28
        //   447: aload_1        
        //   448: invokevirtual   java/lang/String.length:()I
        //   451: goto            458
        //   454: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: if_icmple       496
        //   461: new             Ljava/lang/NumberFormatException;
        //   464: dup            
        //   465: new             Ljava/lang/StringBuffer;
        //   468: dup            
        //   469: invokespecial   java/lang/StringBuffer.<init>:()V
        //   472: aload_1        
        //   473: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   476: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //   479: bipush          9
        //   481: aaload         
        //   482: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   485: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   488: invokespecial   java/lang/NumberFormatException.<init>:(Ljava/lang/String;)V
        //   491: athrow         
        //   492: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: aload_1        
        //   497: iload           27
        //   499: iconst_1       
        //   500: iadd           
        //   501: iload           28
        //   503: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   506: lload_2        
        //   507: lconst_0       
        //   508: lcmp           
        //   509: iflt            527
        //   512: astore          25
        //   514: aload           22
        //   516: ifnull          529
        //   519: aload_1        
        //   520: iload           27
        //   522: iconst_1       
        //   523: iadd           
        //   524: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   527: astore          25
        //   529: aload_1        
        //   530: iconst_0       
        //   531: iload           27
        //   533: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   536: astore          24
        //   538: lload_2        
        //   539: lconst_0       
        //   540: lcmp           
        //   541: ifle            656
        //   544: aload           22
        //   546: ifnull          656
        //   549: iload           28
        //   551: iconst_m1      
        //   552: goto            559
        //   555: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: lload_2        
        //   560: lconst_0       
        //   561: lcmp           
        //   562: ifle            593
        //   565: aload           22
        //   567: ifnonnull       593
        //   570: if_icmple       650
        //   573: goto            580
        //   576: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   579: athrow         
        //   580: iload           28
        //   582: aload_1        
        //   583: invokevirtual   java/lang/String.length:()I
        //   586: goto            593
        //   589: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   592: athrow         
        //   593: if_icmple       630
        //   596: new             Ljava/lang/NumberFormatException;
        //   599: dup            
        //   600: new             Ljava/lang/StringBuffer;
        //   603: dup            
        //   604: invokespecial   java/lang/StringBuffer.<init>:()V
        //   607: aload_1        
        //   608: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   611: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //   614: iconst_1       
        //   615: aaload         
        //   616: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   619: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   622: invokespecial   java/lang/NumberFormatException.<init>:(Ljava/lang/String;)V
        //   625: athrow         
        //   626: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   629: athrow         
        //   630: aload_1        
        //   631: iconst_0       
        //   632: iload           28
        //   634: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   637: lload_2        
        //   638: lconst_0       
        //   639: lcmp           
        //   640: iflt            651
        //   643: astore          24
        //   645: aload           22
        //   647: ifnull          653
        //   650: aload_1        
        //   651: astore          24
        //   653: aconst_null    
        //   654: astore          25
        //   656: iload           23
        //   658: invokestatic    java/lang/Character.isDigit:(C)Z
        //   661: aload           22
        //   663: ifnonnull       1565
        //   666: ifne            1563
        //   669: goto            676
        //   672: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: iload           23
        //   678: bipush          46
        //   680: aload           22
        //   682: lload_2        
        //   683: lconst_0       
        //   684: lcmp           
        //   685: ifle            1568
        //   688: ifnonnull       1566
        //   691: goto            698
        //   694: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   697: athrow         
        //   698: if_icmpeq       1563
        //   701: goto            708
        //   704: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   707: athrow         
        //   708: iload           28
        //   710: iconst_m1      
        //   711: aload           22
        //   713: ifnonnull       748
        //   716: goto            723
        //   719: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   722: athrow         
        //   723: if_icmple       772
        //   726: goto            733
        //   729: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   732: athrow         
        //   733: iload           28
        //   735: aload_1        
        //   736: invokevirtual   java/lang/String.length:()I
        //   739: iconst_1       
        //   740: isub           
        //   741: goto            748
        //   744: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   747: athrow         
        //   748: if_icmpge       772
        //   751: aload_1        
        //   752: iload           28
        //   754: iconst_1       
        //   755: iadd           
        //   756: aload_1        
        //   757: invokevirtual   java/lang/String.length:()I
        //   760: iconst_1       
        //   761: isub           
        //   762: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   765: astore          26
        //   767: aload           22
        //   769: ifnull          775
        //   772: aconst_null    
        //   773: astore          26
        //   775: aload_1        
        //   776: iconst_0       
        //   777: aload_1        
        //   778: invokevirtual   java/lang/String.length:()I
        //   781: iconst_1       
        //   782: isub           
        //   783: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   786: astore          29
        //   788: lload           18
        //   790: aload           24
        //   792: iconst_2       
        //   793: anewarray       Ljava/lang/Object;
        //   796: dup_x1         
        //   797: swap           
        //   798: iconst_1       
        //   799: swap           
        //   800: aastore        
        //   801: dup_x2         
        //   802: dup_x2         
        //   803: pop            
        //   804: new             Ljava/lang/Long;
        //   807: dup_x2         
        //   808: dup_x2         
        //   809: pop            
        //   810: invokespecial   java/lang/Long.<init>:(J)V
        //   813: iconst_0       
        //   814: swap           
        //   815: aastore        
        //   816: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_U:([Ljava/lang/Object;)Z
        //   819: aload           22
        //   821: lload_2        
        //   822: lconst_0       
        //   823: lcmp           
        //   824: iflt            880
        //   827: ifnonnull       878
        //   830: ifeq            897
        //   833: goto            840
        //   836: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   839: athrow         
        //   840: lload           18
        //   842: aload           26
        //   844: iconst_2       
        //   845: anewarray       Ljava/lang/Object;
        //   848: dup_x1         
        //   849: swap           
        //   850: iconst_1       
        //   851: swap           
        //   852: aastore        
        //   853: dup_x2         
        //   854: dup_x2         
        //   855: pop            
        //   856: new             Ljava/lang/Long;
        //   859: dup_x2         
        //   860: dup_x2         
        //   861: pop            
        //   862: invokespecial   java/lang/Long.<init>:(J)V
        //   865: iconst_0       
        //   866: swap           
        //   867: aastore        
        //   868: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_U:([Ljava/lang/Object;)Z
        //   871: goto            878
        //   874: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   877: athrow         
        //   878: aload           22
        //   880: ifnonnull       894
        //   883: ifeq            897
        //   886: goto            893
        //   889: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   892: athrow         
        //   893: iconst_1       
        //   894: goto            898
        //   897: iconst_0       
        //   898: istore          30
        //   900: lload_2        
        //   901: lconst_0       
        //   902: lcmp           
        //   903: ifle            968
        //   906: iload           23
        //   908: lookupswitch {
        //               68: 1377
        //               70: 1256
        //               76: 968
        //              100: 1377
        //              102: 1256
        //              108: 968
        //          default: 1533
        //        }
        //   968: aload           25
        //   970: aload           22
        //   972: lload_2        
        //   973: lconst_0       
        //   974: lcmp           
        //   975: iflt            1008
        //   978: ifnonnull       1000
        //   981: goto            988
        //   984: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   987: athrow         
        //   988: ifnonnull       1222
        //   991: goto            998
        //   994: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   997: athrow         
        //   998: aload           26
        //  1000: lload_2        
        //  1001: lconst_0       
        //  1002: lcmp           
        //  1003: iflt            1023
        //  1006: aload           22
        //  1008: ifnonnull       1023
        //  1011: ifnonnull       1222
        //  1014: goto            1021
        //  1017: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1020: athrow         
        //  1021: aload           29
        //  1023: iconst_0       
        //  1024: invokevirtual   java/lang/String.charAt:(I)C
        //  1027: aload           22
        //  1029: ifnonnull       1151
        //  1032: bipush          45
        //  1034: if_icmpne       1101
        //  1037: goto            1044
        //  1040: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1043: athrow         
        //  1044: aload           29
        //  1046: iconst_1       
        //  1047: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //  1050: aload           22
        //  1052: ifnonnull       1156
        //  1055: goto            1062
        //  1058: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1061: athrow         
        //  1062: lload           14
        //  1064: iconst_2       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: dup_x2         
        //  1069: dup_x2         
        //  1070: pop            
        //  1071: new             Ljava/lang/Long;
        //  1074: dup_x2         
        //  1075: dup_x2         
        //  1076: pop            
        //  1077: invokespecial   java/lang/Long.<init>:(J)V
        //  1080: iconst_1       
        //  1081: swap           
        //  1082: aastore        
        //  1083: dup_x1         
        //  1084: swap           
        //  1085: iconst_0       
        //  1086: swap           
        //  1087: aastore        
        //  1088: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_K:([Ljava/lang/Object;)Z
        //  1091: ifne            1154
        //  1094: goto            1101
        //  1097: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1100: athrow         
        //  1101: aload           29
        //  1103: aload           22
        //  1105: ifnonnull       1156
        //  1108: goto            1115
        //  1111: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1114: athrow         
        //  1115: lload           14
        //  1117: iconst_2       
        //  1118: anewarray       Ljava/lang/Object;
        //  1121: dup_x2         
        //  1122: dup_x2         
        //  1123: pop            
        //  1124: new             Ljava/lang/Long;
        //  1127: dup_x2         
        //  1128: dup_x2         
        //  1129: pop            
        //  1130: invokespecial   java/lang/Long.<init>:(J)V
        //  1133: iconst_1       
        //  1134: swap           
        //  1135: aastore        
        //  1136: dup_x1         
        //  1137: swap           
        //  1138: iconst_0       
        //  1139: swap           
        //  1140: aastore        
        //  1141: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_K:([Ljava/lang/Object;)Z
        //  1144: goto            1151
        //  1147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1150: athrow         
        //  1151: ifeq            1222
        //  1154: aload           29
        //  1156: lload           8
        //  1158: dup2_x1        
        //  1159: pop2           
        //  1160: iconst_2       
        //  1161: anewarray       Ljava/lang/Object;
        //  1164: dup_x1         
        //  1165: swap           
        //  1166: iconst_1       
        //  1167: swap           
        //  1168: aastore        
        //  1169: dup_x2         
        //  1170: dup_x2         
        //  1171: pop            
        //  1172: new             Ljava/lang/Long;
        //  1175: dup_x2         
        //  1176: dup_x2         
        //  1177: pop            
        //  1178: invokespecial   java/lang/Long.<init>:(J)V
        //  1181: iconst_0       
        //  1182: swap           
        //  1183: aastore        
        //  1184: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_Q:([Ljava/lang/Object;)Ljava/lang/Long;
        //  1187: areturn        
        //  1188: astore          31
        //  1190: aload           29
        //  1192: lload           10
        //  1194: iconst_2       
        //  1195: anewarray       Ljava/lang/Object;
        //  1198: dup_x2         
        //  1199: dup_x2         
        //  1200: pop            
        //  1201: new             Ljava/lang/Long;
        //  1204: dup_x2         
        //  1205: dup_x2         
        //  1206: pop            
        //  1207: invokespecial   java/lang/Long.<init>:(J)V
        //  1210: iconst_1       
        //  1211: swap           
        //  1212: aastore        
        //  1213: dup_x1         
        //  1214: swap           
        //  1215: iconst_0       
        //  1216: swap           
        //  1217: aastore        
        //  1218: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_g:([Ljava/lang/Object;)Ljava/math/BigInteger;
        //  1221: areturn        
        //  1222: new             Ljava/lang/NumberFormatException;
        //  1225: dup            
        //  1226: new             Ljava/lang/StringBuffer;
        //  1229: dup            
        //  1230: invokespecial   java/lang/StringBuffer.<init>:()V
        //  1233: aload_1        
        //  1234: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1237: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //  1240: astore          32
        //  1242: aload           32
        //  1244: iconst_1       
        //  1245: aaload         
        //  1246: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1249: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //  1252: invokespecial   java/lang/NumberFormatException.<init>:(Ljava/lang/String;)V
        //  1255: athrow         
        //  1256: lload           20
        //  1258: aload           29
        //  1260: iconst_2       
        //  1261: anewarray       Ljava/lang/Object;
        //  1264: dup_x1         
        //  1265: swap           
        //  1266: iconst_1       
        //  1267: swap           
        //  1268: aastore        
        //  1269: dup_x2         
        //  1270: dup_x2         
        //  1271: pop            
        //  1272: new             Ljava/lang/Long;
        //  1275: dup_x2         
        //  1276: dup_x2         
        //  1277: pop            
        //  1278: invokespecial   java/lang/Long.<init>:(J)V
        //  1281: iconst_0       
        //  1282: swap           
        //  1283: aastore        
        //  1284: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_p:([Ljava/lang/Object;)Ljava/lang/Float;
        //  1287: astore          31
        //  1289: aload           31
        //  1291: invokevirtual   java/lang/Float.isInfinite:()Z
        //  1294: lload_2        
        //  1295: lconst_0       
        //  1296: lcmp           
        //  1297: iflt            1341
        //  1300: aload           22
        //  1302: ifnonnull       1341
        //  1305: ifne            1372
        //  1308: goto            1315
        //  1311: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1314: athrow         
        //  1315: aload           31
        //  1317: aload           22
        //  1319: ifnonnull       1371
        //  1322: goto            1329
        //  1325: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1328: athrow         
        //  1329: invokevirtual   java/lang/Float.floatValue:()F
        //  1332: fconst_0       
        //  1333: fcmpl          
        //  1334: goto            1341
        //  1337: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1340: athrow         
        //  1341: lload_2        
        //  1342: lconst_0       
        //  1343: lcmp           
        //  1344: ifle            1352
        //  1347: ifne            1362
        //  1350: iload           30
        //  1352: ifeq            1372
        //  1355: goto            1362
        //  1358: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1361: athrow         
        //  1362: aload           31
        //  1364: goto            1371
        //  1367: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1370: athrow         
        //  1371: areturn        
        //  1372: goto            1377
        //  1375: astore          31
        //  1377: lload           12
        //  1379: aload           29
        //  1381: iconst_2       
        //  1382: anewarray       Ljava/lang/Object;
        //  1385: dup_x1         
        //  1386: swap           
        //  1387: iconst_1       
        //  1388: swap           
        //  1389: aastore        
        //  1390: dup_x2         
        //  1391: dup_x2         
        //  1392: pop            
        //  1393: new             Ljava/lang/Long;
        //  1396: dup_x2         
        //  1397: dup_x2         
        //  1398: pop            
        //  1399: invokespecial   java/lang/Long.<init>:(J)V
        //  1402: iconst_0       
        //  1403: swap           
        //  1404: aastore        
        //  1405: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/Double;
        //  1408: astore          31
        //  1410: aload           31
        //  1412: invokevirtual   java/lang/Double.isInfinite:()Z
        //  1415: lload_2        
        //  1416: lconst_0       
        //  1417: lcmp           
        //  1418: iflt            1463
        //  1421: aload           22
        //  1423: ifnonnull       1463
        //  1426: ifne            1494
        //  1429: goto            1436
        //  1432: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1435: athrow         
        //  1436: aload           31
        //  1438: aload           22
        //  1440: ifnonnull       1493
        //  1443: goto            1450
        //  1446: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1449: athrow         
        //  1450: invokevirtual   java/lang/Double.floatValue:()F
        //  1453: f2d            
        //  1454: dconst_0       
        //  1455: dcmpl          
        //  1456: goto            1463
        //  1459: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1462: athrow         
        //  1463: lload_2        
        //  1464: lconst_0       
        //  1465: lcmp           
        //  1466: iflt            1474
        //  1469: ifne            1484
        //  1472: iload           30
        //  1474: ifeq            1494
        //  1477: goto            1484
        //  1480: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1483: athrow         
        //  1484: aload           31
        //  1486: goto            1493
        //  1489: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1492: athrow         
        //  1493: areturn        
        //  1494: goto            1499
        //  1497: astore          31
        //  1499: lload           4
        //  1501: aload           29
        //  1503: iconst_2       
        //  1504: anewarray       Ljava/lang/Object;
        //  1507: dup_x1         
        //  1508: swap           
        //  1509: iconst_1       
        //  1510: swap           
        //  1511: aastore        
        //  1512: dup_x2         
        //  1513: dup_x2         
        //  1514: pop            
        //  1515: new             Ljava/lang/Long;
        //  1518: dup_x2         
        //  1519: dup_x2         
        //  1520: pop            
        //  1521: invokespecial   java/lang/Long.<init>:(J)V
        //  1524: iconst_0       
        //  1525: swap           
        //  1526: aastore        
        //  1527: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_A:([Ljava/lang/Object;)Ljava/math/BigDecimal;
        //  1530: areturn        
        //  1531: astore          31
        //  1533: new             Ljava/lang/NumberFormatException;
        //  1536: dup            
        //  1537: new             Ljava/lang/StringBuffer;
        //  1540: dup            
        //  1541: invokespecial   java/lang/StringBuffer.<init>:()V
        //  1544: aload_1        
        //  1545: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1548: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //  1551: iconst_1       
        //  1552: aaload         
        //  1553: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1556: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //  1559: invokespecial   java/lang/NumberFormatException.<init>:(Ljava/lang/String;)V
        //  1562: athrow         
        //  1563: iload           28
        //  1565: iconst_m1      
        //  1566: aload           22
        //  1568: ifnonnull       1596
        //  1571: if_icmple       1624
        //  1574: goto            1581
        //  1577: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1580: athrow         
        //  1581: iload           28
        //  1583: aload_1        
        //  1584: invokevirtual   java/lang/String.length:()I
        //  1587: iconst_1       
        //  1588: isub           
        //  1589: goto            1596
        //  1592: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1595: athrow         
        //  1596: if_icmpge       1624
        //  1599: aload_1        
        //  1600: iload           28
        //  1602: iconst_1       
        //  1603: iadd           
        //  1604: aload_1        
        //  1605: invokevirtual   java/lang/String.length:()I
        //  1608: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //  1611: astore          26
        //  1613: lload_2        
        //  1614: lconst_0       
        //  1615: lcmp           
        //  1616: ifle            1627
        //  1619: aload           22
        //  1621: ifnull          1627
        //  1624: aconst_null    
        //  1625: astore          26
        //  1627: aload           25
        //  1629: aload           22
        //  1631: ifnonnull       1777
        //  1634: ifnonnull       1775
        //  1637: goto            1644
        //  1640: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1643: athrow         
        //  1644: aload           26
        //  1646: lload_2        
        //  1647: lconst_0       
        //  1648: lcmp           
        //  1649: iflt            1777
        //  1652: aload           22
        //  1654: ifnonnull       1777
        //  1657: goto            1664
        //  1660: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1663: athrow         
        //  1664: ifnonnull       1775
        //  1667: goto            1674
        //  1670: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1673: athrow         
        //  1674: lload           16
        //  1676: aload_1        
        //  1677: iconst_2       
        //  1678: anewarray       Ljava/lang/Object;
        //  1681: dup_x1         
        //  1682: swap           
        //  1683: iconst_1       
        //  1684: swap           
        //  1685: aastore        
        //  1686: dup_x2         
        //  1687: dup_x2         
        //  1688: pop            
        //  1689: new             Ljava/lang/Long;
        //  1692: dup_x2         
        //  1693: dup_x2         
        //  1694: pop            
        //  1695: invokespecial   java/lang/Long.<init>:(J)V
        //  1698: iconst_0       
        //  1699: swap           
        //  1700: aastore        
        //  1701: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_I:([Ljava/lang/Object;)Ljava/lang/Integer;
        //  1704: areturn        
        //  1705: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1708: athrow         
        //  1709: astore          29
        //  1711: lload           8
        //  1713: aload_1        
        //  1714: iconst_2       
        //  1715: anewarray       Ljava/lang/Object;
        //  1718: dup_x1         
        //  1719: swap           
        //  1720: iconst_1       
        //  1721: swap           
        //  1722: aastore        
        //  1723: dup_x2         
        //  1724: dup_x2         
        //  1725: pop            
        //  1726: new             Ljava/lang/Long;
        //  1729: dup_x2         
        //  1730: dup_x2         
        //  1731: pop            
        //  1732: invokespecial   java/lang/Long.<init>:(J)V
        //  1735: iconst_0       
        //  1736: swap           
        //  1737: aastore        
        //  1738: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_Q:([Ljava/lang/Object;)Ljava/lang/Long;
        //  1741: areturn        
        //  1742: astore          29
        //  1744: aload_1        
        //  1745: lload           10
        //  1747: iconst_2       
        //  1748: anewarray       Ljava/lang/Object;
        //  1751: dup_x2         
        //  1752: dup_x2         
        //  1753: pop            
        //  1754: new             Ljava/lang/Long;
        //  1757: dup_x2         
        //  1758: dup_x2         
        //  1759: pop            
        //  1760: invokespecial   java/lang/Long.<init>:(J)V
        //  1763: iconst_1       
        //  1764: swap           
        //  1765: aastore        
        //  1766: dup_x1         
        //  1767: swap           
        //  1768: iconst_0       
        //  1769: swap           
        //  1770: aastore        
        //  1771: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_g:([Ljava/lang/Object;)Ljava/math/BigInteger;
        //  1774: areturn        
        //  1775: aload           24
        //  1777: lload           18
        //  1779: dup2_x1        
        //  1780: pop2           
        //  1781: iconst_2       
        //  1782: anewarray       Ljava/lang/Object;
        //  1785: dup_x1         
        //  1786: swap           
        //  1787: iconst_1       
        //  1788: swap           
        //  1789: aastore        
        //  1790: dup_x2         
        //  1791: dup_x2         
        //  1792: pop            
        //  1793: new             Ljava/lang/Long;
        //  1796: dup_x2         
        //  1797: dup_x2         
        //  1798: pop            
        //  1799: invokespecial   java/lang/Long.<init>:(J)V
        //  1802: iconst_0       
        //  1803: swap           
        //  1804: aastore        
        //  1805: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_U:([Ljava/lang/Object;)Z
        //  1808: aload           22
        //  1810: lload_2        
        //  1811: lconst_0       
        //  1812: lcmp           
        //  1813: ifle            1869
        //  1816: ifnonnull       1867
        //  1819: ifeq            1886
        //  1822: goto            1829
        //  1825: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1828: athrow         
        //  1829: lload           18
        //  1831: aload           26
        //  1833: iconst_2       
        //  1834: anewarray       Ljava/lang/Object;
        //  1837: dup_x1         
        //  1838: swap           
        //  1839: iconst_1       
        //  1840: swap           
        //  1841: aastore        
        //  1842: dup_x2         
        //  1843: dup_x2         
        //  1844: pop            
        //  1845: new             Ljava/lang/Long;
        //  1848: dup_x2         
        //  1849: dup_x2         
        //  1850: pop            
        //  1851: invokespecial   java/lang/Long.<init>:(J)V
        //  1854: iconst_0       
        //  1855: swap           
        //  1856: aastore        
        //  1857: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_U:([Ljava/lang/Object;)Z
        //  1860: goto            1867
        //  1863: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1866: athrow         
        //  1867: aload           22
        //  1869: ifnonnull       1883
        //  1872: ifeq            1886
        //  1875: goto            1882
        //  1878: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1881: athrow         
        //  1882: iconst_1       
        //  1883: goto            1887
        //  1886: iconst_0       
        //  1887: istore          29
        //  1889: lload           20
        //  1891: aload_1        
        //  1892: iconst_2       
        //  1893: anewarray       Ljava/lang/Object;
        //  1896: dup_x1         
        //  1897: swap           
        //  1898: iconst_1       
        //  1899: swap           
        //  1900: aastore        
        //  1901: dup_x2         
        //  1902: dup_x2         
        //  1903: pop            
        //  1904: new             Ljava/lang/Long;
        //  1907: dup_x2         
        //  1908: dup_x2         
        //  1909: pop            
        //  1910: invokespecial   java/lang/Long.<init>:(J)V
        //  1913: iconst_0       
        //  1914: swap           
        //  1915: aastore        
        //  1916: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_p:([Ljava/lang/Object;)Ljava/lang/Float;
        //  1919: astore          30
        //  1921: aload           30
        //  1923: invokevirtual   java/lang/Float.isInfinite:()Z
        //  1926: lload_2        
        //  1927: lconst_0       
        //  1928: lcmp           
        //  1929: ifle            1973
        //  1932: aload           22
        //  1934: ifnonnull       1973
        //  1937: ifne            2004
        //  1940: goto            1947
        //  1943: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1946: athrow         
        //  1947: aload           30
        //  1949: aload           22
        //  1951: ifnonnull       2003
        //  1954: goto            1961
        //  1957: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1960: athrow         
        //  1961: invokevirtual   java/lang/Float.floatValue:()F
        //  1964: fconst_0       
        //  1965: fcmpl          
        //  1966: goto            1973
        //  1969: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1972: athrow         
        //  1973: lload_2        
        //  1974: lconst_0       
        //  1975: lcmp           
        //  1976: iflt            1984
        //  1979: ifne            1994
        //  1982: iload           29
        //  1984: ifeq            2004
        //  1987: goto            1994
        //  1990: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1993: athrow         
        //  1994: aload           30
        //  1996: goto            2003
        //  1999: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2002: athrow         
        //  2003: areturn        
        //  2004: goto            2009
        //  2007: astore          30
        //  2009: lload           12
        //  2011: aload_1        
        //  2012: iconst_2       
        //  2013: anewarray       Ljava/lang/Object;
        //  2016: dup_x1         
        //  2017: swap           
        //  2018: iconst_1       
        //  2019: swap           
        //  2020: aastore        
        //  2021: dup_x2         
        //  2022: dup_x2         
        //  2023: pop            
        //  2024: new             Ljava/lang/Long;
        //  2027: dup_x2         
        //  2028: dup_x2         
        //  2029: pop            
        //  2030: invokespecial   java/lang/Long.<init>:(J)V
        //  2033: iconst_0       
        //  2034: swap           
        //  2035: aastore        
        //  2036: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/Double;
        //  2039: astore          30
        //  2041: aload           30
        //  2043: invokevirtual   java/lang/Double.isInfinite:()Z
        //  2046: lload_2        
        //  2047: lconst_0       
        //  2048: lcmp           
        //  2049: iflt            2093
        //  2052: aload           22
        //  2054: ifnonnull       2093
        //  2057: ifne            2124
        //  2060: goto            2067
        //  2063: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2066: athrow         
        //  2067: aload           30
        //  2069: aload           22
        //  2071: ifnonnull       2123
        //  2074: goto            2081
        //  2077: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2080: athrow         
        //  2081: invokevirtual   java/lang/Double.doubleValue:()D
        //  2084: dconst_0       
        //  2085: dcmpl          
        //  2086: goto            2093
        //  2089: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2092: athrow         
        //  2093: lload_2        
        //  2094: lconst_0       
        //  2095: lcmp           
        //  2096: ifle            2104
        //  2099: ifne            2114
        //  2102: iload           29
        //  2104: ifeq            2124
        //  2107: goto            2114
        //  2110: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2113: athrow         
        //  2114: aload           30
        //  2116: goto            2123
        //  2119: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2122: athrow         
        //  2123: areturn        
        //  2124: goto            2129
        //  2127: astore          30
        //  2129: lload           4
        //  2131: aload_1        
        //  2132: iconst_2       
        //  2133: anewarray       Ljava/lang/Object;
        //  2136: dup_x1         
        //  2137: swap           
        //  2138: iconst_1       
        //  2139: swap           
        //  2140: aastore        
        //  2141: dup_x2         
        //  2142: dup_x2         
        //  2143: pop            
        //  2144: new             Ljava/lang/Long;
        //  2147: dup_x2         
        //  2148: dup_x2         
        //  2149: pop            
        //  2150: invokespecial   java/lang/Long.<init>:(J)V
        //  2153: iconst_0       
        //  2154: swap           
        //  2155: aastore        
        //  2156: invokestatic    ac/vulcan/anticheat/Vulcan_W.Vulcan_A:([Ljava/lang/Object;)Ljava/math/BigDecimal;
        //  2159: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  1101   1144   1147   1151   Ljava/lang/NumberFormatException;
        //  1062   1108   1111   1115   Ljava/lang/NumberFormatException;
        //  1044   1094   1097   1101   Ljava/lang/NumberFormatException;
        //  1032   1055   1058   1062   Ljava/lang/NumberFormatException;
        //  1023   1037   1040   1044   Ljava/lang/NumberFormatException;
        //  1000   1014   1017   1021   Ljava/lang/NumberFormatException;
        //  968    991    994    998    Ljava/lang/NumberFormatException;
        //  900    981    984    988    Ljava/lang/NumberFormatException;
        //  878    886    889    893    Ljava/lang/NumberFormatException;
        //  830    871    874    878    Ljava/lang/NumberFormatException;
        //  788    833    836    840    Ljava/lang/NumberFormatException;
        //  723    741    744    748    Ljava/lang/NumberFormatException;
        //  708    726    729    733    Ljava/lang/NumberFormatException;
        //  698    716    719    723    Ljava/lang/NumberFormatException;
        //  676    701    704    708    Ljava/lang/NumberFormatException;
        //  666    691    694    698    Ljava/lang/NumberFormatException;
        //  656    669    672    676    Ljava/lang/NumberFormatException;
        //  593    626    626    630    Ljava/lang/NumberFormatException;
        //  570    586    589    593    Ljava/lang/NumberFormatException;
        //  559    573    576    580    Ljava/lang/NumberFormatException;
        //  538    552    555    559    Ljava/lang/NumberFormatException;
        //  458    492    492    496    Ljava/lang/NumberFormatException;
        //  435    451    454    458    Ljava/lang/NumberFormatException;
        //  424    438    441    445    Ljava/lang/NumberFormatException;
        //  403    417    420    424    Ljava/lang/NumberFormatException;
        //  382    406    409    413    Ljava/lang/NumberFormatException;
        //  372    396    399    403    Ljava/lang/NumberFormatException;
        //  358    375    378    382    Ljava/lang/NumberFormatException;
        //  256    281    284    288    Ljava/lang/NumberFormatException;
        //  247    271    274    278    Ljava/lang/NumberFormatException;
        //  225    240    243    247    Ljava/lang/NumberFormatException;
        //  209    221    221    225    Ljava/lang/NumberFormatException;
        //  198    212    215    219    Ljava/lang/NumberFormatException;
        //  158    181    181    185    Ljava/lang/NumberFormatException;
        //  118    161    164    168    Ljava/lang/NumberFormatException;
        //  101    113    113    117    Ljava/lang/NumberFormatException;
        //  95     104    107    111    Ljava/lang/NumberFormatException;
        //  1154   1187   1188   1222   Ljava/lang/NumberFormatException;
        //  1350   1364   1367   1371   Ljava/lang/NumberFormatException;
        //  1341   1355   1358   1362   Ljava/lang/NumberFormatException;
        //  1315   1334   1337   1341   Ljava/lang/NumberFormatException;
        //  1305   1322   1325   1329   Ljava/lang/NumberFormatException;
        //  1289   1308   1311   1315   Ljava/lang/NumberFormatException;
        //  1256   1371   1375   1377   Ljava/lang/NumberFormatException;
        //  1472   1486   1489   1493   Ljava/lang/NumberFormatException;
        //  1463   1477   1480   1484   Ljava/lang/NumberFormatException;
        //  1436   1456   1459   1463   Ljava/lang/NumberFormatException;
        //  1426   1443   1446   1450   Ljava/lang/NumberFormatException;
        //  1410   1429   1432   1436   Ljava/lang/NumberFormatException;
        //  1377   1493   1497   1499   Ljava/lang/NumberFormatException;
        //  1499   1530   1531   1533   Ljava/lang/NumberFormatException;
        //  1644   1667   1670   1674   Ljava/lang/NumberFormatException;
        //  1634   1657   1660   1664   Ljava/lang/NumberFormatException;
        //  1627   1637   1640   1644   Ljava/lang/NumberFormatException;
        //  1571   1589   1592   1596   Ljava/lang/NumberFormatException;
        //  1566   1574   1577   1581   Ljava/lang/NumberFormatException;
        //  1674   1704   1709   1775   Ljava/lang/NumberFormatException;
        //  1664   1705   1705   1709   Ljava/lang/SecurityException;
        //  1711   1741   1742   1775   Ljava/lang/NumberFormatException;
        //  1982   1996   1999   2003   Ljava/lang/NumberFormatException;
        //  1973   1987   1990   1994   Ljava/lang/NumberFormatException;
        //  1947   1966   1969   1973   Ljava/lang/NumberFormatException;
        //  1937   1954   1957   1961   Ljava/lang/NumberFormatException;
        //  1921   1940   1943   1947   Ljava/lang/NumberFormatException;
        //  1867   1875   1878   1882   Ljava/lang/NumberFormatException;
        //  1819   1860   1863   1867   Ljava/lang/NumberFormatException;
        //  1777   1822   1825   1829   Ljava/lang/NumberFormatException;
        //  1889   2003   2007   2009   Ljava/lang/NumberFormatException;
        //  2102   2116   2119   2123   Ljava/lang/NumberFormatException;
        //  2093   2107   2110   2114   Ljava/lang/NumberFormatException;
        //  2067   2086   2089   2093   Ljava/lang/NumberFormatException;
        //  2057   2074   2077   2081   Ljava/lang/NumberFormatException;
        //  2041   2060   2063   2067   Ljava/lang/NumberFormatException;
        //  2009   2123   2127   2129   Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0266:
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
    
    private static boolean Vulcan_U(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_3        
        //    31: aload           4
        //    33: ifnonnull       53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: iconst_1       
        //    47: ireturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_3        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: iconst_1       
        //    57: isub           
        //    58: istore          5
        //    60: iload           5
        //    62: iflt            123
        //    65: aload_3        
        //    66: iload           5
        //    68: invokevirtual   java/lang/String.charAt:(I)C
        //    71: aload           4
        //    73: lload_1        
        //    74: lconst_0       
        //    75: lcmp           
        //    76: ifle            135
        //    79: ifnonnull       133
        //    82: aload           4
        //    84: ifnonnull       114
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: bipush          48
        //    96: if_icmpeq       115
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: iconst_0       
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: ireturn        
        //   115: iinc            5, -1
        //   118: aload           4
        //   120: ifnull          60
        //   123: aload_3        
        //   124: lload_1        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: iflt            66
        //   130: invokevirtual   java/lang/String.length:()I
        //   133: aload           4
        //   135: ifnonnull       149
        //   138: ifle            152
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: iconst_1       
        //   149: goto            153
        //   152: iconst_0       
        //   153: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     48     48     52     Ljava/lang/NumberFormatException;
        //  65     87     90     94     Ljava/lang/NumberFormatException;
        //  82     99     102    106    Ljava/lang/NumberFormatException;
        //  94     107    110    114    Ljava/lang/NumberFormatException;
        //  133    141    144    148    Ljava/lang/NumberFormatException;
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
    
    public static Float Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    return Float.valueOf(s3);
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return Float.valueOf(s3);
    }
    
    public static Double Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    return Double.valueOf(s3);
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return Double.valueOf(s3);
    }
    
    public static Integer Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    return Integer.decode(s3);
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return Integer.decode(s3);
    }
    
    public static Long Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0046: {
            String s2;
            try {
                final String s3;
                s2 = (s3 = s);
                if (vulcan_t != null) {
                    return Long.valueOf(s3);
                }
                if (s2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        String s3 = s;
        return Long.valueOf(s3);
    }
    
    public static BigInteger Vulcan_g(final Object[] array) {
        final String val = (String)array[0];
        final long n = Vulcan_W.a ^ (long)array[1];
        try {
            if (val == null) {
                return null;
            }
        }
        catch (final NumberFormatException ex) {
            throw a(ex);
        }
        return new BigInteger(val);
    }
    
    public static BigDecimal Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final String val = (String)array[1];
        final long value = Vulcan_W.a ^ longValue ^ 0x7AB7FECC973AL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0062: {
            Label_0055: {
                String s;
                try {
                    final String s2;
                    s = (s2 = val);
                    if (vulcan_t != null) {
                        break Label_0062;
                    }
                    if (s == null) {
                        break Label_0055;
                    }
                    break Label_0055;
                }
                catch (final NumberFormatException ex) {
                    throw a(ex);
                }
                try {
                    if (s == null) {
                        return null;
                    }
                }
                catch (final NumberFormatException ex2) {
                    throw a(ex2);
                }
            }
            String s2 = val;
            try {
                if (Vulcan_eo.Vulcan_N(new Object[] { s2, new Long(value) })) {
                    throw new NumberFormatException(Vulcan_W.b[3]);
                }
            }
            catch (final NumberFormatException ex3) {
                throw a(ex3);
            }
        }
        return new BigDecimal(val);
    }
    
    public static long Vulcan_F(final Object[] p0) {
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
        //    14: checkcast       [J
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: aload           4
        //    66: ifnonnull       98
        //    69: arraylength    
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: laload         
        //   100: lstore          5
        //   102: iconst_1       
        //   103: istore          7
        //   105: iload           7
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       173
        //   112: aload_1        
        //   113: iload           7
        //   115: laload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       181
        //   127: aload           4
        //   129: ifnonnull       163
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: lload           5
        //   141: lcmp           
        //   142: ifge            165
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: aload_1        
        //   153: iload           7
        //   155: laload         
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: lstore          5
        //   165: iinc            7, 1
        //   168: aload           4
        //   170: ifnull          105
        //   173: lload_2        
        //   174: lconst_0       
        //   175: lcmp           
        //   176: ifle            112
        //   179: lload           5
        //   181: lreturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  69     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    145    148    152    Ljava/lang/NumberFormatException;
        //  139    156    159    163    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static int Vulcan_Y(final Object[] p0) {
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
        //    14: checkcast       [I
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_3        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_3        
        //    64: arraylength    
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_3        
        //    98: iconst_0       
        //    99: iaload         
        //   100: istore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_3        
        //   108: arraylength    
        //   109: if_icmpge       172
        //   112: aload_3        
        //   113: iload           6
        //   115: iaload         
        //   116: aload           4
        //   118: lload_1        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       180
        //   127: aload           4
        //   129: ifnonnull       162
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: iload           5
        //   141: if_icmpge       164
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_3        
        //   152: iload           6
        //   154: iaload         
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: istore          5
        //   164: iinc            6, 1
        //   167: aload           4
        //   169: ifnull          105
        //   172: lload_1        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: ifle            112
        //   178: iload           5
        //   180: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  70     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    144    147    151    Ljava/lang/NumberFormatException;
        //  139    155    158    162    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static short Vulcan_A(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [S
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: arraylength    
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: saload         
        //   100: istore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       172
        //   112: aload_1        
        //   113: iload           6
        //   115: saload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       180
        //   127: aload           4
        //   129: ifnonnull       162
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: iload           5
        //   141: if_icmpge       164
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: iload           6
        //   154: saload         
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: istore          5
        //   164: iinc            6, 1
        //   167: aload           4
        //   169: ifnull          105
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: iflt            112
        //   178: iload           5
        //   180: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  70     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    144    147    151    Ljava/lang/NumberFormatException;
        //  139    155    158    162    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static byte Vulcan_r(final Object[] p0) {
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
        //    14: checkcast       [B
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: arraylength    
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: baload         
        //   100: istore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       172
        //   112: aload_1        
        //   113: iload           6
        //   115: baload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       180
        //   127: aload           4
        //   129: ifnonnull       162
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: iload           5
        //   141: if_icmpge       164
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: iload           6
        //   154: baload         
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: istore          5
        //   164: iinc            6, 1
        //   167: aload           4
        //   169: ifnull          105
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: ifle            112
        //   178: iload           5
        //   180: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  70     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    144    147    151    Ljava/lang/NumberFormatException;
        //  139    155    158    162    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static double Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_3        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_3        
        //    64: aload           4
        //    66: ifnonnull       98
        //    69: arraylength    
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_3        
        //    98: iconst_0       
        //    99: daload         
        //   100: dstore          5
        //   102: iconst_1       
        //   103: istore          7
        //   105: iload           7
        //   107: aload_3        
        //   108: arraylength    
        //   109: if_icmpge       203
        //   112: aload_3        
        //   113: iload           7
        //   115: daload         
        //   116: aload           4
        //   118: ifnonnull       211
        //   121: invokestatic    java/lang/Double.isNaN:(D)Z
        //   124: lload_1        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: ifle            179
        //   130: aload           4
        //   132: ifnonnull       179
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: ifeq            160
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: ldc2_w          NaN
        //   155: dreturn        
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_3        
        //   161: iload           7
        //   163: daload         
        //   164: aload           4
        //   166: ifnonnull       193
        //   169: dload           5
        //   171: dcmpg          
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifge            195
        //   182: aload_3        
        //   183: iload           7
        //   185: daload         
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: dstore          5
        //   195: iinc            7, 1
        //   198: aload           4
        //   200: ifnull          105
        //   203: lload_1        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            112
        //   209: dload           5
        //   211: dreturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  69     93     93     97     Ljava/lang/NumberFormatException;
        //  112    135    138    142    Ljava/lang/NumberFormatException;
        //  121    145    148    152    Ljava/lang/NumberFormatException;
        //  142    156    156    160    Ljava/lang/NumberFormatException;
        //  160    172    175    179    Ljava/lang/NumberFormatException;
        //  179    186    189    193    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0142:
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
    
    public static float Vulcan_F(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [F
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: aload           4
        //    66: ifnonnull       98
        //    69: arraylength    
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: faload         
        //   100: fstore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       203
        //   112: aload_1        
        //   113: iload           6
        //   115: faload         
        //   116: aload           4
        //   118: ifnonnull       211
        //   121: invokestatic    java/lang/Float.isNaN:(F)Z
        //   124: lload_2        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: ifle            179
        //   130: aload           4
        //   132: ifnonnull       179
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: ifeq            160
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: ldc_w           NaN
        //   155: freturn        
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_1        
        //   161: iload           6
        //   163: faload         
        //   164: aload           4
        //   166: ifnonnull       193
        //   169: fload           5
        //   171: fcmpg          
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifge            195
        //   182: aload_1        
        //   183: iload           6
        //   185: faload         
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: fstore          5
        //   195: iinc            6, 1
        //   198: aload           4
        //   200: ifnull          105
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            112
        //   209: fload           5
        //   211: freturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  69     93     93     97     Ljava/lang/NumberFormatException;
        //  112    135    138    142    Ljava/lang/NumberFormatException;
        //  121    145    148    152    Ljava/lang/NumberFormatException;
        //  142    156    156    160    Ljava/lang/NumberFormatException;
        //  160    172    175    179    Ljava/lang/NumberFormatException;
        //  179    186    189    193    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0142:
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
    
    public static long Vulcan_g(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [J
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: aload           4
        //    66: ifnonnull       98
        //    69: arraylength    
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: laload         
        //   100: lstore          5
        //   102: iconst_1       
        //   103: istore          7
        //   105: iload           7
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       173
        //   112: aload_1        
        //   113: iload           7
        //   115: laload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       181
        //   127: aload           4
        //   129: ifnonnull       163
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: lload           5
        //   141: lcmp           
        //   142: ifle            165
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: aload_1        
        //   153: iload           7
        //   155: laload         
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: lstore          5
        //   165: iinc            7, 1
        //   168: aload           4
        //   170: ifnull          105
        //   173: lload_2        
        //   174: lconst_0       
        //   175: lcmp           
        //   176: iflt            112
        //   179: lload           5
        //   181: lreturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  69     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    145    148    152    Ljava/lang/NumberFormatException;
        //  139    156    159    163    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static int Vulcan_G(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: arraylength    
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: iaload         
        //   100: istore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       172
        //   112: aload_1        
        //   113: iload           6
        //   115: iaload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: ifle            129
        //   124: ifnonnull       180
        //   127: aload           4
        //   129: ifnonnull       162
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: iload           5
        //   141: if_icmple       164
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: iload           6
        //   154: iaload         
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: istore          5
        //   164: iinc            6, 1
        //   167: aload           4
        //   169: ifnull          105
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: ifle            112
        //   178: iload           5
        //   180: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  70     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    144    147    151    Ljava/lang/NumberFormatException;
        //  139    155    158    162    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static short Vulcan_D(final Object[] p0) {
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
        //    14: checkcast       [S
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: arraylength    
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: saload         
        //   100: istore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       172
        //   112: aload_1        
        //   113: iload           6
        //   115: saload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       180
        //   127: aload           4
        //   129: ifnonnull       162
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: iload           5
        //   141: if_icmple       164
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: iload           6
        //   154: saload         
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: istore          5
        //   164: iinc            6, 1
        //   167: aload           4
        //   169: ifnull          105
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: iflt            112
        //   178: iload           5
        //   180: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  70     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    144    147    151    Ljava/lang/NumberFormatException;
        //  139    155    158    162    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static byte Vulcan_m(final Object[] p0) {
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
        //    14: checkcast       [B
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: arraylength    
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: baload         
        //   100: istore          5
        //   102: iconst_1       
        //   103: istore          6
        //   105: iload           6
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       172
        //   112: aload_1        
        //   113: iload           6
        //   115: baload         
        //   116: aload           4
        //   118: lload_2        
        //   119: lconst_0       
        //   120: lcmp           
        //   121: iflt            129
        //   124: ifnonnull       180
        //   127: aload           4
        //   129: ifnonnull       162
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: iload           5
        //   141: if_icmple       164
        //   144: goto            151
        //   147: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_1        
        //   152: iload           6
        //   154: baload         
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: istore          5
        //   164: iinc            6, 1
        //   167: aload           4
        //   169: ifnull          105
        //   172: lload_2        
        //   173: lconst_0       
        //   174: lcmp           
        //   175: iflt            112
        //   178: iload           5
        //   180: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  70     93     93     97     Ljava/lang/NumberFormatException;
        //  112    132    135    139    Ljava/lang/NumberFormatException;
        //  127    144    147    151    Ljava/lang/NumberFormatException;
        //  139    155    158    162    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0129:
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
    
    public static double Vulcan_M(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [D
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       64
        //    36: ifnonnull       63
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    58: athrow         
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_1        
        //    64: aload           4
        //    66: ifnonnull       98
        //    69: arraylength    
        //    70: ifne            97
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    87: iconst_0       
        //    88: aaload         
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_1        
        //    98: iconst_0       
        //    99: daload         
        //   100: dstore          5
        //   102: iconst_1       
        //   103: istore          7
        //   105: iload           7
        //   107: aload_1        
        //   108: arraylength    
        //   109: if_icmpge       203
        //   112: aload_1        
        //   113: iload           7
        //   115: daload         
        //   116: aload           4
        //   118: ifnonnull       211
        //   121: invokestatic    java/lang/Double.isNaN:(D)Z
        //   124: lload_2        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: ifle            179
        //   130: aload           4
        //   132: ifnonnull       179
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: ifeq            160
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: ldc2_w          NaN
        //   155: dreturn        
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_1        
        //   161: iload           7
        //   163: daload         
        //   164: aload           4
        //   166: ifnonnull       193
        //   169: dload           5
        //   171: dcmpl          
        //   172: goto            179
        //   175: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifle            195
        //   182: aload_1        
        //   183: iload           7
        //   185: daload         
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: dstore          5
        //   195: iinc            7, 1
        //   198: aload           4
        //   200: ifnull          105
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            112
        //   209: dload           5
        //   211: dreturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     59     59     63     Ljava/lang/NumberFormatException;
        //  64     73     76     80     Ljava/lang/NumberFormatException;
        //  69     93     93     97     Ljava/lang/NumberFormatException;
        //  112    135    138    142    Ljava/lang/NumberFormatException;
        //  121    145    148    152    Ljava/lang/NumberFormatException;
        //  142    156    156    160    Ljava/lang/NumberFormatException;
        //  160    172    175    179    Ljava/lang/NumberFormatException;
        //  179    186    189    193    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0142:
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
    
    public static float Vulcan_G(final Object[] p0) {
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
        //    14: checkcast       [F
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          4
        //    30: aload_1        
        //    31: aload           4
        //    33: ifnonnull       65
        //    36: ifnonnull       64
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: new             Ljava/lang/IllegalArgumentException;
        //    49: dup            
        //    50: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    53: bipush          6
        //    55: aaload         
        //    56: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    59: athrow         
        //    60: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload_1        
        //    65: aload           4
        //    67: ifnonnull       100
        //    70: arraylength    
        //    71: ifne            99
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: new             Ljava/lang/IllegalArgumentException;
        //    84: dup            
        //    85: getstatic       ac/vulcan/anticheat/Vulcan_W.b:[Ljava/lang/String;
        //    88: bipush          7
        //    90: aaload         
        //    91: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    94: athrow         
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: aload_1        
        //   100: iconst_0       
        //   101: faload         
        //   102: fstore          5
        //   104: iconst_1       
        //   105: istore          6
        //   107: iload           6
        //   109: aload_1        
        //   110: arraylength    
        //   111: if_icmpge       205
        //   114: aload_1        
        //   115: iload           6
        //   117: faload         
        //   118: aload           4
        //   120: ifnonnull       213
        //   123: invokestatic    java/lang/Float.isNaN:(F)Z
        //   126: lload_2        
        //   127: lconst_0       
        //   128: lcmp           
        //   129: iflt            181
        //   132: aload           4
        //   134: ifnonnull       181
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifeq            162
        //   147: goto            154
        //   150: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: ldc_w           NaN
        //   157: freturn        
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload_1        
        //   163: iload           6
        //   165: faload         
        //   166: aload           4
        //   168: ifnonnull       195
        //   171: fload           5
        //   173: fcmpl          
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: ifle            197
        //   184: aload_1        
        //   185: iload           6
        //   187: faload         
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: fstore          5
        //   197: iinc            6, 1
        //   200: aload           4
        //   202: ifnull          107
        //   205: lload_2        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: ifle            114
        //   211: fload           5
        //   213: freturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     39     42     46     Ljava/lang/NumberFormatException;
        //  36     60     60     64     Ljava/lang/NumberFormatException;
        //  65     74     77     81     Ljava/lang/NumberFormatException;
        //  70     95     95     99     Ljava/lang/NumberFormatException;
        //  114    137    140    144    Ljava/lang/NumberFormatException;
        //  123    147    150    154    Ljava/lang/NumberFormatException;
        //  144    158    158    162    Ljava/lang/NumberFormatException;
        //  162    174    177    181    Ljava/lang/NumberFormatException;
        //  181    188    191    195    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0144:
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
    
    public static long Vulcan_p(final Object[] array) {
        long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final long longValue3 = (long)array[2];
        final long n = Vulcan_W.a ^ (long)array[3];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        long n2 = 0L;
        long n3 = 0L;
        Label_0077: {
            try {
                n2 = lcmp(longValue2, longValue);
                if (vulcan_t != null) {
                    break Label_0077;
                }
                if (n2 >= 0) {
                    break Label_0077;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            longValue = longValue2;
            try {
                n3 = longValue3;
                if (vulcan_t != null) {
                    return n3;
                }
                final long n4 = lcmp(n3, longValue);
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 < 0) {
            longValue = longValue3;
        }
        return n3;
    }
    
    public static int Vulcan_f(final Object[] array) {
        int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final int intValue2 = (int)array[2];
        final int intValue3 = (int)array[3];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        Label_0073: {
            try {
                n2 = intValue2;
                n3 = intValue;
                if (vulcan_t != null) {
                    break Label_0073;
                }
                if (n2 >= n3) {
                    break Label_0073;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            intValue = intValue2;
            try {
                n4 = intValue3;
                if (vulcan_t != null) {
                    return n4;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 < n3) {
            intValue = intValue3;
        }
        return n4;
    }
    
    public static short Vulcan_w(final Object[] array) {
        int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final int intValue3 = (int)array[2];
        final long n = Vulcan_W.a ^ (long)array[3];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int n2 = 0;
        int n3 = 0;
        Label_0075: {
            try {
                n2 = intValue2;
                n3 = intValue;
                if (vulcan_t != null) {
                    break Label_0075;
                }
                if (n2 >= n3) {
                    break Label_0075;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            intValue = intValue2;
            try {
                final int n4 = intValue3;
                if (vulcan_t != null) {
                    return (short)n4;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 < n3) {
            intValue = intValue3;
        }
        final int n4 = intValue;
        return (short)n4;
    }
    
    public static byte Vulcan_d(final Object[] array) {
        int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue3 = (int)array[3];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int n2 = 0;
        int n3 = 0;
        Label_0075: {
            try {
                n2 = intValue2;
                n3 = intValue;
                if (vulcan_t != null) {
                    break Label_0075;
                }
                if (n2 >= n3) {
                    break Label_0075;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            intValue = intValue2;
            try {
                final int n4 = intValue3;
                if (vulcan_t != null) {
                    return (byte)n4;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 < n3) {
            intValue = intValue3;
        }
        final int n4 = intValue;
        return (byte)n4;
    }
    
    public static double Vulcan_t(final Object[] array) {
        return Math.min(Math.min((double)array[0], (double)array[1]), (double)array[2]);
    }
    
    public static float Vulcan_b(final Object[] array) {
        return Math.min(Math.min((float)array[0], (float)array[1]), (float)array[2]);
    }
    
    public static long Vulcan_c(final Object[] array) {
        long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final long longValue3 = (long)array[2];
        final long n = Vulcan_W.a ^ (long)array[3];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        long n2 = 0L;
        long n3 = 0L;
        Label_0077: {
            try {
                n2 = lcmp(longValue2, longValue);
                if (vulcan_t != null) {
                    break Label_0077;
                }
                if (n2 <= 0) {
                    break Label_0077;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            longValue = longValue2;
            try {
                n3 = longValue3;
                if (vulcan_t != null) {
                    return n3;
                }
                final long n4 = lcmp(n3, longValue);
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 > 0) {
            longValue = longValue3;
        }
        return n3;
    }
    
    public static int Vulcan_m(final Object[] array) {
        int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final int intValue3 = (int)array[2];
        final long n = Vulcan_W.a ^ (long)array[3];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        Label_0075: {
            try {
                n2 = intValue2;
                n3 = intValue;
                if (vulcan_t != null) {
                    break Label_0075;
                }
                if (n2 <= n3) {
                    break Label_0075;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            intValue = intValue2;
            try {
                n4 = intValue3;
                if (vulcan_t != null) {
                    return n4;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 > n3) {
            intValue = intValue3;
        }
        return n4;
    }
    
    public static short Vulcan_G(final Object[] array) {
        int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue3 = (int)array[3];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int n2 = 0;
        int n3 = 0;
        Label_0075: {
            try {
                n2 = intValue2;
                n3 = intValue;
                if (vulcan_t != null) {
                    break Label_0075;
                }
                if (n2 <= n3) {
                    break Label_0075;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            intValue = intValue2;
            try {
                final int n4 = intValue3;
                if (vulcan_t != null) {
                    return (short)n4;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 > n3) {
            intValue = intValue3;
        }
        final int n4 = intValue;
        return (short)n4;
    }
    
    public static byte Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final int intValue3 = (int)array[3];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        int n2 = 0;
        int n3 = 0;
        Label_0075: {
            try {
                n2 = intValue2;
                n3 = intValue;
                if (vulcan_t != null) {
                    break Label_0075;
                }
                if (n2 <= n3) {
                    break Label_0075;
                }
            }
            catch (final NumberFormatException ex) {
                throw a(ex);
            }
            intValue = intValue2;
            try {
                final int n4 = intValue3;
                if (vulcan_t != null) {
                    return (byte)n4;
                }
            }
            catch (final NumberFormatException ex2) {
                throw a(ex2);
            }
        }
        if (n2 > n3) {
            intValue = intValue3;
        }
        final int n4 = intValue;
        return (byte)n4;
    }
    
    public static double Vulcan_o(final Object[] array) {
        return Math.max(Math.max((double)array[0], (double)array[1]), (double)array[2]);
    }
    
    public static float Vulcan_Q(final Object[] array) {
        return Math.max(Math.max((float)array[0], (float)array[1]), (float)array[2]);
    }
    
    public static int Vulcan_j(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long n = Vulcan_W.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        double value = 0.0;
        Label_0085: {
            double n4 = 0.0;
            double n3 = 0.0;
            Label_0070: {
                double n2;
                try {
                    n2 = (n3 = (n4 = dcmpg(doubleValue, doubleValue2)));
                    if (vulcan_t != null) {
                        break Label_0085;
                    }
                    if (n2 < 0) {
                        return -1;
                    }
                    break Label_0070;
                }
                catch (final NumberFormatException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 < 0) {
                        return -1;
                    }
                }
                catch (final NumberFormatException ex2) {
                    throw a(ex2);
                }
                try {
                    value = doubleValue;
                    if (vulcan_t != null) {
                        break Label_0085;
                    }
                    n4 = (n3 = dcmpl(value, doubleValue2));
                }
                catch (final NumberFormatException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (n > 0L) {
                    if (n3 <= 0) {
                        break Label_0085;
                    }
                    n4 = 1;
                }
                return (int)n4;
            }
            catch (final NumberFormatException ex4) {
                throw a(ex4);
            }
        }
        final long doubleToLongBits = Double.doubleToLongBits(value);
        final long doubleToLongBits2 = Double.doubleToLongBits(doubleValue2);
        long n6 = 0L;
        Label_0151: {
            AbstractCheck[] array2 = null;
            Label_0146: {
                long n5;
                try {
                    final long n7;
                    n5 = (n6 = (n7 = lcmp(doubleToLongBits, doubleToLongBits2)));
                    array2 = vulcan_t;
                    if (n < 0L) {
                        break Label_0151;
                    }
                    if (array2 != null) {
                        break Label_0151;
                    }
                    if (n5 == 0) {
                        return 0;
                    }
                    break Label_0146;
                }
                catch (final NumberFormatException ex5) {
                    throw a(ex5);
                }
                try {
                    if (n5 == 0) {
                        return 0;
                    }
                }
                catch (final NumberFormatException ex6) {
                    throw a(ex6);
                }
            }
            long n7 = n6 = lcmp(doubleToLongBits, doubleToLongBits2);
            try {
                if (array2 != null) {
                    return (int)n7;
                }
                if (n6 < 0) {
                    return -1;
                }
                return 1;
            }
            catch (final NumberFormatException ex7) {
                throw a(ex7);
            }
        }
        try {
            if (n6 < 0) {
                return -1;
            }
        }
        catch (final NumberFormatException ex8) {
            throw a(ex8);
        }
        long n7 = 1;
        return (int)n7;
    }
    
    public static int Vulcan_g(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final float floatValue2 = (float)array[2];
        final long n = Vulcan_W.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        float floatToIntBits = 0.0f;
        Label_0098: {
            Label_0094: {
                float n3 = 0.0f;
                Label_0073: {
                    Label_0069: {
                        float n2;
                        try {
                            n2 = (n3 = (floatToIntBits = fcmpg(floatValue, floatValue2)));
                            if (vulcan_t != null) {
                                break Label_0073;
                            }
                            if (n2 < 0) {
                                return -1;
                            }
                            break Label_0069;
                        }
                        catch (final NumberFormatException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 < 0) {
                                return -1;
                            }
                        }
                        catch (final NumberFormatException ex2) {
                            throw a(ex2);
                        }
                    }
                    floatToIntBits = (n3 = fcmpl(floatValue, floatValue2));
                    try {
                        if (vulcan_t != null) {
                            break Label_0098;
                        }
                        if (n3 > 0) {
                            return 1;
                        }
                        break Label_0094;
                    }
                    catch (final NumberFormatException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n3 > 0) {
                        return 1;
                    }
                }
                catch (final NumberFormatException ex4) {
                    throw a(ex4);
                }
            }
            floatToIntBits = Float.floatToIntBits(floatValue);
        }
        final float n4 = floatToIntBits;
        final int floatToIntBits2 = Float.floatToIntBits(floatValue2);
        Label_0154: {
            float n6 = 0.0f;
            int n8 = 0;
            Label_0138: {
                int n5;
                int n7;
                try {
                    n5 = (int)(n6 = n4);
                    n7 = (n8 = floatToIntBits2);
                    if (n <= 0L || vulcan_t != null) {
                        break Label_0154;
                    }
                    if (n5 == n7) {
                        return 0;
                    }
                    break Label_0138;
                }
                catch (final NumberFormatException ex5) {
                    throw a(ex5);
                }
                try {
                    if (n5 == n7) {
                        return 0;
                    }
                }
                catch (final NumberFormatException ex6) {
                    throw a(ex6);
                }
                try {
                    final int n9 = (int)(n6 = n4);
                    if (vulcan_t != null) {
                        return n9;
                    }
                    n8 = floatToIntBits2;
                }
                catch (final NumberFormatException ex7) {
                    throw a(ex7);
                }
            }
            try {
                if (n6 < n8) {
                    return -1;
                }
            }
            catch (final NumberFormatException ex8) {
                throw a(ex8);
            }
        }
        return 1;
    }
    
    public static boolean Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          72692627736139
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          6
        //    39: lload           4
        //    41: aload_1        
        //    42: iconst_2       
        //    43: anewarray       Ljava/lang/Object;
        //    46: dup_x1         
        //    47: swap           
        //    48: iconst_1       
        //    49: swap           
        //    50: aastore        
        //    51: dup_x2         
        //    52: dup_x2         
        //    53: pop            
        //    54: new             Ljava/lang/Long;
        //    57: dup_x2         
        //    58: dup_x2         
        //    59: pop            
        //    60: invokespecial   java/lang/Long.<init>:(J)V
        //    63: iconst_0       
        //    64: swap           
        //    65: aastore        
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    69: aload           6
        //    71: ifnonnull       91
        //    74: ifeq            90
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: iconst_0       
        //    85: ireturn        
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: iconst_0       
        //    91: istore          7
        //    93: iload           7
        //    95: aload_1        
        //    96: invokevirtual   java/lang/String.length:()I
        //    99: if_icmpge       154
        //   102: aload_1        
        //   103: iload           7
        //   105: invokevirtual   java/lang/String.charAt:(I)C
        //   108: invokestatic    java/lang/Character.isDigit:(C)Z
        //   111: aload           6
        //   113: lload_2        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: iflt            124
        //   119: ifnonnull       161
        //   122: aload           6
        //   124: ifnonnull       145
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: ifne            146
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: iconst_0       
        //   145: ireturn        
        //   146: iinc            7, 1
        //   149: aload           6
        //   151: ifnull          93
        //   154: lload_2        
        //   155: lconst_0       
        //   156: lcmp           
        //   157: ifle            102
        //   160: iconst_1       
        //   161: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     77     80     84     Ljava/lang/NumberFormatException;
        //  74     86     86     90     Ljava/lang/NumberFormatException;
        //  102    127    130    134    Ljava/lang/NumberFormatException;
        //  122    137    140    144    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0124:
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
    
    public static boolean Vulcan_b(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_W.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          29593229215121
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          6
        //    39: aload_3        
        //    40: aload           6
        //    42: ifnonnull       93
        //    45: lload           4
        //    47: dup2_x1        
        //    48: pop2           
        //    49: iconst_2       
        //    50: anewarray       Ljava/lang/Object;
        //    53: dup_x1         
        //    54: swap           
        //    55: iconst_1       
        //    56: swap           
        //    57: aastore        
        //    58: dup_x2         
        //    59: dup_x2         
        //    60: pop            
        //    61: new             Ljava/lang/Long;
        //    64: dup_x2         
        //    65: dup_x2         
        //    66: pop            
        //    67: invokespecial   java/lang/Long.<init>:(J)V
        //    70: iconst_0       
        //    71: swap           
        //    72: aastore        
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_a:([Ljava/lang/Object;)Z
        //    76: ifeq            92
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: iconst_0       
        //    87: ireturn        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: aload_3        
        //    93: invokevirtual   java/lang/String.toCharArray:()[C
        //    96: astore          7
        //    98: aload           7
        //   100: arraylength    
        //   101: istore          8
        //   103: iconst_0       
        //   104: istore          9
        //   106: iconst_0       
        //   107: istore          10
        //   109: iconst_0       
        //   110: istore          11
        //   112: iconst_0       
        //   113: istore          12
        //   115: aload           7
        //   117: iconst_0       
        //   118: caload         
        //   119: aload           6
        //   121: ifnonnull       144
        //   124: bipush          45
        //   126: if_icmpne       147
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iconst_1       
        //   137: goto            144
        //   140: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: goto            148
        //   147: iconst_0       
        //   148: istore          13
        //   150: iload           8
        //   152: aload           6
        //   154: ifnonnull       510
        //   157: iload           13
        //   159: iconst_1       
        //   160: iadd           
        //   161: if_icmple       505
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: aload           7
        //   173: iload           13
        //   175: caload         
        //   176: aload           6
        //   178: ifnonnull       510
        //   181: goto            188
        //   184: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: bipush          48
        //   190: if_icmpne       505
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload           7
        //   202: iload           13
        //   204: iconst_1       
        //   205: iadd           
        //   206: caload         
        //   207: aload           6
        //   209: ifnonnull       510
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: bipush          120
        //   221: if_icmpne       505
        //   224: goto            231
        //   227: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: iload           13
        //   233: iconst_2       
        //   234: iadd           
        //   235: istore          14
        //   237: iload           14
        //   239: iload           8
        //   241: lload_1        
        //   242: lconst_0       
        //   243: lcmp           
        //   244: iflt            273
        //   247: aload           6
        //   249: ifnonnull       273
        //   252: if_icmpne       268
        //   255: goto            262
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: iconst_0       
        //   263: ireturn        
        //   264: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: iload           14
        //   270: aload           7
        //   272: arraylength    
        //   273: if_icmpge       497
        //   276: aload           7
        //   278: iload           14
        //   280: caload         
        //   281: aload           6
        //   283: ifnonnull       504
        //   286: goto            293
        //   289: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: bipush          48
        //   295: aload           6
        //   297: ifnonnull       372
        //   300: goto            307
        //   303: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: lload_1        
        //   308: lconst_0       
        //   309: lcmp           
        //   310: ifle            365
        //   313: if_icmplt       358
        //   316: goto            323
        //   319: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: aload           7
        //   325: iload           14
        //   327: caload         
        //   328: bipush          57
        //   330: aload           6
        //   332: lload_1        
        //   333: lconst_0       
        //   334: lcmp           
        //   335: iflt            374
        //   338: ifnonnull       372
        //   341: goto            348
        //   344: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: if_icmple       489
        //   351: goto            358
        //   354: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   357: athrow         
        //   358: aload           7
        //   360: iload           14
        //   362: caload         
        //   363: bipush          97
        //   365: goto            372
        //   368: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: aload           6
        //   374: ifnonnull       448
        //   377: if_icmplt       422
        //   380: goto            387
        //   383: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: aload           7
        //   389: iload           14
        //   391: caload         
        //   392: bipush          102
        //   394: lload_1        
        //   395: lconst_0       
        //   396: lcmp           
        //   397: iflt            448
        //   400: aload           6
        //   402: ifnonnull       448
        //   405: goto            412
        //   408: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   411: athrow         
        //   412: if_icmple       489
        //   415: goto            422
        //   418: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   421: athrow         
        //   422: aload           7
        //   424: iload           14
        //   426: caload         
        //   427: aload           6
        //   429: ifnonnull       488
        //   432: goto            439
        //   435: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   438: athrow         
        //   439: bipush          65
        //   441: goto            448
        //   444: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: if_icmplt       480
        //   451: aload           7
        //   453: iload           14
        //   455: caload         
        //   456: aload           6
        //   458: ifnonnull       488
        //   461: goto            468
        //   464: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   467: athrow         
        //   468: bipush          70
        //   470: if_icmple       489
        //   473: goto            480
        //   476: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   479: athrow         
        //   480: iconst_0       
        //   481: goto            488
        //   484: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   487: athrow         
        //   488: ireturn        
        //   489: iinc            14, 1
        //   492: aload           6
        //   494: ifnull          268
        //   497: lload_1        
        //   498: lconst_0       
        //   499: lcmp           
        //   500: ifle            276
        //   503: iconst_1       
        //   504: ireturn        
        //   505: iinc            8, -1
        //   508: iload           13
        //   510: istore          14
        //   512: iload           14
        //   514: iload           8
        //   516: if_icmplt       612
        //   519: iload           14
        //   521: iload           8
        //   523: iconst_1       
        //   524: iadd           
        //   525: aload           6
        //   527: lload_1        
        //   528: lconst_0       
        //   529: lcmp           
        //   530: ifle            628
        //   533: ifnonnull       626
        //   536: aload           6
        //   538: ifnonnull       1106
        //   541: goto            548
        //   544: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   547: athrow         
        //   548: if_icmpge       1077
        //   551: goto            558
        //   554: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   557: athrow         
        //   558: iload           11
        //   560: aload           6
        //   562: ifnonnull       1085
        //   565: goto            572
        //   568: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: ifeq            1077
        //   575: goto            582
        //   578: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   581: athrow         
        //   582: iload           12
        //   584: aload           6
        //   586: lload_1        
        //   587: lconst_0       
        //   588: lcmp           
        //   589: iflt            1087
        //   592: ifnonnull       1085
        //   595: goto            602
        //   598: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   601: athrow         
        //   602: ifne            1077
        //   605: goto            612
        //   608: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   611: athrow         
        //   612: aload           7
        //   614: iload           14
        //   616: caload         
        //   617: bipush          48
        //   619: goto            626
        //   622: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   625: athrow         
        //   626: aload           6
        //   628: ifnonnull       707
        //   631: if_icmplt       693
        //   634: goto            641
        //   637: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   640: athrow         
        //   641: aload           7
        //   643: iload           14
        //   645: caload         
        //   646: bipush          57
        //   648: aload           6
        //   650: lload_1        
        //   651: lconst_0       
        //   652: lcmp           
        //   653: iflt            715
        //   656: ifnonnull       707
        //   659: goto            666
        //   662: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   665: athrow         
        //   666: if_icmpgt       693
        //   669: goto            676
        //   672: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: iconst_1       
        //   677: istore          12
        //   679: iconst_0       
        //   680: istore          11
        //   682: aload           6
        //   684: lload_1        
        //   685: lconst_0       
        //   686: lcmp           
        //   687: iflt            1074
        //   690: ifnull          1069
        //   693: aload           7
        //   695: iload           14
        //   697: caload         
        //   698: bipush          46
        //   700: goto            707
        //   703: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   706: athrow         
        //   707: lload_1        
        //   708: lconst_0       
        //   709: lcmp           
        //   710: iflt            830
        //   713: aload           6
        //   715: ifnonnull       830
        //   718: if_icmpne       798
        //   721: goto            728
        //   724: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   727: athrow         
        //   728: iload           10
        //   730: aload           6
        //   732: ifnonnull       783
        //   735: goto            742
        //   738: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   741: athrow         
        //   742: ifne            782
        //   745: goto            752
        //   748: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   751: athrow         
        //   752: lload_1        
        //   753: lconst_0       
        //   754: lcmp           
        //   755: ifle            787
        //   758: iload           9
        //   760: aload           6
        //   762: ifnonnull       785
        //   765: goto            772
        //   768: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   771: athrow         
        //   772: ifeq            784
        //   775: goto            782
        //   778: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   781: athrow         
        //   782: iconst_0       
        //   783: ireturn        
        //   784: iconst_1       
        //   785: istore          10
        //   787: aload           6
        //   789: lload_1        
        //   790: lconst_0       
        //   791: lcmp           
        //   792: ifle            1074
        //   795: ifnull          1069
        //   798: aload           7
        //   800: iload           14
        //   802: caload         
        //   803: aload           6
        //   805: lload_1        
        //   806: lconst_0       
        //   807: lcmp           
        //   808: iflt            878
        //   811: ifnonnull       876
        //   814: goto            821
        //   817: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   820: athrow         
        //   821: bipush          101
        //   823: goto            830
        //   826: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   829: athrow         
        //   830: lload_1        
        //   831: lconst_0       
        //   832: lcmp           
        //   833: ifle            846
        //   836: if_icmpeq       874
        //   839: aload           7
        //   841: iload           14
        //   843: caload         
        //   844: bipush          69
        //   846: lload_1        
        //   847: lconst_0       
        //   848: lcmp           
        //   849: ifle            975
        //   852: aload           6
        //   854: ifnonnull       975
        //   857: goto            864
        //   860: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   863: athrow         
        //   864: if_icmpne       943
        //   867: goto            874
        //   870: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   873: athrow         
        //   874: iload           9
        //   876: aload           6
        //   878: lload_1        
        //   879: lconst_0       
        //   880: lcmp           
        //   881: iflt            907
        //   884: ifnonnull       905
        //   887: ifeq            903
        //   890: goto            897
        //   893: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   896: athrow         
        //   897: iconst_0       
        //   898: ireturn        
        //   899: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   902: athrow         
        //   903: iload           12
        //   905: aload           6
        //   907: ifnonnull       930
        //   910: ifne            926
        //   913: goto            920
        //   916: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   919: athrow         
        //   920: iconst_0       
        //   921: ireturn        
        //   922: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   925: athrow         
        //   926: iconst_1       
        //   927: istore          9
        //   929: iconst_1       
        //   930: istore          11
        //   932: aload           6
        //   934: lload_1        
        //   935: lconst_0       
        //   936: lcmp           
        //   937: iflt            1074
        //   940: ifnull          1069
        //   943: aload           7
        //   945: iload           14
        //   947: caload         
        //   948: aload           6
        //   950: lload_1        
        //   951: lconst_0       
        //   952: lcmp           
        //   953: ifle            1024
        //   956: ifnonnull       1022
        //   959: goto            966
        //   962: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   965: athrow         
        //   966: bipush          43
        //   968: goto            975
        //   971: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: if_icmpeq       1013
        //   978: aload           7
        //   980: iload           14
        //   982: caload         
        //   983: aload           6
        //   985: ifnonnull       1068
        //   988: goto            995
        //   991: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   994: athrow         
        //   995: lload_1        
        //   996: lconst_0       
        //   997: lcmp           
        //   998: iflt            1061
        //  1001: bipush          45
        //  1003: if_icmpne       1060
        //  1006: goto            1013
        //  1009: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1012: athrow         
        //  1013: iload           11
        //  1015: goto            1022
        //  1018: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1021: athrow         
        //  1022: aload           6
        //  1024: ifnonnull       1047
        //  1027: ifne            1043
        //  1030: goto            1037
        //  1033: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1036: athrow         
        //  1037: iconst_0       
        //  1038: ireturn        
        //  1039: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1042: athrow         
        //  1043: iconst_0       
        //  1044: istore          11
        //  1046: iconst_0       
        //  1047: istore          12
        //  1049: aload           6
        //  1051: lload_1        
        //  1052: lconst_0       
        //  1053: lcmp           
        //  1054: ifle            1074
        //  1057: ifnull          1069
        //  1060: iconst_0       
        //  1061: goto            1068
        //  1064: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1067: athrow         
        //  1068: ireturn        
        //  1069: iinc            14, 1
        //  1072: aload           6
        //  1074: ifnull          512
        //  1077: lload_1        
        //  1078: lconst_0       
        //  1079: lcmp           
        //  1080: ifle            874
        //  1083: iload           14
        //  1085: aload           6
        //  1087: lload_1        
        //  1088: lconst_0       
        //  1089: lcmp           
        //  1090: ifle            1595
        //  1093: ifnonnull       1593
        //  1096: aload           7
        //  1098: arraylength    
        //  1099: goto            1106
        //  1102: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1105: athrow         
        //  1106: lload_1        
        //  1107: lconst_0       
        //  1108: lcmp           
        //  1109: iflt            1122
        //  1112: if_icmpge       1591
        //  1115: aload           7
        //  1117: iload           14
        //  1119: caload         
        //  1120: bipush          48
        //  1122: aload           6
        //  1124: ifnonnull       1204
        //  1127: goto            1134
        //  1130: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1133: athrow         
        //  1134: if_icmplt       1185
        //  1137: goto            1144
        //  1140: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1143: athrow         
        //  1144: aload           7
        //  1146: iload           14
        //  1148: caload         
        //  1149: bipush          57
        //  1151: lload_1        
        //  1152: lconst_0       
        //  1153: lcmp           
        //  1154: ifle            1204
        //  1157: aload           6
        //  1159: ifnonnull       1204
        //  1162: goto            1169
        //  1165: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1168: athrow         
        //  1169: if_icmpgt       1185
        //  1172: goto            1179
        //  1175: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1178: athrow         
        //  1179: iconst_1       
        //  1180: ireturn        
        //  1181: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1184: athrow         
        //  1185: aload           7
        //  1187: iload           14
        //  1189: caload         
        //  1190: aload           6
        //  1192: ifnonnull       1249
        //  1195: bipush          101
        //  1197: goto            1204
        //  1200: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1203: athrow         
        //  1204: lload_1        
        //  1205: lconst_0       
        //  1206: lcmp           
        //  1207: ifle            1220
        //  1210: if_icmpeq       1248
        //  1213: aload           7
        //  1215: iload           14
        //  1217: caload         
        //  1218: bipush          69
        //  1220: lload_1        
        //  1221: lconst_0       
        //  1222: lcmp           
        //  1223: ifle            1275
        //  1226: aload           6
        //  1228: ifnonnull       1275
        //  1231: goto            1238
        //  1234: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1237: athrow         
        //  1238: if_icmpne       1250
        //  1241: goto            1248
        //  1244: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1247: athrow         
        //  1248: iconst_0       
        //  1249: ireturn        
        //  1250: aload           7
        //  1252: iload           14
        //  1254: caload         
        //  1255: aload           6
        //  1257: lload_1        
        //  1258: lconst_0       
        //  1259: lcmp           
        //  1260: ifle            1335
        //  1263: ifnonnull       1333
        //  1266: bipush          46
        //  1268: goto            1275
        //  1271: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1274: athrow         
        //  1275: if_icmpne       1331
        //  1278: iload           10
        //  1280: aload           6
        //  1282: ifnonnull       1327
        //  1285: goto            1292
        //  1288: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1291: athrow         
        //  1292: ifne            1326
        //  1295: goto            1302
        //  1298: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1301: athrow         
        //  1302: iload           9
        //  1304: aload           6
        //  1306: ifnonnull       1330
        //  1309: goto            1316
        //  1312: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1315: athrow         
        //  1316: ifeq            1328
        //  1319: goto            1326
        //  1322: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1325: athrow         
        //  1326: iconst_0       
        //  1327: ireturn        
        //  1328: iload           12
        //  1330: ireturn        
        //  1331: iload           11
        //  1333: aload           6
        //  1335: lload_1        
        //  1336: lconst_0       
        //  1337: lcmp           
        //  1338: iflt            1486
        //  1341: ifnonnull       1484
        //  1344: ifne            1479
        //  1347: goto            1354
        //  1350: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1353: athrow         
        //  1354: aload           7
        //  1356: iload           14
        //  1358: caload         
        //  1359: aload           6
        //  1361: ifnonnull       1478
        //  1364: goto            1371
        //  1367: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1370: athrow         
        //  1371: bipush          100
        //  1373: if_icmpeq       1476
        //  1376: goto            1383
        //  1379: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1382: athrow         
        //  1383: aload           7
        //  1385: iload           14
        //  1387: caload         
        //  1388: aload           6
        //  1390: ifnonnull       1478
        //  1393: goto            1400
        //  1396: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1399: athrow         
        //  1400: bipush          68
        //  1402: if_icmpeq       1476
        //  1405: goto            1412
        //  1408: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1411: athrow         
        //  1412: aload           7
        //  1414: iload           14
        //  1416: caload         
        //  1417: aload           6
        //  1419: ifnonnull       1478
        //  1422: goto            1429
        //  1425: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1428: athrow         
        //  1429: bipush          102
        //  1431: if_icmpeq       1476
        //  1434: goto            1441
        //  1437: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1440: athrow         
        //  1441: aload           7
        //  1443: iload           14
        //  1445: caload         
        //  1446: bipush          70
        //  1448: lload_1        
        //  1449: lconst_0       
        //  1450: lcmp           
        //  1451: ifle            1504
        //  1454: aload           6
        //  1456: ifnonnull       1504
        //  1459: goto            1466
        //  1462: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1465: athrow         
        //  1466: if_icmpne       1479
        //  1469: goto            1476
        //  1472: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1475: athrow         
        //  1476: iload           12
        //  1478: ireturn        
        //  1479: aload           7
        //  1481: iload           14
        //  1483: caload         
        //  1484: aload           6
        //  1486: lload_1        
        //  1487: lconst_0       
        //  1488: lcmp           
        //  1489: iflt            1547
        //  1492: ifnonnull       1545
        //  1495: bipush          108
        //  1497: goto            1504
        //  1500: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1503: athrow         
        //  1504: if_icmpeq       1536
        //  1507: aload           7
        //  1509: iload           14
        //  1511: caload         
        //  1512: aload           6
        //  1514: ifnonnull       1590
        //  1517: goto            1524
        //  1520: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1523: athrow         
        //  1524: bipush          76
        //  1526: if_icmpne       1589
        //  1529: goto            1536
        //  1532: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1535: athrow         
        //  1536: iload           12
        //  1538: goto            1545
        //  1541: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1544: athrow         
        //  1545: aload           6
        //  1547: lload_1        
        //  1548: lconst_0       
        //  1549: lcmp           
        //  1550: ifle            1570
        //  1553: ifnonnull       1568
        //  1556: ifeq            1587
        //  1559: goto            1566
        //  1562: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1565: athrow         
        //  1566: iload           9
        //  1568: aload           6
        //  1570: ifnonnull       1584
        //  1573: ifne            1587
        //  1576: goto            1583
        //  1579: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1582: athrow         
        //  1583: iconst_1       
        //  1584: goto            1588
        //  1587: iconst_0       
        //  1588: ireturn        
        //  1589: iconst_0       
        //  1590: ireturn        
        //  1591: iload           11
        //  1593: aload           6
        //  1595: lload_1        
        //  1596: lconst_0       
        //  1597: lcmp           
        //  1598: iflt            1618
        //  1601: ifnonnull       1616
        //  1604: ifne            1635
        //  1607: goto            1614
        //  1610: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1613: athrow         
        //  1614: iload           12
        //  1616: aload           6
        //  1618: ifnonnull       1632
        //  1621: ifeq            1635
        //  1624: goto            1631
        //  1627: invokestatic    ac/vulcan/anticheat/Vulcan_W.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1630: athrow         
        //  1631: iconst_1       
        //  1632: goto            1636
        //  1635: iconst_0       
        //  1636: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     79     82     86     Ljava/lang/NumberFormatException;
        //  45     88     88     92     Ljava/lang/NumberFormatException;
        //  115    129    132    136    Ljava/lang/NumberFormatException;
        //  124    137    140    144    Ljava/lang/NumberFormatException;
        //  150    164    167    171    Ljava/lang/NumberFormatException;
        //  157    181    184    188    Ljava/lang/NumberFormatException;
        //  171    193    196    200    Ljava/lang/NumberFormatException;
        //  188    212    215    219    Ljava/lang/NumberFormatException;
        //  200    224    227    231    Ljava/lang/NumberFormatException;
        //  237    255    258    262    Ljava/lang/NumberFormatException;
        //  252    264    264    268    Ljava/lang/NumberFormatException;
        //  273    286    289    293    Ljava/lang/NumberFormatException;
        //  276    300    303    307    Ljava/lang/NumberFormatException;
        //  293    316    319    323    Ljava/lang/NumberFormatException;
        //  307    341    344    348    Ljava/lang/NumberFormatException;
        //  323    351    354    358    Ljava/lang/NumberFormatException;
        //  348    365    368    372    Ljava/lang/NumberFormatException;
        //  372    380    383    387    Ljava/lang/NumberFormatException;
        //  377    405    408    412    Ljava/lang/NumberFormatException;
        //  387    415    418    422    Ljava/lang/NumberFormatException;
        //  412    432    435    439    Ljava/lang/NumberFormatException;
        //  422    441    444    448    Ljava/lang/NumberFormatException;
        //  448    461    464    468    Ljava/lang/NumberFormatException;
        //  451    473    476    480    Ljava/lang/NumberFormatException;
        //  468    481    484    488    Ljava/lang/NumberFormatException;
        //  519    541    544    548    Ljava/lang/NumberFormatException;
        //  536    551    554    558    Ljava/lang/NumberFormatException;
        //  548    565    568    572    Ljava/lang/NumberFormatException;
        //  558    575    578    582    Ljava/lang/NumberFormatException;
        //  572    595    598    602    Ljava/lang/NumberFormatException;
        //  582    605    608    612    Ljava/lang/NumberFormatException;
        //  602    619    622    626    Ljava/lang/NumberFormatException;
        //  626    634    637    641    Ljava/lang/NumberFormatException;
        //  631    659    662    666    Ljava/lang/NumberFormatException;
        //  641    669    672    676    Ljava/lang/NumberFormatException;
        //  682    700    703    707    Ljava/lang/NumberFormatException;
        //  707    721    724    728    Ljava/lang/NumberFormatException;
        //  718    735    738    742    Ljava/lang/NumberFormatException;
        //  728    745    748    752    Ljava/lang/NumberFormatException;
        //  742    765    768    772    Ljava/lang/NumberFormatException;
        //  752    775    778    782    Ljava/lang/NumberFormatException;
        //  787    814    817    821    Ljava/lang/NumberFormatException;
        //  798    823    826    830    Ljava/lang/NumberFormatException;
        //  830    857    860    864    Ljava/lang/NumberFormatException;
        //  839    867    870    874    Ljava/lang/NumberFormatException;
        //  876    890    893    897    Ljava/lang/NumberFormatException;
        //  887    899    899    903    Ljava/lang/NumberFormatException;
        //  905    913    916    920    Ljava/lang/NumberFormatException;
        //  910    922    922    926    Ljava/lang/NumberFormatException;
        //  932    959    962    966    Ljava/lang/NumberFormatException;
        //  943    968    971    975    Ljava/lang/NumberFormatException;
        //  975    988    991    995    Ljava/lang/NumberFormatException;
        //  978    1006   1009   1013   Ljava/lang/NumberFormatException;
        //  995    1015   1018   1022   Ljava/lang/NumberFormatException;
        //  1022   1030   1033   1037   Ljava/lang/NumberFormatException;
        //  1027   1039   1039   1043   Ljava/lang/NumberFormatException;
        //  1049   1061   1064   1068   Ljava/lang/NumberFormatException;
        //  1085   1099   1102   1106   Ljava/lang/NumberFormatException;
        //  1106   1127   1130   1134   Ljava/lang/NumberFormatException;
        //  1115   1137   1140   1144   Ljava/lang/NumberFormatException;
        //  1134   1162   1165   1169   Ljava/lang/NumberFormatException;
        //  1144   1172   1175   1179   Ljava/lang/NumberFormatException;
        //  1169   1181   1181   1185   Ljava/lang/NumberFormatException;
        //  1185   1197   1200   1204   Ljava/lang/NumberFormatException;
        //  1204   1231   1234   1238   Ljava/lang/NumberFormatException;
        //  1213   1241   1244   1248   Ljava/lang/NumberFormatException;
        //  1250   1268   1271   1275   Ljava/lang/NumberFormatException;
        //  1275   1285   1288   1292   Ljava/lang/NumberFormatException;
        //  1278   1295   1298   1302   Ljava/lang/NumberFormatException;
        //  1292   1309   1312   1316   Ljava/lang/NumberFormatException;
        //  1302   1319   1322   1326   Ljava/lang/NumberFormatException;
        //  1333   1347   1350   1354   Ljava/lang/NumberFormatException;
        //  1344   1364   1367   1371   Ljava/lang/NumberFormatException;
        //  1354   1376   1379   1383   Ljava/lang/NumberFormatException;
        //  1371   1393   1396   1400   Ljava/lang/NumberFormatException;
        //  1383   1405   1408   1412   Ljava/lang/NumberFormatException;
        //  1400   1422   1425   1429   Ljava/lang/NumberFormatException;
        //  1412   1434   1437   1441   Ljava/lang/NumberFormatException;
        //  1429   1459   1462   1466   Ljava/lang/NumberFormatException;
        //  1441   1469   1472   1476   Ljava/lang/NumberFormatException;
        //  1484   1497   1500   1504   Ljava/lang/NumberFormatException;
        //  1504   1517   1520   1524   Ljava/lang/NumberFormatException;
        //  1507   1529   1532   1536   Ljava/lang/NumberFormatException;
        //  1524   1538   1541   1545   Ljava/lang/NumberFormatException;
        //  1545   1559   1562   1566   Ljava/lang/NumberFormatException;
        //  1568   1576   1579   1583   Ljava/lang/NumberFormatException;
        //  1593   1607   1610   1614   Ljava/lang/NumberFormatException;
        //  1616   1624   1627   1631   Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0171:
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
        a = me.frep.vulcan.spigot.Vulcan_a.a(-3179642439904407615L, -1015674072944564876L, null).a(80638509065117L);
        final String[] b2 = new String[11];
        int n = 0;
        final String s;
        final int length = (s = "~\u0011\u0016PX'\u0005^\r\n^U'\u0004ZC\u0001\\Qs\u001f\u0011\u0017\u001f\n\u0017\u0011Oh\u0012\u001f\u0002DG@k\u000f[C\nDLe\u0003MM$~C\u0006]@i\r\u001f\u0010\u0010CHi\u0001\u001f\n\u0017\u0011Oh\u0012\u001f\u0002DG@k\u000f[C\nDLe\u0003M$~C\u0006]@i\r\u001f\u0010\u0010CHi\u0001\u001f\n\u0017\u0011Oh\u0012\u001f\u0002DG@k\u000f[C\nDLe\u0003M\u0002\u0012N\u001ak\u000b\u0001\u0011`u\u0014^\u001aD\\Tt\u0012\u001f\r\u000bE\u0001e\u0003\u001f\r\u0011]M\u001ak\u000b\u0001\u0011`u\u0014^\u001aD\\Tt\u0012\u001f\r\u000bE\u0001e\u0003\u001f\r\u0011]M\u0016~\u0011\u0016PX'\u0005^\r\n^U'\u0004ZC\u0001\\Qs\u001f\u0011\u0002\u000f\u001b").length();
        int char1 = 22;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 116);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0176: {
                    if (length2 > 1) {
                        break Label_0176;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 75;
                            case 1 -> 23;
                            case 2 -> 16;
                            case 3 -> 69;
                            case 4 -> 85;
                            case 5 -> 115;
                            default -> 18;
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
        final int length3 = (s3 = "\u0003\u0016\u000b\rSt\u000e\u0003\u001eX[\\w\u0013G_\u0016XPy\u001fQQ\u0003\u000eO\u0000").length();
        int char2 = 23;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 104);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0372: {
                    if (length4 > 1) {
                        break Label_0372;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 75;
                            case 1 -> 23;
                            case 2 -> 16;
                            case 3 -> 69;
                            case 4 -> 85;
                            case 5 -> 115;
                            default -> 18;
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
        Vulcan_o = new Long(0L);
        Vulcan_Q = new Long(1L);
        Vulcan_B = new Long(-1L);
        Vulcan_x = new Integer(0);
        Vulcan_a = new Integer(1);
        Vulcan__ = new Integer(-1);
        Vulcan_G = new Short((short)0);
        Vulcan_I = new Short((short)1);
        Vulcan_N = new Short((short)(-1));
        Vulcan_t = new Byte((byte)0);
        Vulcan_P = new Byte((byte)1);
        Vulcan_Y = new Byte((byte)(-1));
        Vulcan_k = new Double(0.0);
        Vulcan_b = new Double(1.0);
        Vulcan_q = new Double(-1.0);
        Vulcan_T = new Float(0.0f);
        Vulcan_V = new Float(1.0f);
        Vulcan_p = new Float(-1.0f);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
