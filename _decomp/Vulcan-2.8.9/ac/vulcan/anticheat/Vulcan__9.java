// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.io.Writer;
import java.util.Locale;
import java.io.StringWriter;
import java.io.IOException;

public class Vulcan__9
{
    private static final char Vulcan_V = ',';
    private static final char Vulcan_A = '\"';
    private static final String Vulcan_v;
    private static final char[] Vulcan_f;
    private static final long a;
    private static final String[] b;
    
    public static String Vulcan_M(final Object[] array) {
        return Vulcan_H(new Object[] { array[1], new Boolean(false), new Boolean(false), new Long(Vulcan__9.a ^ (long)array[0] ^ 0x26A7784F381CL) });
    }
    
    public static void Vulcan_j(final Object[] array) {
        Vulcan_I(new Object[] { array[0], new Long(Vulcan__9.a ^ (long)array[1] ^ 0x14F9168DE88BL), array[2], new Boolean(false), new Boolean(false) });
    }
    
    public static String Vulcan_b(final Object[] array) {
        return Vulcan_H(new Object[] { array[0], new Boolean(true), new Boolean(true), new Long(Vulcan__9.a ^ (long)array[1] ^ 0x66862B46DB5FL) });
    }
    
    public static void Vulcan_R(final Object[] array) {
        Vulcan_I(new Object[] { array[0], new Long(Vulcan__9.a ^ (long)array[2] ^ 0x5E73D9A09F98L), array[1], new Boolean(true), new Boolean(true) });
    }
    
