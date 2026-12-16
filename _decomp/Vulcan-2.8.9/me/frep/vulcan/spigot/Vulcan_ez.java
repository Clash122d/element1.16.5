// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import java.util.Objects;
import java.util.logging.Level;
import java.util.concurrent.Executors;
import java.util.HashMap;
import org.bukkit.Bukkit;
import java.util.concurrent.ExecutorService;
import org.bukkit.plugin.PluginManager;
import java.util.Map;
import java.util.logging.Logger;

public enum Vulcan_ez
{
    public static final Vulcan_ez INSTANCE;
    private VulcanPlugin Vulcan_h;
    private long Vulcan_s;
    private final String Vulcan_c;
    private final String Vulcan_N;
    private final String Vulcan_E;
    private final Logger Vulcan_C;
    private boolean Vulcan_M;
    private boolean Vulcan_Z;
    private boolean Vulcan_d;
    private boolean Vulcan_b;
    private boolean Vulcan_a;
    private boolean Vulcan_i;
    private boolean Vulcan_q;
    private boolean Vulcan_H;
    private boolean Vulcan_o;
    private boolean Vulcan_u;
    private boolean Vulcan_z;
    private final Map Vulcan_F;
    private final Vulcan___ Vulcan_D;
    private final Vulcan__J Vulcan_Q;
    private final PluginManager Vulcan_t;
    private final Vulcan_s3 Vulcan_G;
    private final Vulcan__k Vulcan_B;
    private final Vulcan_Y Vulcan_f;
    private final Vulcan__M Vulcan_Y;
    private final Vulcan_er Vulcan_p;
    private final ExecutorService Vulcan_e;
    private final ExecutorService Vulcan_r;
    private final ExecutorService Vulcan_k;
    private final ExecutorService Vulcan_R;
    private final ExecutorService Vulcan_T;
    private final ExecutorService Vulcan_P;
    private final Map Vulcan_w;
    private int Vulcan_V;
    private int Vulcan_y;
    private int Vulcan_x;
    private final boolean Vulcan_J = true;
    private static boolean Vulcan_U;
    private static final long a;
    private static final String[] b;
    
    private Vulcan_ez(final String name, final int ordinal) {
        this.Vulcan_c = Vulcan_eQ.spigot();
        this.Vulcan_N = Vulcan_eQ.nonce();
        this.Vulcan_E = Vulcan_eQ.resource();
        this.Vulcan_C = Bukkit.getLogger();
        this.Vulcan_F = new HashMap();
        this.Vulcan_D = new Vulcan___();
        this.Vulcan_Q = new Vulcan__J();
        this.Vulcan_t = Bukkit.getServer().getPluginManager();
        this.Vulcan_G = new Vulcan_s3();
        this.Vulcan_B = new Vulcan__k();
        this.Vulcan_f = new Vulcan_Y();
        this.Vulcan_Y = new Vulcan__M();
        this.Vulcan_p = new Vulcan_er();
        this.Vulcan_e = Executors.newSingleThreadExecutor();
        this.Vulcan_r = Executors.newSingleThreadExecutor();
        this.Vulcan_k = Executors.newFixedThreadPool(1);
        this.Vulcan_R = Executors.newFixedThreadPool(1);
        this.Vulcan_T = Executors.newSingleThreadExecutor();
        this.Vulcan_P = Executors.newSingleThreadExecutor();
        this.Vulcan_w = new HashMap();
        this.Vulcan_V = 0;
        this.Vulcan_y = 0;
        this.Vulcan_x = 0;
    }
    
