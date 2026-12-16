// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Iterator;
import java.util.Collection;
import java.text.ParsePosition;
import java.text.Format;
import java.util.Locale;
import java.util.Map;
import java.text.MessageFormat;

public class Vulcan_Q4 extends MessageFormat
{
    private static final long serialVersionUID = -2362048321261811743L;
    private static final int Vulcan__ = 31;
    private static final String Vulcan_l = "";
    private static final String Vulcan_Y;
    private static final char Vulcan_Q = ',';
    private static final char Vulcan_T = '}';
    private static final char Vulcan_W = '{';
    private static final char Vulcan_b = '\'';
    private String Vulcan_d;
    private final Map Vulcan_z;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_Q4(final String s) {
        this(s, Locale.getDefault());
    }
    
    public Vulcan_Q4(final String s, final Locale locale) {
        this(s, locale, null);
    }
    
    public Vulcan_Q4(final String s, final Map map) {
        this(s, Locale.getDefault(), map);
    }
    
    public Vulcan_Q4(final String s, final Locale locale, final Map vulcan_z) {
        super("");
        this.setLocale(locale);
        this.Vulcan_z = vulcan_z;
        this.applyPattern(s);
    }
    
    public String toPattern() {
        return this.Vulcan_d;
    }
    
    public final void applyPattern(final String p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          73770170651544
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          42559270591012
        //    13: lxor           
        //    14: lstore          4
        //    16: dup2           
        //    17: ldc2_w          39364368296776
        //    20: lxor           
        //    21: lstore          6
        //    23: dup2           
        //    24: ldc2_w          99536915232653
        //    27: lxor           
        //    28: lstore          8
        //    30: dup2           
        //    31: ldc2_w          43093063619409
        //    34: lxor           
        //    35: lstore          10
        //    37: dup2           
        //    38: ldc2_w          49676624805759
        //    41: lxor           
        //    42: lstore          12
        //    44: dup2           
        //    45: ldc2_w          101653514521979
        //    48: lxor           
        //    49: lstore          14
        //    51: dup2           
        //    52: ldc2_w          19833515974026
        //    55: lxor           
        //    56: lstore          16
        //    58: dup2           
        //    59: ldc2_w          1939902084641
        //    62: lxor           
        //    63: dup2           
        //    64: bipush          32
        //    66: lushr          
        //    67: l2i            
        //    68: istore          18
        //    70: dup2           
        //    71: bipush          32
        //    73: lshl           
        //    74: bipush          48
        //    76: lushr          
        //    77: l2i            
        //    78: istore          19
        //    80: dup2           
        //    81: bipush          48
        //    83: lshl           
        //    84: bipush          48
        //    86: lushr          
        //    87: l2i            
        //    88: istore          20
        //    90: pop2           
        //    91: dup2           
        //    92: ldc2_w          72248676024521
        //    95: lxor           
        //    96: lstore          21
        //    98: dup2           
        //    99: ldc2_w          107792375413607
        //   102: lxor           
        //   103: lstore          23
        //   105: dup2           
        //   106: ldc2_w          19417214098158
        //   109: lxor           
        //   110: lstore          25
        //   112: pop2           
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_U:()I
        //   116: istore          28
        //   118: aload_0        
        //   119: iload           28
        //   121: ifne            150
        //   124: getfield        ac/vulcan/anticheat/Vulcan_Q4.Vulcan_z:Ljava/util/Map;
        //   127: ifnonnull       158
        //   130: goto            137
        //   133: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload_0        
        //   138: aload_1        
        //   139: invokespecial   java/text/MessageFormat.applyPattern:(Ljava/lang/String;)V
        //   142: aload_0        
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload_0        
        //   151: invokespecial   java/text/MessageFormat.toPattern:()Ljava/lang/String;
        //   154: putfield        ac/vulcan/anticheat/Vulcan_Q4.Vulcan_d:Ljava/lang/String;
        //   157: return         
        //   158: new             Ljava/util/ArrayList;
        //   161: dup            
        //   162: invokespecial   java/util/ArrayList.<init>:()V
        //   165: astore          29
        //   167: new             Ljava/util/ArrayList;
        //   170: dup            
        //   171: invokespecial   java/util/ArrayList.<init>:()V
        //   174: astore          30
        //   176: new             Lac/vulcan/anticheat/Vulcan__R;
        //   179: dup            
        //   180: aload_1        
        //   181: invokevirtual   java/lang/String.length:()I
        //   184: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   187: astore          31
        //   189: new             Ljava/text/ParsePosition;
        //   192: dup            
        //   193: iconst_0       
        //   194: invokespecial   java/text/ParsePosition.<init>:(I)V
        //   197: astore          32
        //   199: aload_1        
        //   200: invokevirtual   java/lang/String.toCharArray:()[C
        //   203: astore          33
        //   205: iconst_0       
        //   206: istore          34
        //   208: aload           32
        //   210: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   213: aload_1        
        //   214: invokevirtual   java/lang/String.length:()I
        //   217: if_icmpge       1127
        //   220: aload           33
        //   222: aload           32
        //   224: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   227: caload         
        //   228: iload           28
        //   230: ifne            1225
        //   233: lookupswitch {
        //               39: 264
        //              123: 336
        //          default: 1058
        //        }
        //   260: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: aload_0        
        //   265: aload_1        
        //   266: aload           32
        //   268: lload           4
        //   270: aload           31
        //   272: iconst_1       
        //   273: iconst_5       
        //   274: anewarray       Ljava/lang/Object;
        //   277: dup_x1         
        //   278: swap           
        //   279: new             Ljava/lang/Boolean;
        //   282: dup_x1         
        //   283: swap           
        //   284: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   287: iconst_4       
        //   288: swap           
        //   289: aastore        
        //   290: dup_x1         
        //   291: swap           
        //   292: iconst_3       
        //   293: swap           
        //   294: aastore        
        //   295: dup_x2         
        //   296: dup_x2         
        //   297: pop            
        //   298: new             Ljava/lang/Long;
        //   301: dup_x2         
        //   302: dup_x2         
        //   303: pop            
        //   304: invokespecial   java/lang/Long.<init>:(J)V
        //   307: iconst_2       
        //   308: swap           
        //   309: aastore        
        //   310: dup_x1         
        //   311: swap           
        //   312: iconst_1       
        //   313: swap           
        //   314: aastore        
        //   315: dup_x1         
        //   316: swap           
        //   317: iconst_0       
        //   318: swap           
        //   319: aastore        
        //   320: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_k:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   323: pop            
        //   324: iload           28
        //   326: ifeq            1122
        //   329: goto            336
        //   332: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: iinc            34, 1
        //   339: aload_0        
        //   340: lload           8
        //   342: aload_1        
        //   343: aload           32
        //   345: iconst_3       
        //   346: anewarray       Ljava/lang/Object;
        //   349: dup_x1         
        //   350: swap           
        //   351: iconst_2       
        //   352: swap           
        //   353: aastore        
        //   354: dup_x1         
        //   355: swap           
        //   356: iconst_1       
        //   357: swap           
        //   358: aastore        
        //   359: dup_x2         
        //   360: dup_x2         
        //   361: pop            
        //   362: new             Ljava/lang/Long;
        //   365: dup_x2         
        //   366: dup_x2         
        //   367: pop            
        //   368: invokespecial   java/lang/Long.<init>:(J)V
        //   371: iconst_0       
        //   372: swap           
        //   373: aastore        
        //   374: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_F:([Ljava/lang/Object;)V
        //   377: aload           32
        //   379: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   382: istore          35
        //   384: aload_0        
        //   385: aload_1        
        //   386: aload_0        
        //   387: aload           32
        //   389: iconst_1       
        //   390: anewarray       Ljava/lang/Object;
        //   393: dup_x1         
        //   394: swap           
        //   395: iconst_0       
        //   396: swap           
        //   397: aastore        
        //   398: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   401: lload           25
        //   403: iconst_3       
        //   404: anewarray       Ljava/lang/Object;
        //   407: dup_x2         
        //   408: dup_x2         
        //   409: pop            
        //   410: new             Ljava/lang/Long;
        //   413: dup_x2         
        //   414: dup_x2         
        //   415: pop            
        //   416: invokespecial   java/lang/Long.<init>:(J)V
        //   419: iconst_2       
        //   420: swap           
        //   421: aastore        
        //   422: dup_x1         
        //   423: swap           
        //   424: iconst_1       
        //   425: swap           
        //   426: aastore        
        //   427: dup_x1         
        //   428: swap           
        //   429: iconst_0       
        //   430: swap           
        //   431: aastore        
        //   432: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_u:([Ljava/lang/Object;)I
        //   435: istore          36
        //   437: aload           31
        //   439: bipush          123
        //   441: lload           23
        //   443: iconst_2       
        //   444: anewarray       Ljava/lang/Object;
        //   447: dup_x2         
        //   448: dup_x2         
        //   449: pop            
        //   450: new             Ljava/lang/Long;
        //   453: dup_x2         
        //   454: dup_x2         
        //   455: pop            
        //   456: invokespecial   java/lang/Long.<init>:(J)V
        //   459: iconst_1       
        //   460: swap           
        //   461: aastore        
        //   462: dup_x1         
        //   463: swap           
        //   464: new             Ljava/lang/Integer;
        //   467: dup_x1         
        //   468: swap           
        //   469: invokespecial   java/lang/Integer.<init>:(I)V
        //   472: iconst_0       
        //   473: swap           
        //   474: aastore        
        //   475: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   478: iload           36
        //   480: lload           10
        //   482: iconst_2       
        //   483: anewarray       Ljava/lang/Object;
        //   486: dup_x2         
        //   487: dup_x2         
        //   488: pop            
        //   489: new             Ljava/lang/Long;
        //   492: dup_x2         
        //   493: dup_x2         
        //   494: pop            
        //   495: invokespecial   java/lang/Long.<init>:(J)V
        //   498: iconst_1       
        //   499: swap           
        //   500: aastore        
        //   501: dup_x1         
        //   502: swap           
        //   503: new             Ljava/lang/Integer;
        //   506: dup_x1         
        //   507: swap           
        //   508: invokespecial   java/lang/Integer.<init>:(I)V
        //   511: iconst_0       
        //   512: swap           
        //   513: aastore        
        //   514: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   517: pop            
        //   518: aload_0        
        //   519: lload           8
        //   521: aload_1        
        //   522: aload           32
        //   524: iconst_3       
        //   525: anewarray       Ljava/lang/Object;
        //   528: dup_x1         
        //   529: swap           
        //   530: iconst_2       
        //   531: swap           
        //   532: aastore        
        //   533: dup_x1         
        //   534: swap           
        //   535: iconst_1       
        //   536: swap           
        //   537: aastore        
        //   538: dup_x2         
        //   539: dup_x2         
        //   540: pop            
        //   541: new             Ljava/lang/Long;
        //   544: dup_x2         
        //   545: dup_x2         
        //   546: pop            
        //   547: invokespecial   java/lang/Long.<init>:(J)V
        //   550: iconst_0       
        //   551: swap           
        //   552: aastore        
        //   553: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_F:([Ljava/lang/Object;)V
        //   556: aconst_null    
        //   557: astore          37
        //   559: aconst_null    
        //   560: astore          38
        //   562: aload           33
        //   564: aload           32
        //   566: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   569: caload         
        //   570: bipush          44
        //   572: if_icmpne       761
        //   575: aload_0        
        //   576: aload_1        
        //   577: aload_0        
        //   578: aload           32
        //   580: iconst_1       
        //   581: anewarray       Ljava/lang/Object;
        //   584: dup_x1         
        //   585: swap           
        //   586: iconst_0       
        //   587: swap           
        //   588: aastore        
        //   589: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   592: lload           6
        //   594: dup2_x1        
        //   595: pop2           
        //   596: iconst_3       
        //   597: anewarray       Ljava/lang/Object;
        //   600: dup_x1         
        //   601: swap           
        //   602: iconst_2       
        //   603: swap           
        //   604: aastore        
        //   605: dup_x2         
        //   606: dup_x2         
        //   607: pop            
        //   608: new             Ljava/lang/Long;
        //   611: dup_x2         
        //   612: dup_x2         
        //   613: pop            
        //   614: invokespecial   java/lang/Long.<init>:(J)V
        //   617: iconst_1       
        //   618: swap           
        //   619: aastore        
        //   620: dup_x1         
        //   621: swap           
        //   622: iconst_0       
        //   623: swap           
        //   624: aastore        
        //   625: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_D:([Ljava/lang/Object;)Ljava/lang/String;
        //   628: astore          38
        //   630: aload_0        
        //   631: aload           38
        //   633: lload           16
        //   635: iconst_2       
        //   636: anewarray       Ljava/lang/Object;
        //   639: dup_x2         
        //   640: dup_x2         
        //   641: pop            
        //   642: new             Ljava/lang/Long;
        //   645: dup_x2         
        //   646: dup_x2         
        //   647: pop            
        //   648: invokespecial   java/lang/Long.<init>:(J)V
        //   651: iconst_1       
        //   652: swap           
        //   653: aastore        
        //   654: dup_x1         
        //   655: swap           
        //   656: iconst_0       
        //   657: swap           
        //   658: aastore        
        //   659: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_c:([Ljava/lang/Object;)Ljava/text/Format;
        //   662: astore          37
        //   664: iload           28
        //   666: ifne            769
        //   669: aload           37
        //   671: ifnonnull       761
        //   674: goto            681
        //   677: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   680: athrow         
        //   681: aload           31
        //   683: bipush          44
        //   685: lload           23
        //   687: iconst_2       
        //   688: anewarray       Ljava/lang/Object;
        //   691: dup_x2         
        //   692: dup_x2         
        //   693: pop            
        //   694: new             Ljava/lang/Long;
        //   697: dup_x2         
        //   698: dup_x2         
        //   699: pop            
        //   700: invokespecial   java/lang/Long.<init>:(J)V
        //   703: iconst_1       
        //   704: swap           
        //   705: aastore        
        //   706: dup_x1         
        //   707: swap           
        //   708: new             Ljava/lang/Integer;
        //   711: dup_x1         
        //   712: swap           
        //   713: invokespecial   java/lang/Integer.<init>:(I)V
        //   716: iconst_0       
        //   717: swap           
        //   718: aastore        
        //   719: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   722: lload           14
        //   724: aload           38
        //   726: iconst_2       
        //   727: anewarray       Ljava/lang/Object;
        //   730: dup_x1         
        //   731: swap           
        //   732: iconst_1       
        //   733: swap           
        //   734: aastore        
        //   735: dup_x2         
        //   736: dup_x2         
        //   737: pop            
        //   738: new             Ljava/lang/Long;
        //   741: dup_x2         
        //   742: dup_x2         
        //   743: pop            
        //   744: invokespecial   java/lang/Long.<init>:(J)V
        //   747: iconst_0       
        //   748: swap           
        //   749: aastore        
        //   750: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   753: pop            
        //   754: goto            761
        //   757: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   760: athrow         
        //   761: aload           29
        //   763: aload           37
        //   765: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   768: pop            
        //   769: aload           30
        //   771: aload           37
        //   773: ifnonnull       784
        //   776: aconst_null    
        //   777: goto            786
        //   780: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   783: athrow         
        //   784: aload           38
        //   786: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   789: pop            
        //   790: aload           29
        //   792: invokevirtual   java/util/ArrayList.size:()I
        //   795: iload           28
        //   797: ifne            820
        //   800: iload           34
        //   802: if_icmpne       823
        //   805: goto            812
        //   808: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   811: athrow         
        //   812: iconst_1       
        //   813: goto            820
        //   816: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   819: athrow         
        //   820: goto            824
        //   823: iconst_0       
        //   824: istore          27
        //   826: iload           18
        //   828: iload           19
        //   830: iload           27
        //   832: iload           20
        //   834: i2c            
        //   835: iconst_4       
        //   836: anewarray       Ljava/lang/Object;
        //   839: dup_x1         
        //   840: swap           
        //   841: new             Ljava/lang/Integer;
        //   844: dup_x1         
        //   845: swap           
        //   846: invokespecial   java/lang/Integer.<init>:(I)V
        //   849: iconst_3       
        //   850: swap           
        //   851: aastore        
        //   852: dup_x1         
        //   853: swap           
        //   854: new             Ljava/lang/Boolean;
        //   857: dup_x1         
        //   858: swap           
        //   859: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   862: iconst_2       
        //   863: swap           
        //   864: aastore        
        //   865: dup_x1         
        //   866: swap           
        //   867: new             Ljava/lang/Integer;
        //   870: dup_x1         
        //   871: swap           
        //   872: invokespecial   java/lang/Integer.<init>:(I)V
        //   875: iconst_1       
        //   876: swap           
        //   877: aastore        
        //   878: dup_x1         
        //   879: swap           
        //   880: new             Ljava/lang/Integer;
        //   883: dup_x1         
        //   884: swap           
        //   885: invokespecial   java/lang/Integer.<init>:(I)V
        //   888: iconst_0       
        //   889: swap           
        //   890: aastore        
        //   891: invokestatic    ac/vulcan/anticheat/Vulcan__W.Vulcan_g:([Ljava/lang/Object;)V
        //   894: aload           30
        //   896: invokevirtual   java/util/ArrayList.size:()I
        //   899: iload           28
        //   901: ifne            924
        //   904: iload           34
        //   906: if_icmpne       927
        //   909: goto            916
        //   912: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   915: athrow         
        //   916: iconst_1       
        //   917: goto            924
        //   920: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   923: athrow         
        //   924: goto            928
        //   927: iconst_0       
        //   928: istore          27
        //   930: iload           18
        //   932: iload           19
        //   934: iload           27
        //   936: iload           20
        //   938: i2c            
        //   939: iconst_4       
        //   940: anewarray       Ljava/lang/Object;
        //   943: dup_x1         
        //   944: swap           
        //   945: new             Ljava/lang/Integer;
        //   948: dup_x1         
        //   949: swap           
        //   950: invokespecial   java/lang/Integer.<init>:(I)V
        //   953: iconst_3       
        //   954: swap           
        //   955: aastore        
        //   956: dup_x1         
        //   957: swap           
        //   958: new             Ljava/lang/Boolean;
        //   961: dup_x1         
        //   962: swap           
        //   963: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   966: iconst_2       
        //   967: swap           
        //   968: aastore        
        //   969: dup_x1         
        //   970: swap           
        //   971: new             Ljava/lang/Integer;
        //   974: dup_x1         
        //   975: swap           
        //   976: invokespecial   java/lang/Integer.<init>:(I)V
        //   979: iconst_1       
        //   980: swap           
        //   981: aastore        
        //   982: dup_x1         
        //   983: swap           
        //   984: new             Ljava/lang/Integer;
        //   987: dup_x1         
        //   988: swap           
        //   989: invokespecial   java/lang/Integer.<init>:(I)V
        //   992: iconst_0       
        //   993: swap           
        //   994: aastore        
        //   995: invokestatic    ac/vulcan/anticheat/Vulcan__W.Vulcan_g:([Ljava/lang/Object;)V
        //   998: iload           28
        //  1000: ifne            1106
        //  1003: aload           33
        //  1005: aload           32
        //  1007: invokevirtual   java/text/ParsePosition.getIndex:()I
        //  1010: caload         
        //  1011: bipush          125
        //  1013: if_icmpeq       1058
        //  1016: goto            1023
        //  1019: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1022: athrow         
        //  1023: new             Ljava/lang/IllegalArgumentException;
        //  1026: dup            
        //  1027: new             Ljava/lang/StringBuffer;
        //  1030: dup            
        //  1031: invokespecial   java/lang/StringBuffer.<init>:()V
        //  1034: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //  1037: iconst_1       
        //  1038: aaload         
        //  1039: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //  1042: iload           35
        //  1044: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //  1047: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //  1050: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //  1053: athrow         
        //  1054: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1057: athrow         
        //  1058: aload           31
        //  1060: aload           33
        //  1062: aload           32
        //  1064: invokevirtual   java/text/ParsePosition.getIndex:()I
        //  1067: caload         
        //  1068: lload           23
        //  1070: iconst_2       
        //  1071: anewarray       Ljava/lang/Object;
        //  1074: dup_x2         
        //  1075: dup_x2         
        //  1076: pop            
        //  1077: new             Ljava/lang/Long;
        //  1080: dup_x2         
        //  1081: dup_x2         
        //  1082: pop            
        //  1083: invokespecial   java/lang/Long.<init>:(J)V
        //  1086: iconst_1       
        //  1087: swap           
        //  1088: aastore        
        //  1089: dup_x1         
        //  1090: swap           
        //  1091: new             Ljava/lang/Integer;
        //  1094: dup_x1         
        //  1095: swap           
        //  1096: invokespecial   java/lang/Integer.<init>:(I)V
        //  1099: iconst_0       
        //  1100: swap           
        //  1101: aastore        
        //  1102: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1105: pop            
        //  1106: aload_0        
        //  1107: aload           32
        //  1109: iconst_1       
        //  1110: anewarray       Ljava/lang/Object;
        //  1113: dup_x1         
        //  1114: swap           
        //  1115: iconst_0       
        //  1116: swap           
        //  1117: aastore        
        //  1118: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //  1121: pop            
        //  1122: iload           28
        //  1124: ifeq            208
        //  1127: aload_0        
        //  1128: aload           31
        //  1130: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //  1133: invokespecial   java/text/MessageFormat.applyPattern:(Ljava/lang/String;)V
        //  1136: aload_0        
        //  1137: aload_0        
        //  1138: aload_0        
        //  1139: invokespecial   java/text/MessageFormat.toPattern:()Ljava/lang/String;
        //  1142: aload           30
        //  1144: lload           12
        //  1146: iconst_3       
        //  1147: anewarray       Ljava/lang/Object;
        //  1150: dup_x2         
        //  1151: dup_x2         
        //  1152: pop            
        //  1153: new             Ljava/lang/Long;
        //  1156: dup_x2         
        //  1157: dup_x2         
        //  1158: pop            
        //  1159: invokespecial   java/lang/Long.<init>:(J)V
        //  1162: iconst_2       
        //  1163: swap           
        //  1164: aastore        
        //  1165: dup_x1         
        //  1166: swap           
        //  1167: iconst_1       
        //  1168: swap           
        //  1169: aastore        
        //  1170: dup_x1         
        //  1171: swap           
        //  1172: iconst_0       
        //  1173: swap           
        //  1174: aastore        
        //  1175: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_e:([Ljava/lang/Object;)Ljava/lang/String;
        //  1178: putfield        ac/vulcan/anticheat/Vulcan_Q4.Vulcan_d:Ljava/lang/String;
        //  1181: aload_0        
        //  1182: iload           28
        //  1184: ifne            1229
        //  1187: lload           21
        //  1189: aload           29
        //  1191: iconst_2       
        //  1192: anewarray       Ljava/lang/Object;
        //  1195: dup_x1         
        //  1196: swap           
        //  1197: iconst_1       
        //  1198: swap           
        //  1199: aastore        
        //  1200: dup_x2         
        //  1201: dup_x2         
        //  1202: pop            
        //  1203: new             Ljava/lang/Long;
        //  1206: dup_x2         
        //  1207: dup_x2         
        //  1208: pop            
        //  1209: invokespecial   java/lang/Long.<init>:(J)V
        //  1212: iconst_0       
        //  1213: swap           
        //  1214: aastore        
        //  1215: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_y:([Ljava/lang/Object;)Z
        //  1218: goto            1225
        //  1221: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1224: athrow         
        //  1225: ifeq            1323
        //  1228: aload_0        
        //  1229: invokevirtual   ac/vulcan/anticheat/Vulcan_Q4.getFormats:()[Ljava/text/Format;
        //  1232: astore          35
        //  1234: iconst_0       
        //  1235: istore          36
        //  1237: aload           29
        //  1239: invokevirtual   java/util/ArrayList.iterator:()Ljava/util/Iterator;
        //  1242: astore          37
        //  1244: aload           37
        //  1246: invokeinterface java/util/Iterator.hasNext:()Z
        //  1251: ifeq            1317
        //  1254: aload           37
        //  1256: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1261: checkcast       Ljava/text/Format;
        //  1264: astore          38
        //  1266: iload           28
        //  1268: ifne            1323
        //  1271: iload           28
        //  1273: ifne            1312
        //  1276: goto            1283
        //  1279: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1282: athrow         
        //  1283: aload           38
        //  1285: ifnull          1309
        //  1288: goto            1295
        //  1291: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1294: athrow         
        //  1295: aload           35
        //  1297: iload           36
        //  1299: aload           38
        //  1301: aastore        
        //  1302: goto            1309
        //  1305: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1308: athrow         
        //  1309: iinc            36, 1
        //  1312: iload           28
        //  1314: ifeq            1244
        //  1317: aload_0        
        //  1318: aload           35
        //  1320: invokespecial   java/text/MessageFormat.setFormats:([Ljava/text/Format;)V
        //  1323: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  118    130    133    137    Ljava/lang/IllegalArgumentException;
        //  124    143    146    150    Ljava/lang/IllegalArgumentException;
        //  220    260    260    264    Ljava/lang/IllegalArgumentException;
        //  233    329    332    336    Ljava/lang/IllegalArgumentException;
        //  664    674    677    681    Ljava/lang/IllegalArgumentException;
        //  669    754    757    761    Ljava/lang/IllegalArgumentException;
        //  769    780    780    784    Ljava/lang/IllegalArgumentException;
        //  786    805    808    812    Ljava/lang/IllegalArgumentException;
        //  800    813    816    820    Ljava/lang/IllegalArgumentException;
        //  826    909    912    916    Ljava/lang/IllegalArgumentException;
        //  904    917    920    924    Ljava/lang/IllegalArgumentException;
        //  930    1016   1019   1023   Ljava/lang/IllegalArgumentException;
        //  1003   1054   1054   1058   Ljava/lang/IllegalArgumentException;
        //  1127   1218   1221   1225   Ljava/lang/IllegalArgumentException;
        //  1266   1276   1279   1283   Ljava/lang/IllegalArgumentException;
        //  1271   1288   1291   1295   Ljava/lang/IllegalArgumentException;
        //  1283   1302   1305   1309   Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_1283:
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
    
    public void setFormat(final int n, final Format format) {
        throw new UnsupportedOperationException();
    }
    
    public void setFormatByArgumentIndex(final int n, final Format format) {
        throw new UnsupportedOperationException();
    }
    
    public void setFormats(final Format[] array) {
        throw new UnsupportedOperationException();
    }
    
    public void setFormatsByArgumentIndex(final Format[] array) {
        throw new UnsupportedOperationException();
    }
    
    public boolean equals(final Object obj) {
        final long value = Vulcan_Q4.a ^ 0x48CF3443E593L ^ 0x26FE5EC845CFL;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Label_0046: {
            Label_0045: {
                try {
                    final Object o = obj;
                    if (vulcan_Y == 0) {
                        break Label_0046;
                    }
                    final Vulcan_Q4 vulcan_Q4 = this;
                    if (obj == vulcan_Q4) {
                        return true;
                    }
                    break Label_0045;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    final Vulcan_Q4 vulcan_Q4 = this;
                    if (obj == vulcan_Q4) {
                        return true;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            final Object o = obj;
            try {
                if (o == null) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
        Object class1 = null;
        Label_0147: {
            Label_0137: {
                boolean b2 = false;
                Label_0081: {
                    boolean b;
                    try {
                        b = (b2 = super.equals(obj));
                        if (vulcan_Y == 0) {
                            break Label_0137;
                        }
                        if (!b) {
                            return false;
                        }
                        break Label_0081;
                    }
                    catch (final IllegalArgumentException ex4) {
                        throw a(ex4);
                    }
                    try {
                        if (!b) {
                            return false;
                        }
                    }
                    catch (final IllegalArgumentException ex5) {
                        throw a(ex5);
                    }
                    try {
                        final Class<? extends Vulcan_Q4> clazz = (Class<? extends Vulcan_Q4>)(class1 = this.getClass());
                        if (vulcan_Y == 0) {
                            break Label_0147;
                        }
                        b2 = Vulcan_QP.Vulcan_z(new Object[] { clazz, new Long(value), obj.getClass() });
                    }
                    catch (final IllegalArgumentException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (b2) {
                        return false;
                    }
                }
                catch (final IllegalArgumentException ex7) {
                    throw a(ex7);
                }
            }
            class1 = obj;
        }
        final Vulcan_Q4 vulcan_Q5 = (Vulcan_Q4)class1;
        boolean vulcan_z = false;
        Label_0263: {
            Label_0218: {
                boolean b3;
                try {
                    final boolean vulcan_z2;
                    b3 = (vulcan_z = (vulcan_z2 = Vulcan_QP.Vulcan_z(new Object[] { this.Vulcan_d, new Long(value), vulcan_Q5.Vulcan_d })));
                    if (vulcan_Y == 0) {
                        break Label_0263;
                    }
                    if (b3) {
                        return false;
                    }
                    break Label_0218;
                }
                catch (final IllegalArgumentException ex8) {
                    throw a(ex8);
                }
                try {
                    if (b3) {
                        return false;
                    }
                }
                catch (final IllegalArgumentException ex9) {
                    throw a(ex9);
                }
            }
            boolean vulcan_z2 = vulcan_z = Vulcan_QP.Vulcan_z(new Object[] { this.Vulcan_z, new Long(value), vulcan_Q5.Vulcan_z });
            try {
                if (vulcan_Y == 0) {
                    return vulcan_z2;
                }
                if (vulcan_z) {
                    return false;
                }
                return true;
            }
            catch (final IllegalArgumentException ex10) {
                throw a(ex10);
            }
        }
        try {
            if (vulcan_z) {
                return false;
            }
        }
        catch (final IllegalArgumentException ex11) {
            throw a(ex11);
        }
        return true;
    }
    
    public int hashCode() {
        final long n = Vulcan_Q4.a ^ 0x2DD1D41C1791L ^ 0x561B05CCD0ADL;
        return 31 * (31 * super.hashCode() + Vulcan_QP.Vulcan__(new Object[] { new Long(n), this.Vulcan_z })) + Vulcan_QP.Vulcan__(new Object[] { new Long(n), this.Vulcan_d });
    }
    
    private Format Vulcan_c(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_Q4.a ^ (long)array[1];
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        if (this.Vulcan_z != null) {
            String trim = s;
            Object trim2 = null;
            final int index = s.indexOf(44);
            Label_0099: {
                Label_0086: {
                    try {
                        final int n2 = vulcan_Y;
                        if (n > 0L && n2 == 0) {
                            break Label_0086;
                        }
                        if (n2 <= 0) {
                            break Label_0099;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    trim = s.substring(0, index).trim();
                }
                trim2 = s.substring(index + 1).trim();
            }
            final Vulcan_o vulcan_o = this.Vulcan_z.get(trim);
            Vulcan_o vulcan_o2;
            try {
                vulcan_o2 = vulcan_o;
                if (vulcan_Y == 0) {
                    return vulcan_o2.Vulcan_j(new Object[] { trim, trim2, this.getLocale() });
                }
                if (vulcan_o2 == null) {
                    return null;
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
            return vulcan_o2.Vulcan_j(new Object[] { trim, trim2, this.getLocale() });
        }
        return null;
    }
    
    private int Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/text/ParsePosition;
        //    15: astore_2       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_Q4.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: lload_3        
        //    34: dup2           
        //    35: ldc2_w          110523708156689
        //    38: lxor           
        //    39: lstore          6
        //    41: dup2           
        //    42: ldc2_w          101203087894523
        //    45: lxor           
        //    46: lstore          8
        //    48: pop2           
        //    49: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    52: aload_2        
        //    53: invokevirtual   java/text/ParsePosition.getIndex:()I
        //    56: istore          11
        //    58: istore          10
        //    60: aload_0        
        //    61: lload           6
        //    63: aload           5
        //    65: aload_2        
        //    66: iconst_3       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x1         
        //    71: swap           
        //    72: iconst_2       
        //    73: swap           
        //    74: aastore        
        //    75: dup_x1         
        //    76: swap           
        //    77: iconst_1       
        //    78: swap           
        //    79: aastore        
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: new             Ljava/lang/Long;
        //    86: dup_x2         
        //    87: dup_x2         
        //    88: pop            
        //    89: invokespecial   java/lang/Long.<init>:(J)V
        //    92: iconst_0       
        //    93: swap           
        //    94: aastore        
        //    95: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_F:([Ljava/lang/Object;)V
        //    98: new             Lac/vulcan/anticheat/Vulcan__R;
        //   101: dup            
        //   102: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:()V
        //   105: astore          12
        //   107: iconst_0       
        //   108: istore          13
        //   110: iload           13
        //   112: ifne            519
        //   115: aload_2        
        //   116: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   119: iload           10
        //   121: lload_3        
        //   122: lconst_0       
        //   123: lcmp           
        //   124: ifle            132
        //   127: ifeq            527
        //   130: iload           10
        //   132: ifeq            527
        //   135: goto            142
        //   138: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: aload           5
        //   144: invokevirtual   java/lang/String.length:()I
        //   147: if_icmpge       519
        //   150: goto            157
        //   153: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: aload           5
        //   159: aload_2        
        //   160: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   163: invokevirtual   java/lang/String.charAt:(I)C
        //   166: istore          14
        //   168: iload           14
        //   170: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   173: iload           10
        //   175: lload_3        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            319
        //   181: ifeq            317
        //   184: ifeq            308
        //   187: goto            194
        //   190: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: aload_0        
        //   195: lload           6
        //   197: aload           5
        //   199: aload_2        
        //   200: iconst_3       
        //   201: anewarray       Ljava/lang/Object;
        //   204: dup_x1         
        //   205: swap           
        //   206: iconst_2       
        //   207: swap           
        //   208: aastore        
        //   209: dup_x1         
        //   210: swap           
        //   211: iconst_1       
        //   212: swap           
        //   213: aastore        
        //   214: dup_x2         
        //   215: dup_x2         
        //   216: pop            
        //   217: new             Ljava/lang/Long;
        //   220: dup_x2         
        //   221: dup_x2         
        //   222: pop            
        //   223: invokespecial   java/lang/Long.<init>:(J)V
        //   226: iconst_0       
        //   227: swap           
        //   228: aastore        
        //   229: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_F:([Ljava/lang/Object;)V
        //   232: aload           5
        //   234: aload_2        
        //   235: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   238: invokevirtual   java/lang/String.charAt:(I)C
        //   241: istore          14
        //   243: iload           14
        //   245: bipush          44
        //   247: iload           10
        //   249: ifeq            337
        //   252: if_icmpeq       308
        //   255: goto            262
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: iload           14
        //   264: bipush          125
        //   266: lload_3        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            337
        //   272: iload           10
        //   274: ifeq            337
        //   277: goto            284
        //   280: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: if_icmpeq       308
        //   287: goto            294
        //   290: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: iconst_1       
        //   295: istore          13
        //   297: iload           10
        //   299: lload_3        
        //   300: lconst_0       
        //   301: lcmp           
        //   302: iflt            516
        //   305: ifne            499
        //   308: iload           14
        //   310: goto            317
        //   313: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: iload           10
        //   319: lload_3        
        //   320: lconst_0       
        //   321: lcmp           
        //   322: ifle            396
        //   325: ifeq            394
        //   328: bipush          44
        //   330: goto            337
        //   333: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   336: athrow         
        //   337: lload_3        
        //   338: lconst_0       
        //   339: lcmp           
        //   340: ifle            350
        //   343: if_icmpeq       378
        //   346: iload           14
        //   348: iload           10
        //   350: ifeq            435
        //   353: goto            360
        //   356: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   359: athrow         
        //   360: lload_3        
        //   361: lconst_0       
        //   362: lcmp           
        //   363: iflt            432
        //   366: bipush          125
        //   368: if_icmpne       430
        //   371: goto            378
        //   374: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: aload           12
        //   380: iconst_0       
        //   381: anewarray       Ljava/lang/Object;
        //   384: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_P:([Ljava/lang/Object;)I
        //   387: goto            394
        //   390: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: iload           10
        //   396: lload_3        
        //   397: lconst_0       
        //   398: lcmp           
        //   399: iflt            437
        //   402: ifeq            435
        //   405: ifle            430
        //   408: goto            415
        //   411: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: aload           12
        //   417: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   420: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
        //   423: ireturn        
        //   424: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   427: athrow         
        //   428: astore          15
        //   430: iload           14
        //   432: invokestatic    java/lang/Character.isDigit:(C)Z
        //   435: iload           10
        //   437: ifeq            451
        //   440: ifne            454
        //   443: goto            450
        //   446: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   449: athrow         
        //   450: iconst_1       
        //   451: goto            455
        //   454: iconst_0       
        //   455: istore          13
        //   457: aload           12
        //   459: iload           14
        //   461: lload           8
        //   463: iconst_2       
        //   464: anewarray       Ljava/lang/Object;
        //   467: dup_x2         
        //   468: dup_x2         
        //   469: pop            
        //   470: new             Ljava/lang/Long;
        //   473: dup_x2         
        //   474: dup_x2         
        //   475: pop            
        //   476: invokespecial   java/lang/Long.<init>:(J)V
        //   479: iconst_1       
        //   480: swap           
        //   481: aastore        
        //   482: dup_x1         
        //   483: swap           
        //   484: new             Ljava/lang/Integer;
        //   487: dup_x1         
        //   488: swap           
        //   489: invokespecial   java/lang/Integer.<init>:(I)V
        //   492: iconst_0       
        //   493: swap           
        //   494: aastore        
        //   495: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   498: pop            
        //   499: aload_0        
        //   500: aload_2        
        //   501: iconst_1       
        //   502: anewarray       Ljava/lang/Object;
        //   505: dup_x1         
        //   506: swap           
        //   507: iconst_0       
        //   508: swap           
        //   509: aastore        
        //   510: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   513: pop            
        //   514: iload           10
        //   516: ifne            110
        //   519: lload_3        
        //   520: lconst_0       
        //   521: lcmp           
        //   522: ifle            588
        //   525: iload           13
        //   527: ifeq            588
        //   530: new             Ljava/lang/IllegalArgumentException;
        //   533: dup            
        //   534: new             Ljava/lang/StringBuffer;
        //   537: dup            
        //   538: invokespecial   java/lang/StringBuffer.<init>:()V
        //   541: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   544: iconst_2       
        //   545: aaload         
        //   546: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   549: iload           11
        //   551: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   554: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   557: bipush          7
        //   559: aaload         
        //   560: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   563: aload           5
        //   565: iload           11
        //   567: aload_2        
        //   568: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   571: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   574: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   577: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   580: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   583: athrow         
        //   584: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   587: athrow         
        //   588: new             Ljava/lang/IllegalArgumentException;
        //   591: dup            
        //   592: new             Ljava/lang/StringBuffer;
        //   595: dup            
        //   596: invokespecial   java/lang/StringBuffer.<init>:()V
        //   599: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   602: iconst_0       
        //   603: aaload         
        //   604: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   607: iload           11
        //   609: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   612: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   615: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   618: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  394    408    411    415    Ljava/lang/NumberFormatException;
        //  360    387    390    394    Ljava/lang/NumberFormatException;
        //  346    371    374    378    Ljava/lang/NumberFormatException;
        //  337    353    356    360    Ljava/lang/NumberFormatException;
        //  317    330    333    337    Ljava/lang/NumberFormatException;
        //  297    310    313    317    Ljava/lang/NumberFormatException;
        //  262    287    290    294    Ljava/lang/NumberFormatException;
        //  252    277    280    284    Ljava/lang/NumberFormatException;
        //  243    255    258    262    Ljava/lang/NumberFormatException;
        //  168    187    190    194    Ljava/lang/NumberFormatException;
        //  130    150    153    157    Ljava/lang/NumberFormatException;
        //  115    135    138    142    Ljava/lang/NumberFormatException;
        //  415    423    428    430    Ljava/lang/NumberFormatException;
        //  405    424    424    428    Ljava/lang/UnsupportedOperationException;
        //  435    443    446    450    Ljava/lang/NumberFormatException;
        //  527    584    584    588    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0132:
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
    
    private String Vulcan_D(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/text/ParsePosition;
        //    25: astore_2       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_Q4.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          95522644515511
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          47506926972590
        //    48: lxor           
        //    49: lstore          8
        //    51: pop2           
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    55: aload_2        
        //    56: invokevirtual   java/text/ParsePosition.getIndex:()I
        //    59: istore          11
        //    61: istore          10
        //    63: aload_0        
        //    64: lload           6
        //    66: aload_3        
        //    67: aload_2        
        //    68: iconst_3       
        //    69: anewarray       Ljava/lang/Object;
        //    72: dup_x1         
        //    73: swap           
        //    74: iconst_2       
        //    75: swap           
        //    76: aastore        
        //    77: dup_x1         
        //    78: swap           
        //    79: iconst_1       
        //    80: swap           
        //    81: aastore        
        //    82: dup_x2         
        //    83: dup_x2         
        //    84: pop            
        //    85: new             Ljava/lang/Long;
        //    88: dup_x2         
        //    89: dup_x2         
        //    90: pop            
        //    91: invokespecial   java/lang/Long.<init>:(J)V
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_F:([Ljava/lang/Object;)V
        //   100: aload_2        
        //   101: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   104: istore          12
        //   106: iconst_1       
        //   107: istore          13
        //   109: aload_2        
        //   110: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   113: aload_3        
        //   114: invokevirtual   java/lang/String.length:()I
        //   117: if_icmpge       303
        //   120: aload_3        
        //   121: aload_2        
        //   122: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   125: invokevirtual   java/lang/String.charAt:(I)C
        //   128: lload           4
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            173
        //   135: lookupswitch {
        //               39: 232
        //              123: 168
        //              125: 183
        //          default: 283
        //        }
        //   168: iinc            13, 1
        //   171: iload           10
        //   173: ifne            283
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: iinc            13, -1
        //   186: iload           10
        //   188: lload           4
        //   190: lconst_0       
        //   191: lcmp           
        //   192: iflt            300
        //   195: ifeq            298
        //   198: goto            205
        //   201: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iload           13
        //   207: ifne            283
        //   210: goto            217
        //   213: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload_3        
        //   218: iload           12
        //   220: aload_2        
        //   221: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   224: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   227: areturn        
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: aload_0        
        //   233: aload_3        
        //   234: aload_2        
        //   235: iconst_0       
        //   236: lload           8
        //   238: iconst_4       
        //   239: anewarray       Ljava/lang/Object;
        //   242: dup_x2         
        //   243: dup_x2         
        //   244: pop            
        //   245: new             Ljava/lang/Long;
        //   248: dup_x2         
        //   249: dup_x2         
        //   250: pop            
        //   251: invokespecial   java/lang/Long.<init>:(J)V
        //   254: iconst_3       
        //   255: swap           
        //   256: aastore        
        //   257: dup_x1         
        //   258: swap           
        //   259: new             Ljava/lang/Boolean;
        //   262: dup_x1         
        //   263: swap           
        //   264: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   267: iconst_2       
        //   268: swap           
        //   269: aastore        
        //   270: dup_x1         
        //   271: swap           
        //   272: iconst_1       
        //   273: swap           
        //   274: aastore        
        //   275: dup_x1         
        //   276: swap           
        //   277: iconst_0       
        //   278: swap           
        //   279: aastore        
        //   280: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_l:([Ljava/lang/Object;)V
        //   283: aload_0        
        //   284: aload_2        
        //   285: iconst_1       
        //   286: anewarray       Ljava/lang/Object;
        //   289: dup_x1         
        //   290: swap           
        //   291: iconst_0       
        //   292: swap           
        //   293: aastore        
        //   294: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   297: pop            
        //   298: iload           10
        //   300: ifne            109
        //   303: lload           4
        //   305: lconst_0       
        //   306: lcmp           
        //   307: ifle            120
        //   310: new             Ljava/lang/IllegalArgumentException;
        //   313: dup            
        //   314: new             Ljava/lang/StringBuffer;
        //   317: dup            
        //   318: invokespecial   java/lang/StringBuffer.<init>:()V
        //   321: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   324: iconst_4       
        //   325: aaload         
        //   326: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   329: iload           11
        //   331: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   334: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   337: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   340: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  120    176    179    183    Ljava/lang/IllegalArgumentException;
        //  168    198    201    205    Ljava/lang/IllegalArgumentException;
        //  183    210    213    217    Ljava/lang/IllegalArgumentException;
        //  205    228    228    232    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0168:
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
    
    private String Vulcan_e(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/util/ArrayList;
        //    15: astore          4
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: getstatic       ac/vulcan/anticheat/Vulcan_Q4.a:J
        //    31: lload_2        
        //    32: lxor           
        //    33: lstore_2       
        //    34: lload_2        
        //    35: dup2           
        //    36: ldc2_w          39796020208425
        //    39: lxor           
        //    40: lstore          6
        //    42: dup2           
        //    43: ldc2_w          41462593923676
        //    46: lxor           
        //    47: lstore          8
        //    49: dup2           
        //    50: ldc2_w          104387771823222
        //    53: lxor           
        //    54: lstore          10
        //    56: dup2           
        //    57: ldc2_w          73878088645060
        //    60: lxor           
        //    61: lstore          12
        //    63: dup2           
        //    64: ldc2_w          106162996347498
        //    67: lxor           
        //    68: lstore          14
        //    70: dup2           
        //    71: ldc2_w          21081003353059
        //    74: lxor           
        //    75: lstore          16
        //    77: pop2           
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_U:()I
        //    81: istore          18
        //    83: aload_0        
        //    84: lload           12
        //    86: aload           4
        //    88: iconst_2       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_1       
        //    95: swap           
        //    96: aastore        
        //    97: dup_x2         
        //    98: dup_x2         
        //    99: pop            
        //   100: new             Ljava/lang/Long;
        //   103: dup_x2         
        //   104: dup_x2         
        //   105: pop            
        //   106: invokespecial   java/lang/Long.<init>:(J)V
        //   109: iconst_0       
        //   110: swap           
        //   111: aastore        
        //   112: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_y:([Ljava/lang/Object;)Z
        //   115: ifne            125
        //   118: aload           5
        //   120: areturn        
        //   121: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: new             Lac/vulcan/anticheat/Vulcan__R;
        //   128: dup            
        //   129: aload           5
        //   131: invokevirtual   java/lang/String.length:()I
        //   134: iconst_2       
        //   135: imul           
        //   136: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:(I)V
        //   139: astore          19
        //   141: new             Ljava/text/ParsePosition;
        //   144: dup            
        //   145: iconst_0       
        //   146: invokespecial   java/text/ParsePosition.<init>:(I)V
        //   149: astore          20
        //   151: iconst_m1      
        //   152: istore          21
        //   154: iconst_0       
        //   155: istore          22
        //   157: aload           20
        //   159: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   162: aload           5
        //   164: invokevirtual   java/lang/String.length:()I
        //   167: if_icmpge       693
        //   170: aload           5
        //   172: iload           18
        //   174: lload_2        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: ifle            188
        //   180: ifne            698
        //   183: aload           20
        //   185: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   188: invokevirtual   java/lang/String.charAt:(I)C
        //   191: istore          23
        //   193: iload           18
        //   195: lload_2        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            206
        //   201: ifne            672
        //   204: iload           23
        //   206: lload_2        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: iflt            315
        //   212: lookupswitch {
        //               39: 252
        //              123: 331
        //              125: 620
        //          default: 630
        //        }
        //   248: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: aload_0        
        //   253: aload           5
        //   255: aload           20
        //   257: lload           6
        //   259: aload           19
        //   261: iconst_0       
        //   262: iconst_5       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x1         
        //   267: swap           
        //   268: new             Ljava/lang/Boolean;
        //   271: dup_x1         
        //   272: swap           
        //   273: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   276: iconst_4       
        //   277: swap           
        //   278: aastore        
        //   279: dup_x1         
        //   280: swap           
        //   281: iconst_3       
        //   282: swap           
        //   283: aastore        
        //   284: dup_x2         
        //   285: dup_x2         
        //   286: pop            
        //   287: new             Ljava/lang/Long;
        //   290: dup_x2         
        //   291: dup_x2         
        //   292: pop            
        //   293: invokespecial   java/lang/Long.<init>:(J)V
        //   296: iconst_2       
        //   297: swap           
        //   298: aastore        
        //   299: dup_x1         
        //   300: swap           
        //   301: iconst_1       
        //   302: swap           
        //   303: aastore        
        //   304: dup_x1         
        //   305: swap           
        //   306: iconst_0       
        //   307: swap           
        //   308: aastore        
        //   309: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_k:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   312: pop            
        //   313: iload           18
        //   315: lload_2        
        //   316: lconst_0       
        //   317: lcmp           
        //   318: iflt            690
        //   321: ifeq            688
        //   324: goto            331
        //   327: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: iinc            22, 1
        //   334: iload           18
        //   336: ifne            506
        //   339: goto            346
        //   342: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: iload           22
        //   348: lload_2        
        //   349: lconst_0       
        //   350: lcmp           
        //   351: iflt            690
        //   354: iconst_1       
        //   355: if_icmpne       688
        //   358: goto            365
        //   361: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   364: athrow         
        //   365: iinc            21, 1
        //   368: aload           19
        //   370: bipush          123
        //   372: lload           14
        //   374: iconst_2       
        //   375: anewarray       Ljava/lang/Object;
        //   378: dup_x2         
        //   379: dup_x2         
        //   380: pop            
        //   381: new             Ljava/lang/Long;
        //   384: dup_x2         
        //   385: dup_x2         
        //   386: pop            
        //   387: invokespecial   java/lang/Long.<init>:(J)V
        //   390: iconst_1       
        //   391: swap           
        //   392: aastore        
        //   393: dup_x1         
        //   394: swap           
        //   395: new             Ljava/lang/Integer;
        //   398: dup_x1         
        //   399: swap           
        //   400: invokespecial   java/lang/Integer.<init>:(I)V
        //   403: iconst_0       
        //   404: swap           
        //   405: aastore        
        //   406: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   409: aload_0        
        //   410: aload           5
        //   412: aload_0        
        //   413: aload           20
        //   415: iconst_1       
        //   416: anewarray       Ljava/lang/Object;
        //   419: dup_x1         
        //   420: swap           
        //   421: iconst_0       
        //   422: swap           
        //   423: aastore        
        //   424: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   427: lload           16
        //   429: iconst_3       
        //   430: anewarray       Ljava/lang/Object;
        //   433: dup_x2         
        //   434: dup_x2         
        //   435: pop            
        //   436: new             Ljava/lang/Long;
        //   439: dup_x2         
        //   440: dup_x2         
        //   441: pop            
        //   442: invokespecial   java/lang/Long.<init>:(J)V
        //   445: iconst_2       
        //   446: swap           
        //   447: aastore        
        //   448: dup_x1         
        //   449: swap           
        //   450: iconst_1       
        //   451: swap           
        //   452: aastore        
        //   453: dup_x1         
        //   454: swap           
        //   455: iconst_0       
        //   456: swap           
        //   457: aastore        
        //   458: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_u:([Ljava/lang/Object;)I
        //   461: lload           8
        //   463: iconst_2       
        //   464: anewarray       Ljava/lang/Object;
        //   467: dup_x2         
        //   468: dup_x2         
        //   469: pop            
        //   470: new             Ljava/lang/Long;
        //   473: dup_x2         
        //   474: dup_x2         
        //   475: pop            
        //   476: invokespecial   java/lang/Long.<init>:(J)V
        //   479: iconst_1       
        //   480: swap           
        //   481: aastore        
        //   482: dup_x1         
        //   483: swap           
        //   484: new             Ljava/lang/Integer;
        //   487: dup_x1         
        //   488: swap           
        //   489: invokespecial   java/lang/Integer.<init>:(I)V
        //   492: iconst_0       
        //   493: swap           
        //   494: aastore        
        //   495: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_Cu:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   498: pop            
        //   499: goto            506
        //   502: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: aload           4
        //   508: iload           21
        //   510: invokevirtual   java/util/ArrayList.get:(I)Ljava/lang/Object;
        //   513: checkcast       Ljava/lang/String;
        //   516: astore          24
        //   518: lload_2        
        //   519: lconst_0       
        //   520: lcmp           
        //   521: ifle            609
        //   524: aload           24
        //   526: ifnull          609
        //   529: aload           19
        //   531: bipush          44
        //   533: lload           14
        //   535: iconst_2       
        //   536: anewarray       Ljava/lang/Object;
        //   539: dup_x2         
        //   540: dup_x2         
        //   541: pop            
        //   542: new             Ljava/lang/Long;
        //   545: dup_x2         
        //   546: dup_x2         
        //   547: pop            
        //   548: invokespecial   java/lang/Long.<init>:(J)V
        //   551: iconst_1       
        //   552: swap           
        //   553: aastore        
        //   554: dup_x1         
        //   555: swap           
        //   556: new             Ljava/lang/Integer;
        //   559: dup_x1         
        //   560: swap           
        //   561: invokespecial   java/lang/Integer.<init>:(I)V
        //   564: iconst_0       
        //   565: swap           
        //   566: aastore        
        //   567: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   570: lload           10
        //   572: aload           24
        //   574: iconst_2       
        //   575: anewarray       Ljava/lang/Object;
        //   578: dup_x1         
        //   579: swap           
        //   580: iconst_1       
        //   581: swap           
        //   582: aastore        
        //   583: dup_x2         
        //   584: dup_x2         
        //   585: pop            
        //   586: new             Ljava/lang/Long;
        //   589: dup_x2         
        //   590: dup_x2         
        //   591: pop            
        //   592: invokespecial   java/lang/Long.<init>:(J)V
        //   595: iconst_0       
        //   596: swap           
        //   597: aastore        
        //   598: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   601: pop            
        //   602: goto            609
        //   605: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   608: athrow         
        //   609: iload           18
        //   611: lload_2        
        //   612: lconst_0       
        //   613: lcmp           
        //   614: ifle            690
        //   617: ifeq            688
        //   620: iinc            22, -1
        //   623: goto            630
        //   626: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   629: athrow         
        //   630: aload           19
        //   632: iload           23
        //   634: lload           14
        //   636: iconst_2       
        //   637: anewarray       Ljava/lang/Object;
        //   640: dup_x2         
        //   641: dup_x2         
        //   642: pop            
        //   643: new             Ljava/lang/Long;
        //   646: dup_x2         
        //   647: dup_x2         
        //   648: pop            
        //   649: invokespecial   java/lang/Long.<init>:(J)V
        //   652: iconst_1       
        //   653: swap           
        //   654: aastore        
        //   655: dup_x1         
        //   656: swap           
        //   657: new             Ljava/lang/Integer;
        //   660: dup_x1         
        //   661: swap           
        //   662: invokespecial   java/lang/Integer.<init>:(I)V
        //   665: iconst_0       
        //   666: swap           
        //   667: aastore        
        //   668: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   671: pop            
        //   672: aload_0        
        //   673: aload           20
        //   675: iconst_1       
        //   676: anewarray       Ljava/lang/Object;
        //   679: dup_x1         
        //   680: swap           
        //   681: iconst_0       
        //   682: swap           
        //   683: aastore        
        //   684: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   687: pop            
        //   688: iload           18
        //   690: ifeq            157
        //   693: aload           19
        //   695: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   698: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  83     121    121    125    Ljava/lang/IllegalArgumentException;
        //  193    248    248    252    Ljava/lang/IllegalArgumentException;
        //  204    324    327    331    Ljava/lang/IllegalArgumentException;
        //  252    339    342    346    Ljava/lang/IllegalArgumentException;
        //  331    358    361    365    Ljava/lang/IllegalArgumentException;
        //  346    499    502    506    Ljava/lang/IllegalArgumentException;
        //  518    602    605    609    Ljava/lang/IllegalArgumentException;
        //  609    623    626    630    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0206:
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
    
    private void Vulcan_F(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final ParsePosition parsePosition = (ParsePosition)array[2];
        final long value = Vulcan_Q4.a ^ longValue ^ 0x1FA406E42527L;
        final char[] charArray = s.toCharArray();
        int vulcan_y;
        do {
            vulcan_y = Vulcan_QN.Vulcan_v(new Object[0]).Vulcan_y(new Object[] { charArray, new Integer(parsePosition.getIndex()), new Long(value) });
            parsePosition.setIndex(parsePosition.getIndex() + vulcan_y);
        } while (vulcan_y > 0 && parsePosition.getIndex() < s.length());
    }
    
    private ParsePosition Vulcan_x(final Object[] array) {
        final ParsePosition parsePosition = (ParsePosition)array[0];
        parsePosition.setIndex(parsePosition.getIndex() + 1);
        return parsePosition;
    }
    
    private Vulcan__R Vulcan_k(final Object[] p0) {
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
        //    11: checkcast       Ljava/text/ParsePosition;
        //    14: astore          6
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Lac/vulcan/anticheat/Vulcan__R;
        //    33: astore_3       
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Boolean;
        //    40: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    43: istore          7
        //    45: pop            
        //    46: getstatic       ac/vulcan/anticheat/Vulcan_Q4.a:J
        //    49: lload           4
        //    51: lxor           
        //    52: lstore          4
        //    54: lload           4
        //    56: dup2           
        //    57: ldc2_w          23405698005268
        //    60: lxor           
        //    61: lstore          8
        //    63: dup2           
        //    64: ldc2_w          117745857865521
        //    67: lxor           
        //    68: lstore          10
        //    70: pop2           
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    74: aload           6
        //    76: invokevirtual   java/text/ParsePosition.getIndex:()I
        //    79: istore          13
        //    81: aload_2        
        //    82: invokevirtual   java/lang/String.toCharArray:()[C
        //    85: astore          14
        //    87: istore          12
        //    89: iload           7
        //    91: iload           12
        //    93: ifeq            232
        //    96: ifeq            230
        //    99: goto            106
        //   102: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload           14
        //   108: iload           13
        //   110: caload         
        //   111: iload           12
        //   113: ifeq            232
        //   116: goto            123
        //   119: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: bipush          39
        //   125: if_icmpne       230
        //   128: goto            135
        //   131: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: aload           6
        //   138: iconst_1       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x1         
        //   143: swap           
        //   144: iconst_0       
        //   145: swap           
        //   146: aastore        
        //   147: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   150: pop            
        //   151: aload_3        
        //   152: iload           12
        //   154: lload           4
        //   156: lconst_0       
        //   157: lcmp           
        //   158: iflt            192
        //   161: ifeq            190
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: ifnonnull       189
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aconst_null    
        //   182: goto            229
        //   185: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload_3        
        //   190: bipush          39
        //   192: lload           10
        //   194: iconst_2       
        //   195: anewarray       Ljava/lang/Object;
        //   198: dup_x2         
        //   199: dup_x2         
        //   200: pop            
        //   201: new             Ljava/lang/Long;
        //   204: dup_x2         
        //   205: dup_x2         
        //   206: pop            
        //   207: invokespecial   java/lang/Long.<init>:(J)V
        //   210: iconst_1       
        //   211: swap           
        //   212: aastore        
        //   213: dup_x1         
        //   214: swap           
        //   215: new             Ljava/lang/Integer;
        //   218: dup_x1         
        //   219: swap           
        //   220: invokespecial   java/lang/Integer.<init>:(I)V
        //   223: iconst_0       
        //   224: swap           
        //   225: aastore        
        //   226: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   229: areturn        
        //   230: iload           13
        //   232: istore          15
        //   234: aload           6
        //   236: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   239: istore          16
        //   241: iload           16
        //   243: aload_2        
        //   244: invokevirtual   java/lang/String.length:()I
        //   247: if_icmpge       634
        //   250: iload           7
        //   252: iload           12
        //   254: ifeq            474
        //   257: ifeq            459
        //   260: goto            267
        //   263: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   266: athrow         
        //   267: aload_2        
        //   268: iload           16
        //   270: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   273: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   276: iconst_3       
        //   277: aaload         
        //   278: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   281: lload           4
        //   283: lconst_0       
        //   284: lcmp           
        //   285: iflt            474
        //   288: iload           12
        //   290: ifeq            474
        //   293: goto            300
        //   296: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: ifeq            459
        //   303: goto            310
        //   306: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: aload_3        
        //   311: aload           14
        //   313: iload           15
        //   315: aload           6
        //   317: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   320: iload           15
        //   322: isub           
        //   323: lload           8
        //   325: dup2_x1        
        //   326: pop2           
        //   327: iconst_4       
        //   328: anewarray       Ljava/lang/Object;
        //   331: dup_x1         
        //   332: swap           
        //   333: new             Ljava/lang/Integer;
        //   336: dup_x1         
        //   337: swap           
        //   338: invokespecial   java/lang/Integer.<init>:(I)V
        //   341: iconst_3       
        //   342: swap           
        //   343: aastore        
        //   344: dup_x2         
        //   345: dup_x2         
        //   346: pop            
        //   347: new             Ljava/lang/Long;
        //   350: dup_x2         
        //   351: dup_x2         
        //   352: pop            
        //   353: invokespecial   java/lang/Long.<init>:(J)V
        //   356: iconst_2       
        //   357: swap           
        //   358: aastore        
        //   359: dup_x1         
        //   360: swap           
        //   361: new             Ljava/lang/Integer;
        //   364: dup_x1         
        //   365: swap           
        //   366: invokespecial   java/lang/Integer.<init>:(I)V
        //   369: iconst_1       
        //   370: swap           
        //   371: aastore        
        //   372: dup_x1         
        //   373: swap           
        //   374: iconst_0       
        //   375: swap           
        //   376: aastore        
        //   377: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_y:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   380: bipush          39
        //   382: lload           10
        //   384: iconst_2       
        //   385: anewarray       Ljava/lang/Object;
        //   388: dup_x2         
        //   389: dup_x2         
        //   390: pop            
        //   391: new             Ljava/lang/Long;
        //   394: dup_x2         
        //   395: dup_x2         
        //   396: pop            
        //   397: invokespecial   java/lang/Long.<init>:(J)V
        //   400: iconst_1       
        //   401: swap           
        //   402: aastore        
        //   403: dup_x1         
        //   404: swap           
        //   405: new             Ljava/lang/Integer;
        //   408: dup_x1         
        //   409: swap           
        //   410: invokespecial   java/lang/Integer.<init>:(I)V
        //   413: iconst_0       
        //   414: swap           
        //   415: aastore        
        //   416: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   419: pop            
        //   420: aload           6
        //   422: iload           16
        //   424: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   427: astore          17
        //   429: aload           17
        //   431: iconst_5       
        //   432: aaload         
        //   433: invokevirtual   java/lang/String.length:()I
        //   436: iadd           
        //   437: invokevirtual   java/text/ParsePosition.setIndex:(I)V
        //   440: aload           6
        //   442: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   445: istore          15
        //   447: iload           12
        //   449: lload           4
        //   451: lconst_0       
        //   452: lcmp           
        //   453: ifle            631
        //   456: ifne            626
        //   459: aload           14
        //   461: aload           6
        //   463: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   466: caload         
        //   467: goto            474
        //   470: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   473: athrow         
        //   474: lookupswitch {
        //               39: 492
        //          default: 610
        //        }
        //   492: aload_0        
        //   493: aload           6
        //   495: iconst_1       
        //   496: anewarray       Ljava/lang/Object;
        //   499: dup_x1         
        //   500: swap           
        //   501: iconst_0       
        //   502: swap           
        //   503: aastore        
        //   504: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   507: pop            
        //   508: aload_3        
        //   509: iload           12
        //   511: ifeq            540
        //   514: goto            521
        //   517: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: ifnonnull       539
        //   524: goto            531
        //   527: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: aconst_null    
        //   532: goto            609
        //   535: invokestatic    ac/vulcan/anticheat/Vulcan_Q4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   538: athrow         
        //   539: aload_3        
        //   540: aload           14
        //   542: iload           15
        //   544: aload           6
        //   546: invokevirtual   java/text/ParsePosition.getIndex:()I
        //   549: iload           15
        //   551: isub           
        //   552: lload           8
        //   554: dup2_x1        
        //   555: pop2           
        //   556: iconst_4       
        //   557: anewarray       Ljava/lang/Object;
        //   560: dup_x1         
        //   561: swap           
        //   562: new             Ljava/lang/Integer;
        //   565: dup_x1         
        //   566: swap           
        //   567: invokespecial   java/lang/Integer.<init>:(I)V
        //   570: iconst_3       
        //   571: swap           
        //   572: aastore        
        //   573: dup_x2         
        //   574: dup_x2         
        //   575: pop            
        //   576: new             Ljava/lang/Long;
        //   579: dup_x2         
        //   580: dup_x2         
        //   581: pop            
        //   582: invokespecial   java/lang/Long.<init>:(J)V
        //   585: iconst_2       
        //   586: swap           
        //   587: aastore        
        //   588: dup_x1         
        //   589: swap           
        //   590: new             Ljava/lang/Integer;
        //   593: dup_x1         
        //   594: swap           
        //   595: invokespecial   java/lang/Integer.<init>:(I)V
        //   598: iconst_1       
        //   599: swap           
        //   600: aastore        
        //   601: dup_x1         
        //   602: swap           
        //   603: iconst_0       
        //   604: swap           
        //   605: aastore        
        //   606: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_y:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   609: areturn        
        //   610: aload_0        
        //   611: aload           6
        //   613: iconst_1       
        //   614: anewarray       Ljava/lang/Object;
        //   617: dup_x1         
        //   618: swap           
        //   619: iconst_0       
        //   620: swap           
        //   621: aastore        
        //   622: invokespecial   ac/vulcan/anticheat/Vulcan_Q4.Vulcan_x:([Ljava/lang/Object;)Ljava/text/ParsePosition;
        //   625: pop            
        //   626: iinc            16, 1
        //   629: iload           12
        //   631: ifne            241
        //   634: lload           4
        //   636: lconst_0       
        //   637: lcmp           
        //   638: ifle            250
        //   641: new             Ljava/lang/IllegalArgumentException;
        //   644: dup            
        //   645: new             Ljava/lang/StringBuffer;
        //   648: dup            
        //   649: invokespecial   java/lang/StringBuffer.<init>:()V
        //   652: getstatic       ac/vulcan/anticheat/Vulcan_Q4.b:[Ljava/lang/String;
        //   655: bipush          6
        //   657: aaload         
        //   658: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   661: iload           13
        //   663: invokevirtual   java/lang/StringBuffer.append:(I)Ljava/lang/StringBuffer;
        //   666: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   669: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   672: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  89     99     102    106    Ljava/lang/IllegalArgumentException;
        //  96     116    119    123    Ljava/lang/IllegalArgumentException;
        //  106    128    131    135    Ljava/lang/IllegalArgumentException;
        //  123    164    167    171    Ljava/lang/IllegalArgumentException;
        //  135    174    177    181    Ljava/lang/IllegalArgumentException;
        //  171    185    185    189    Ljava/lang/IllegalArgumentException;
        //  250    260    263    267    Ljava/lang/IllegalArgumentException;
        //  257    293    296    300    Ljava/lang/IllegalArgumentException;
        //  267    303    306    310    Ljava/lang/IllegalArgumentException;
        //  447    467    470    474    Ljava/lang/IllegalArgumentException;
        //  474    514    517    521    Ljava/lang/IllegalArgumentException;
        //  492    524    527    531    Ljava/lang/IllegalArgumentException;
        //  521    535    535    539    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0106:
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
    
    private void Vulcan_l(final Object[] array) {
        this.Vulcan_k(new Object[] { array[0], array[1], new Long(Vulcan_Q4.a ^ (long)array[3] ^ 0x2E4D30855FC2L), null, new Boolean((boolean)array[2]) });
    }
    
    private boolean Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final Collection collection = (Collection)array[1];
        final long n = Vulcan_Q4.a ^ longValue;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Collection collection4 = null;
        Label_0078: {
            Label_0076: {
                Collection collection3 = null;
                Label_0050: {
                    try {
                        final Collection collection2 = collection3 = (collection4 = collection);
                        if (vulcan_U != 0) {
                            break Label_0050;
                        }
                        if (collection2 == null) {
                            return false;
                        }
                    }
                    catch (final IllegalArgumentException ex) {
                        throw a(ex);
                    }
                    collection4 = (collection3 = collection);
                    try {
                        if (vulcan_U != 0) {
                            break Label_0078;
                        }
                        final int n2 = collection3.size();
                        if (n2 == 0) {
                            return false;
                        }
                        break Label_0076;
                    }
                    catch (final IllegalArgumentException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    final int n2 = collection3.size();
                    if (n2 == 0) {
                        return false;
                    }
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            collection4 = collection;
        }
        final Iterator iterator = collection4.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() != null) {
                return true;
            }
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-6023068990195539232L, -1846097523054357054L, null).a(115212181122220L);
        final String[] b2 = new String[8];
        int n = 0;
        final String s;
        final int length = (s = "z.V/A/DA!V/WbK@2O+GbHC%O/]6\rN4\u0002:\\1D[)M$\u0013&z.P/R&LM,GjU-_B!VjV.HB%L>\u0013#Y\u000f0M9Z6D@.\u0002*f.T+_+I\u000f&M8^#Y\u000f!P-F/HA4\u0002#]&HW`C>\u00132B\\)V#\\,\r\u0002\bg(z.V/A/DA!V/WbK@2O+GbHC%O/]6\rN4\u0002:\\1D[)M$\u0013\u0002\bg").length();
        int char1 = 40;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 21);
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
                            case 0 -> 58;
                            case 1 -> 85;
                            case 2 -> 55;
                            case 3 -> 95;
                            case 4 -> 38;
                            case 5 -> 87;
                            default -> 56;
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
        final int length3 = (s3 = "\u001aN6O!O$!A6O7\u0002<:O6O7\u0002>;R+D4\u0002,;\u00002E K9&O,\n\u0002u\u0000").length();
        int char2 = 39;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 117);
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
                            case 0 -> 58;
                            case 1 -> 85;
                            case 2 -> 55;
                            case 3 -> 95;
                            case 4 -> 38;
                            case 5 -> 87;
                            default -> 56;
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
        Vulcan_Y = Vulcan_Q4.b[5];
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