    private static String Vulcan_H(final Object[] array) {
        final String s = (String)array[0];
        final boolean booleanValue = (boolean)array[1];
        final boolean booleanValue2 = (boolean)array[2];
        final long value = Vulcan__9.a ^ (long)array[3] ^ 0x414E7B1F52DEL;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            final StringWriter stringWriter = new StringWriter(s.length() * 2);
            Vulcan_I(new Object[] { stringWriter, new Long(value), s, new Boolean(booleanValue), new Boolean(booleanValue2) });
            return stringWriter.toString();
        }
        catch (final IOException ex2) {
            throw new Vulcan_Qd(ex2);
        }
    }
    
    private static void Vulcan_I(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/Writer;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Boolean;
        //    33: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    36: istore          5
        //    38: dup            
        //    39: iconst_4       
        //    40: aaload         
        //    41: checkcast       Ljava/lang/Boolean;
        //    44: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    47: istore_3       
        //    48: pop            
        //    49: getstatic       ac/vulcan/anticheat/Vulcan__9.a:J
        //    52: lload_1        
        //    53: lxor           
        //    54: lstore_1       
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    58: istore          7
        //    60: aload           6
        //    62: ifnonnull       82
        //    65: new             Ljava/lang/IllegalArgumentException;
        //    68: dup            
        //    69: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //    72: iconst_1       
        //    73: aaload         
        //    74: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    77: athrow         
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: aload           4
        //    84: iload           7
        //    86: ifne            102
        //    89: ifnonnull       100
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: return         
        //   100: aload           4
        //   102: invokevirtual   java/lang/String.length:()I
        //   105: istore          8
        //   107: iconst_0       
        //   108: istore          9
        //   110: iload           9
        //   112: iload           8
        //   114: if_icmpge       1082
        //   117: aload           4
        //   119: iload           9
        //   121: invokevirtual   java/lang/String.charAt:(I)C
        //   124: istore          10
        //   126: iload           10
        //   128: sipush          4095
        //   131: iload           7
        //   133: lload_1        
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifle            233
        //   139: ifne            231
        //   142: if_icmple       219
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: aload           6
        //   154: new             Ljava/lang/StringBuffer;
        //   157: dup            
        //   158: invokespecial   java/lang/StringBuffer.<init>:()V
        //   161: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //   164: bipush          7
        //   166: aaload         
        //   167: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   170: iload           10
        //   172: iconst_1       
        //   173: anewarray       Ljava/lang/Object;
        //   176: dup_x1         
        //   177: swap           
        //   178: new             Ljava/lang/Integer;
        //   181: dup_x1         
        //   182: swap           
        //   183: invokespecial   java/lang/Integer.<init>:(I)V
        //   186: iconst_0       
        //   187: swap           
        //   188: aastore        
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan__9.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   192: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   195: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   198: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   201: iload           7
        //   203: lload_1        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            1079
        //   209: ifeq            1074
        //   212: goto            219
        //   215: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   218: athrow         
        //   219: iload           10
        //   221: sipush          255
        //   224: goto            231
        //   227: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   230: athrow         
        //   231: iload           7
        //   233: lload_1        
        //   234: lconst_0       
        //   235: lcmp           
        //   236: ifle            337
        //   239: ifne            329
        //   242: if_icmple       318
        //   245: goto            252
        //   248: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   251: athrow         
        //   252: aload           6
        //   254: new             Ljava/lang/StringBuffer;
        //   257: dup            
        //   258: invokespecial   java/lang/StringBuffer.<init>:()V
        //   261: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //   264: iconst_2       
        //   265: aaload         
        //   266: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   269: iload           10
        //   271: iconst_1       
        //   272: anewarray       Ljava/lang/Object;
        //   275: dup_x1         
        //   276: swap           
        //   277: new             Ljava/lang/Integer;
        //   280: dup_x1         
        //   281: swap           
        //   282: invokespecial   java/lang/Integer.<init>:(I)V
        //   285: iconst_0       
        //   286: swap           
        //   287: aastore        
        //   288: invokestatic    ac/vulcan/anticheat/Vulcan__9.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   291: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   294: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   297: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   300: iload           7
        //   302: lload_1        
        //   303: lconst_0       
        //   304: lcmp           
        //   305: iflt            1079
        //   308: ifeq            1074
        //   311: goto            318
        //   314: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   317: athrow         
        //   318: iload           10
        //   320: bipush          127
        //   322: goto            329
        //   325: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   328: athrow         
        //   329: lload_1        
        //   330: lconst_0       
        //   331: lcmp           
        //   332: iflt            446
        //   335: iload           7
        //   337: ifne            446
        //   340: if_icmple       417
        //   343: goto            350
        //   346: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   349: athrow         
        //   350: aload           6
        //   352: new             Ljava/lang/StringBuffer;
        //   355: dup            
        //   356: invokespecial   java/lang/StringBuffer.<init>:()V
        //   359: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //   362: bipush          8
        //   364: aaload         
        //   365: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   368: iload           10
        //   370: iconst_1       
        //   371: anewarray       Ljava/lang/Object;
        //   374: dup_x1         
        //   375: swap           
        //   376: new             Ljava/lang/Integer;
        //   379: dup_x1         
        //   380: swap           
        //   381: invokespecial   java/lang/Integer.<init>:(I)V
        //   384: iconst_0       
        //   385: swap           
        //   386: aastore        
        //   387: invokestatic    ac/vulcan/anticheat/Vulcan__9.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   390: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   393: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   396: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   399: iload           7
        //   401: lload_1        
        //   402: lconst_0       
        //   403: lcmp           
        //   404: ifle            1079
        //   407: ifeq            1074
        //   410: goto            417
        //   413: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   416: athrow         
        //   417: iload           10
        //   419: iload           7
        //   421: lload_1        
        //   422: lconst_0       
        //   423: lcmp           
        //   424: ifle            853
        //   427: ifne            845
        //   430: goto            437
        //   433: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   436: athrow         
        //   437: bipush          32
        //   439: goto            446
        //   442: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   445: athrow         
        //   446: lload_1        
        //   447: lconst_0       
        //   448: lcmp           
        //   449: ifle            459
        //   452: if_icmpge       836
        //   455: iload           10
        //   457: iload           7
        //   459: lload_1        
        //   460: lconst_0       
        //   461: lcmp           
        //   462: iflt            701
        //   465: ifne            693
        //   468: goto            475
        //   471: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   474: athrow         
        //   475: lload_1        
        //   476: lconst_0       
        //   477: lcmp           
        //   478: iflt            686
        //   481: tableswitch {
        //               16: 524
        //               17: 588
        //               18: 556
        //               19: 684
        //               20: 620
        //               21: 652
        //          default: 684
        //        }
        //   520: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   523: athrow         
        //   524: aload           6
        //   526: bipush          92
        //   528: invokevirtual   java/io/Writer.write:(I)V
        //   531: aload           6
        //   533: bipush          98
        //   535: invokevirtual   java/io/Writer.write:(I)V
        //   538: iload           7
        //   540: lload_1        
        //   541: lconst_0       
        //   542: lcmp           
        //   543: iflt            1079
        //   546: ifeq            1074
        //   549: goto            556
        //   552: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   555: athrow         
        //   556: aload           6
        //   558: bipush          92
        //   560: invokevirtual   java/io/Writer.write:(I)V
        //   563: aload           6
        //   565: bipush          110
        //   567: invokevirtual   java/io/Writer.write:(I)V
        //   570: iload           7
        //   572: lload_1        
        //   573: lconst_0       
        //   574: lcmp           
        //   575: ifle            1079
        //   578: ifeq            1074
        //   581: goto            588
        //   584: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   587: athrow         
        //   588: aload           6
        //   590: bipush          92
        //   592: invokevirtual   java/io/Writer.write:(I)V
        //   595: aload           6
        //   597: bipush          116
        //   599: invokevirtual   java/io/Writer.write:(I)V
        //   602: iload           7
        //   604: lload_1        
        //   605: lconst_0       
        //   606: lcmp           
        //   607: ifle            1079
        //   610: ifeq            1074
        //   613: goto            620
        //   616: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   619: athrow         
        //   620: aload           6
        //   622: bipush          92
        //   624: invokevirtual   java/io/Writer.write:(I)V
        //   627: aload           6
        //   629: bipush          102
        //   631: invokevirtual   java/io/Writer.write:(I)V
        //   634: iload           7
        //   636: lload_1        
        //   637: lconst_0       
        //   638: lcmp           
        //   639: ifle            1079
        //   642: ifeq            1074
        //   645: goto            652
        //   648: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   651: athrow         
        //   652: aload           6
        //   654: bipush          92
        //   656: invokevirtual   java/io/Writer.write:(I)V
        //   659: aload           6
        //   661: bipush          114
        //   663: invokevirtual   java/io/Writer.write:(I)V
        //   666: iload           7
        //   668: lload_1        
        //   669: lconst_0       
        //   670: lcmp           
        //   671: ifle            1079
        //   674: ifeq            1074
        //   677: goto            684
        //   680: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   683: athrow         
        //   684: iload           10
        //   686: goto            693
        //   689: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   692: athrow         
        //   693: lload_1        
        //   694: lconst_0       
        //   695: lcmp           
        //   696: ifle            820
        //   699: bipush          15
        //   701: if_icmple       770
        //   704: aload           6
        //   706: new             Ljava/lang/StringBuffer;
        //   709: dup            
        //   710: invokespecial   java/lang/StringBuffer.<init>:()V
        //   713: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //   716: iconst_3       
        //   717: aaload         
        //   718: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   721: iload           10
        //   723: iconst_1       
        //   724: anewarray       Ljava/lang/Object;
        //   727: dup_x1         
        //   728: swap           
        //   729: new             Ljava/lang/Integer;
        //   732: dup_x1         
        //   733: swap           
        //   734: invokespecial   java/lang/Integer.<init>:(I)V
        //   737: iconst_0       
        //   738: swap           
        //   739: aastore        
        //   740: invokestatic    ac/vulcan/anticheat/Vulcan__9.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   743: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   746: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   749: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   752: iload           7
        //   754: lload_1        
        //   755: lconst_0       
        //   756: lcmp           
        //   757: iflt            1079
        //   760: ifeq            1074
        //   763: goto            770
        //   766: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   769: athrow         
        //   770: aload           6
        //   772: new             Ljava/lang/StringBuffer;
        //   775: dup            
        //   776: invokespecial   java/lang/StringBuffer.<init>:()V
        //   779: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //   782: iconst_5       
        //   783: aaload         
        //   784: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   787: iload           10
        //   789: iconst_1       
        //   790: anewarray       Ljava/lang/Object;
        //   793: dup_x1         
        //   794: swap           
        //   795: new             Ljava/lang/Integer;
        //   798: dup_x1         
        //   799: swap           
        //   800: invokespecial   java/lang/Integer.<init>:(I)V
        //   803: iconst_0       
        //   804: swap           
        //   805: aastore        
        //   806: invokestatic    ac/vulcan/anticheat/Vulcan__9.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   809: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   812: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   815: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   818: iload           7
        //   820: lload_1        
        //   821: lconst_0       
        //   822: lcmp           
        //   823: iflt            1079
        //   826: ifeq            1074
        //   829: goto            836
        //   832: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   835: athrow         
        //   836: iload           10
        //   838: goto            845
        //   841: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   844: athrow         
        //   845: lload_1        
        //   846: lconst_0       
        //   847: lcmp           
        //   848: iflt            906
        //   851: iload           7
        //   853: ifne            906
        //   856: lookupswitch {
        //               34: 947
        //               39: 904
        //               47: 1011
        //               92: 979
        //          default: 1060
        //        }
        //   900: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   903: athrow         
        //   904: iload           5
        //   906: lload_1        
        //   907: lconst_0       
        //   908: lcmp           
        //   909: ifle            938
        //   912: ifeq            929
        //   915: aload           6
        //   917: bipush          92
        //   919: invokevirtual   java/io/Writer.write:(I)V
        //   922: goto            929
        //   925: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   928: athrow         
        //   929: aload           6
        //   931: bipush          39
        //   933: invokevirtual   java/io/Writer.write:(I)V
        //   936: iload           7
        //   938: lload_1        
        //   939: lconst_0       
        //   940: lcmp           
        //   941: ifle            1079
        //   944: ifeq            1074
        //   947: aload           6
        //   949: bipush          92
        //   951: invokevirtual   java/io/Writer.write:(I)V
        //   954: aload           6
        //   956: bipush          34
        //   958: invokevirtual   java/io/Writer.write:(I)V
        //   961: iload           7
        //   963: lload_1        
        //   964: lconst_0       
        //   965: lcmp           
        //   966: iflt            1079
        //   969: ifeq            1074
        //   972: goto            979
        //   975: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   978: athrow         
        //   979: aload           6
        //   981: bipush          92
        //   983: invokevirtual   java/io/Writer.write:(I)V
        //   986: aload           6
        //   988: bipush          92
        //   990: invokevirtual   java/io/Writer.write:(I)V
        //   993: iload           7
        //   995: lload_1        
        //   996: lconst_0       
        //   997: lcmp           
        //   998: ifle            1079
        //  1001: ifeq            1074
        //  1004: goto            1011
        //  1007: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1010: athrow         
        //  1011: iload_3        
        //  1012: lload_1        
        //  1013: lconst_0       
        //  1014: lcmp           
        //  1015: iflt            1051
        //  1018: ifeq            1042
        //  1021: goto            1028
        //  1024: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1027: athrow         
        //  1028: aload           6
        //  1030: bipush          92
        //  1032: invokevirtual   java/io/Writer.write:(I)V
        //  1035: goto            1042
        //  1038: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1041: athrow         
        //  1042: aload           6
        //  1044: bipush          47
        //  1046: invokevirtual   java/io/Writer.write:(I)V
        //  1049: iload           7
        //  1051: lload_1        
        //  1052: lconst_0       
        //  1053: lcmp           
        //  1054: ifle            1079
        //  1057: ifeq            1074
        //  1060: aload           6
        //  1062: iload           10
        //  1064: invokevirtual   java/io/Writer.write:(I)V
        //  1067: goto            1074
        //  1070: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1073: athrow         
        //  1074: iinc            9, 1
        //  1077: iload           7
        //  1079: ifeq            110
        //  1082: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  60     78     78     82     Ljava/io/IOException;
        //  82     92     95     99     Ljava/io/IOException;
        //  126    145    148    152    Ljava/io/IOException;
        //  142    212    215    219    Ljava/io/IOException;
        //  152    224    227    231    Ljava/io/IOException;
        //  231    245    248    252    Ljava/io/IOException;
        //  242    311    314    318    Ljava/io/IOException;
        //  252    322    325    329    Ljava/io/IOException;
        //  329    343    346    350    Ljava/io/IOException;
        //  340    410    413    417    Ljava/io/IOException;
        //  350    430    433    437    Ljava/io/IOException;
        //  417    439    442    446    Ljava/io/IOException;
        //  446    468    471    475    Ljava/io/IOException;
        //  455    520    520    524    Ljava/io/IOException;
        //  475    549    552    556    Ljava/io/IOException;
        //  524    581    584    588    Ljava/io/IOException;
        //  556    613    616    620    Ljava/io/IOException;
        //  588    645    648    652    Ljava/io/IOException;
        //  620    677    680    684    Ljava/io/IOException;
        //  652    686    689    693    Ljava/io/IOException;
        //  693    763    766    770    Ljava/io/IOException;
        //  704    829    832    836    Ljava/io/IOException;
        //  770    838    841    845    Ljava/io/IOException;
        //  845    900    900    904    Ljava/io/IOException;
        //  906    922    925    929    Ljava/io/IOException;
        //  929    972    975    979    Ljava/io/IOException;
        //  947    1004   1007   1011   Ljava/io/IOException;
        //  979    1021   1024   1028   Ljava/io/IOException;
        //  1011   1035   1038   1042   Ljava/io/IOException;
        //  1042   1067   1070   1074   Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0152:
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
    
    private static String Vulcan_D(final Object[] array) {
        return Integer.toHexString((int)array[0]).toUpperCase(Locale.ENGLISH);
    }
    
    public static String Vulcan_q(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan__9.a ^ (long)array[1] ^ 0x706F47CBD875L;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            final StringWriter stringWriter = new StringWriter(s.length());
            Vulcan_y(new Object[] { stringWriter, s, new Long(value) });
            return stringWriter.toString();
        }
        catch (final IOException ex2) {
            throw new Vulcan_Qd(ex2);
        }
    }
    
    public static void Vulcan_y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/Writer;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan__9.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: lload_2        
        //    34: dup2           
        //    35: ldc2_w          30707996460776
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          38449936947128
        //    45: lxor           
        //    46: lstore          7
        //    48: pop2           
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    52: istore          9
        //    54: aload_1        
        //    55: ifnonnull       76
        //    58: new             Ljava/lang/IllegalArgumentException;
        //    61: dup            
        //    62: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //    65: bipush          9
        //    67: aaload         
        //    68: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    71: athrow         
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    75: athrow         
        //    76: aload           4
        //    78: iload           9
        //    80: ifeq            96
        //    83: ifnonnull       94
        //    86: goto            93
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    92: athrow         
        //    93: return         
        //    94: aload           4
        //    96: invokevirtual   java/lang/String.length:()I
        //    99: istore          10
        //   101: new             Lac/vulcan/anticheat/Vulcan__R;
        //   104: dup            
        //   105: iconst_4       
        //   106: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   109: astore          11
        //   111: iconst_0       
        //   112: istore          12
        //   114: iconst_0       
        //   115: istore          13
        //   117: iconst_0       
        //   118: istore          14
        //   120: iload           14
        //   122: iload           10
        //   124: if_icmpge       748
        //   127: aload           4
        //   129: iload           14
        //   131: invokevirtual   java/lang/String.charAt:(I)C
        //   134: istore          15
        //   136: iload           13
        //   138: lload_2        
        //   139: lconst_0       
        //   140: lcmp           
        //   141: ifle            756
        //   144: iload           9
        //   146: ifeq            756
        //   149: iload           9
        //   151: lload_2        
        //   152: lconst_0       
        //   153: lcmp           
        //   154: iflt            366
        //   157: ifeq            364
        //   160: goto            167
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: ifeq            362
        //   170: goto            177
        //   173: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   176: athrow         
        //   177: aload           11
        //   179: iload           15
        //   181: lload           7
        //   183: iconst_2       
        //   184: anewarray       Ljava/lang/Object;
        //   187: dup_x2         
        //   188: dup_x2         
        //   189: pop            
        //   190: new             Ljava/lang/Long;
        //   193: dup_x2         
        //   194: dup_x2         
        //   195: pop            
        //   196: invokespecial   java/lang/Long.<init>:(J)V
        //   199: iconst_1       
        //   200: swap           
        //   201: aastore        
        //   202: dup_x1         
        //   203: swap           
        //   204: new             Ljava/lang/Integer;
        //   207: dup_x1         
        //   208: swap           
        //   209: invokespecial   java/lang/Integer.<init>:(I)V
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   218: pop            
        //   219: iload           9
        //   221: lload_2        
        //   222: lconst_0       
        //   223: lcmp           
        //   224: ifle            745
        //   227: ifeq            743
        //   230: goto            237
        //   233: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   236: athrow         
        //   237: aload           11
        //   239: iconst_0       
        //   240: anewarray       Ljava/lang/Object;
        //   243: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_P:([Ljava/lang/Object;)I
        //   246: iconst_4       
        //   247: if_icmpne       740
        //   250: goto            257
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   256: athrow         
        //   257: aload           11
        //   259: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   262: bipush          16
        //   264: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;I)I
        //   267: istore          16
        //   269: aload_1        
        //   270: iload           16
        //   272: i2c            
        //   273: invokevirtual   java/io/Writer.write:(I)V
        //   276: aload           11
        //   278: lload           5
        //   280: iconst_0       
        //   281: iconst_2       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup_x1         
        //   286: swap           
        //   287: new             Ljava/lang/Integer;
        //   290: dup_x1         
        //   291: swap           
        //   292: invokespecial   java/lang/Integer.<init>:(I)V
        //   295: iconst_1       
        //   296: swap           
        //   297: aastore        
        //   298: dup_x2         
        //   299: dup_x2         
        //   300: pop            
        //   301: new             Ljava/lang/Long;
        //   304: dup_x2         
        //   305: dup_x2         
        //   306: pop            
        //   307: invokespecial   java/lang/Long.<init>:(J)V
        //   310: iconst_0       
        //   311: swap           
        //   312: aastore        
        //   313: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_CZ:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   316: pop            
        //   317: iconst_0       
        //   318: istore          13
        //   320: iconst_0       
        //   321: istore          12
        //   323: goto            740
        //   326: astore          16
        //   328: new             Lac/vulcan/anticheat/Vulcan_QH;
        //   331: dup            
        //   332: new             Ljava/lang/StringBuffer;
        //   335: dup            
        //   336: invokespecial   java/lang/StringBuffer.<init>:()V
        //   339: getstatic       ac/vulcan/anticheat/Vulcan__9.b:[Ljava/lang/String;
        //   342: bipush          6
        //   344: aaload         
        //   345: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   348: aload           11
        //   350: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   353: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   356: aload           16
        //   358: invokespecial   ac/vulcan/anticheat/Vulcan_QH.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   361: athrow         
        //   362: iload           12
        //   364: iload           9
        //   366: lload_2        
        //   367: lconst_0       
        //   368: lcmp           
        //   369: ifle            691
        //   372: ifeq            683
        //   375: ifeq            674
        //   378: goto            385
        //   381: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   384: athrow         
        //   385: iconst_0       
        //   386: istore          12
        //   388: iload           9
        //   390: lload_2        
        //   391: lconst_0       
        //   392: lcmp           
        //   393: iflt            665
        //   396: ifeq            663
        //   399: iload           15
        //   401: lload_2        
        //   402: lconst_0       
        //   403: lcmp           
        //   404: iflt            500
        //   407: lookupswitch {
        //               34: 528
        //               39: 510
        //               92: 492
        //               98: 618
        //              102: 564
        //              110: 600
        //              114: 546
        //              116: 582
        //              117: 636
        //          default: 650
        //        }
        //   488: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   491: athrow         
        //   492: aload_1        
        //   493: bipush          92
        //   495: invokevirtual   java/io/Writer.write:(I)V
        //   498: iload           9
        //   500: ifne            740
        //   503: goto            510
        //   506: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   509: athrow         
        //   510: aload_1        
        //   511: bipush          39
        //   513: invokevirtual   java/io/Writer.write:(I)V
        //   516: iload           9
        //   518: ifne            740
        //   521: goto            528
        //   524: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   527: athrow         
        //   528: aload_1        
        //   529: bipush          34
        //   531: invokevirtual   java/io/Writer.write:(I)V
        //   534: iload           9
        //   536: ifne            740
        //   539: goto            546
        //   542: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   545: athrow         
        //   546: aload_1        
        //   547: bipush          13
        //   549: invokevirtual   java/io/Writer.write:(I)V
        //   552: iload           9
        //   554: ifne            740
        //   557: goto            564
        //   560: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   563: athrow         
        //   564: aload_1        
        //   565: bipush          12
        //   567: invokevirtual   java/io/Writer.write:(I)V
        //   570: iload           9
        //   572: ifne            740
        //   575: goto            582
        //   578: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   581: athrow         
        //   582: aload_1        
        //   583: bipush          9
        //   585: invokevirtual   java/io/Writer.write:(I)V
        //   588: iload           9
        //   590: ifne            740
        //   593: goto            600
        //   596: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   599: athrow         
        //   600: aload_1        
        //   601: bipush          10
        //   603: invokevirtual   java/io/Writer.write:(I)V
        //   606: iload           9
        //   608: ifne            740
        //   611: goto            618
        //   614: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   617: athrow         
        //   618: aload_1        
        //   619: bipush          8
        //   621: invokevirtual   java/io/Writer.write:(I)V
        //   624: iload           9
        //   626: ifne            740
        //   629: goto            636
        //   632: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   635: athrow         
        //   636: iconst_1       
        //   637: istore          13
        //   639: lload_2        
        //   640: lconst_0       
        //   641: lcmp           
        //   642: ifle            656
        //   645: iload           9
        //   647: ifne            740
        //   650: aload_1        
        //   651: iload           15
        //   653: invokevirtual   java/io/Writer.write:(I)V
        //   656: goto            663
        //   659: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   662: athrow         
        //   663: iload           9
        //   665: lload_2        
        //   666: lconst_0       
        //   667: lcmp           
        //   668: iflt            676
        //   671: ifne            740
        //   674: iload           15
        //   676: goto            683
        //   679: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   682: athrow         
        //   683: lload_2        
        //   684: lconst_0       
        //   685: lcmp           
        //   686: iflt            724
        //   689: iload           9
        //   691: ifeq            714
        //   694: bipush          92
        //   696: if_icmpne       727
        //   699: goto            706
        //   702: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   705: athrow         
        //   706: iconst_1       
        //   707: goto            714
        //   710: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   713: athrow         
        //   714: istore          12
        //   716: lload_2        
        //   717: lconst_0       
        //   718: lcmp           
        //   719: ifle            733
        //   722: iload           9
        //   724: ifne            740
        //   727: aload_1        
        //   728: iload           15
        //   730: invokevirtual   java/io/Writer.write:(I)V
        //   733: goto            740
        //   736: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   739: athrow         
        //   740: iinc            14, 1
        //   743: iload           9
        //   745: ifne            120
        //   748: lload_2        
        //   749: lconst_0       
        //   750: lcmp           
        //   751: ifle            772
        //   754: iload           12
        //   756: ifeq            772
        //   759: aload_1        
        //   760: bipush          92
        //   762: invokevirtual   java/io/Writer.write:(I)V
        //   765: goto            772
        //   768: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   771: athrow         
        //   772: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  177    250    253    257    Ljava/lang/NumberFormatException;
        //  167    230    233    237    Ljava/lang/NumberFormatException;
        //  149    170    173    177    Ljava/lang/NumberFormatException;
        //  136    160    163    167    Ljava/lang/NumberFormatException;
        //  76     86     89     93     Ljava/lang/NumberFormatException;
        //  54     72     72     76     Ljava/lang/NumberFormatException;
        //  257    323    326    362    Ljava/lang/NumberFormatException;
        //  364    378    381    385    Ljava/lang/NumberFormatException;
        //  388    488    488    492    Ljava/lang/NumberFormatException;
        //  399    503    506    510    Ljava/lang/NumberFormatException;
        //  492    521    524    528    Ljava/lang/NumberFormatException;
        //  510    539    542    546    Ljava/lang/NumberFormatException;
        //  528    557    560    564    Ljava/lang/NumberFormatException;
        //  546    575    578    582    Ljava/lang/NumberFormatException;
        //  564    593    596    600    Ljava/lang/NumberFormatException;
        //  582    611    614    618    Ljava/lang/NumberFormatException;
        //  600    629    632    636    Ljava/lang/NumberFormatException;
        //  639    656    659    663    Ljava/lang/NumberFormatException;
        //  663    676    679    683    Ljava/lang/NumberFormatException;
        //  683    699    702    706    Ljava/lang/NumberFormatException;
        //  694    707    710    714    Ljava/lang/NumberFormatException;
        //  716    733    736    740    Ljava/lang/NumberFormatException;
        //  756    765    768    772    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0167:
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
    
    public static String Vulcan_G(final Object[] array) {
        return Vulcan_q(new Object[] { array[0], new Long(Vulcan__9.a ^ (long)array[1] ^ 0xD001AAA46D2L) });
    }
    
    public static void Vulcan_c(final Object[] array) {
        Vulcan_y(new Object[] { array[0], array[2], new Long(Vulcan__9.a ^ (long)array[1] ^ 0x6C089704EE90L) });
    }
    
    public static String Vulcan_j(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan__9.a ^ (long)array[1] ^ 0x7E0731F34E52L;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            final StringWriter stringWriter = new StringWriter((int)(s.length() * 1.5));
            Vulcan_f(new Object[] { stringWriter, s, new Long(value) });
            return stringWriter.toString();
        }
        catch (final IOException ex2) {
            throw new Vulcan_Qd(ex2);
        }
    }
    
    public static void Vulcan_f(final Object[] array) {
        final Writer writer = (Writer)array[0];
        final String s = (String)array[1];
        final long n = Vulcan__9.a ^ (long)array[2];
        final long value = n ^ 0x2CE945BC1D37L;
        try {
            if (writer == null) {
                throw new IllegalArgumentException(Vulcan__9.b[0]);
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            if (n <= 0L) {
                return;
            }
            if (s == null) {
                return;
            }
        }
        catch (final IOException ex2) {
            throw a(ex2);
        }
        Vulcan_e9.Vulcan_S.Vulcan_L(new Object[] { writer, s, new Long(value) });
    }
    
    public static String Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long value = Vulcan__9.a ^ longValue ^ 0x521EA14412D9L;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            final StringWriter stringWriter = new StringWriter((int)(s.length() * 1.5));
            Vulcan_l(new Object[] { stringWriter, s, new Long(value) });
            return stringWriter.toString();
        }
        catch (final IOException ex2) {
            throw new Vulcan_Qd(ex2);
        }
    }
    
    public static void Vulcan_l(final Object[] array) {
        final Writer writer = (Writer)array[0];
        final String s = (String)array[1];
        final long n = Vulcan__9.a ^ (long)array[2];
        final long value = n ^ 0xF4F55A30F57L;
        try {
            if (writer == null) {
                throw new IllegalArgumentException(Vulcan__9.b[10]);
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            if (n <= 0L) {
                return;
            }
            if (s == null) {
                return;
            }
        }
        catch (final IOException ex2) {
            throw a(ex2);
        }
        Vulcan_e9.Vulcan_S.Vulcan_X(new Object[] { new Long(value), writer, s });
    }
    
    public static void Vulcan__(final Object[] array) {
        final Writer writer = (Writer)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = Vulcan__9.a ^ longValue;
        final long value = n ^ 0x15065DE32D1DL;
        try {
            if (writer == null) {
                throw new IllegalArgumentException(Vulcan__9.b[0]);
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            if (n < 0L) {
                return;
            }
            if (s == null) {
                return;
            }
        }
        catch (final IOException ex2) {
            throw a(ex2);
        }
        Vulcan_e9.Vulcan_B.Vulcan_L(new Object[] { writer, s, new Long(value) });
    }
    
    public static String Vulcan_W(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan__9.a ^ (long)array[1] ^ 0x536635EA22B1L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0055: {
            String s2;
            try {
                final String vulcan_d;
                s2 = (vulcan_d = s);
                if (!vulcan_t) {
                    return vulcan_d;
                }
                if (s2 == null) {
                    break Label_0055;
                }
                return Vulcan_e9.Vulcan_B.Vulcan_d(new Object[] { s, new Long(n) });
            }
            catch (final Vulcan_Qd vulcan_Qd) {
                throw a(vulcan_Qd);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final Vulcan_Qd vulcan_Qd2) {
                throw a(vulcan_Qd2);
            }
        }
        return Vulcan_e9.Vulcan_B.Vulcan_d(new Object[] { s, new Long(n) });
    }
    
    public static void Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        final Writer writer = (Writer)array[1];
        final String s = (String)array[2];
        final long n = Vulcan__9.a ^ longValue;
        final long value = n ^ 0x497888F52BF5L;
        try {
            if (writer == null) {
                throw new IllegalArgumentException(Vulcan__9.b[0]);
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            if (n < 0L) {
                return;
            }
            if (s == null) {
                return;
            }
        }
        catch (final IOException ex2) {
            throw a(ex2);
        }
        Vulcan_e9.Vulcan_B.Vulcan_X(new Object[] { new Long(value), writer, s });
    }
    
    public static String Vulcan_x(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan__9.a ^ (long)array[1] ^ 0x4278850DFE7DL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0055: {
            String s2;
            try {
                final String vulcan_M;
                s2 = (vulcan_M = s);
                if (vulcan_P) {
                    return vulcan_M;
                }
                if (s2 == null) {
                    break Label_0055;
                }
                return Vulcan_e9.Vulcan_B.Vulcan_M(new Object[] { s, new Long(n) });
            }
            catch (final Vulcan_Qd vulcan_Qd) {
                throw a(vulcan_Qd);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final Vulcan_Qd vulcan_Qd2) {
                throw a(vulcan_Qd2);
            }
        }
        return Vulcan_e9.Vulcan_B.Vulcan_M(new Object[] { s, new Long(n) });
    }
    
    public static String Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan__9.a ^ longValue ^ 0x720669AA4439L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0055: {
            String s2;
            try {
                final String vulcan_F;
                s2 = (vulcan_F = s);
                if (!vulcan_t) {
                    return vulcan_F;
                }
                if (s2 == null) {
                    break Label_0055;
                }
                return Vulcan_eo.Vulcan_F(new Object[] { new Long(n), s, "'", Vulcan__9.b[4] });
            }
            catch (final Vulcan_Qd vulcan_Qd) {
                throw a(vulcan_Qd);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final Vulcan_Qd vulcan_Qd2) {
                throw a(vulcan_Qd2);
            }
        }
        return Vulcan_eo.Vulcan_F(new Object[] { new Long(n), s, "'", Vulcan__9.b[4] });
    }
    
    public static String Vulcan_w(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan__9.a ^ longValue;
        final long n2 = n ^ 0x361A2729AE41L;
        final long value = n ^ 0x2C924D30B1A9L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0108: {
            String s3 = null;
            Label_0099: {
                String s2;
                try {
                    s2 = (s3 = s);
                    if (!vulcan_t) {
                        return s3;
                    }
                    final long n3 = n2;
                    final char[] array2 = Vulcan__9.Vulcan_f;
                    final int n4 = 3;
                    final Object[] array3 = new Object[n4];
                    final int n5 = 2;
                    array3[n5] = array2;
                    final Long n6 = new Long(n3);
                    final int n7 = 1;
                    array3[n7] = n6;
                    final int n8 = 0;
                    array3[n8] = s2;
                    final boolean b = Vulcan_eo.Vulcan_X(array3);
                    if (b) {
                        break Label_0099;
                    }
                    break Label_0108;
                }
                catch (final IOException ex) {
                    throw a(ex);
                }
                try {
                    final long n3 = n2;
                    final char[] array2 = Vulcan__9.Vulcan_f;
                    final int n4 = 3;
                    final Object[] array3 = new Object[n4];
                    final int n5 = 2;
                    array3[n5] = array2;
                    final Long n6 = new Long(n3);
                    final int n7 = 1;
                    array3[n7] = n6;
                    final int n8 = 0;
                    array3[n8] = s2;
                    final boolean b = Vulcan_eo.Vulcan_X(array3);
                    if (!b) {
                        break Label_0108;
                    }
                    s3 = s;
                }
                catch (final IOException ex2) {
                    throw a(ex2);
                }
            }
            return s3;
            try {
                final StringWriter stringWriter = new StringWriter();
                Vulcan_w(new Object[] { stringWriter, new Long(value), s });
                return stringWriter.toString();
            }
            catch (final IOException ex3) {
                throw new Vulcan_Qd(ex3);
            }
        }
    }
    
    public static void Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/Writer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan__9.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          130036583153051
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          7
        //    46: aload_1        
        //    47: lload           5
        //    49: getstatic       ac/vulcan/anticheat/Vulcan__9.Vulcan_f:[C
        //    52: iconst_3       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x1         
        //    57: swap           
        //    58: iconst_2       
        //    59: swap           
        //    60: aastore        
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: new             Ljava/lang/Long;
        //    67: dup_x2         
        //    68: dup_x2         
        //    69: pop            
        //    70: invokespecial   java/lang/Long.<init>:(J)V
        //    73: iconst_1       
        //    74: swap           
        //    75: aastore        
        //    76: dup_x1         
        //    77: swap           
        //    78: iconst_0       
        //    79: swap           
        //    80: aastore        
        //    81: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_X:([Ljava/lang/Object;)Z
        //    84: iload           7
        //    86: ifne            130
        //    89: ifeq            123
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload_1        
        //   100: ifnull          122
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: aload_2        
        //   111: aload_1        
        //   112: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   121: athrow         
        //   122: return         
        //   123: aload_2        
        //   124: bipush          34
        //   126: invokevirtual   java/io/Writer.write:(I)V
        //   129: iconst_0       
        //   130: istore          8
        //   132: iload           8
        //   134: aload_1        
        //   135: invokevirtual   java/lang/String.length:()I
        //   138: if_icmpge       225
        //   141: aload_1        
        //   142: iload           8
        //   144: invokevirtual   java/lang/String.charAt:(I)C
        //   147: istore          9
        //   149: iload           7
        //   151: lload_3        
        //   152: lconst_0       
        //   153: lcmp           
        //   154: ifle            162
        //   157: ifne            237
        //   160: iload           7
        //   162: lload_3        
        //   163: lconst_0       
        //   164: lcmp           
        //   165: iflt            222
        //   168: ifne            220
        //   171: goto            178
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   177: athrow         
        //   178: lload_3        
        //   179: lconst_0       
        //   180: lcmp           
        //   181: ifle            217
        //   184: iload           9
        //   186: bipush          34
        //   188: if_icmpne       211
        //   191: goto            198
        //   194: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   197: athrow         
        //   198: aload_2        
        //   199: bipush          34
        //   201: invokevirtual   java/io/Writer.write:(I)V
        //   204: goto            211
        //   207: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   210: athrow         
        //   211: aload_2        
        //   212: iload           9
        //   214: invokevirtual   java/io/Writer.write:(I)V
        //   217: iinc            8, 1
        //   220: iload           7
        //   222: ifeq            132
        //   225: aload_2        
        //   226: bipush          34
        //   228: invokevirtual   java/io/Writer.write:(I)V
        //   231: lload_3        
        //   232: lconst_0       
        //   233: lcmp           
        //   234: iflt            237
        //   237: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  46     92     95     99     Ljava/io/IOException;
        //  89     103    106    110    Ljava/io/IOException;
        //  99     115    118    122    Ljava/io/IOException;
        //  149    171    174    178    Ljava/io/IOException;
        //  160    191    194    198    Ljava/io/IOException;
        //  178    204    207    211    Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0099:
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
    
    public static String Vulcan_r(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan__9.a ^ (long)array[1] ^ 0x7E9D952B63FBL;
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        try {
            final StringWriter stringWriter = new StringWriter();
            Vulcan_X(new Object[] { stringWriter, new Long(value), s });
            return stringWriter.toString();
        }
        catch (final IOException ex2) {
            throw new Vulcan_Qd(ex2);
        }
    }
    
    public static void Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/Writer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan__9.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          23536816861500
        //    37: lxor           
        //    38: lstore          5
        //    40: dup2           
        //    41: ldc2_w          15060616706260
        //    44: lxor           
        //    45: lstore          7
        //    47: pop2           
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    51: istore          9
        //    53: aload_1        
        //    54: iload           9
        //    56: ifeq            71
        //    59: ifnonnull       70
        //    62: goto            69
        //    65: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: return         
        //    70: aload_1        
        //    71: invokevirtual   java/lang/String.length:()I
        //    74: iconst_2       
        //    75: iload           9
        //    77: lload_3        
        //    78: lconst_0       
        //    79: lcmp           
        //    80: ifle            121
        //    83: ifeq            113
        //    86: if_icmpge       106
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: aload_2        
        //    97: aload_1        
        //    98: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   101: return         
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: aload_1        
        //   107: iconst_0       
        //   108: invokevirtual   java/lang/String.charAt:(I)C
        //   111: bipush          34
        //   113: lload_3        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: ifle            171
        //   119: iload           9
        //   121: ifeq            171
        //   124: if_icmpne       174
        //   127: goto            134
        //   130: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: aload_1        
        //   135: aload_1        
        //   136: invokevirtual   java/lang/String.length:()I
        //   139: iconst_1       
        //   140: isub           
        //   141: iload           9
        //   143: lload_3        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: ifle            192
        //   149: ifeq            186
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: invokevirtual   java/lang/String.charAt:(I)C
        //   162: bipush          34
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   170: athrow         
        //   171: if_icmpeq       184
        //   174: aload_2        
        //   175: aload_1        
        //   176: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   179: return         
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   183: athrow         
        //   184: aload_1        
        //   185: iconst_1       
        //   186: aload_1        
        //   187: invokevirtual   java/lang/String.length:()I
        //   190: iconst_1       
        //   191: isub           
        //   192: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   195: astore          10
        //   197: iload           9
        //   199: lload_3        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: iflt            247
        //   205: ifeq            329
        //   208: aload           10
        //   210: lload           5
        //   212: getstatic       ac/vulcan/anticheat/Vulcan__9.Vulcan_f:[C
        //   215: iconst_3       
        //   216: anewarray       Ljava/lang/Object;
        //   219: dup_x1         
        //   220: swap           
        //   221: iconst_2       
        //   222: swap           
        //   223: aastore        
        //   224: dup_x2         
        //   225: dup_x2         
        //   226: pop            
        //   227: new             Ljava/lang/Long;
        //   230: dup_x2         
        //   231: dup_x2         
        //   232: pop            
        //   233: invokespecial   java/lang/Long.<init>:(J)V
        //   236: iconst_1       
        //   237: swap           
        //   238: aastore        
        //   239: dup_x1         
        //   240: swap           
        //   241: iconst_0       
        //   242: swap           
        //   243: aastore        
        //   244: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_M:([Ljava/lang/Object;)Z
        //   247: ifeq            324
        //   250: goto            257
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan__9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   256: athrow         
        //   257: lload           7
        //   259: aload           10
        //   261: new             Ljava/lang/StringBuffer;
        //   264: dup            
        //   265: invokespecial   java/lang/StringBuffer.<init>:()V
        //   268: getstatic       ac/vulcan/anticheat/Vulcan__9.Vulcan_v:Ljava/lang/String;
        //   271: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   274: getstatic       ac/vulcan/anticheat/Vulcan__9.Vulcan_v:Ljava/lang/String;
        //   277: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   280: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   283: getstatic       ac/vulcan/anticheat/Vulcan__9.Vulcan_v:Ljava/lang/String;
        //   286: iconst_4       
        //   287: anewarray       Ljava/lang/Object;
        //   290: dup_x1         
        //   291: swap           
        //   292: iconst_3       
        //   293: swap           
        //   294: aastore        
        //   295: dup_x1         
        //   296: swap           
        //   297: iconst_2       
        //   298: swap           
        //   299: aastore        
        //   300: dup_x1         
        //   301: swap           
        //   302: iconst_1       
        //   303: swap           
        //   304: aastore        
        //   305: dup_x2         
        //   306: dup_x2         
        //   307: pop            
        //   308: new             Ljava/lang/Long;
        //   311: dup_x2         
        //   312: dup_x2         
        //   313: pop            
        //   314: invokespecial   java/lang/Long.<init>:(J)V
        //   317: iconst_0       
        //   318: swap           
        //   319: aastore        
        //   320: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   323: astore_1       
        //   324: aload_2        
        //   325: aload_1        
        //   326: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   329: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  53     62     65     69     Ljava/io/IOException;
        //  71     89     92     96     Ljava/io/IOException;
        //  86     102    102    106    Ljava/io/IOException;
        //  113    127    130    134    Ljava/io/IOException;
        //  124    152    155    159    Ljava/io/IOException;
        //  134    164    167    171    Ljava/io/IOException;
        //  171    180    180    184    Ljava/io/IOException;
        //  197    250    253    257    Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0134:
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
        a = Vulcan_a.a(-4178301488335985189L, -2649277808373011492L, null).a(263321232493721L);
        final String[] b2 = new String[11];
        int n = 0;
        final String s;
        final int length = (s = "D`xxL2kdmoxv5qd(s7o``u(s-w,,\u001bD`xxL2kdmoxv5qd(s7o``u(s-w,\u0003L}-\u0004L}-h\u00027/\u0005L}-h+\u001fEf|:w%\"dg=(z2qu(h6r#mtm=.z,wu2=\u0002L}\u0004L}-h").length();
        int char1 = 28;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 32);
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
                            case 0 -> 48;
                            case 1 -> 40;
                            case 2 -> 61;
                            case 3 -> 120;
                            case 4 -> 59;
                            case 5 -> 96;
                            default -> 34;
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
        final int length3 = (s3 = "\u0006\"::\u000ep)&/-:4w3&j1u-\"\"7j1o5n\u001c\u0006\"::\u000ep)&/-:4w3&j1u-\"\"7j1o5nn").length();
        int char2 = 27;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 98);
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
                            case 0 -> 48;
                            case 1 -> 40;
                            case 2 -> 61;
                            case 3 -> 120;
                            case 4 -> 59;
                            case 5 -> 96;
                            default -> 34;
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
        Vulcan_v = String.valueOf('\"');
        Vulcan_f = new char[] { ',', '\"', '\r', '\n' };
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