    public void Vulcan_Y(final VulcanPlugin p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          109320861824666
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          91741531672594
        //    13: lxor           
        //    14: lstore          4
        //    16: dup2           
        //    17: ldc2_w          57921986707026
        //    20: lxor           
        //    21: lstore          6
        //    23: dup2           
        //    24: ldc2_w          64820520969813
        //    27: lxor           
        //    28: lstore          8
        //    30: dup2           
        //    31: ldc2_w          8476480690622
        //    34: lxor           
        //    35: lstore          10
        //    37: dup2           
        //    38: ldc2_w          13831565423608
        //    41: lxor           
        //    42: lstore          12
        //    44: dup2           
        //    45: ldc2_w          63228527421358
        //    48: lxor           
        //    49: lstore          14
        //    51: dup2           
        //    52: ldc2_w          40368994004073
        //    55: lxor           
        //    56: dup2           
        //    57: bipush          32
        //    59: lushr          
        //    60: l2i            
        //    61: istore          16
        //    63: dup2           
        //    64: bipush          32
        //    66: lshl           
        //    67: bipush          32
        //    69: lushr          
        //    70: lstore          17
        //    72: pop2           
        //    73: pop2           
        //    74: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.Vulcan_T:()Z
        //    77: aload_0        
        //    78: aload_1        
        //    79: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_h:Lme/frep/vulcan/spigot/VulcanPlugin;
        //    82: istore          19
        //    84: iload           19
        //    86: ifne            297
        //    89: getstatic       me/frep/vulcan/spigot/Vulcan_ez.Vulcan__:Z
        //    92: ifne            143
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_1        
        //   103: iload           19
        //   105: ifne            316
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: ifnonnull       143
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: new             Ljava/lang/AssertionError;
        //   128: dup            
        //   129: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   132: bipush          18
        //   134: aaload         
        //   135: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   138: athrow         
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: aload_0        
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   147: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.saveDefaultConfig:()V
        //   150: lload           10
        //   152: iconst_1       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x2         
        //   157: dup_x2         
        //   158: pop            
        //   159: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   162: iconst_0       
        //   163: swap           
        //   164: aastore        
        //   165: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_l:([Ljava/lang/Object;)V
        //   168: lload           14
        //   170: iconst_1       
        //   171: anewarray       Ljava/lang/Object;
        //   174: dup_x2         
        //   175: dup_x2         
        //   176: pop            
        //   177: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   180: iconst_0       
        //   181: swap           
        //   182: aastore        
        //   183: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_m:([Ljava/lang/Object;)V
        //   186: lload           6
        //   188: iconst_1       
        //   189: anewarray       Ljava/lang/Object;
        //   192: dup_x2         
        //   193: dup_x2         
        //   194: pop            
        //   195: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   198: iconst_0       
        //   199: swap           
        //   200: aastore        
        //   201: invokestatic    me/frep/vulcan/spigot/Vulcan_ef.Vulcan_H:([Ljava/lang/Object;)V
        //   204: lload           4
        //   206: iconst_1       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x2         
        //   211: dup_x2         
        //   212: pop            
        //   213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   216: iconst_0       
        //   217: swap           
        //   218: aastore        
        //   219: invokestatic    me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_h:([Ljava/lang/Object;)V
        //   222: aload_0        
        //   223: new             Ljava/lang/StringBuilder;
        //   226: dup            
        //   227: invokespecial   java/lang/StringBuilder.<init>:()V
        //   230: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   233: astore          22
        //   235: aload           22
        //   237: bipush          23
        //   239: aaload         
        //   240: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   243: iconst_0       
        //   244: anewarray       Ljava/lang/Object;
        //   247: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_f:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   250: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.toString:()Ljava/lang/String;
        //   253: ldc_w           "_"
        //   256: ldc_w           "."
        //   259: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   262: ldc_w           "v"
        //   265: ldc_w           ""
        //   268: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   271: ldc_w           "."
        //   274: ldc_w           ""
        //   277: invokevirtual   java/lang/String.replaceFirst:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   280: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   283: aload           22
        //   285: bipush          41
        //   287: aaload         
        //   288: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   291: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   294: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   297: aload_0        
        //   298: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   301: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   304: astore          22
        //   306: aload           22
        //   308: bipush          38
        //   310: aaload         
        //   311: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   316: iload           19
        //   318: ifne            372
        //   321: ifnull          353
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: aload_0        
        //   332: iconst_1       
        //   333: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_M:Z
        //   336: aload_0        
        //   337: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   340: bipush          39
        //   342: aaload         
        //   343: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: aload_0        
        //   354: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   360: astore          22
        //   362: aload           22
        //   364: bipush          28
        //   366: aaload         
        //   367: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   372: iload           19
        //   374: ifne            428
        //   377: ifnull          409
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: aload_0        
        //   388: iconst_1       
        //   389: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_Z:Z
        //   392: aload_0        
        //   393: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   396: bipush          27
        //   398: aaload         
        //   399: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: aload_0        
        //   410: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   413: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   416: astore          22
        //   418: aload           22
        //   420: bipush          20
        //   422: aaload         
        //   423: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   428: iload           19
        //   430: ifne            484
        //   433: ifnull          465
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: aload_0        
        //   444: iconst_1       
        //   445: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_b:Z
        //   448: aload_0        
        //   449: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   452: bipush          26
        //   454: aaload         
        //   455: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: aload_0        
        //   466: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   469: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   472: astore          22
        //   474: aload           22
        //   476: bipush          14
        //   478: aaload         
        //   479: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   484: iload           19
        //   486: ifne            530
        //   489: ifnull          511
        //   492: goto            499
        //   495: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   498: athrow         
        //   499: aload_0        
        //   500: iconst_1       
        //   501: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_a:Z
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: aload_0        
        //   512: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   515: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   518: astore          22
        //   520: aload           22
        //   522: bipush          24
        //   524: aaload         
        //   525: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   530: iload           19
        //   532: ifne            586
        //   535: ifnull          567
        //   538: goto            545
        //   541: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   544: athrow         
        //   545: aload_0        
        //   546: iconst_1       
        //   547: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_i:Z
        //   550: aload_0        
        //   551: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   554: bipush          33
        //   556: aaload         
        //   557: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: aload_0        
        //   568: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   571: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   574: astore          22
        //   576: aload           22
        //   578: bipush          37
        //   580: aaload         
        //   581: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   586: iload           19
        //   588: ifne            681
        //   591: ifnull          655
        //   594: goto            601
        //   597: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   600: athrow         
        //   601: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   604: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   607: astore          22
        //   609: aload           22
        //   611: bipush          40
        //   613: aaload         
        //   614: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   619: astore          21
        //   621: aload_0        
        //   622: aload           21
        //   624: invokeinterface org/bukkit/plugin/Plugin.getDescription:()Lorg/bukkit/plugin/PluginDescriptionFile;
        //   629: invokevirtual   org/bukkit/plugin/PluginDescriptionFile.getVersion:()Ljava/lang/String;
        //   632: ldc_w           "5"
        //   635: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   638: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_z:Z
        //   641: aload_0        
        //   642: iconst_1       
        //   643: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_q:Z
        //   646: aload_0        
        //   647: aload           22
        //   649: bipush          16
        //   651: aaload         
        //   652: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   655: aload_0        
        //   656: iload           19
        //   658: ifne            734
        //   661: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   664: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   667: iconst_5       
        //   668: aaload         
        //   669: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   674: goto            681
        //   677: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   680: athrow         
        //   681: ifnonnull       721
        //   684: aload_0        
        //   685: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   688: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   691: bipush          42
        //   693: aaload         
        //   694: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   699: iload           19
        //   701: ifne            773
        //   704: goto            711
        //   707: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   710: athrow         
        //   711: ifnull          746
        //   714: goto            721
        //   717: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   720: athrow         
        //   721: aload_0        
        //   722: iconst_1       
        //   723: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:Z
        //   726: aload_0        
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   737: astore          22
        //   739: aload           22
        //   741: iconst_3       
        //   742: aaload         
        //   743: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   746: aload_0        
        //   747: iload           19
        //   749: ifne            957
        //   752: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //   755: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   758: bipush          15
        //   760: aaload         
        //   761: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //   766: goto            773
        //   769: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   772: athrow         
        //   773: ifnull          798
        //   776: aload_0        
        //   777: iconst_1       
        //   778: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_o:Z
        //   781: aload_0        
        //   782: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   785: bipush          34
        //   787: aaload         
        //   788: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   791: goto            798
        //   794: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   797: athrow         
        //   798: aload_0        
        //   799: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   802: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   805: astore          22
        //   807: aload           22
        //   809: iconst_2       
        //   810: aaload         
        //   811: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   814: new             Lme/frep/vulcan/spigot/Vulcan_S;
        //   817: dup            
        //   818: invokespecial   me/frep/vulcan/spigot/Vulcan_S.<init>:()V
        //   821: invokevirtual   org/bukkit/command/PluginCommand.setExecutor:(Lorg/bukkit/command/CommandExecutor;)V
        //   824: aload_0        
        //   825: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   828: aload           22
        //   830: bipush          35
        //   832: aaload         
        //   833: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   836: new             Lme/frep/vulcan/spigot/Vulcan_x;
        //   839: dup            
        //   840: invokespecial   me/frep/vulcan/spigot/Vulcan_x.<init>:()V
        //   843: invokevirtual   org/bukkit/command/PluginCommand.setExecutor:(Lorg/bukkit/command/CommandExecutor;)V
        //   846: aload_0        
        //   847: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   850: aload           22
        //   852: bipush          29
        //   854: aaload         
        //   855: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   858: new             Lme/frep/vulcan/spigot/Vulcan_C;
        //   861: dup            
        //   862: invokespecial   me/frep/vulcan/spigot/Vulcan_C.<init>:()V
        //   865: invokevirtual   org/bukkit/command/PluginCommand.setExecutor:(Lorg/bukkit/command/CommandExecutor;)V
        //   868: aload_0        
        //   869: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   872: aload           22
        //   874: bipush          25
        //   876: aaload         
        //   877: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   880: new             Lme/frep/vulcan/spigot/Vulcan_n;
        //   883: dup            
        //   884: invokespecial   me/frep/vulcan/spigot/Vulcan_n.<init>:()V
        //   887: invokevirtual   org/bukkit/command/PluginCommand.setExecutor:(Lorg/bukkit/command/CommandExecutor;)V
        //   890: aload_0        
        //   891: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   894: aload           22
        //   896: bipush          11
        //   898: aaload         
        //   899: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   902: new             Lme/frep/vulcan/spigot/Vulcan_Z;
        //   905: dup            
        //   906: invokespecial   me/frep/vulcan/spigot/Vulcan_Z.<init>:()V
        //   909: invokevirtual   org/bukkit/command/PluginCommand.setTabCompleter:(Lorg/bukkit/command/TabCompleter;)V
        //   912: aload_0        
        //   913: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   916: aload           22
        //   918: bipush          12
        //   920: aaload         
        //   921: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   924: new             Lme/frep/vulcan/spigot/Vulcan_P;
        //   927: dup            
        //   928: invokespecial   me/frep/vulcan/spigot/Vulcan_P.<init>:()V
        //   931: invokevirtual   org/bukkit/command/PluginCommand.setExecutor:(Lorg/bukkit/command/CommandExecutor;)V
        //   934: aload_0        
        //   935: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   938: aload           22
        //   940: bipush          31
        //   942: aaload         
        //   943: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getCommand:(Ljava/lang/String;)Lorg/bukkit/command/PluginCommand;
        //   946: new             Lme/frep/vulcan/spigot/Vulcan_w;
        //   949: dup            
        //   950: invokespecial   me/frep/vulcan/spigot/Vulcan_w.<init>:()V
        //   953: invokevirtual   org/bukkit/command/PluginCommand.setExecutor:(Lorg/bukkit/command/CommandExecutor;)V
        //   956: aload_0        
        //   957: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   960: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getServer:()Lorg/bukkit/Server;
        //   963: invokeinterface org/bukkit/Server.getMessenger:()Lorg/bukkit/plugin/messaging/Messenger;
        //   968: aload_1        
        //   969: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //   972: iconst_0       
        //   973: aaload         
        //   974: invokeinterface org/bukkit/plugin/messaging/Messenger.registerOutgoingPluginChannel:(Lorg/bukkit/plugin/Plugin;Ljava/lang/String;)V
        //   979: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mp:Z
        //   982: iload           19
        //   984: ifne            1109
        //   987: ifeq            1052
        //   990: goto            997
        //   993: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   996: athrow         
        //   997: iconst_0       
        //   998: anewarray       Ljava/lang/Object;
        //  1001: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan__:([Ljava/lang/Object;)Z
        //  1004: iload           19
        //  1006: ifne            1109
        //  1009: goto            1016
        //  1012: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1015: athrow         
        //  1016: ifeq            1052
        //  1019: goto            1026
        //  1022: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1025: athrow         
        //  1026: new             Lme/frep/vulcan/spigot/bukkit/Metrics;
        //  1029: dup            
        //  1030: aload_1        
        //  1031: sipush          10297
        //  1034: invokespecial   me/frep/vulcan/spigot/bukkit/Metrics.<init>:(Lorg/bukkit/plugin/Plugin;I)V
        //  1037: astore          21
        //  1039: aload_0        
        //  1040: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1043: astore          22
        //  1045: aload           22
        //  1047: iconst_1       
        //  1048: aaload         
        //  1049: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1052: aload_0        
        //  1053: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_D:Lme/frep/vulcan/spigot/Vulcan___;
        //  1056: iload           16
        //  1058: lload           17
        //  1060: iconst_2       
        //  1061: anewarray       Ljava/lang/Object;
        //  1064: dup_x2         
        //  1065: dup_x2         
        //  1066: pop            
        //  1067: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1070: iconst_1       
        //  1071: swap           
        //  1072: aastore        
        //  1073: dup_x1         
        //  1074: swap           
        //  1075: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1078: iconst_0       
        //  1079: swap           
        //  1080: aastore        
        //  1081: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_o:([Ljava/lang/Object;)V
        //  1084: aload_0        
        //  1085: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_Q:Lme/frep/vulcan/spigot/Vulcan__J;
        //  1088: lload           12
        //  1090: iconst_1       
        //  1091: anewarray       Ljava/lang/Object;
        //  1094: dup_x2         
        //  1095: dup_x2         
        //  1096: pop            
        //  1097: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1100: iconst_0       
        //  1101: swap           
        //  1102: aastore        
        //  1103: invokevirtual   me/frep/vulcan/spigot/Vulcan__J.Vulcan_P:([Ljava/lang/Object;)V
        //  1106: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_i4:Z
        //  1109: iload           19
        //  1111: ifne            1284
        //  1114: ifeq            1239
        //  1117: goto            1124
        //  1120: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1123: athrow         
        //  1124: iconst_0       
        //  1125: anewarray       Ljava/lang/Object;
        //  1128: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1131: ifeq            1212
        //  1134: goto            1141
        //  1137: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1140: athrow         
        //  1141: invokestatic    org/bukkit/Bukkit.getMessenger:()Lorg/bukkit/plugin/messaging/Messenger;
        //  1144: aload_1        
        //  1145: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1148: bipush          9
        //  1150: aaload         
        //  1151: new             Lme/frep/vulcan/spigot/Vulcan_s0;
        //  1154: dup            
        //  1155: invokespecial   me/frep/vulcan/spigot/Vulcan_s0.<init>:()V
        //  1158: invokeinterface org/bukkit/plugin/messaging/Messenger.registerIncomingPluginChannel:(Lorg/bukkit/plugin/Plugin;Ljava/lang/String;Lorg/bukkit/plugin/messaging/PluginMessageListener;)Lorg/bukkit/plugin/messaging/PluginMessageListenerRegistration;
        //  1163: pop            
        //  1164: invokestatic    org/bukkit/Bukkit.getMessenger:()Lorg/bukkit/plugin/messaging/Messenger;
        //  1167: aload_1        
        //  1168: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1171: bipush          8
        //  1173: aaload         
        //  1174: new             Lme/frep/vulcan/spigot/Vulcan_s0;
        //  1177: dup            
        //  1178: invokespecial   me/frep/vulcan/spigot/Vulcan_s0.<init>:()V
        //  1181: invokeinterface org/bukkit/plugin/messaging/Messenger.registerIncomingPluginChannel:(Lorg/bukkit/plugin/Plugin;Ljava/lang/String;Lorg/bukkit/plugin/messaging/PluginMessageListener;)Lorg/bukkit/plugin/messaging/PluginMessageListenerRegistration;
        //  1186: pop            
        //  1187: iload           19
        //  1189: ifeq            1239
        //  1192: goto            1199
        //  1195: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1198: athrow         
        //  1199: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //  1202: istore          20
        //  1204: iinc            20, 1
        //  1207: iload           20
        //  1209: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //  1212: invokestatic    org/bukkit/Bukkit.getMessenger:()Lorg/bukkit/plugin/messaging/Messenger;
        //  1215: aload_1        
        //  1216: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1219: astore          22
        //  1221: aload           22
        //  1223: bipush          36
        //  1225: aaload         
        //  1226: new             Lme/frep/vulcan/spigot/Vulcan_s0;
        //  1229: dup            
        //  1230: invokespecial   me/frep/vulcan/spigot/Vulcan_s0.<init>:()V
        //  1233: invokeinterface org/bukkit/plugin/messaging/Messenger.registerIncomingPluginChannel:(Lorg/bukkit/plugin/Plugin;Ljava/lang/String;Lorg/bukkit/plugin/messaging/PluginMessageListener;)Lorg/bukkit/plugin/messaging/PluginMessageListenerRegistration;
        //  1238: pop            
        //  1239: aload_0        
        //  1240: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1243: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_s:J
        //  1246: aload_0        
        //  1247: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1250: new             Lme/frep/vulcan/spigot/Vulcan__g;
        //  1253: dup            
        //  1254: invokespecial   me/frep/vulcan/spigot/Vulcan__g.<init>:()V
        //  1257: aload_1        
        //  1258: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1263: aload_0        
        //  1264: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1267: new             Lme/frep/vulcan/spigot/Vulcan_Q2;
        //  1270: dup            
        //  1271: invokespecial   me/frep/vulcan/spigot/Vulcan_Q2.<init>:()V
        //  1274: aload_1        
        //  1275: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1280: aload_0        
        //  1281: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_b:Z
        //  1284: iload           19
        //  1286: ifne            1362
        //  1289: ifeq            1358
        //  1292: goto            1299
        //  1295: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1298: athrow         
        //  1299: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yI:Z
        //  1302: iload           19
        //  1304: ifne            1362
        //  1307: goto            1314
        //  1310: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1313: athrow         
        //  1314: ifeq            1358
        //  1317: goto            1324
        //  1320: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1323: athrow         
        //  1324: aload_0        
        //  1325: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1328: new             Lme/frep/vulcan/spigot/Vulcan_sU;
        //  1331: dup            
        //  1332: invokespecial   me/frep/vulcan/spigot/Vulcan_sU.<init>:()V
        //  1335: aload_1        
        //  1336: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1341: aload_0        
        //  1342: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1345: bipush          22
        //  1347: aaload         
        //  1348: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1351: goto            1358
        //  1354: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1357: athrow         
        //  1358: aload_0        
        //  1359: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_a:Z
        //  1362: iload           19
        //  1364: ifne            1415
        //  1367: ifeq            1411
        //  1370: goto            1377
        //  1373: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1376: athrow         
        //  1377: aload_0        
        //  1378: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1381: new             Lme/frep/vulcan/spigot/Vulcan_QT;
        //  1384: dup            
        //  1385: invokespecial   me/frep/vulcan/spigot/Vulcan_QT.<init>:()V
        //  1388: aload_1        
        //  1389: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1394: aload_0        
        //  1395: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1398: bipush          32
        //  1400: aaload         
        //  1401: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1404: goto            1411
        //  1407: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1410: athrow         
        //  1411: aload_0        
        //  1412: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_q:Z
        //  1415: iload           19
        //  1417: ifne            1493
        //  1420: ifeq            1489
        //  1423: goto            1430
        //  1426: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1429: athrow         
        //  1430: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_S:Z
        //  1433: iload           19
        //  1435: ifne            1493
        //  1438: goto            1445
        //  1441: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1444: athrow         
        //  1445: ifeq            1489
        //  1448: goto            1455
        //  1451: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1454: athrow         
        //  1455: aload_0        
        //  1456: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1459: new             Lme/frep/vulcan/spigot/Vulcan_X;
        //  1462: dup            
        //  1463: invokespecial   me/frep/vulcan/spigot/Vulcan_X.<init>:()V
        //  1466: aload_1        
        //  1467: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1472: aload_0        
        //  1473: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1476: bipush          17
        //  1478: aaload         
        //  1479: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1482: goto            1489
        //  1485: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1488: athrow         
        //  1489: aload_0        
        //  1490: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:Z
        //  1493: iload           19
        //  1495: ifne            1571
        //  1498: ifeq            1567
        //  1501: goto            1508
        //  1504: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1507: athrow         
        //  1508: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:Z
        //  1511: iload           19
        //  1513: ifne            1571
        //  1516: goto            1523
        //  1519: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1522: athrow         
        //  1523: ifeq            1567
        //  1526: goto            1533
        //  1529: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1532: athrow         
        //  1533: aload_0        
        //  1534: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1537: new             Lme/frep/vulcan/spigot/Vulcan_Q_;
        //  1540: dup            
        //  1541: invokespecial   me/frep/vulcan/spigot/Vulcan_Q_.<init>:()V
        //  1544: aload_1        
        //  1545: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1550: aload_0        
        //  1551: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1554: bipush          13
        //  1556: aaload         
        //  1557: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1560: goto            1567
        //  1563: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1566: athrow         
        //  1567: aload_0        
        //  1568: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_o:Z
        //  1571: iload           19
        //  1573: ifne            1652
        //  1576: ifeq            1645
        //  1579: goto            1586
        //  1582: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1585: athrow         
        //  1586: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_io:Z
        //  1589: iload           19
        //  1591: ifne            1652
        //  1594: goto            1601
        //  1597: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1600: athrow         
        //  1601: ifeq            1645
        //  1604: goto            1611
        //  1607: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1610: athrow         
        //  1611: aload_0        
        //  1612: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_t:Lorg/bukkit/plugin/PluginManager;
        //  1615: new             Lme/frep/vulcan/spigot/Vulcan__h;
        //  1618: dup            
        //  1619: invokespecial   me/frep/vulcan/spigot/Vulcan__h.<init>:()V
        //  1622: aload_1        
        //  1623: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1628: aload_0        
        //  1629: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1632: bipush          21
        //  1634: aaload         
        //  1635: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1638: goto            1645
        //  1641: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1644: athrow         
        //  1645: iconst_0       
        //  1646: anewarray       Ljava/lang/Object;
        //  1649: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_C:([Ljava/lang/Object;)Z
        //  1652: iload           19
        //  1654: ifne            1697
        //  1657: ifeq            1690
        //  1660: goto            1667
        //  1663: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1666: athrow         
        //  1667: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //  1670: new             Lme/frep/vulcan/spigot/Vulcan__Q;
        //  1673: dup            
        //  1674: invokespecial   me/frep/vulcan/spigot/Vulcan__Q.<init>:()V
        //  1677: aload_1        
        //  1678: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1683: goto            1690
        //  1686: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1689: athrow         
        //  1690: iconst_0       
        //  1691: anewarray       Ljava/lang/Object;
        //  1694: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1697: ifeq            1723
        //  1700: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //  1703: new             Lme/frep/vulcan/spigot/Vulcan_QJ;
        //  1706: dup            
        //  1707: invokespecial   me/frep/vulcan/spigot/Vulcan_QJ.<init>:()V
        //  1710: aload_1        
        //  1711: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
        //  1716: goto            1723
        //  1719: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1722: athrow         
        //  1723: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1726: bipush          43
        //  1728: aaload         
        //  1729: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1732: bipush          10
        //  1734: aaload         
        //  1735: invokestatic    java/lang/System.setProperty:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1738: pop            
        //  1739: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //  1742: new             Lme/frep/vulcan/spigot/Vulcan_sa;
        //  1745: dup            
        //  1746: getstatic       io/github/repooper/packetevents/event/priority/PacketEventPriority.LOWEST:Lio/github/repooper/packetevents/event/priority/PacketEventPriority;
        //  1749: invokespecial   me/frep/vulcan/spigot/Vulcan_sa.<init>:(Lio/github/repooper/packetevents/event/priority/PacketEventPriority;)V
        //  1752: lload           8
        //  1754: dup2_x1        
        //  1755: pop2           
        //  1756: iconst_2       
        //  1757: anewarray       Ljava/lang/Object;
        //  1760: dup_x1         
        //  1761: swap           
        //  1762: iconst_1       
        //  1763: swap           
        //  1764: aastore        
        //  1765: dup_x2         
        //  1766: dup_x2         
        //  1767: pop            
        //  1768: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1771: iconst_0       
        //  1772: swap           
        //  1773: aastore        
        //  1774: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/event/manager/EventManager;
        //  1777: pop            
        //  1778: aload_0        
        //  1779: iload           19
        //  1781: ifne            1831
        //  1784: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_P:()Lorg/bukkit/plugin/PluginManager;
        //  1787: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1790: iconst_4       
        //  1791: aaload         
        //  1792: invokeinterface org/bukkit/plugin/PluginManager.getPlugin:(Ljava/lang/String;)Lorg/bukkit/plugin/Plugin;
        //  1797: ifnull          1840
        //  1800: goto            1807
        //  1803: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1806: athrow         
        //  1807: aload_0        
        //  1808: iconst_1       
        //  1809: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:Z
        //  1812: new             Lme/frep/vulcan/spigot/Vulcan__x;
        //  1815: dup            
        //  1816: invokespecial   me/frep/vulcan/spigot/Vulcan__x.<init>:()V
        //  1819: invokevirtual   me/frep/vulcan/spigot/Vulcan__x.register:()Z
        //  1822: pop            
        //  1823: aload_0        
        //  1824: goto            1831
        //  1827: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1830: athrow         
        //  1831: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //  1834: bipush          30
        //  1836: aaload         
        //  1837: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //  1840: return         
        //    StackMapTable: 00 7A FF 00 62 00 0C 07 00 02 07 00 E4 04 04 04 04 04 04 04 01 04 01 00 01 07 00 C9 03 48 07 00 C9 43 07 00 E4 45 07 00 C9 03 4D 07 00 C9 03 FB 00 99 52 07 01 39 4A 07 00 C9 03 51 07 00 C9 03 52 07 01 39 4A 07 00 C9 03 51 07 00 C9 03 52 07 01 39 4A 07 00 C9 03 51 07 00 C9 03 52 07 01 39 4A 07 00 C9 03 47 07 00 C9 03 52 07 01 39 4A 07 00 C9 03 51 07 00 C9 03 52 07 01 39 4A 07 00 C9 03 35 55 07 00 C9 43 07 01 39 59 07 00 C9 43 07 01 39 45 07 00 C9 03 48 07 00 C9 43 07 00 02 0B 56 07 00 C9 43 07 01 39 54 07 00 C9 03 F7 00 9E 07 00 02 63 07 00 C9 03 4E 07 00 C9 43 01 45 07 00 C9 03 19 78 01 4A 07 00 C9 03 4C 07 00 C9 03 75 07 00 C9 03 0C 1A 6C 01 4A 07 00 C9 03 4A 07 00 C9 43 01 45 07 00 C9 03 5D 07 00 C9 03 43 01 4A 07 00 C9 03 5D 07 00 C9 03 43 01 4A 07 00 C9 03 4A 07 00 C9 43 01 45 07 00 C9 03 5D 07 00 C9 03 43 01 4A 07 00 C9 03 4A 07 00 C9 43 01 45 07 00 C9 03 5D 07 00 C9 03 43 01 4A 07 00 C9 03 4A 07 00 C9 43 01 45 07 00 C9 03 5D 07 00 C9 03 46 01 4A 07 00 C9 03 52 07 00 C9 03 46 01 55 07 00 C9 03 F7 00 4F 07 00 C9 03 53 07 00 C9 43 07 00 02 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  84     95     98     102    Ljava/lang/RuntimeException;
        //  89     108    111    115    Ljava/lang/RuntimeException;
        //  102    118    121    125    Ljava/lang/RuntimeException;
        //  115    139    139    143    Ljava/lang/RuntimeException;
        //  316    324    327    331    Ljava/lang/RuntimeException;
        //  321    346    349    353    Ljava/lang/RuntimeException;
        //  372    380    383    387    Ljava/lang/RuntimeException;
        //  377    402    405    409    Ljava/lang/RuntimeException;
        //  428    436    439    443    Ljava/lang/RuntimeException;
        //  433    458    461    465    Ljava/lang/RuntimeException;
        //  484    492    495    499    Ljava/lang/RuntimeException;
        //  489    504    507    511    Ljava/lang/RuntimeException;
        //  530    538    541    545    Ljava/lang/RuntimeException;
        //  535    560    563    567    Ljava/lang/RuntimeException;
        //  586    594    597    601    Ljava/lang/RuntimeException;
        //  655    674    677    681    Ljava/lang/RuntimeException;
        //  681    704    707    711    Ljava/lang/RuntimeException;
        //  684    714    717    721    Ljava/lang/RuntimeException;
        //  711    727    730    734    Ljava/lang/RuntimeException;
        //  746    766    769    773    Ljava/lang/RuntimeException;
        //  773    791    794    798    Ljava/lang/RuntimeException;
        //  957    990    993    997    Ljava/lang/RuntimeException;
        //  987    1009   1012   1016   Ljava/lang/RuntimeException;
        //  997    1019   1022   1026   Ljava/lang/RuntimeException;
        //  1109   1117   1120   1124   Ljava/lang/RuntimeException;
        //  1114   1134   1137   1141   Ljava/lang/RuntimeException;
        //  1124   1192   1195   1199   Ljava/lang/RuntimeException;
        //  1284   1292   1295   1299   Ljava/lang/RuntimeException;
        //  1289   1307   1310   1314   Ljava/lang/RuntimeException;
        //  1299   1317   1320   1324   Ljava/lang/RuntimeException;
        //  1314   1351   1354   1358   Ljava/lang/RuntimeException;
        //  1362   1370   1373   1377   Ljava/lang/RuntimeException;
        //  1367   1404   1407   1411   Ljava/lang/RuntimeException;
        //  1415   1423   1426   1430   Ljava/lang/RuntimeException;
        //  1420   1438   1441   1445   Ljava/lang/RuntimeException;
        //  1430   1448   1451   1455   Ljava/lang/RuntimeException;
        //  1445   1482   1485   1489   Ljava/lang/RuntimeException;
        //  1493   1501   1504   1508   Ljava/lang/RuntimeException;
        //  1498   1516   1519   1523   Ljava/lang/RuntimeException;
        //  1508   1526   1529   1533   Ljava/lang/RuntimeException;
        //  1523   1560   1563   1567   Ljava/lang/RuntimeException;
        //  1571   1579   1582   1586   Ljava/lang/RuntimeException;
        //  1576   1594   1597   1601   Ljava/lang/RuntimeException;
        //  1586   1604   1607   1611   Ljava/lang/RuntimeException;
        //  1601   1638   1641   1645   Ljava/lang/RuntimeException;
        //  1652   1660   1663   1667   Ljava/lang/RuntimeException;
        //  1657   1683   1686   1690   Ljava/lang/RuntimeException;
        //  1697   1716   1719   1723   Ljava/lang/RuntimeException;
        //  1723   1800   1803   1807   Ljava/lang/RuntimeException;
        //  1784   1824   1827   1831   Ljava/lang/RuntimeException;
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
    
    public void Vulcan_t(final VulcanPlugin p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          19003551746047
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          19441363633412
        //    13: lxor           
        //    14: lstore          4
        //    16: dup2           
        //    17: ldc2_w          26094165729850
        //    20: lxor           
        //    21: lstore          6
        //    23: pop2           
        //    24: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.Vulcan_g:()Z
        //    27: aload_0        
        //    28: aload_1        
        //    29: putfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_h:Lme/frep/vulcan/spigot/VulcanPlugin;
        //    32: istore          8
        //    34: iload           8
        //    36: ifeq            174
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_ez.Vulcan__:Z
        //    42: ifne            81
        //    45: goto            52
        //    48: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_1        
        //    53: ifnonnull       81
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: new             Ljava/lang/AssertionError;
        //    66: dup            
        //    67: getstatic       me/frep/vulcan/spigot/Vulcan_ez.b:[Ljava/lang/String;
        //    70: bipush          19
        //    72: aaload         
        //    73: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    76: athrow         
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_D:Lme/frep/vulcan/spigot/Vulcan___;
        //    85: lload           4
        //    87: iconst_1       
        //    88: anewarray       Ljava/lang/Object;
        //    91: dup_x2         
        //    92: dup_x2         
        //    93: pop            
        //    94: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_g:([Ljava/lang/Object;)V
        //   103: aload_0        
        //   104: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_Q:Lme/frep/vulcan/spigot/Vulcan__J;
        //   107: lload           6
        //   109: iconst_1       
        //   110: anewarray       Ljava/lang/Object;
        //   113: dup_x2         
        //   114: dup_x2         
        //   115: pop            
        //   116: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokevirtual   me/frep/vulcan/spigot/Vulcan__J.Vulcan_h:([Ljava/lang/Object;)V
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_e:Ljava/util/concurrent/ExecutorService;
        //   129: invokeinterface java/util/concurrent/ExecutorService.shutdownNow:()Ljava/util/List;
        //   134: pop            
        //   135: aload_0        
        //   136: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_k:Ljava/util/concurrent/ExecutorService;
        //   139: invokeinterface java/util/concurrent/ExecutorService.shutdownNow:()Ljava/util/List;
        //   144: pop            
        //   145: aload_0        
        //   146: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_T:Ljava/util/concurrent/ExecutorService;
        //   149: invokeinterface java/util/concurrent/ExecutorService.shutdownNow:()Ljava/util/List;
        //   154: pop            
        //   155: aload_0        
        //   156: getfield        me/frep/vulcan/spigot/Vulcan_ez.Vulcan_r:Ljava/util/concurrent/ExecutorService;
        //   159: invokeinterface java/util/concurrent/ExecutorService.shutdownNow:()Ljava/util/List;
        //   164: pop            
        //   165: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   168: aload_1        
        //   169: invokeinterface org/bukkit/scheduler/BukkitScheduler.cancelTasks:(Lorg/bukkit/plugin/Plugin;)V
        //   174: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   177: ifeq            204
        //   180: iload           8
        //   182: ifeq            200
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: iconst_0       
        //   193: goto            201
        //   196: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iconst_1       
        //   201: invokestatic    me/frep/vulcan/spigot/Vulcan_ez.Vulcan_x:(Z)V
        //   204: return         
        //    StackMapTable: 00 0D FF 00 30 00 06 07 00 02 07 00 E4 04 04 04 01 00 01 07 00 C9 03 46 07 00 C9 03 4D 07 00 C9 03 FB 00 5C 4D 07 00 C9 03 43 07 00 C9 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     45     48     52     Ljava/lang/RuntimeException;
        //  39     56     59     63     Ljava/lang/RuntimeException;
        //  52     77     77     81     Ljava/lang/RuntimeException;
        //  174    185    188    192    Ljava/lang/RuntimeException;
        //  180    196    196    200    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0052:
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
    
    public void Vulcan_n() {
        final long n = Vulcan_ez.a ^ 0x533B1BCC6BF1L;
        final long l = n ^ 0x7B47F9FC2D76L;
        final long i = n ^ 0x7A6746C7E964L;
        final long j = n ^ 0x602EF14F130BL;
        final long k = n ^ 0x9D7AD047AC5L;
        Vulcan__j.Vulcan_O(new Object[] { i });
        Vulcan__j.Vulcan_m(new Object[] { k });
        Vulcan_ex.Vulcan_m(new Object[] { j });
        Vulcan_ex.Vulcan_a(new Object[] { l });
        Vulcan_ez.INSTANCE.Vulcan_p().reloadConfig();
    }
    
    public void Vulcan_d(final String str) {
        Bukkit.getLogger().log(Level.INFO, Vulcan_ez.b[6] + str);
    }
    
    public long Vulcan__() {
        return this.Vulcan_s;
    }
    
    public String Vulcan_O() {
        return this.Vulcan_c;
    }
    
    public String Vulcan_P() {
        return this.Vulcan_N;
    }
    
    public String Vulcan_V() {
        return this.Vulcan_E;
    }
    
    public Logger Vulcan_F() {
        return this.Vulcan_C;
    }
    
    public boolean Vulcan_w() {
        return this.Vulcan_M;
    }
    
    public boolean Vulcan_N() {
        return this.Vulcan_Z;
    }
    
    public boolean Vulcan_S() {
        return this.Vulcan_d;
    }
    
    public boolean Vulcan_i() {
        return this.Vulcan_b;
    }
    
    public boolean Vulcan_k() {
        return this.Vulcan_a;
    }
    
    public boolean Vulcan_J() {
        return this.Vulcan_i;
    }
    
    public boolean Vulcan_M() {
        return this.Vulcan_q;
    }
    
    public boolean Vulcan_X() {
        return this.Vulcan_H;
    }
    
    public boolean Vulcan_P() {
        return this.Vulcan_o;
    }
    
    public boolean Vulcan_x() {
        return this.Vulcan_u;
    }
    
    public boolean Vulcan_D() {
        return this.Vulcan_z;
    }
    
    public Map Vulcan_h() {
        return this.Vulcan_F;
    }
    
    public Vulcan___ Vulcan_H() {
        return this.Vulcan_D;
    }
    
    public Vulcan__J Vulcan_b() {
        return this.Vulcan_Q;
    }
    
    public PluginManager Vulcan_P() {
        return this.Vulcan_t;
    }
    
    public Vulcan_s3 Vulcan_C() {
        return this.Vulcan_G;
    }
    
    public Vulcan__k Vulcan_V() {
        return this.Vulcan_B;
    }
    
    public Vulcan_Y Vulcan_J() {
        return this.Vulcan_f;
    }
    
    public Vulcan__M Vulcan_L() {
        return this.Vulcan_Y;
    }
    
    public Vulcan_er Vulcan_E() {
        return this.Vulcan_p;
    }
    
    public ExecutorService Vulcan_S() {
        return this.Vulcan_e;
    }
    
    public ExecutorService Vulcan_U() {
        return this.Vulcan_r;
    }
    
    public ExecutorService Vulcan_p() {
        return this.Vulcan_k;
    }
    
    public ExecutorService Vulcan_K() {
        return this.Vulcan_R;
    }
    
    public ExecutorService Vulcan_P() {
        return this.Vulcan_T;
    }
    
    public ExecutorService Vulcan_G() {
        return this.Vulcan_P;
    }
    
    public Map Vulcan_V() {
        return this.Vulcan_w;
    }
    
    public boolean Vulcan_G() {
        Objects.requireNonNull(this);
        return true;
    }
    
    public VulcanPlugin Vulcan_p() {
        return this.Vulcan_h;
    }
    
    public void Vulcan_v(final boolean vulcan_M) {
        this.Vulcan_M = vulcan_M;
    }
    
    public void Vulcan_M(final boolean vulcan_Z) {
        this.Vulcan_Z = vulcan_Z;
    }
    
    public void Vulcan_F(final boolean vulcan_d) {
        this.Vulcan_d = vulcan_d;
    }
    
    public void Vulcan__(final boolean vulcan_b) {
        this.Vulcan_b = vulcan_b;
    }
    
    public void Vulcan_Z(final boolean vulcan_a) {
        this.Vulcan_a = vulcan_a;
    }
    
    public void Vulcan_t(final boolean vulcan_i) {
        this.Vulcan_i = vulcan_i;
    }
    
    public void Vulcan_V(final boolean vulcan_q) {
        this.Vulcan_q = vulcan_q;
    }
    
    public void Vulcan_h(final boolean vulcan_H) {
        this.Vulcan_H = vulcan_H;
    }
    
    public void Vulcan_l(final boolean vulcan_o) {
        this.Vulcan_o = vulcan_o;
    }
    
    public void Vulcan_G(final boolean vulcan_u) {
        this.Vulcan_u = vulcan_u;
    }
    
    public void Vulcan_Q(final boolean vulcan_z) {
        this.Vulcan_z = vulcan_z;
    }
    
    public int Vulcan_B() {
        return this.Vulcan_V;
    }
    
    public int Vulcan_j() {
        return this.Vulcan_y;
    }
    
    public int Vulcan_h() {
        return this.Vulcan_x;
    }
    
    public void Vulcan_C(final int vulcan_V) {
        this.Vulcan_V = vulcan_V;
    }
    
    public void Vulcan_a(final int vulcan_y) {
        this.Vulcan_y = vulcan_y;
    }
    
    public void Vulcan_d(final int vulcan_x) {
        this.Vulcan_x = vulcan_x;
    }
    
    static {
        a = Vulcan_a.a(-5642265471444675987L, -3109304732815867145L, MethodHandles.lookup().lookupClass()).a(243660670089980L);
        final boolean b2 = false;
        final long n = Vulcan_ez.a ^ 0x2EAE3D346BD6L;
        Vulcan_x(b2);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b3 = new String[44];
        int n2 = 0;
        String s;
        int n3 = (s = "1L\u00dfu\u0081¼\u008b\u0086R\u0097\u0092£<\u00fe\u0092\u000f\u0010\u00f7H~S\u0091\u00cc\u001e5\u0014NX\u0004{\u0094\u00e0[\u0010?®,\u00ef\u00f7JVlQ¡\u0013\u0087¹\u00f2%\n \u001c\u008b¹:\u00eb\u00d7\u001e£\u0088\u00f4\u00d5_\u0005Ia]^96\u00ee\u00eb?&¾<A\u001dRG\u0091f:\u0010M\u0093X$NL\u00eb\u008fPD\u0084r?i°r\b·f¼{\u001c\u00d1®\u00d0\u0010\u0099\u00ea\"\u00ee\u00d87a¼\u009c\u0086s\u00ef\u00d9\u009a\u008f#\u0010\u0012\u008a\u0007\u00fa\u00d9_\u00d4%³\f\u0006\u0011¾\u00e1¥k\u0010G\\\u00ec$V¸{¿v\"\u00c1K«³Xa\u0010\u001b\u008dP\u001eWP\u00f5q\u0080j\u00c5\u0010°³\u0014L\b\u00c8¹\u00c3&\u0019#\u00c8\t\b\u00ebª\u001d_\u00ff©\u001bV\bn\u0088\u0003+\u0015\u00ef¢M \u00d8\u0080¼u\u000b\u00f3|y\u001b-\u00c5\u00e5³za\u00daX¿H\u00faw\u00ca\u008d\u009b}<\u0015<\u00f7\u00e19´\u0010\u009b\u0002wT\u00fc\u00d8W\u00f7\u00f4\u0099\u009eZ\u00e2Gp\u00e0\bI'\u00f0²\u007f\u00e0w\u00fd(\u00f6Jf\u0084rJ\u0001\u00fd\u0098µ§\u0092\u001fL1\u008d\u00cb.=\u0082\u00ca~³S³\u009a¸\u00d3\u00e9v|\u0015\u00d2\u0006\t\u00ee\u00ee\u00ceuJ \u00d8\u0080¼u\u000b\u00f3|yJ\u00f1]Qv\u0080\u00c8\u00e1¹\n=\u0005h{'\u00db\u00d5i~\u001e\u0001\u00ca¶\u0087 \u00f7\u0005\u0090\u0093\u0098<d\u000f\u00ce\u00c0\u00ce\u00920\u008e\u00f3eTQT\u00cfg¡\u00d8\u008e\u00c6\u00c3<g\f¾9 (\u00f7\u0005\u0090\u0093\u0098<d\u000fY`±\u00c7BFH_¶\u00ccª\u008e²\u00f3\u0003\u00e5\u0080>Y/_L\u00f4\u0080f\u00f2\u000b¯\u00cc\u007f\u00ce?\bCZ\u00c9F$\u00d9\u00fd\u0090 \u00d8\u0080¼u\u000b\u00f3|y²¹\u0095\u00f3y\u0015#r(-\u001e\u00d4\u00eb\u000f\u0093½\u00ce\u00c7<\u009a\u00faB\u00f7\u00c6 \u00d8\u0080¼u\u000b\u00f3|y\u00d0\u00c9>x<\u00db¿µCN\u0012pe%U*\u009e(\u00d5\u00d7®\u0086+{\u0018\u009a\u00fe6\u0083\u008f\u00ca\u00c7\u0019\u00ce\u00e1\u00fc#\u009b+\u00ebG\u009b\u00c2µV <\u00e2¨\u0010¡¥\u0016%.X\u009f<\u0018¨p$u\u00e2\u001a\u00ee\b\u00ebª\u001d_\u00ff©\u001bV =<¾\u0007§J\u00cd¼qs\u00c2\u0003\u00f5\u00d2\u0019µ\u00e6\u00fb\u00fb\u0099\u0098\u008c\u00eb*A°v(T°d\u0000(\u0094\u0014\u00c5\u00e6\u00d4\u0098D²\u0006\u0005\u00e2\u00cam\f!\u00d58s4B\u00c0R$X^\u0083\u0080\u00c3\"4¸Q~\u000e&r5\u00ea#\u00c0\u0010KgD\u00da\u00065\u000fU3,\u0013\u00f0\u00df\u0019\u00e4x\b(\u00e0\u00d9\u00ea\u009dN\u001d»(M\u0093X$NL\u00eb\u008f\u00ea¥\u0000\u0014\u008b\u00df3¨¸\u0087\u0086\u00c8´G \u008eµ¤\u0003P\u00e9\u0094{º\u00d7±2\u00d2\u00eb\u0098\u0099P\b\u00ef4\u001b¯\u000e\u00dd¨J \u00d8\u0080¼u\u000b\u00f3|y\u00ef\u001c\u009a\u001d6\u00ca<\u00d6\u00f0\u0015Q3\u0092\u0099ps\u00ed¨s\u00183\u008dMB(¡¥\u0016%.X\u009f<\u0003T\u0089:\u00c3@¤z{q\f\u00d3\u0004\u00c1j/o\u0018h\u00db&9\u00eaD'\u0091«\u0010\u0013]\u00db´ \u00d6\u007f¸\u0013v\u0084\u00ffº\u0011\u0097\u0015\u00d5\u0006\u0087\u001a ³\u0096|\u009eI8\u001c\u00f8\u00d7\u0098\u0012\u008e\u00e8\u00df\u00e5\u00c6\b\u009b'\u00dd|\u0010\u0080\u00e8 \u0010f\u00c7\b\u0005§¬\u00dc¥\u00ecoV{\u00eay5q\u0010\u00f6Jf\u0084rJ\u0001\u00fd^\u0007\u00c6¡r\u001b\u00f3\u0089\u0018KgD\u00da\u00065\u000fU®°\u0012\u008a\u0014$I\t\u00e6^\u00ed\u00c9\u00d1\u00c9=\u000b(\u0094\u0014\u00c5\u00e6\u00d4\u0098D²\u00cc\u008cq5\u00db»®\u00c2\u00c5f\u00d49X\u009f¥\u00ee=l\u001a\u00cf\u00f6\u00ca\u00f4\u0084\u00d3aRanyg\u00e4\u0010\u00f6Jf\u0084rJ\u0001\u00fd^\u0007\u00c6¡r\u001b\u00f3\u0089\u0010\u0089\u00c3\u009c\u00d1¯\u0011¶\f\u00c7frj\u00c6\u009a\u00da\u0015").length();
        int n4 = 16;
        int n5 = -1;
    Label_0147:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b3[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0147;
                            }
                            n3 = (s = "\u00ec\u0015J\u00dfO\u00f8\u00d9\u00d50\u00c2ic\u008d)<\u0086\u0006\u00e4z\u00d3\u00ce@\u00db\u00e0\u000e\u0007J@\u0095¤\u0086\r\u00fbZ\u0001\u0005nP\u00fe=°k\u008d Tr\u00d3¶]SO1\u000e/¸ª\u00e8").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b3[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0147;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b3;
        boolean vulcan__ = false;
        Label_0337: {
            try {
                if (!Vulcan_ez.class.desiredAssertionStatus()) {
                    vulcan__ = true;
                    break Label_0337;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan__ = false;
        }
        Vulcan__ = vulcan__;
        INSTANCE = new Vulcan_ez(Vulcan_ez.b[7], 0);
    }
    
    public static void Vulcan_x(final boolean vulcan_U) {
        Vulcan_ez.Vulcan_U = vulcan_U;
    }
    
    public static boolean Vulcan_T() {
        return Vulcan_ez.Vulcan_U;
    }
    
    public static boolean Vulcan_g() {
        final boolean vulcan_T = Vulcan_T();
        try {
            if (!vulcan_T) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
