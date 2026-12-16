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
import io.github.repooper.packetevents.packetwrappers.play.out.blockchange.WrappedPacketOutBlockChange;
import org.bukkit.event.player.PlayerTeleportEvent$TeleportCause;
import io.github.repooper.packetevents.packetwrappers.play.in.pong.WrappedPacketInPong;
import io.github.repooper.packetevents.packetwrappers.play.out.abilities.WrappedPacketOutAbilities;
import io.github.repooper.packetevents.packetwrappers.play.in.transaction.WrappedPacketInTransaction;
import org.bukkit.util.NumberConversions;
import java.util.HashMap;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import org.bukkit.Material;
import java.util.List;
import java.util.Map;
import org.bukkit.Location;

public class Vulcan_QO
{
    private final Vulcan_eR Vulcan_zj;
    private boolean Vulcan_jF;
    private boolean Vulcan_s;
    private boolean Vulcan_ze;
    private boolean Vulcan_Ca;
    private boolean Vulcan_jA;
    private boolean Vulcan_jV;
    private boolean Vulcan_O;
    private boolean Vulcan_i;
    private boolean Vulcan_q;
    private boolean Vulcan_E;
    private boolean Vulcan_Ck;
    private boolean Vulcan_CS;
    private boolean Vulcan_r;
    private boolean Vulcan_v;
    private boolean Vulcan_z_;
    private boolean Vulcan_B;
    private boolean Vulcan_zm;
    private boolean Vulcan_Cc;
    private boolean Vulcan_c;
    private boolean Vulcan_E4;
    private boolean Vulcan_j3;
    private boolean Vulcan_js;
    private boolean Vulcan_jw;
    private boolean Vulcan_zU;
    private boolean Vulcan_zy;
    private boolean Vulcan_zS;
    private boolean Vulcan_e;
    private boolean Vulcan_jX;
    private boolean Vulcan_w;
    private boolean Vulcan_F;
    private boolean Vulcan_jo;
    private boolean Vulcan_Y;
    private boolean Vulcan_Cf;
    private boolean Vulcan_Ce;
    private boolean Vulcan_CE;
    private boolean Vulcan_j_;
    private boolean Vulcan_Cw;
    private boolean Vulcan_zR;
    private boolean Vulcan_EO;
    private boolean Vulcan_zs;
    private boolean Vulcan_Cz;
    private boolean Vulcan_E8;
    private boolean Vulcan_CY;
    private boolean Vulcan_z9;
    private boolean Vulcan_Cv;
    private boolean Vulcan_Cx;
    private boolean Vulcan_jG;
    private boolean Vulcan_CC;
    private boolean Vulcan_R;
    private boolean Vulcan_zG;
    private boolean Vulcan_C_;
    private boolean Vulcan_N;
    private boolean Vulcan_V;
    private boolean Vulcan_zX;
    private boolean Vulcan_Em;
    private boolean Vulcan_CB;
    private boolean Vulcan_f;
    private boolean Vulcan_zW;
    private boolean Vulcan_jn;
    private boolean Vulcan_Z;
    private boolean Vulcan_Cg;
    private boolean Vulcan_jP;
    private boolean Vulcan_j0;
    private boolean Vulcan_jD;
    private boolean Vulcan_zZ;
    private boolean Vulcan_zr;
    private boolean Vulcan_jC;
    private boolean Vulcan_jY;
    private boolean Vulcan_zH;
    private boolean Vulcan_j1;
    private boolean Vulcan_jd;
    private boolean Vulcan_zQ;
    private boolean Vulcan_ju;
    private boolean Vulcan_jM;
    private boolean Vulcan_Co;
    private boolean Vulcan_zx;
    private boolean Vulcan_z1;
    private boolean Vulcan_zN;
    private boolean Vulcan_g;
    private boolean Vulcan_jJ;
    private boolean Vulcan_zA;
    private boolean Vulcan_X;
    private boolean Vulcan_zg;
    private boolean Vulcan_z2;
    private boolean Vulcan_H;
    private boolean Vulcan_zw;
    private boolean Vulcan_h;
    private boolean Vulcan_CW;
    private boolean Vulcan_t;
    private boolean Vulcan_zO;
    private boolean Vulcan_z;
    private boolean Vulcan_CH;
    private boolean Vulcan_Cp;
    private boolean Vulcan_x;
    private boolean Vulcan_ET;
    private boolean Vulcan_A;
    private boolean Vulcan_zb;
    private boolean Vulcan_p;
    private Location Vulcan_CN;
    private Location Vulcan_j6;
    private short Vulcan_U;
    private short Vulcan_C8;
    private final Map Vulcan_Eh;
    public boolean Vulcan_C;
    public List Vulcan_jp;
    private Material Vulcan_C9;
    private Material Vulcan_z8;
    private Material Vulcan_C2;
    private List Vulcan_D;
    private List Vulcan_CP;
    private List Vulcan_Ef;
    private List Vulcan_I;
    private List Vulcan_Cq;
    public List Vulcan_zV;
    public List Vulcan_zJ;
    public List Vulcan_El;
    public Material Vulcan_b;
    public Material Vulcan_Cb;
    public Material Vulcan_CO;
    private double Vulcan_Cr;
    private double Vulcan_C5;
    private double Vulcan_CK;
    private double Vulcan_J;
    private double Vulcan_jt;
    private double Vulcan_EG;
    private double Vulcan_jK;
    private double Vulcan_jb;
    private double Vulcan_C3;
    private double Vulcan_y;
    private double Vulcan_jT;
    private double Vulcan_jh;
    private double Vulcan_zC;
    private double Vulcan_M;
    private double Vulcan_Q;
    private double Vulcan_Cl;
    private double Vulcan_CJ;
    private double Vulcan_Cm;
    private double Vulcan_Cn;
    private double Vulcan_Ec;
    private double Vulcan_T;
    private double Vulcan_zE;
    private double Vulcan_k;
    private double Vulcan_C4;
    private double Vulcan_z7;
    private double Vulcan_Ee;
    private double Vulcan_S;
    private double Vulcan_jS;
    private double Vulcan_j;
    private double Vulcan_j5;
    private double Vulcan_C6;
    private double Vulcan_zD;
    private double Vulcan_j2;
    private double Vulcan_zL;
    private double Vulcan_z4;
    private double Vulcan_EY;
    private double Vulcan_Eg;
    private double Vulcan_j9;
    private double Vulcan_jq;
    private double Vulcan_jN;
    private double Vulcan_zP;
    private double Vulcan_Cy;
    private double Vulcan_z0;
    private double Vulcan_jr;
    private double Vulcan_jW;
    private double Vulcan_C1;
    private int Vulcan_z3;
    private int Vulcan_Ea;
    private int Vulcan_z6;
    private int Vulcan_Ei;
    private int Vulcan_Cd;
    private int Vulcan_jI;
    private int Vulcan_zz;
    private int Vulcan_zl;
    private int Vulcan_jU;
    private int Vulcan_zi;
    private int Vulcan_EE;
    private int Vulcan_o;
    private int Vulcan_zp;
    private int Vulcan_ji;
    private int Vulcan_CQ;
    private int Vulcan_L;
    private int Vulcan_zv;
    private int Vulcan_jB;
    private int Vulcan_K;
    private int Vulcan_Cj;
    private int Vulcan_Cu;
    private int Vulcan_zB;
    private int Vulcan_zo;
    private int Vulcan_W;
    private int Vulcan_jL;
    private int Vulcan_Ci;
    private int Vulcan_Ct;
    private int Vulcan_jj;
    private int Vulcan_CM;
    private int Vulcan_jv;
    private int Vulcan_zd;
    private int Vulcan_zh;
    private int Vulcan_zK;
    private int Vulcan_jO;
    private int Vulcan_ja;
    private int Vulcan_CG;
    private int Vulcan_jl;
    private int Vulcan_zn;
    private int Vulcan_Eo;
    private int Vulcan_CT;
    private int Vulcan_jR;
    private int Vulcan_EN;
    private int Vulcan_CD;
    private int Vulcan_Cs;
    private int Vulcan_jH;
    private int Vulcan_jg;
    private int Vulcan_jf;
    private int Vulcan_jc;
    private int Vulcan_EK;
    private int Vulcan_d;
    private int Vulcan_C7;
    private int Vulcan_j4;
    private int Vulcan_jx;
    private int Vulcan_zF;
    private int Vulcan_EQ;
    private int Vulcan_m;
    private int Vulcan_zf;
    private int Vulcan_CR;
    private int Vulcan_n;
    private int Vulcan_zM;
    private int Vulcan__;
    private int Vulcan_jy;
    private int Vulcan_jz;
    private int Vulcan_je;
    private int Vulcan_j7;
    private int Vulcan_jE;
    private int Vulcan_z5;
    private int Vulcan_zk;
    private int Vulcan_zt;
    private int Vulcan_zc;
    private int Vulcan_a;
    private int Vulcan_CX;
    private int Vulcan_EB;
    private int Vulcan_CA;
    private int Vulcan_Er;
    private World Vulcan_G;
    private Entity Vulcan_jQ;
    private Entity Vulcan_zY;
    private float Vulcan_CF;
    private float Vulcan_u;
    private boolean Vulcan_E9;
    private boolean Vulcan_zI;
    private boolean Vulcan_CV;
    private boolean Vulcan_l;
    private boolean Vulcan_zT;
    private boolean Vulcan_j8;
    private boolean Vulcan_zq;
    private boolean Vulcan_za;
    private boolean Vulcan_CU;
    private boolean Vulcan_jk;
    private boolean Vulcan_CZ;
    private boolean Vulcan_zu;
    private boolean Vulcan_P;
    private boolean Vulcan_jZ;
    private boolean Vulcan_C0;
    private boolean Vulcan_Ch;
    private boolean Vulcan_CI;
    private boolean Vulcan_jm;
    private static String[] Vulcan_CL;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_QO(final Vulcan_eR vulcan_zj) {
        this.Vulcan_U = -30768;
        this.Vulcan_C8 = -30768;
        this.Vulcan_Eh = new HashMap();
        this.Vulcan_z3 = 100;
        this.Vulcan_Ea = 100;
        this.Vulcan_z6 = 100;
        this.Vulcan_jI = 100;
        this.Vulcan_zz = 200;
        this.Vulcan_zl = 100;
        this.Vulcan_zi = 100;
        this.Vulcan_EE = 100;
        this.Vulcan_o = 100;
        this.Vulcan_ji = 100;
        this.Vulcan_zv = 100;
        this.Vulcan_jB = 100;
        this.Vulcan_Cj = 100;
        this.Vulcan_Cu = 100;
        this.Vulcan_zB = 100;
        this.Vulcan_zo = 100;
        this.Vulcan_W = 100;
        this.Vulcan_jL = 100;
        this.Vulcan_Ci = 100;
        this.Vulcan_CM = 200;
        this.Vulcan_jv = 100;
        this.Vulcan_zd = 100;
        this.Vulcan_zK = 100;
        this.Vulcan_ja = 500;
        this.Vulcan_CG = 500;
        this.Vulcan_jl = 500;
        this.Vulcan_zn = 150;
        this.Vulcan_Eo = 150;
        this.Vulcan_CT = 150;
        this.Vulcan_jH = 100;
        this.Vulcan_jg = 500;
        this.Vulcan_EK = 100;
        this.Vulcan_d = 100;
        this.Vulcan_j4 = 100;
        this.Vulcan_EQ = 100;
        this.Vulcan_m = 100;
        this.Vulcan_zf = 1000;
        this.Vulcan_CR = 100;
        this.Vulcan_n = 200;
        this.Vulcan_zM = 100;
        this.Vulcan__ = 1000;
        this.Vulcan_jy = 1000;
        this.Vulcan_jz = 1000;
        this.Vulcan_je = 1000;
        this.Vulcan_j7 = 0;
        this.Vulcan_jE = 1000;
        this.Vulcan_z5 = 100;
        this.Vulcan_zk = 1000;
        this.Vulcan_zt = 100;
        this.Vulcan_zc = 100;
        this.Vulcan_a = 100;
        this.Vulcan_CX = 100;
        this.Vulcan_EB = 100;
        this.Vulcan_CA = 100;
        this.Vulcan_Er = 1000;
        this.Vulcan_CF = 0.2f;
        this.Vulcan_u = 0.2f;
        this.Vulcan_zj = vulcan_zj;
    }
    
    public void Vulcan_nB(final Object[] array) {
        this.Vulcan_CF = this.Vulcan_zj.Vulcan_h(new Object[0]).getWalkSpeed();
        final Location location = this.Vulcan_zj.Vulcan_h(new Object[0]).getLocation();
        this.Vulcan_Cy = location.getX();
        this.Vulcan_z0 = location.getY();
        this.Vulcan_jr = location.getZ();
        this.Vulcan_zD = location.getX();
        this.Vulcan_j2 = location.getY();
        this.Vulcan_zL = location.getZ();
    }
    
    public void Vulcan_My(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          21777819128908
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          73731835323997
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          139156074105296
        //    45: lxor           
        //    46: lstore          9
        //    48: dup2           
        //    49: ldc2_w          123920957898149
        //    52: lxor           
        //    53: lstore          11
        //    55: dup2           
        //    56: ldc2_w          38802312530444
        //    59: lxor           
        //    60: lstore          13
        //    62: dup2           
        //    63: ldc2_w          108381040671327
        //    66: lxor           
        //    67: lstore          15
        //    69: dup2           
        //    70: ldc2_w          87855106126840
        //    73: lxor           
        //    74: lstore          17
        //    76: pop2           
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    80: aload_0        
        //    81: aload_0        
        //    82: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jY:Z
        //    85: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jJ:Z
        //    88: aload_0        
        //    89: aload_0        
        //    90: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z9:Z
        //    93: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jY:Z
        //    96: aload_0        
        //    97: aload           4
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_j:([Ljava/lang/Object;)Z
        //   106: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z9:Z
        //   109: astore          19
        //   111: aload_0        
        //   112: aload           19
        //   114: ifnull          162
        //   117: lload           13
        //   119: iconst_1       
        //   120: anewarray       Ljava/lang/Object;
        //   123: dup_x2         
        //   124: dup_x2         
        //   125: pop            
        //   126: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nE:([Ljava/lang/Object;)V
        //   135: aload           4
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Object;
        //   141: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_z:([Ljava/lang/Object;)Z
        //   144: ifeq            1307
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload_0        
        //   155: goto            162
        //   158: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload_0        
        //   163: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jR:I
        //   166: aload           19
        //   168: lload_2        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: ifle            200
        //   174: ifnull          198
        //   177: ifne            249
        //   180: goto            187
        //   183: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: aload_0        
        //   188: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EN:I
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload           19
        //   200: lload_2        
        //   201: lconst_0       
        //   202: lcmp           
        //   203: iflt            232
        //   206: ifnull          230
        //   209: ifne            249
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload_0        
        //   220: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CD:I
        //   223: goto            230
        //   226: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload           19
        //   232: ifnull          246
        //   235: ifne            249
        //   238: goto            245
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   244: athrow         
        //   245: iconst_1       
        //   246: goto            250
        //   249: iconst_0       
        //   250: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zO:Z
        //   253: aload_0        
        //   254: aload_0        
        //   255: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   265: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   270: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:Lorg/bukkit/World;
        //   273: aload_0        
        //   274: aload_0        
        //   275: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:D
        //   278: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jq:D
        //   281: aload_0        
        //   282: aload_0        
        //   283: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jt:D
        //   286: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jN:D
        //   289: aload_0        
        //   290: aload_0        
        //   291: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EG:D
        //   294: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zP:D
        //   297: aload_0        
        //   298: aload_0        
        //   299: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //   302: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:D
        //   305: aload_0        
        //   306: aload_0        
        //   307: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   310: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jt:D
        //   313: aload_0        
        //   314: aload_0        
        //   315: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //   318: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EG:D
        //   321: aload_0        
        //   322: aload           4
        //   324: iconst_0       
        //   325: anewarray       Ljava/lang/Object;
        //   328: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_J:([Ljava/lang/Object;)D
        //   331: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //   334: aload_0        
        //   335: aload           4
        //   337: iconst_0       
        //   338: anewarray       Ljava/lang/Object;
        //   341: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_X:([Ljava/lang/Object;)D
        //   344: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   347: aload_0        
        //   348: aload           4
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan__:([Ljava/lang/Object;)D
        //   357: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //   360: aload_0        
        //   361: aload_0        
        //   362: aload           19
        //   364: ifnull          411
        //   367: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j6:Lorg/bukkit/Location;
        //   370: ifnonnull       410
        //   373: goto            380
        //   376: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: new             Lorg/bukkit/Location;
        //   383: dup            
        //   384: aload_0        
        //   385: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:Lorg/bukkit/World;
        //   388: aload_0        
        //   389: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //   392: aload_0        
        //   393: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   396: aload_0        
        //   397: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //   400: invokespecial   org/bukkit/Location.<init>:(Lorg/bukkit/World;DDD)V
        //   403: goto            414
        //   406: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: aload_0        
        //   411: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j6:Lorg/bukkit/Location;
        //   414: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CN:Lorg/bukkit/Location;
        //   417: aload_0        
        //   418: new             Lorg/bukkit/Location;
        //   421: dup            
        //   422: aload_0        
        //   423: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:Lorg/bukkit/World;
        //   426: aload_0        
        //   427: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //   430: aload_0        
        //   431: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   434: aload_0        
        //   435: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //   438: invokespecial   org/bukkit/Location.<init>:(Lorg/bukkit/World;DDD)V
        //   441: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j6:Lorg/bukkit/Location;
        //   444: aload_0        
        //   445: aload_0        
        //   446: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jK:D
        //   449: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jh:D
        //   452: aload_0        
        //   453: aload_0        
        //   454: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jb:D
        //   457: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:D
        //   460: aload_0        
        //   461: aload_0        
        //   462: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C3:D
        //   465: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zC:D
        //   468: aload_0        
        //   469: aload_0        
        //   470: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:D
        //   473: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:D
        //   476: aload_0        
        //   477: aload_0        
        //   478: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //   481: aload_0        
        //   482: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:D
        //   485: dsub           
        //   486: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jK:D
        //   489: aload_0        
        //   490: aload_0        
        //   491: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   494: aload_0        
        //   495: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jt:D
        //   498: dsub           
        //   499: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jb:D
        //   502: aload_0        
        //   503: aload_0        
        //   504: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //   507: aload_0        
        //   508: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EG:D
        //   511: dsub           
        //   512: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C3:D
        //   515: aload_0        
        //   516: aload_0        
        //   517: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jK:D
        //   520: aload_0        
        //   521: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C3:D
        //   524: iconst_2       
        //   525: anewarray       Ljava/lang/Object;
        //   528: dup_x2         
        //   529: dup_x2         
        //   530: pop            
        //   531: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   534: iconst_1       
        //   535: swap           
        //   536: aastore        
        //   537: dup_x2         
        //   538: dup_x2         
        //   539: pop            
        //   540: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   543: iconst_0       
        //   544: swap           
        //   545: aastore        
        //   546: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   549: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:D
        //   552: aload_0        
        //   553: aload_0        
        //   554: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jK:D
        //   557: aload_0        
        //   558: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jb:D
        //   561: aload_0        
        //   562: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C3:D
        //   565: iconst_3       
        //   566: anewarray       Ljava/lang/Object;
        //   569: dup_x2         
        //   570: dup_x2         
        //   571: pop            
        //   572: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   575: iconst_2       
        //   576: swap           
        //   577: aastore        
        //   578: dup_x2         
        //   579: dup_x2         
        //   580: pop            
        //   581: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   584: iconst_1       
        //   585: swap           
        //   586: aastore        
        //   587: dup_x2         
        //   588: dup_x2         
        //   589: pop            
        //   590: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   593: iconst_0       
        //   594: swap           
        //   595: aastore        
        //   596: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan__:([Ljava/lang/Object;)D
        //   599: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jT:D
        //   602: aload_0        
        //   603: aload_0        
        //   604: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jK:D
        //   607: invokestatic    java/lang/Math.abs:(D)D
        //   610: dconst_0       
        //   611: dcmpl          
        //   612: aload           19
        //   614: ifnull          690
        //   617: ifgt            689
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: aload_0        
        //   628: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C3:D
        //   631: invokestatic    java/lang/Math.abs:(D)D
        //   634: dconst_0       
        //   635: dcmpl          
        //   636: aload           19
        //   638: ifnull          690
        //   641: goto            648
        //   644: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   647: athrow         
        //   648: ifgt            689
        //   651: goto            658
        //   654: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   657: athrow         
        //   658: aload_0        
        //   659: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jb:D
        //   662: invokestatic    java/lang/Math.abs:(D)D
        //   665: dconst_0       
        //   666: dcmpl          
        //   667: aload           19
        //   669: ifnull          690
        //   672: goto            679
        //   675: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   678: athrow         
        //   679: ifle            693
        //   682: goto            689
        //   685: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   688: athrow         
        //   689: iconst_1       
        //   690: goto            694
        //   693: iconst_0       
        //   694: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jD:Z
        //   697: aload_0        
        //   698: aload_0        
        //   699: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   702: ldc2_w          0.015625
        //   705: drem           
        //   706: dconst_0       
        //   707: dcmpl          
        //   708: aload           19
        //   710: ifnull          724
        //   713: ifne            727
        //   716: goto            723
        //   719: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   722: athrow         
        //   723: iconst_1       
        //   724: goto            728
        //   727: iconst_0       
        //   728: lload_2        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: iflt            777
        //   734: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cv:Z
        //   737: aload_0        
        //   738: aload           19
        //   740: ifnull          776
        //   743: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   746: iconst_0       
        //   747: anewarray       Ljava/lang/Object;
        //   750: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   753: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   758: ifnonnull       780
        //   761: goto            768
        //   764: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   767: athrow         
        //   768: aload_0        
        //   769: goto            776
        //   772: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   775: athrow         
        //   776: iconst_0       
        //   777: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jj:I
        //   780: lload_2        
        //   781: lconst_0       
        //   782: lcmp           
        //   783: ifle            852
        //   786: iconst_0       
        //   787: anewarray       Ljava/lang/Object;
        //   790: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   793: ifeq            833
        //   796: aload_0        
        //   797: lload           5
        //   799: iconst_1       
        //   800: anewarray       Ljava/lang/Object;
        //   803: dup_x2         
        //   804: dup_x2         
        //   805: pop            
        //   806: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   809: iconst_0       
        //   810: swap           
        //   811: aastore        
        //   812: invokespecial   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_n_:([Ljava/lang/Object;)V
        //   815: lload_2        
        //   816: lconst_0       
        //   817: lcmp           
        //   818: ifle            916
        //   821: aload           19
        //   823: ifnonnull       859
        //   826: goto            833
        //   829: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   832: athrow         
        //   833: aload_0        
        //   834: lload           9
        //   836: iconst_1       
        //   837: anewarray       Ljava/lang/Object;
        //   840: dup_x2         
        //   841: dup_x2         
        //   842: pop            
        //   843: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   846: iconst_0       
        //   847: swap           
        //   848: aastore        
        //   849: invokespecial   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_n8:([Ljava/lang/Object;)V
        //   852: goto            859
        //   855: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   858: athrow         
        //   859: aload_0        
        //   860: lload           15
        //   862: iconst_1       
        //   863: anewarray       Ljava/lang/Object;
        //   866: dup_x2         
        //   867: dup_x2         
        //   868: pop            
        //   869: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   872: iconst_0       
        //   873: swap           
        //   874: aastore        
        //   875: invokespecial   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_no:([Ljava/lang/Object;)V
        //   878: aload_0        
        //   879: lload           17
        //   881: iconst_1       
        //   882: anewarray       Ljava/lang/Object;
        //   885: dup_x2         
        //   886: dup_x2         
        //   887: pop            
        //   888: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   891: iconst_0       
        //   892: swap           
        //   893: aastore        
        //   894: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nK:([Ljava/lang/Object;)V
        //   897: aload_0        
        //   898: lload           7
        //   900: iconst_1       
        //   901: anewarray       Ljava/lang/Object;
        //   904: dup_x2         
        //   905: dup_x2         
        //   906: pop            
        //   907: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   910: iconst_0       
        //   911: swap           
        //   912: aastore        
        //   913: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nC:([Ljava/lang/Object;)V
        //   916: aload_0        
        //   917: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   920: iconst_0       
        //   921: anewarray       Ljava/lang/Object;
        //   924: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   927: iconst_0       
        //   928: anewarray       Ljava/lang/Object;
        //   931: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:([Ljava/lang/Object;)D
        //   934: ldc2_w          0.11
        //   937: dcmpl          
        //   938: aload           19
        //   940: lload_2        
        //   941: lconst_0       
        //   942: lcmp           
        //   943: iflt            995
        //   946: ifnull          993
        //   949: ifle            971
        //   952: goto            959
        //   955: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   958: athrow         
        //   959: aload_0        
        //   960: iconst_0       
        //   961: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CR:I
        //   964: goto            971
        //   967: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   970: athrow         
        //   971: aload_0        
        //   972: lload           11
        //   974: iconst_1       
        //   975: anewarray       Ljava/lang/Object;
        //   978: dup_x2         
        //   979: dup_x2         
        //   980: pop            
        //   981: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   984: iconst_0       
        //   985: swap           
        //   986: aastore        
        //   987: invokespecial   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ne:([Ljava/lang/Object;)V
        //   990: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mq:Z
        //   993: aload           19
        //   995: ifnull          1022
        //   998: ifeq            1307
        //  1001: goto            1008
        //  1004: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1007: athrow         
        //  1008: iconst_0       
        //  1009: anewarray       Ljava/lang/Object;
        //  1012: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_L:([Ljava/lang/Object;)Z
        //  1015: goto            1022
        //  1018: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1021: athrow         
        //  1022: ifeq            1307
        //  1025: aload_0        
        //  1026: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:Lorg/bukkit/World;
        //  1029: invokeinterface org/bukkit/World.getWorldBorder:()Lorg/bukkit/WorldBorder;
        //  1034: astore          20
        //  1036: aload           20
        //  1038: invokeinterface org/bukkit/WorldBorder.getCenter:()Lorg/bukkit/Location;
        //  1043: invokevirtual   org/bukkit/Location.getX:()D
        //  1046: dstore          21
        //  1048: aload           20
        //  1050: invokeinterface org/bukkit/WorldBorder.getCenter:()Lorg/bukkit/Location;
        //  1055: invokevirtual   org/bukkit/Location.getZ:()D
        //  1058: dstore          23
        //  1060: aload           20
        //  1062: invokeinterface org/bukkit/WorldBorder.getSize:()D
        //  1067: ldc2_w          2.0
        //  1070: ddiv           
        //  1071: dstore          25
        //  1073: aload_0        
        //  1074: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //  1077: dload           21
        //  1079: dsub           
        //  1080: dload           25
        //  1082: dsub           
        //  1083: dstore          27
        //  1085: aload_0        
        //  1086: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //  1089: dload           21
        //  1091: dsub           
        //  1092: dload           25
        //  1094: dadd           
        //  1095: dstore          29
        //  1097: aload_0        
        //  1098: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //  1101: dload           23
        //  1103: dsub           
        //  1104: dload           25
        //  1106: dsub           
        //  1107: dstore          31
        //  1109: aload_0        
        //  1110: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //  1113: dload           23
        //  1115: dsub           
        //  1116: dload           25
        //  1118: dadd           
        //  1119: dstore          33
        //  1121: dload           27
        //  1123: dconst_0       
        //  1124: dcmpg          
        //  1125: aload           19
        //  1127: lload_2        
        //  1128: lconst_0       
        //  1129: lcmp           
        //  1130: iflt            1160
        //  1133: ifnull          1158
        //  1136: ifge            1154
        //  1139: goto            1146
        //  1142: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1145: athrow         
        //  1146: dload           27
        //  1148: ldc2_w          -1.0
        //  1151: dmul           
        //  1152: dstore          27
        //  1154: dload           29
        //  1156: dconst_0       
        //  1157: dcmpg          
        //  1158: aload           19
        //  1160: lload_2        
        //  1161: lconst_0       
        //  1162: lcmp           
        //  1163: ifle            1193
        //  1166: ifnull          1191
        //  1169: ifge            1187
        //  1172: goto            1179
        //  1175: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1178: athrow         
        //  1179: dload           29
        //  1181: ldc2_w          -1.0
        //  1184: dmul           
        //  1185: dstore          29
        //  1187: dload           31
        //  1189: dconst_0       
        //  1190: dcmpg          
        //  1191: aload           19
        //  1193: lload_2        
        //  1194: lconst_0       
        //  1195: lcmp           
        //  1196: iflt            1226
        //  1199: ifnull          1224
        //  1202: ifge            1220
        //  1205: goto            1212
        //  1208: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1211: athrow         
        //  1212: dload           31
        //  1214: ldc2_w          -1.0
        //  1217: dmul           
        //  1218: dstore          31
        //  1220: dload           33
        //  1222: dconst_0       
        //  1223: dcmpg          
        //  1224: aload           19
        //  1226: ifnull          1248
        //  1229: ifge            1247
        //  1232: goto            1239
        //  1235: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1238: athrow         
        //  1239: dload           33
        //  1241: ldc2_w          -1.0
        //  1244: dmul           
        //  1245: dstore          33
        //  1247: iconst_4       
        //  1248: newarray        D
        //  1250: dup            
        //  1251: iconst_0       
        //  1252: dload           27
        //  1254: dastore        
        //  1255: dup            
        //  1256: iconst_1       
        //  1257: dload           29
        //  1259: dastore        
        //  1260: dup            
        //  1261: iconst_2       
        //  1262: dload           31
        //  1264: dastore        
        //  1265: dup            
        //  1266: iconst_3       
        //  1267: dload           33
        //  1269: dastore        
        //  1270: astore          35
        //  1272: aload           35
        //  1274: invokestatic    java/util/Arrays.sort:([D)V
        //  1277: aload_0        
        //  1278: aload           35
        //  1280: iconst_0       
        //  1281: daload         
        //  1282: dconst_1       
        //  1283: dcmpg          
        //  1284: aload           19
        //  1286: ifnull          1300
        //  1289: ifge            1303
        //  1292: goto            1299
        //  1295: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1298: athrow         
        //  1299: iconst_1       
        //  1300: goto            1304
        //  1303: iconst_0       
        //  1304: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z2:Z
        //  1307: return         
        //    StackMapTable: 00 5A FF 00 96 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 01 07 01 CD 03 43 07 01 CD 43 07 00 02 54 07 01 CD 43 07 00 02 46 07 01 CD FF 00 03 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 FF 00 01 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 03 07 00 02 01 07 01 FD 4E 07 01 CD 43 07 00 02 46 07 01 CD FF 00 03 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 FF 00 01 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 03 07 00 02 01 07 01 FD 48 07 01 CD 43 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 F7 00 7D 07 01 CD 43 07 00 02 59 07 01 CD 43 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 00 02 FF 00 02 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 01 B4 F7 00 D0 07 01 CD 43 07 00 02 50 07 01 CD FF 00 03 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 45 07 01 CD 43 07 00 02 50 07 01 CD FF 00 03 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 45 07 01 CD 43 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 58 07 01 CD 43 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 63 07 01 CD 03 43 07 01 CD 43 07 00 02 FF 00 00 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 02 70 07 01 CD 03 12 42 07 01 CD 03 38 66 07 01 CD 03 47 07 01 CD 03 55 01 FF 00 01 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 49 07 01 CD 43 01 FF 00 77 00 14 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 00 01 07 01 CD 03 07 43 01 FF 00 01 00 14 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 00 02 01 07 01 FD 4E 07 01 CD 03 07 43 01 FF 00 01 00 14 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 00 02 01 07 01 FD 4E 07 01 CD 03 07 43 01 FF 00 01 00 14 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 00 02 01 07 01 FD 48 07 01 CD 03 07 40 01 FF 00 2E 00 15 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 07 02 9C 00 01 07 01 CD 43 07 00 02 FF 00 00 00 15 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 07 02 9C 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 15 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 07 02 8A 03 03 03 03 03 03 03 07 02 9C 00 02 07 00 02 01 FF 00 02 00 0C 07 00 02 07 01 FC 04 07 01 D5 04 04 04 04 04 04 04 07 01 FD 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  111    147    150    154    Ljava/lang/RuntimeException;
        //  117    155    158    162    Ljava/lang/RuntimeException;
        //  162    180    183    187    Ljava/lang/RuntimeException;
        //  177    191    194    198    Ljava/lang/RuntimeException;
        //  198    212    215    219    Ljava/lang/RuntimeException;
        //  209    223    226    230    Ljava/lang/RuntimeException;
        //  230    238    241    245    Ljava/lang/RuntimeException;
        //  250    373    376    380    Ljava/lang/RuntimeException;
        //  367    406    406    410    Ljava/lang/RuntimeException;
        //  414    620    623    627    Ljava/lang/RuntimeException;
        //  617    641    644    648    Ljava/lang/RuntimeException;
        //  627    651    654    658    Ljava/lang/RuntimeException;
        //  648    672    675    679    Ljava/lang/RuntimeException;
        //  658    682    685    689    Ljava/lang/RuntimeException;
        //  694    716    719    723    Ljava/lang/RuntimeException;
        //  728    761    764    768    Ljava/lang/RuntimeException;
        //  743    769    772    776    Ljava/lang/RuntimeException;
        //  780    826    829    833    Ljava/lang/RuntimeException;
        //  796    852    855    859    Ljava/lang/RuntimeException;
        //  859    952    955    959    Ljava/lang/RuntimeException;
        //  949    964    967    971    Ljava/lang/RuntimeException;
        //  993    1001   1004   1008   Ljava/lang/RuntimeException;
        //  998    1015   1018   1022   Ljava/lang/RuntimeException;
        //  1121   1139   1142   1146   Ljava/lang/RuntimeException;
        //  1158   1172   1175   1179   Ljava/lang/RuntimeException;
        //  1191   1205   1208   1212   Ljava/lang/RuntimeException;
        //  1224   1232   1235   1239   Ljava/lang/RuntimeException;
        //  1272   1292   1295   1299   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0627:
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
    
    private void Vulcan_ne(final Object[] array) {
        final long n = Vulcan_QO.a ^ (long)array[0] ^ 0x9FC4A3DDDF6L;
        final Vulcan_g vulcan_H = this.Vulcan_zj.Vulcan_H(new Object[0]);
        this.Vulcan_E9 = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.FLIGHT });
        this.Vulcan_zI = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.CREATIVE });
        this.Vulcan_CV = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.JOINED });
        this.Vulcan_l = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.LIQUID });
        this.Vulcan_zT = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.LEVITATION });
        this.Vulcan_j8 = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.SLOW_FALLING });
        this.Vulcan_zq = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.RIPTIDE });
        this.Vulcan_za = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.VEHICLE });
        this.Vulcan_CU = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.LENIENT_SCAFFOLDING });
        this.Vulcan_jk = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.BUKKIT_VELOCITY });
        this.Vulcan_CZ = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.GLIDING });
        this.Vulcan_zu = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.ELYTRA });
        this.Vulcan_P = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.TELEPORT });
        this.Vulcan_jZ = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.ENDER_PEARL });
        this.Vulcan_C0 = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.CHUNK });
        this.Vulcan_Ch = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.COMBO_MODE });
        this.Vulcan_CI = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.MYTHIC_MOB });
        this.Vulcan_jm = vulcan_H.Vulcan_w(new Object[] { n, me.frep.vulcan.spigot.Vulcan_D.CLIMBABLE });
    }
    
    private void Vulcan_n_(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          64440512142630
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          86433920837665
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          116185986013027
        //    37: lxor           
        //    38: lstore          8
        //    40: dup2           
        //    41: ldc2_w          29676359539962
        //    44: lxor           
        //    45: lstore          10
        //    47: dup2           
        //    48: ldc2_w          46698230751238
        //    51: lxor           
        //    52: lstore          12
        //    54: dup2           
        //    55: ldc2_w          17053979342181
        //    58: lxor           
        //    59: lstore          14
        //    61: dup2           
        //    62: ldc2_w          13138646903050
        //    65: lxor           
        //    66: lstore          16
        //    68: dup2           
        //    69: ldc2_w          74486356375385
        //    72: lxor           
        //    73: lstore          18
        //    75: dup2           
        //    76: ldc2_w          449249099756
        //    79: lxor           
        //    80: lstore          20
        //    82: pop2           
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    86: astore          22
        //    88: aload_0        
        //    89: aload           22
        //    91: ifnull          115
        //    94: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //    97: ifnull          197
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload_0        
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   118: aload           22
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            152
        //   126: ifnull          150
        //   129: ifnull          197
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload_0        
        //   140: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload           22
        //   152: ifnull          194
        //   155: ifnull          197
        //   158: goto            165
        //   161: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: aload_0        
        //   166: aload           22
        //   168: lload_2        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: iflt            495
        //   174: ifnull          459
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CO:Lorg/bukkit/Material;
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: ifnonnull       198
        //   197: return         
        //   198: aload_0        
        //   199: aload_0        
        //   200: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cr:D
        //   203: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   206: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jR:I
        //   209: aload_0        
        //   210: aload_0        
        //   211: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //   214: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   217: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EN:I
        //   220: aload_0        
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CK:D
        //   225: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   228: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CD:I
        //   231: aload_0        
        //   232: aload_0        
        //   233: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   236: lload           4
        //   238: iconst_2       
        //   239: anewarray       Ljava/lang/Object;
        //   242: dup_x2         
        //   243: dup_x2         
        //   244: pop            
        //   245: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   248: iconst_1       
        //   249: swap           
        //   250: aastore        
        //   251: dup_x1         
        //   252: swap           
        //   253: iconst_0       
        //   254: swap           
        //   255: aastore        
        //   256: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_j:([Ljava/lang/Object;)Ljava/util/List;
        //   259: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //   262: aload_0        
        //   263: aload_0        
        //   264: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   267: lload           18
        //   269: dup2_x1        
        //   270: pop2           
        //   271: iconst_2       
        //   272: anewarray       Ljava/lang/Object;
        //   275: dup_x1         
        //   276: swap           
        //   277: iconst_1       
        //   278: swap           
        //   279: aastore        
        //   280: dup_x2         
        //   281: dup_x2         
        //   282: pop            
        //   283: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   286: iconst_0       
        //   287: swap           
        //   288: aastore        
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_P:([Ljava/lang/Object;)Ljava/util/List;
        //   292: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ef:Ljava/util/List;
        //   295: aload_0        
        //   296: aload_0        
        //   297: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   300: lload           8
        //   302: dup2_x1        
        //   303: pop2           
        //   304: iconst_2       
        //   305: anewarray       Ljava/lang/Object;
        //   308: dup_x1         
        //   309: swap           
        //   310: iconst_1       
        //   311: swap           
        //   312: aastore        
        //   313: dup_x2         
        //   314: dup_x2         
        //   315: pop            
        //   316: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   319: iconst_0       
        //   320: swap           
        //   321: aastore        
        //   322: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_Q:([Ljava/lang/Object;)Ljava/util/List;
        //   325: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //   328: aload_0        
        //   329: aload_0        
        //   330: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   333: lload           14
        //   335: iconst_2       
        //   336: anewarray       Ljava/lang/Object;
        //   339: dup_x2         
        //   340: dup_x2         
        //   341: pop            
        //   342: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   345: iconst_1       
        //   346: swap           
        //   347: aastore        
        //   348: dup_x1         
        //   349: swap           
        //   350: iconst_0       
        //   351: swap           
        //   352: aastore        
        //   353: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //   356: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cq:Ljava/util/List;
        //   359: aload_0        
        //   360: aload_0        
        //   361: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   364: lload           12
        //   366: dup2_x1        
        //   367: pop2           
        //   368: iconst_2       
        //   369: anewarray       Ljava/lang/Object;
        //   372: dup_x1         
        //   373: swap           
        //   374: iconst_1       
        //   375: swap           
        //   376: aastore        
        //   377: dup_x2         
        //   378: dup_x2         
        //   379: pop            
        //   380: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   383: iconst_0       
        //   384: swap           
        //   385: aastore        
        //   386: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_O:([Ljava/lang/Object;)Z
        //   389: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CY:Z
        //   392: aload_0        
        //   393: aload_0        
        //   394: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   397: lload           16
        //   399: dup2_x1        
        //   400: pop2           
        //   401: iconst_2       
        //   402: anewarray       Ljava/lang/Object;
        //   405: dup_x1         
        //   406: swap           
        //   407: iconst_1       
        //   408: swap           
        //   409: aastore        
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   416: iconst_0       
        //   417: swap           
        //   418: aastore        
        //   419: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_V:([Ljava/lang/Object;)Z
        //   422: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cz:Z
        //   425: aload_0        
        //   426: aload_0        
        //   427: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   430: lload           16
        //   432: dup2_x1        
        //   433: pop2           
        //   434: iconst_2       
        //   435: anewarray       Ljava/lang/Object;
        //   438: dup_x1         
        //   439: swap           
        //   440: iconst_1       
        //   441: swap           
        //   442: aastore        
        //   443: dup_x2         
        //   444: dup_x2         
        //   445: pop            
        //   446: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   449: iconst_0       
        //   450: swap           
        //   451: aastore        
        //   452: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_V:([Ljava/lang/Object;)Z
        //   455: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E8:Z
        //   458: aload_0        
        //   459: aload_0        
        //   460: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ef:Ljava/util/List;
        //   463: lload           6
        //   465: dup2_x1        
        //   466: pop2           
        //   467: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   472: iconst_3       
        //   473: anewarray       Ljava/lang/Object;
        //   476: dup_x1         
        //   477: swap           
        //   478: iconst_2       
        //   479: swap           
        //   480: aastore        
        //   481: dup_x1         
        //   482: swap           
        //   483: iconst_1       
        //   484: swap           
        //   485: aastore        
        //   486: dup_x2         
        //   487: dup_x2         
        //   488: pop            
        //   489: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   492: iconst_0       
        //   493: swap           
        //   494: aastore        
        //   495: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   498: aload           22
        //   500: ifnull          514
        //   503: ifne            517
        //   506: goto            513
        //   509: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   512: athrow         
        //   513: iconst_1       
        //   514: goto            518
        //   517: iconst_0       
        //   518: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EO:Z
        //   521: aload_0        
        //   522: aload_0        
        //   523: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //   526: lload           6
        //   528: dup2_x1        
        //   529: pop2           
        //   530: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   535: iconst_3       
        //   536: anewarray       Ljava/lang/Object;
        //   539: dup_x1         
        //   540: swap           
        //   541: iconst_2       
        //   542: swap           
        //   543: aastore        
        //   544: dup_x1         
        //   545: swap           
        //   546: iconst_1       
        //   547: swap           
        //   548: aastore        
        //   549: dup_x2         
        //   550: dup_x2         
        //   551: pop            
        //   552: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   555: iconst_0       
        //   556: swap           
        //   557: aastore        
        //   558: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   561: aload           22
        //   563: ifnull          577
        //   566: ifne            580
        //   569: goto            576
        //   572: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   575: athrow         
        //   576: iconst_1       
        //   577: goto            581
        //   580: iconst_0       
        //   581: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CB:Z
        //   584: aload_0        
        //   585: aload_0        
        //   586: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //   589: lload           10
        //   591: dup2_x1        
        //   592: pop2           
        //   593: invokedynamic   BootstrapMethod #1, test:()Ljava/util/function/Predicate;
        //   598: iconst_3       
        //   599: anewarray       Ljava/lang/Object;
        //   602: dup_x1         
        //   603: swap           
        //   604: iconst_2       
        //   605: swap           
        //   606: aastore        
        //   607: dup_x1         
        //   608: swap           
        //   609: iconst_1       
        //   610: swap           
        //   611: aastore        
        //   612: dup_x2         
        //   613: dup_x2         
        //   614: pop            
        //   615: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   618: iconst_0       
        //   619: swap           
        //   620: aastore        
        //   621: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_v:([Ljava/lang/Object;)Z
        //   624: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zW:Z
        //   627: aload_0        
        //   628: aload_0        
        //   629: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //   632: lload           6
        //   634: dup2_x1        
        //   635: pop2           
        //   636: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   641: iconst_3       
        //   642: anewarray       Ljava/lang/Object;
        //   645: dup_x1         
        //   646: swap           
        //   647: iconst_2       
        //   648: swap           
        //   649: aastore        
        //   650: dup_x1         
        //   651: swap           
        //   652: iconst_1       
        //   653: swap           
        //   654: aastore        
        //   655: dup_x2         
        //   656: dup_x2         
        //   657: pop            
        //   658: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   661: iconst_0       
        //   662: swap           
        //   663: aastore        
        //   664: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   667: aload           22
        //   669: lload_2        
        //   670: lconst_0       
        //   671: lcmp           
        //   672: iflt            736
        //   675: ifnull          734
        //   678: ifeq            753
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: aload_0        
        //   689: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //   692: lload           6
        //   694: dup2_x1        
        //   695: pop2           
        //   696: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   701: iconst_3       
        //   702: anewarray       Ljava/lang/Object;
        //   705: dup_x1         
        //   706: swap           
        //   707: iconst_2       
        //   708: swap           
        //   709: aastore        
        //   710: dup_x1         
        //   711: swap           
        //   712: iconst_1       
        //   713: swap           
        //   714: aastore        
        //   715: dup_x2         
        //   716: dup_x2         
        //   717: pop            
        //   718: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   721: iconst_0       
        //   722: swap           
        //   723: aastore        
        //   724: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: aload           22
        //   736: ifnull          750
        //   739: ifeq            753
        //   742: goto            749
        //   745: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   748: athrow         
        //   749: iconst_1       
        //   750: goto            754
        //   753: iconst_0       
        //   754: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jX:Z
        //   757: aload_0        
        //   758: lload           20
        //   760: iconst_1       
        //   761: anewarray       Ljava/lang/Object;
        //   764: dup_x2         
        //   765: dup_x2         
        //   766: pop            
        //   767: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   770: iconst_0       
        //   771: swap           
        //   772: aastore        
        //   773: invokespecial   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ny:([Ljava/lang/Object;)V
        //   776: return         
        //    StackMapTable: 00 27 FF 00 67 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 01 07 01 CD 03 43 07 01 CD 43 07 00 02 53 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 01 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 03 1E 07 01 FD 48 07 01 CD 03 4E 07 01 CD 43 07 00 02 45 07 01 CD 43 07 03 1E 02 00 F7 01 04 07 00 02 FF 00 23 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 01 FC 4D 07 01 CD 43 07 00 02 FF 00 00 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 75 07 01 CD 43 07 00 02 FF 00 00 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 F7 00 66 07 01 CD 43 07 00 02 69 07 01 CD FF 00 03 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 FF 00 01 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 03 07 00 02 01 07 01 FD 48 07 01 CD 43 07 00 02 FF 00 00 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0D 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  88     100    103    107    Ljava/lang/RuntimeException;
        //  94     108    111    115    Ljava/lang/RuntimeException;
        //  115    132    135    139    Ljava/lang/RuntimeException;
        //  129    143    146    150    Ljava/lang/RuntimeException;
        //  150    158    161    165    Ljava/lang/RuntimeException;
        //  155    177    180    184    Ljava/lang/RuntimeException;
        //  165    187    190    194    Ljava/lang/RuntimeException;
        //  459    506    509    513    Ljava/lang/RuntimeException;
        //  518    569    572    576    Ljava/lang/RuntimeException;
        //  581    681    684    688    Ljava/lang/RuntimeException;
        //  678    727    730    734    Ljava/lang/RuntimeException;
        //  734    742    745    749    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0165:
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
    
    private void Vulcan_ny(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          114655814954248
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          54788021278365
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          47144123323470
        //    37: lxor           
        //    38: lstore          8
        //    40: dup2           
        //    41: ldc2_w          138919433583874
        //    44: lxor           
        //    45: lstore          10
        //    47: dup2           
        //    48: ldc2_w          79628298871775
        //    51: lxor           
        //    52: lstore          12
        //    54: dup2           
        //    55: ldc2_w          93859979185344
        //    58: lxor           
        //    59: lstore          14
        //    61: dup2           
        //    62: ldc2_w          60886448862249
        //    65: lxor           
        //    66: lstore          16
        //    68: dup2           
        //    69: ldc2_w          12724416163295
        //    72: lxor           
        //    73: lstore          18
        //    75: dup2           
        //    76: ldc2_w          85006296488218
        //    79: lxor           
        //    80: lstore          20
        //    82: dup2           
        //    83: ldc2_w          110699747303271
        //    86: lxor           
        //    87: lstore          22
        //    89: dup2           
        //    90: ldc2_w          79033887996726
        //    93: lxor           
        //    94: lstore          24
        //    96: dup2           
        //    97: ldc2_w          4627659482927
        //   100: lxor           
        //   101: lstore          26
        //   103: dup2           
        //   104: ldc2_w          132958129518814
        //   107: lxor           
        //   108: lstore          28
        //   110: dup2           
        //   111: ldc2_w          48533131323776
        //   114: lxor           
        //   115: lstore          30
        //   117: dup2           
        //   118: ldc2_w          104971743810797
        //   121: lxor           
        //   122: lstore          32
        //   124: pop2           
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //   128: astore          34
        //   130: aload_0        
        //   131: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ef:Ljava/util/List;
        //   134: aload           34
        //   136: ifnull          246
        //   139: ifnull          230
        //   142: goto            149
        //   145: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: aload_0        
        //   150: iconst_0       
        //   151: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zb:Z
        //   154: aload_0        
        //   155: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ef:Ljava/util/List;
        //   158: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   163: astore          35
        //   165: aload           35
        //   167: invokeinterface java/util/Iterator.hasNext:()Z
        //   172: ifeq            230
        //   175: aload           35
        //   177: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   182: checkcast       Lorg/bukkit/Material;
        //   185: astore          36
        //   187: aload_0        
        //   188: dup            
        //   189: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zb:Z
        //   192: aload           36
        //   194: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //   197: ior            
        //   198: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zb:Z
        //   201: aload           34
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            214
        //   209: ifnull          3130
        //   212: aload           34
        //   214: ifnonnull       165
        //   217: lload_2        
        //   218: lconst_0       
        //   219: lcmp           
        //   220: ifle            201
        //   223: goto            230
        //   226: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload_0        
        //   231: aload           34
        //   233: ifnull          3131
        //   236: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: ifnull          3130
        //   249: aload_0        
        //   250: aload           34
        //   252: lload_2        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: ifle            3133
        //   258: ifnull          3131
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //   271: ifnull          3130
        //   274: goto            281
        //   277: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: aload_0        
        //   282: aload_0        
        //   283: aload_0        
        //   284: aload_0        
        //   285: aload_0        
        //   286: aload_0        
        //   287: aload_0        
        //   288: aload_0        
        //   289: aload_0        
        //   290: aload_0        
        //   291: aload_0        
        //   292: aload_0        
        //   293: aload_0        
        //   294: aload_0        
        //   295: aload_0        
        //   296: aload_0        
        //   297: aload_0        
        //   298: aload_0        
        //   299: aload_0        
        //   300: aload_0        
        //   301: aload_0        
        //   302: aload_0        
        //   303: aload_0        
        //   304: aload_0        
        //   305: aload_0        
        //   306: aload_0        
        //   307: aload_0        
        //   308: aload_0        
        //   309: aload_0        
        //   310: aload_0        
        //   311: aload_0        
        //   312: aload_0        
        //   313: aload_0        
        //   314: aload_0        
        //   315: aload_0        
        //   316: aload_0        
        //   317: aload_0        
        //   318: aload_0        
        //   319: aload_0        
        //   320: aload_0        
        //   321: aload_0        
        //   322: aload_0        
        //   323: aload_0        
        //   324: aload_0        
        //   325: aload_0        
        //   326: aload_0        
        //   327: aload_0        
        //   328: aload_0        
        //   329: aload_0        
        //   330: aload_0        
        //   331: aload_0        
        //   332: aload_0        
        //   333: aload_0        
        //   334: aload_0        
        //   335: aload_0        
        //   336: aload_0        
        //   337: aload_0        
        //   338: aload_0        
        //   339: aload_0        
        //   340: aload_0        
        //   341: aload_0        
        //   342: aload_0        
        //   343: aload_0        
        //   344: iconst_0       
        //   345: dup_x1         
        //   346: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z1:Z
        //   349: dup_x1         
        //   350: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zx:Z
        //   353: dup_x1         
        //   354: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ju:Z
        //   357: dup_x1         
        //   358: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jd:Z
        //   361: dup_x1         
        //   362: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j1:Z
        //   365: dup_x1         
        //   366: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:Z
        //   369: dup_x1         
        //   370: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //   373: dup_x1         
        //   374: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zr:Z
        //   377: dup_x1         
        //   378: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zZ:Z
        //   381: dup_x1         
        //   382: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:Z
        //   385: dup_x1         
        //   386: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:Z
        //   389: dup_x1         
        //   390: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z:Z
        //   393: dup_x1         
        //   394: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Co:Z
        //   397: dup_x1         
        //   398: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cp:Z
        //   401: dup_x1         
        //   402: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CH:Z
        //   405: dup_x1         
        //   406: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_r:Z
        //   409: dup_x1         
        //   410: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_v:Z
        //   413: dup_x1         
        //   414: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zy:Z
        //   417: dup_x1         
        //   418: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zU:Z
        //   421: dup_x1         
        //   422: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_N:Z
        //   425: dup_x1         
        //   426: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zs:Z
        //   429: dup_x1         
        //   430: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E4:Z
        //   433: dup_x1         
        //   434: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_V:Z
        //   437: dup_x1         
        //   438: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CC:Z
        //   441: dup_x1         
        //   442: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C_:Z
        //   445: dup_x1         
        //   446: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CW:Z
        //   449: dup_x1         
        //   450: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:Z
        //   453: dup_x1         
        //   454: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zg:Z
        //   457: dup_x1         
        //   458: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Em:Z
        //   461: dup_x1         
        //   462: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:Z
        //   465: dup_x1         
        //   466: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cc:Z
        //   469: dup_x1         
        //   470: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //   473: dup_x1         
        //   474: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //   477: dup_x1         
        //   478: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jn:Z
        //   481: dup_x1         
        //   482: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //   485: dup_x1         
        //   486: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //   489: dup_x1         
        //   490: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:Z
        //   493: dup_x1         
        //   494: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jo:Z
        //   497: dup_x1         
        //   498: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //   501: dup_x1         
        //   502: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:Z
        //   505: dup_x1         
        //   506: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:Z
        //   509: dup_x1         
        //   510: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //   513: dup_x1         
        //   514: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jw:Z
        //   517: dup_x1         
        //   518: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_js:Z
        //   521: dup_x1         
        //   522: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:Z
        //   525: dup_x1         
        //   526: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //   529: dup_x1         
        //   530: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //   533: dup_x1         
        //   534: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:Z
        //   537: dup_x1         
        //   538: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E:Z
        //   541: dup_x1         
        //   542: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //   545: dup_x1         
        //   546: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //   549: dup_x1         
        //   550: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zw:Z
        //   553: dup_x1         
        //   554: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:Z
        //   557: dup_x1         
        //   558: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zm:Z
        //   561: dup_x1         
        //   562: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //   565: dup_x1         
        //   566: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //   569: dup_x1         
        //   570: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //   573: dup_x1         
        //   574: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //   577: dup_x1         
        //   578: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //   581: dup_x1         
        //   582: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //   585: dup_x1         
        //   586: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //   589: dup_x1         
        //   590: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //   593: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   596: aload_0        
        //   597: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //   600: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   605: astore          35
        //   607: aload           35
        //   609: invokeinterface java/util/Iterator.hasNext:()Z
        //   614: ifeq            2644
        //   617: aload           35
        //   619: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   624: checkcast       Lorg/bukkit/Material;
        //   627: astore          36
        //   629: aload_0        
        //   630: lload_2        
        //   631: lconst_0       
        //   632: lcmp           
        //   633: iflt            2666
        //   636: dup            
        //   637: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   640: aload           34
        //   642: ifnull          2662
        //   645: aload           36
        //   647: getstatic       org/bukkit/Material.SLIME_BLOCK:Lorg/bukkit/Material;
        //   650: if_acmpne       668
        //   653: goto            660
        //   656: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   659: athrow         
        //   660: iconst_1       
        //   661: goto            669
        //   664: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   667: athrow         
        //   668: iconst_0       
        //   669: ior            
        //   670: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   673: aload_0        
        //   674: dup            
        //   675: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //   678: aload           36
        //   680: getstatic       org/bukkit/Material.WATER:Lorg/bukkit/Material;
        //   683: lload_2        
        //   684: lconst_0       
        //   685: lcmp           
        //   686: ifle            716
        //   689: aload           34
        //   691: ifnull          716
        //   694: if_acmpeq       719
        //   697: goto            704
        //   700: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   703: athrow         
        //   704: aload           36
        //   706: getstatic       org/bukkit/Material.LAVA:Lorg/bukkit/Material;
        //   709: goto            716
        //   712: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   715: athrow         
        //   716: if_acmpne       727
        //   719: iconst_1       
        //   720: goto            728
        //   723: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   726: athrow         
        //   727: iconst_0       
        //   728: lload_2        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: ifle            752
        //   734: ior            
        //   735: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //   738: aload_0        
        //   739: dup            
        //   740: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //   743: aload           36
        //   745: getstatic       org/bukkit/Material.COBWEB:Lorg/bukkit/Material;
        //   748: if_acmpne       759
        //   751: iconst_1       
        //   752: goto            760
        //   755: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   758: athrow         
        //   759: iconst_0       
        //   760: lload_2        
        //   761: lconst_0       
        //   762: lcmp           
        //   763: iflt            784
        //   766: ior            
        //   767: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //   770: aload_0        
        //   771: dup            
        //   772: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //   775: aload           36
        //   777: getstatic       org/bukkit/Material.FLOWER_POT:Lorg/bukkit/Material;
        //   780: if_acmpne       791
        //   783: iconst_1       
        //   784: goto            792
        //   787: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   790: athrow         
        //   791: iconst_0       
        //   792: lload_2        
        //   793: lconst_0       
        //   794: lcmp           
        //   795: iflt            816
        //   798: ior            
        //   799: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //   802: aload_0        
        //   803: dup            
        //   804: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zm:Z
        //   807: aload           36
        //   809: getstatic       org/bukkit/Material.END_PORTAL_FRAME:Lorg/bukkit/Material;
        //   812: if_acmpne       823
        //   815: iconst_1       
        //   816: goto            824
        //   819: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   822: athrow         
        //   823: iconst_0       
        //   824: lload_2        
        //   825: lconst_0       
        //   826: lcmp           
        //   827: ifle            848
        //   830: ior            
        //   831: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zm:Z
        //   834: aload_0        
        //   835: dup            
        //   836: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //   839: aload           36
        //   841: getstatic       org/bukkit/Material.DAYLIGHT_DETECTOR:Lorg/bukkit/Material;
        //   844: if_acmpne       855
        //   847: iconst_1       
        //   848: goto            856
        //   851: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   854: athrow         
        //   855: iconst_0       
        //   856: lload_2        
        //   857: lconst_0       
        //   858: lcmp           
        //   859: ifle            880
        //   862: ior            
        //   863: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //   866: aload_0        
        //   867: dup            
        //   868: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //   871: aload           36
        //   873: getstatic       org/bukkit/Material.BREWING_STAND:Lorg/bukkit/Material;
        //   876: if_acmpne       887
        //   879: iconst_1       
        //   880: goto            888
        //   883: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   886: athrow         
        //   887: iconst_0       
        //   888: ior            
        //   889: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //   892: aload_0        
        //   893: dup            
        //   894: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //   897: aload           36
        //   899: getstatic       org/bukkit/Material.ICE:Lorg/bukkit/Material;
        //   902: aload           34
        //   904: lload_2        
        //   905: lconst_0       
        //   906: lcmp           
        //   907: ifle            943
        //   910: ifnull          935
        //   913: if_acmpeq       971
        //   916: goto            923
        //   919: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   922: athrow         
        //   923: aload           36
        //   925: getstatic       org/bukkit/Material.PACKED_ICE:Lorg/bukkit/Material;
        //   928: goto            935
        //   931: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   934: athrow         
        //   935: lload_2        
        //   936: lconst_0       
        //   937: lcmp           
        //   938: iflt            968
        //   941: aload           34
        //   943: ifnull          968
        //   946: if_acmpeq       971
        //   949: goto            956
        //   952: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   955: athrow         
        //   956: aload           36
        //   958: getstatic       org/bukkit/Material.FROSTED_ICE:Lorg/bukkit/Material;
        //   961: goto            968
        //   964: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   967: athrow         
        //   968: if_acmpne       979
        //   971: iconst_1       
        //   972: goto            980
        //   975: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   978: athrow         
        //   979: iconst_0       
        //   980: lload_2        
        //   981: lconst_0       
        //   982: lcmp           
        //   983: ifle            1004
        //   986: ior            
        //   987: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //   990: aload_0        
        //   991: dup            
        //   992: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_js:Z
        //   995: aload           36
        //   997: getstatic       org/bukkit/Material.SNOW:Lorg/bukkit/Material;
        //  1000: if_acmpne       1011
        //  1003: iconst_1       
        //  1004: goto            1012
        //  1007: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1010: athrow         
        //  1011: iconst_0       
        //  1012: ior            
        //  1013: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_js:Z
        //  1016: aload_0        
        //  1017: dup            
        //  1018: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jw:Z
        //  1021: aload           36
        //  1023: getstatic       org/bukkit/Material.ANVIL:Lorg/bukkit/Material;
        //  1026: aload           34
        //  1028: lload_2        
        //  1029: lconst_0       
        //  1030: lcmp           
        //  1031: iflt            1067
        //  1034: ifnull          1059
        //  1037: if_acmpeq       1095
        //  1040: goto            1047
        //  1043: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1046: athrow         
        //  1047: aload           36
        //  1049: getstatic       org/bukkit/Material.CHIPPED_ANVIL:Lorg/bukkit/Material;
        //  1052: goto            1059
        //  1055: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1058: athrow         
        //  1059: lload_2        
        //  1060: lconst_0       
        //  1061: lcmp           
        //  1062: ifle            1092
        //  1065: aload           34
        //  1067: ifnull          1092
        //  1070: if_acmpeq       1095
        //  1073: goto            1080
        //  1076: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1079: athrow         
        //  1080: aload           36
        //  1082: getstatic       org/bukkit/Material.DAMAGED_ANVIL:Lorg/bukkit/Material;
        //  1085: goto            1092
        //  1088: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1091: athrow         
        //  1092: if_acmpne       1103
        //  1095: iconst_1       
        //  1096: goto            1104
        //  1099: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1102: athrow         
        //  1103: iconst_0       
        //  1104: lload_2        
        //  1105: lconst_0       
        //  1106: lcmp           
        //  1107: ifle            1128
        //  1110: ior            
        //  1111: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jw:Z
        //  1114: aload_0        
        //  1115: dup            
        //  1116: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //  1119: aload           36
        //  1121: getstatic       org/bukkit/Material.REPEATER:Lorg/bukkit/Material;
        //  1124: if_acmpne       1135
        //  1127: iconst_1       
        //  1128: goto            1136
        //  1131: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1134: athrow         
        //  1135: iconst_0       
        //  1136: lload_2        
        //  1137: lconst_0       
        //  1138: lcmp           
        //  1139: ifle            1160
        //  1142: ior            
        //  1143: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //  1146: aload_0        
        //  1147: dup            
        //  1148: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jo:Z
        //  1151: aload           36
        //  1153: getstatic       org/bukkit/Material.HOPPER:Lorg/bukkit/Material;
        //  1156: if_acmpne       1167
        //  1159: iconst_1       
        //  1160: goto            1168
        //  1163: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1166: athrow         
        //  1167: iconst_0       
        //  1168: lload_2        
        //  1169: lconst_0       
        //  1170: lcmp           
        //  1171: ifle            1192
        //  1174: ior            
        //  1175: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jo:Z
        //  1178: aload_0        
        //  1179: dup            
        //  1180: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //  1183: aload           36
        //  1185: getstatic       org/bukkit/Material.LILY_PAD:Lorg/bukkit/Material;
        //  1188: if_acmpne       1199
        //  1191: iconst_1       
        //  1192: goto            1200
        //  1195: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1198: athrow         
        //  1199: iconst_0       
        //  1200: ior            
        //  1201: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //  1204: aload_0        
        //  1205: dup            
        //  1206: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //  1209: aload           36
        //  1211: getstatic       org/bukkit/Material.PISTON:Lorg/bukkit/Material;
        //  1214: aload           34
        //  1216: lload_2        
        //  1217: lconst_0       
        //  1218: lcmp           
        //  1219: iflt            1249
        //  1222: ifnull          1247
        //  1225: if_acmpeq       1316
        //  1228: goto            1235
        //  1231: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1234: athrow         
        //  1235: aload           36
        //  1237: getstatic       org/bukkit/Material.PISTON_HEAD:Lorg/bukkit/Material;
        //  1240: goto            1247
        //  1243: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1246: athrow         
        //  1247: aload           34
        //  1249: lload_2        
        //  1250: lconst_0       
        //  1251: lcmp           
        //  1252: ifle            1288
        //  1255: ifnull          1280
        //  1258: if_acmpeq       1316
        //  1261: goto            1268
        //  1264: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1267: athrow         
        //  1268: aload           36
        //  1270: getstatic       org/bukkit/Material.MOVING_PISTON:Lorg/bukkit/Material;
        //  1273: goto            1280
        //  1276: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1279: athrow         
        //  1280: lload_2        
        //  1281: lconst_0       
        //  1282: lcmp           
        //  1283: iflt            1313
        //  1286: aload           34
        //  1288: ifnull          1313
        //  1291: if_acmpeq       1316
        //  1294: goto            1301
        //  1297: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1300: athrow         
        //  1301: aload           36
        //  1303: getstatic       org/bukkit/Material.STICKY_PISTON:Lorg/bukkit/Material;
        //  1306: goto            1313
        //  1309: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1312: athrow         
        //  1313: if_acmpne       1324
        //  1316: iconst_1       
        //  1317: goto            1325
        //  1320: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1323: athrow         
        //  1324: iconst_0       
        //  1325: lload_2        
        //  1326: lconst_0       
        //  1327: lcmp           
        //  1328: iflt            1349
        //  1331: ior            
        //  1332: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //  1335: aload_0        
        //  1336: dup            
        //  1337: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Em:Z
        //  1340: aload           36
        //  1342: getstatic       org/bukkit/Material.CONDUIT:Lorg/bukkit/Material;
        //  1345: if_acmpne       1356
        //  1348: iconst_1       
        //  1349: goto            1357
        //  1352: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1355: athrow         
        //  1356: iconst_0       
        //  1357: lload_2        
        //  1358: lconst_0       
        //  1359: lcmp           
        //  1360: iflt            1381
        //  1363: ior            
        //  1364: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Em:Z
        //  1367: aload_0        
        //  1368: dup            
        //  1369: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_V:Z
        //  1372: aload           36
        //  1374: getstatic       org/bukkit/Material.SEA_PICKLE:Lorg/bukkit/Material;
        //  1377: if_acmpne       1388
        //  1380: iconst_1       
        //  1381: goto            1389
        //  1384: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1387: athrow         
        //  1388: iconst_0       
        //  1389: ior            
        //  1390: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_V:Z
        //  1393: aload_0        
        //  1394: dup            
        //  1395: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zs:Z
        //  1398: aload           36
        //  1400: getstatic       org/bukkit/Material.KELP:Lorg/bukkit/Material;
        //  1403: lload_2        
        //  1404: lconst_0       
        //  1405: lcmp           
        //  1406: ifle            1436
        //  1409: aload           34
        //  1411: ifnull          1436
        //  1414: if_acmpeq       1439
        //  1417: goto            1424
        //  1420: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1423: athrow         
        //  1424: aload           36
        //  1426: getstatic       org/bukkit/Material.KELP_PLANT:Lorg/bukkit/Material;
        //  1429: goto            1436
        //  1432: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1435: athrow         
        //  1436: if_acmpne       1447
        //  1439: iconst_1       
        //  1440: goto            1448
        //  1443: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1446: athrow         
        //  1447: iconst_0       
        //  1448: lload_2        
        //  1449: lconst_0       
        //  1450: lcmp           
        //  1451: iflt            1472
        //  1454: ior            
        //  1455: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zs:Z
        //  1458: aload_0        
        //  1459: dup            
        //  1460: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_N:Z
        //  1463: aload           36
        //  1465: getstatic       org/bukkit/Material.TURTLE_EGG:Lorg/bukkit/Material;
        //  1468: if_acmpne       1479
        //  1471: iconst_1       
        //  1472: goto            1480
        //  1475: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1478: athrow         
        //  1479: iconst_0       
        //  1480: lload_2        
        //  1481: lconst_0       
        //  1482: lcmp           
        //  1483: ifle            1504
        //  1486: ior            
        //  1487: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_N:Z
        //  1490: aload_0        
        //  1491: dup            
        //  1492: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zU:Z
        //  1495: aload           36
        //  1497: getstatic       org/bukkit/Material.END_ROD:Lorg/bukkit/Material;
        //  1500: if_acmpne       1511
        //  1503: iconst_1       
        //  1504: goto            1512
        //  1507: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1510: athrow         
        //  1511: iconst_0       
        //  1512: ior            
        //  1513: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zU:Z
        //  1516: aload_0        
        //  1517: dup            
        //  1518: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_v:Z
        //  1521: aload           36
        //  1523: iconst_1       
        //  1524: anewarray       Ljava/lang/Object;
        //  1527: dup_x1         
        //  1528: swap           
        //  1529: iconst_0       
        //  1530: swap           
        //  1531: aastore        
        //  1532: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jM:([Ljava/lang/Object;)Z
        //  1535: ior            
        //  1536: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_v:Z
        //  1539: aload_0        
        //  1540: dup            
        //  1541: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_r:Z
        //  1544: aload           36
        //  1546: lload_2        
        //  1547: lconst_0       
        //  1548: lcmp           
        //  1549: iflt            1580
        //  1552: iconst_1       
        //  1553: anewarray       Ljava/lang/Object;
        //  1556: dup_x1         
        //  1557: swap           
        //  1558: iconst_0       
        //  1559: swap           
        //  1560: aastore        
        //  1561: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1564: aload           34
        //  1566: ifnull          1601
        //  1569: ior            
        //  1570: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_r:Z
        //  1573: aload_0        
        //  1574: dup            
        //  1575: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:Z
        //  1578: aload           36
        //  1580: getstatic       org/bukkit/Material.CAULDRON:Lorg/bukkit/Material;
        //  1583: if_acmpne       1604
        //  1586: goto            1593
        //  1589: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1592: athrow         
        //  1593: iconst_1       
        //  1594: goto            1601
        //  1597: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1600: athrow         
        //  1601: goto            1605
        //  1604: iconst_0       
        //  1605: lload_2        
        //  1606: lconst_0       
        //  1607: lcmp           
        //  1608: iflt            1629
        //  1611: ior            
        //  1612: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:Z
        //  1615: aload_0        
        //  1616: dup            
        //  1617: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ju:Z
        //  1620: aload           36
        //  1622: getstatic       org/bukkit/Material.CAKE:Lorg/bukkit/Material;
        //  1625: if_acmpne       1636
        //  1628: iconst_1       
        //  1629: goto            1637
        //  1632: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1635: athrow         
        //  1636: iconst_0       
        //  1637: ior            
        //  1638: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ju:Z
        //  1641: aload_0        
        //  1642: dup            
        //  1643: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:Z
        //  1646: aload           36
        //  1648: iconst_1       
        //  1649: anewarray       Ljava/lang/Object;
        //  1652: dup_x1         
        //  1653: swap           
        //  1654: iconst_0       
        //  1655: swap           
        //  1656: aastore        
        //  1657: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jo:([Ljava/lang/Object;)Z
        //  1660: ior            
        //  1661: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:Z
        //  1664: aload_0        
        //  1665: dup            
        //  1666: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z:Z
        //  1669: aload           36
        //  1671: iconst_1       
        //  1672: anewarray       Ljava/lang/Object;
        //  1675: dup_x1         
        //  1676: swap           
        //  1677: iconst_0       
        //  1678: swap           
        //  1679: aastore        
        //  1680: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j7:([Ljava/lang/Object;)Z
        //  1683: ior            
        //  1684: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z:Z
        //  1687: aload_0        
        //  1688: dup            
        //  1689: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Co:Z
        //  1692: aload           36
        //  1694: iconst_1       
        //  1695: anewarray       Ljava/lang/Object;
        //  1698: dup_x1         
        //  1699: swap           
        //  1700: iconst_0       
        //  1701: swap           
        //  1702: aastore        
        //  1703: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_J:([Ljava/lang/Object;)Z
        //  1706: ior            
        //  1707: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Co:Z
        //  1710: aload_0        
        //  1711: dup            
        //  1712: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:Z
        //  1715: aload           36
        //  1717: iconst_1       
        //  1718: anewarray       Ljava/lang/Object;
        //  1721: dup_x1         
        //  1722: swap           
        //  1723: iconst_0       
        //  1724: swap           
        //  1725: aastore        
        //  1726: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jf:([Ljava/lang/Object;)Z
        //  1729: ior            
        //  1730: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:Z
        //  1733: aload_0        
        //  1734: dup            
        //  1735: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zg:Z
        //  1738: aload           36
        //  1740: iconst_1       
        //  1741: anewarray       Ljava/lang/Object;
        //  1744: dup_x1         
        //  1745: swap           
        //  1746: iconst_0       
        //  1747: swap           
        //  1748: aastore        
        //  1749: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_E:([Ljava/lang/Object;)Z
        //  1752: ior            
        //  1753: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zg:Z
        //  1756: aload_0        
        //  1757: dup            
        //  1758: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z1:Z
        //  1761: aload           36
        //  1763: iconst_1       
        //  1764: anewarray       Ljava/lang/Object;
        //  1767: dup_x1         
        //  1768: swap           
        //  1769: iconst_0       
        //  1770: swap           
        //  1771: aastore        
        //  1772: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_B:([Ljava/lang/Object;)Z
        //  1775: ior            
        //  1776: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z1:Z
        //  1779: aload_0        
        //  1780: dup            
        //  1781: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zx:Z
        //  1784: aload           36
        //  1786: iconst_1       
        //  1787: anewarray       Ljava/lang/Object;
        //  1790: dup_x1         
        //  1791: swap           
        //  1792: iconst_0       
        //  1793: swap           
        //  1794: aastore        
        //  1795: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_f:([Ljava/lang/Object;)Z
        //  1798: ior            
        //  1799: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zx:Z
        //  1802: aload_0        
        //  1803: dup            
        //  1804: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jd:Z
        //  1807: aload           36
        //  1809: lload           16
        //  1811: iconst_2       
        //  1812: anewarray       Ljava/lang/Object;
        //  1815: dup_x2         
        //  1816: dup_x2         
        //  1817: pop            
        //  1818: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1821: iconst_1       
        //  1822: swap           
        //  1823: aastore        
        //  1824: dup_x1         
        //  1825: swap           
        //  1826: iconst_0       
        //  1827: swap           
        //  1828: aastore        
        //  1829: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_a:([Ljava/lang/Object;)Z
        //  1832: ior            
        //  1833: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jd:Z
        //  1836: aload_0        
        //  1837: dup            
        //  1838: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j1:Z
        //  1841: lload           22
        //  1843: aload           36
        //  1845: iconst_2       
        //  1846: anewarray       Ljava/lang/Object;
        //  1849: dup_x1         
        //  1850: swap           
        //  1851: iconst_1       
        //  1852: swap           
        //  1853: aastore        
        //  1854: dup_x2         
        //  1855: dup_x2         
        //  1856: pop            
        //  1857: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1860: iconst_0       
        //  1861: swap           
        //  1862: aastore        
        //  1863: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jv:([Ljava/lang/Object;)Z
        //  1866: ior            
        //  1867: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j1:Z
        //  1870: aload_0        
        //  1871: dup            
        //  1872: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CC:Z
        //  1875: aload           36
        //  1877: iconst_1       
        //  1878: anewarray       Ljava/lang/Object;
        //  1881: dup_x1         
        //  1882: swap           
        //  1883: iconst_0       
        //  1884: swap           
        //  1885: aastore        
        //  1886: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan__:([Ljava/lang/Object;)Z
        //  1889: ior            
        //  1890: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CC:Z
        //  1893: aload_0        
        //  1894: dup            
        //  1895: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zy:Z
        //  1898: aload           36
        //  1900: iconst_1       
        //  1901: anewarray       Ljava/lang/Object;
        //  1904: dup_x1         
        //  1905: swap           
        //  1906: iconst_0       
        //  1907: swap           
        //  1908: aastore        
        //  1909: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_x:([Ljava/lang/Object;)Z
        //  1912: ior            
        //  1913: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zy:Z
        //  1916: aload_0        
        //  1917: dup            
        //  1918: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C_:Z
        //  1921: aload           36
        //  1923: iconst_1       
        //  1924: anewarray       Ljava/lang/Object;
        //  1927: dup_x1         
        //  1928: swap           
        //  1929: iconst_0       
        //  1930: swap           
        //  1931: aastore        
        //  1932: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jl:([Ljava/lang/Object;)Z
        //  1935: ior            
        //  1936: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C_:Z
        //  1939: aload_0        
        //  1940: dup            
        //  1941: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:Z
        //  1944: aload           36
        //  1946: iconst_1       
        //  1947: anewarray       Ljava/lang/Object;
        //  1950: dup_x1         
        //  1951: swap           
        //  1952: iconst_0       
        //  1953: swap           
        //  1954: aastore        
        //  1955: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_s:([Ljava/lang/Object;)Z
        //  1958: ior            
        //  1959: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:Z
        //  1962: aload_0        
        //  1963: dup            
        //  1964: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zr:Z
        //  1967: aload           36
        //  1969: iconst_1       
        //  1970: anewarray       Ljava/lang/Object;
        //  1973: dup_x1         
        //  1974: swap           
        //  1975: iconst_0       
        //  1976: swap           
        //  1977: aastore        
        //  1978: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_e:([Ljava/lang/Object;)Z
        //  1981: ior            
        //  1982: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zr:Z
        //  1985: aload_0        
        //  1986: dup            
        //  1987: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zZ:Z
        //  1990: aload           36
        //  1992: iconst_1       
        //  1993: anewarray       Ljava/lang/Object;
        //  1996: dup_x1         
        //  1997: swap           
        //  1998: iconst_0       
        //  1999: swap           
        //  2000: aastore        
        //  2001: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jX:([Ljava/lang/Object;)Z
        //  2004: ior            
        //  2005: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zZ:Z
        //  2008: aload_0        
        //  2009: dup            
        //  2010: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //  2013: aload           36
        //  2015: lload           32
        //  2017: iconst_2       
        //  2018: anewarray       Ljava/lang/Object;
        //  2021: dup_x2         
        //  2022: dup_x2         
        //  2023: pop            
        //  2024: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2027: iconst_1       
        //  2028: swap           
        //  2029: aastore        
        //  2030: dup_x1         
        //  2031: swap           
        //  2032: iconst_0       
        //  2033: swap           
        //  2034: aastore        
        //  2035: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jd:([Ljava/lang/Object;)Z
        //  2038: ior            
        //  2039: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //  2042: aload_0        
        //  2043: dup            
        //  2044: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //  2047: aload           36
        //  2049: iconst_1       
        //  2050: anewarray       Ljava/lang/Object;
        //  2053: dup_x1         
        //  2054: swap           
        //  2055: iconst_0       
        //  2056: swap           
        //  2057: aastore        
        //  2058: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_V:([Ljava/lang/Object;)Z
        //  2061: ior            
        //  2062: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //  2065: aload_0        
        //  2066: dup            
        //  2067: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //  2070: lload           24
        //  2072: aload           36
        //  2074: iconst_2       
        //  2075: anewarray       Ljava/lang/Object;
        //  2078: dup_x1         
        //  2079: swap           
        //  2080: iconst_1       
        //  2081: swap           
        //  2082: aastore        
        //  2083: dup_x2         
        //  2084: dup_x2         
        //  2085: pop            
        //  2086: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2089: iconst_0       
        //  2090: swap           
        //  2091: aastore        
        //  2092: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jj:([Ljava/lang/Object;)Z
        //  2095: ior            
        //  2096: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //  2099: aload_0        
        //  2100: dup            
        //  2101: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E:Z
        //  2104: aload           36
        //  2106: lload           20
        //  2108: iconst_2       
        //  2109: anewarray       Ljava/lang/Object;
        //  2112: dup_x2         
        //  2113: dup_x2         
        //  2114: pop            
        //  2115: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2118: iconst_1       
        //  2119: swap           
        //  2120: aastore        
        //  2121: dup_x1         
        //  2122: swap           
        //  2123: iconst_0       
        //  2124: swap           
        //  2125: aastore        
        //  2126: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jL:([Ljava/lang/Object;)Z
        //  2129: ior            
        //  2130: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E:Z
        //  2133: aload_0        
        //  2134: dup            
        //  2135: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //  2138: aload           36
        //  2140: iconst_1       
        //  2141: anewarray       Ljava/lang/Object;
        //  2144: dup_x1         
        //  2145: swap           
        //  2146: iconst_0       
        //  2147: swap           
        //  2148: aastore        
        //  2149: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j:([Ljava/lang/Object;)Z
        //  2152: ior            
        //  2153: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //  2156: aload_0        
        //  2157: dup            
        //  2158: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //  2161: aload           36
        //  2163: iconst_1       
        //  2164: anewarray       Ljava/lang/Object;
        //  2167: dup_x1         
        //  2168: swap           
        //  2169: iconst_0       
        //  2170: swap           
        //  2171: aastore        
        //  2172: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jh:([Ljava/lang/Object;)Z
        //  2175: ior            
        //  2176: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //  2179: aload_0        
        //  2180: dup            
        //  2181: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:Z
        //  2184: aload           36
        //  2186: iconst_1       
        //  2187: anewarray       Ljava/lang/Object;
        //  2190: dup_x1         
        //  2191: swap           
        //  2192: iconst_0       
        //  2193: swap           
        //  2194: aastore        
        //  2195: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_n:([Ljava/lang/Object;)Z
        //  2198: ior            
        //  2199: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:Z
        //  2202: aload_0        
        //  2203: dup            
        //  2204: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //  2207: aload           36
        //  2209: iconst_1       
        //  2210: anewarray       Ljava/lang/Object;
        //  2213: dup_x1         
        //  2214: swap           
        //  2215: iconst_0       
        //  2216: swap           
        //  2217: aastore        
        //  2218: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_d:([Ljava/lang/Object;)Z
        //  2221: ior            
        //  2222: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //  2225: aload_0        
        //  2226: dup            
        //  2227: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //  2230: lload           26
        //  2232: aload           36
        //  2234: iconst_2       
        //  2235: anewarray       Ljava/lang/Object;
        //  2238: dup_x1         
        //  2239: swap           
        //  2240: iconst_1       
        //  2241: swap           
        //  2242: aastore        
        //  2243: dup_x2         
        //  2244: dup_x2         
        //  2245: pop            
        //  2246: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2249: iconst_0       
        //  2250: swap           
        //  2251: aastore        
        //  2252: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jA:([Ljava/lang/Object;)Z
        //  2255: ior            
        //  2256: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //  2259: aload_0        
        //  2260: dup            
        //  2261: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:Z
        //  2264: aload           36
        //  2266: iconst_1       
        //  2267: anewarray       Ljava/lang/Object;
        //  2270: dup_x1         
        //  2271: swap           
        //  2272: iconst_0       
        //  2273: swap           
        //  2274: aastore        
        //  2275: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_p:([Ljava/lang/Object;)Z
        //  2278: ior            
        //  2279: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:Z
        //  2282: aload_0        
        //  2283: dup            
        //  2284: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //  2287: aload           36
        //  2289: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //  2292: ior            
        //  2293: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //  2296: aload_0        
        //  2297: dup            
        //  2298: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:Z
        //  2301: aload           36
        //  2303: iconst_1       
        //  2304: anewarray       Ljava/lang/Object;
        //  2307: dup_x1         
        //  2308: swap           
        //  2309: iconst_0       
        //  2310: swap           
        //  2311: aastore        
        //  2312: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jY:([Ljava/lang/Object;)Z
        //  2315: ior            
        //  2316: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:Z
        //  2319: aload_0        
        //  2320: dup            
        //  2321: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jn:Z
        //  2324: aload           36
        //  2326: iconst_1       
        //  2327: anewarray       Ljava/lang/Object;
        //  2330: dup_x1         
        //  2331: swap           
        //  2332: iconst_0       
        //  2333: swap           
        //  2334: aastore        
        //  2335: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jg:([Ljava/lang/Object;)Z
        //  2338: ior            
        //  2339: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jn:Z
        //  2342: aload_0        
        //  2343: dup            
        //  2344: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //  2347: lload           14
        //  2349: aload           36
        //  2351: iconst_2       
        //  2352: anewarray       Ljava/lang/Object;
        //  2355: dup_x1         
        //  2356: swap           
        //  2357: iconst_1       
        //  2358: swap           
        //  2359: aastore        
        //  2360: dup_x2         
        //  2361: dup_x2         
        //  2362: pop            
        //  2363: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2366: iconst_0       
        //  2367: swap           
        //  2368: aastore        
        //  2369: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_y:([Ljava/lang/Object;)Z
        //  2372: ior            
        //  2373: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //  2376: aload_0        
        //  2377: dup            
        //  2378: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //  2381: lload           10
        //  2383: aload           36
        //  2385: iconst_2       
        //  2386: anewarray       Ljava/lang/Object;
        //  2389: dup_x1         
        //  2390: swap           
        //  2391: iconst_1       
        //  2392: swap           
        //  2393: aastore        
        //  2394: dup_x2         
        //  2395: dup_x2         
        //  2396: pop            
        //  2397: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2400: iconst_0       
        //  2401: swap           
        //  2402: aastore        
        //  2403: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_X:([Ljava/lang/Object;)Z
        //  2406: ior            
        //  2407: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //  2410: aload_0        
        //  2411: dup            
        //  2412: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cc:Z
        //  2415: aload           36
        //  2417: lload           8
        //  2419: iconst_2       
        //  2420: anewarray       Ljava/lang/Object;
        //  2423: dup_x2         
        //  2424: dup_x2         
        //  2425: pop            
        //  2426: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2429: iconst_1       
        //  2430: swap           
        //  2431: aastore        
        //  2432: dup_x1         
        //  2433: swap           
        //  2434: iconst_0       
        //  2435: swap           
        //  2436: aastore        
        //  2437: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_js:([Ljava/lang/Object;)Z
        //  2440: ior            
        //  2441: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cc:Z
        //  2444: aload_0        
        //  2445: dup            
        //  2446: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E4:Z
        //  2449: aload           36
        //  2451: iconst_1       
        //  2452: anewarray       Ljava/lang/Object;
        //  2455: dup_x1         
        //  2456: swap           
        //  2457: iconst_0       
        //  2458: swap           
        //  2459: aastore        
        //  2460: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jr:([Ljava/lang/Object;)Z
        //  2463: ior            
        //  2464: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E4:Z
        //  2467: aload_0        
        //  2468: dup            
        //  2469: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:Z
        //  2472: aload           36
        //  2474: iconst_1       
        //  2475: anewarray       Ljava/lang/Object;
        //  2478: dup_x1         
        //  2479: swap           
        //  2480: iconst_0       
        //  2481: swap           
        //  2482: aastore        
        //  2483: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jW:([Ljava/lang/Object;)Z
        //  2486: ior            
        //  2487: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:Z
        //  2490: aload_0        
        //  2491: dup            
        //  2492: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:Z
        //  2495: aload           36
        //  2497: iconst_1       
        //  2498: anewarray       Ljava/lang/Object;
        //  2501: dup_x1         
        //  2502: swap           
        //  2503: iconst_0       
        //  2504: swap           
        //  2505: aastore        
        //  2506: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_L:([Ljava/lang/Object;)Z
        //  2509: ior            
        //  2510: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:Z
        //  2513: aload_0        
        //  2514: dup            
        //  2515: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CW:Z
        //  2518: aload           36
        //  2520: iconst_1       
        //  2521: anewarray       Ljava/lang/Object;
        //  2524: dup_x1         
        //  2525: swap           
        //  2526: iconst_0       
        //  2527: swap           
        //  2528: aastore        
        //  2529: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jc:([Ljava/lang/Object;)Z
        //  2532: ior            
        //  2533: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CW:Z
        //  2536: aload_0        
        //  2537: dup            
        //  2538: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CH:Z
        //  2541: aload           36
        //  2543: iconst_1       
        //  2544: anewarray       Ljava/lang/Object;
        //  2547: dup_x1         
        //  2548: swap           
        //  2549: iconst_0       
        //  2550: swap           
        //  2551: aastore        
        //  2552: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Y:([Ljava/lang/Object;)Z
        //  2555: ior            
        //  2556: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CH:Z
        //  2559: aload_0        
        //  2560: dup            
        //  2561: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cp:Z
        //  2564: aload           36
        //  2566: iconst_1       
        //  2567: anewarray       Ljava/lang/Object;
        //  2570: dup_x1         
        //  2571: swap           
        //  2572: iconst_0       
        //  2573: swap           
        //  2574: aastore        
        //  2575: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jU:([Ljava/lang/Object;)Z
        //  2578: ior            
        //  2579: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cp:Z
        //  2582: aload_0        
        //  2583: dup            
        //  2584: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zw:Z
        //  2587: aload           36
        //  2589: iconst_1       
        //  2590: anewarray       Ljava/lang/Object;
        //  2593: dup_x1         
        //  2594: swap           
        //  2595: iconst_0       
        //  2596: swap           
        //  2597: aastore        
        //  2598: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_P:([Ljava/lang/Object;)Z
        //  2601: ior            
        //  2602: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zw:Z
        //  2605: aload_0        
        //  2606: dup            
        //  2607: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:Z
        //  2610: lload           12
        //  2612: aload           36
        //  2614: iconst_2       
        //  2615: anewarray       Ljava/lang/Object;
        //  2618: dup_x1         
        //  2619: swap           
        //  2620: iconst_1       
        //  2621: swap           
        //  2622: aastore        
        //  2623: dup_x2         
        //  2624: dup_x2         
        //  2625: pop            
        //  2626: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2629: iconst_0       
        //  2630: swap           
        //  2631: aastore        
        //  2632: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j_:([Ljava/lang/Object;)Z
        //  2635: ior            
        //  2636: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:Z
        //  2639: aload           34
        //  2641: ifnonnull       607
        //  2644: aload_0        
        //  2645: aload_0        
        //  2646: lload_2        
        //  2647: lconst_0       
        //  2648: lcmp           
        //  2649: ifle            3099
        //  2652: aload_0        
        //  2653: iconst_0       
        //  2654: dup_x1         
        //  2655: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_g:Z
        //  2658: dup_x1         
        //  2659: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  2662: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  2665: aload_0        
        //  2666: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //  2669: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  2674: astore          35
        //  2676: aload           35
        //  2678: invokeinterface java/util/Iterator.hasNext:()Z
        //  2683: ifeq            2918
        //  2686: aload           35
        //  2688: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  2693: checkcast       Lorg/bukkit/entity/Entity;
        //  2696: astore          36
        //  2698: aload_0        
        //  2699: dup            
        //  2700: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  2703: aload           36
        //  2705: iconst_1       
        //  2706: anewarray       Ljava/lang/Object;
        //  2709: dup_x1         
        //  2710: swap           
        //  2711: iconst_0       
        //  2712: swap           
        //  2713: aastore        
        //  2714: invokestatic    me/frep/vulcan/spigot/Vulcan_eF.Vulcan_L:([Ljava/lang/Object;)Z
        //  2717: ior            
        //  2718: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  2721: aload_0        
        //  2722: dup            
        //  2723: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  2726: aload           36
        //  2728: iconst_1       
        //  2729: anewarray       Ljava/lang/Object;
        //  2732: dup_x1         
        //  2733: swap           
        //  2734: iconst_0       
        //  2735: swap           
        //  2736: aastore        
        //  2737: invokestatic    me/frep/vulcan/spigot/Vulcan_eF.Vulcan_P:([Ljava/lang/Object;)Z
        //  2740: ior            
        //  2741: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  2744: aload           36
        //  2746: instanceof      Lorg/bukkit/entity/LivingEntity;
        //  2749: lload_2        
        //  2750: lconst_0       
        //  2751: lcmp           
        //  2752: iflt            2951
        //  2755: aload           34
        //  2757: ifnull          2951
        //  2760: aload           34
        //  2762: lload_2        
        //  2763: lconst_0       
        //  2764: lcmp           
        //  2765: ifle            2807
        //  2768: ifnull          2805
        //  2771: goto            2778
        //  2774: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2777: athrow         
        //  2778: ifeq            2800
        //  2781: goto            2788
        //  2784: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2787: athrow         
        //  2788: aload_0        
        //  2789: iconst_1       
        //  2790: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_g:Z
        //  2793: goto            2800
        //  2796: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2799: athrow         
        //  2800: aload           36
        //  2802: instanceof      Lorg/bukkit/entity/Firework;
        //  2805: aload           34
        //  2807: lload_2        
        //  2808: lconst_0       
        //  2809: lcmp           
        //  2810: ifle            2851
        //  2813: ifnull          2843
        //  2816: ifeq            2838
        //  2819: goto            2826
        //  2822: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2825: athrow         
        //  2826: aload_0        
        //  2827: iconst_0       
        //  2828: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CM:I
        //  2831: goto            2838
        //  2834: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2837: athrow         
        //  2838: aload           36
        //  2840: instanceof      Lorg/bukkit/entity/EnderDragon;
        //  2843: lload_2        
        //  2844: lconst_0       
        //  2845: lcmp           
        //  2846: iflt            2876
        //  2849: aload           34
        //  2851: ifnull          2876
        //  2854: ifne            2879
        //  2857: goto            2864
        //  2860: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2863: athrow         
        //  2864: aload           36
        //  2866: instanceof      Lorg/bukkit/entity/EnderDragonPart;
        //  2869: goto            2876
        //  2872: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2875: athrow         
        //  2876: ifeq            2913
        //  2879: aload_0        
        //  2880: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2883: iconst_0       
        //  2884: anewarray       Ljava/lang/Object;
        //  2887: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2890: iconst_0       
        //  2891: iconst_1       
        //  2892: anewarray       Ljava/lang/Object;
        //  2895: dup_x1         
        //  2896: swap           
        //  2897: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2900: iconst_0       
        //  2901: swap           
        //  2902: aastore        
        //  2903: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pv:([Ljava/lang/Object;)V
        //  2906: goto            2913
        //  2909: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2912: athrow         
        //  2913: aload           34
        //  2915: ifnonnull       2676
        //  2918: aload_0        
        //  2919: aload           34
        //  2921: lload_2        
        //  2922: lconst_0       
        //  2923: lcmp           
        //  2924: iflt            3091
        //  2927: lload_2        
        //  2928: lconst_0       
        //  2929: lcmp           
        //  2930: ifle            3124
        //  2933: ifnull          3098
        //  2936: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //  2939: invokeinterface java/util/List.size:()I
        //  2944: goto            2951
        //  2947: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2950: athrow         
        //  2951: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mm:I
        //  2954: if_icmple       2969
        //  2957: aload_0        
        //  2958: iconst_0       
        //  2959: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zt:I
        //  2962: goto            2969
        //  2965: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2968: athrow         
        //  2969: aload_0        
        //  2970: aload_0        
        //  2971: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2974: lload           28
        //  2976: iconst_2       
        //  2977: anewarray       Ljava/lang/Object;
        //  2980: dup_x2         
        //  2981: dup_x2         
        //  2982: pop            
        //  2983: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2986: iconst_1       
        //  2987: swap           
        //  2988: aastore        
        //  2989: dup_x1         
        //  2990: swap           
        //  2991: iconst_0       
        //  2992: swap           
        //  2993: aastore        
        //  2994: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_T:([Ljava/lang/Object;)Z
        //  2997: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j_:Z
        //  3000: aload_0        
        //  3001: aload_0        
        //  3002: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3005: lload           4
        //  3007: dup2_x1        
        //  3008: pop2           
        //  3009: iconst_2       
        //  3010: anewarray       Ljava/lang/Object;
        //  3013: dup_x1         
        //  3014: swap           
        //  3015: iconst_1       
        //  3016: swap           
        //  3017: aastore        
        //  3018: dup_x2         
        //  3019: dup_x2         
        //  3020: pop            
        //  3021: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3024: iconst_0       
        //  3025: swap           
        //  3026: aastore        
        //  3027: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_m:([Ljava/lang/Object;)Z
        //  3030: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ce:Z
        //  3033: aload_0        
        //  3034: aload_0        
        //  3035: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3038: lload           30
        //  3040: dup2_x1        
        //  3041: pop2           
        //  3042: iconst_2       
        //  3043: anewarray       Ljava/lang/Object;
        //  3046: dup_x1         
        //  3047: swap           
        //  3048: iconst_1       
        //  3049: swap           
        //  3050: aastore        
        //  3051: dup_x2         
        //  3052: dup_x2         
        //  3053: pop            
        //  3054: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3057: iconst_0       
        //  3058: swap           
        //  3059: aastore        
        //  3060: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_t:([Ljava/lang/Object;)Z
        //  3063: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CE:Z
        //  3066: aload_0        
        //  3067: aload_0        
        //  3068: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3071: lload           18
        //  3073: iconst_2       
        //  3074: anewarray       Ljava/lang/Object;
        //  3077: dup_x2         
        //  3078: dup_x2         
        //  3079: pop            
        //  3080: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3083: iconst_1       
        //  3084: swap           
        //  3085: aastore        
        //  3086: dup_x1         
        //  3087: swap           
        //  3088: iconst_0       
        //  3089: swap           
        //  3090: aastore        
        //  3091: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_s:([Ljava/lang/Object;)Z
        //  3094: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zR:Z
        //  3097: aload_0        
        //  3098: aload_0        
        //  3099: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3102: lload           6
        //  3104: dup2_x1        
        //  3105: pop2           
        //  3106: iconst_2       
        //  3107: anewarray       Ljava/lang/Object;
        //  3110: dup_x1         
        //  3111: swap           
        //  3112: iconst_1       
        //  3113: swap           
        //  3114: aastore        
        //  3115: dup_x2         
        //  3116: dup_x2         
        //  3117: pop            
        //  3118: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3121: iconst_0       
        //  3122: swap           
        //  3123: aastore        
        //  3124: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_f:([Ljava/lang/Object;)Z
        //  3127: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cw:Z
        //  3130: aload_0        
        //  3131: aload           34
        //  3133: ifnull          3503
        //  3136: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  3139: ifne            3495
        //  3142: goto            3149
        //  3145: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3148: athrow         
        //  3149: aload_0        
        //  3150: aload           34
        //  3152: ifnull          3503
        //  3155: goto            3162
        //  3158: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3161: athrow         
        //  3162: lload_2        
        //  3163: lconst_0       
        //  3164: lcmp           
        //  3165: iflt            3496
        //  3168: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  3171: ifne            3495
        //  3174: goto            3181
        //  3177: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3180: athrow         
        //  3181: aload_0        
        //  3182: aload           34
        //  3184: ifnull          3503
        //  3187: goto            3194
        //  3190: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3193: athrow         
        //  3194: lload_2        
        //  3195: lconst_0       
        //  3196: lcmp           
        //  3197: iflt            3496
        //  3200: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //  3203: ifne            3495
        //  3206: goto            3213
        //  3209: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3212: athrow         
        //  3213: aload_0        
        //  3214: aload           34
        //  3216: ifnull          3503
        //  3219: goto            3226
        //  3222: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3225: athrow         
        //  3226: lload_2        
        //  3227: lconst_0       
        //  3228: lcmp           
        //  3229: iflt            3496
        //  3232: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //  3235: ifne            3495
        //  3238: goto            3245
        //  3241: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3244: athrow         
        //  3245: aload_0        
        //  3246: aload           34
        //  3248: ifnull          3503
        //  3251: goto            3258
        //  3254: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3257: athrow         
        //  3258: lload_2        
        //  3259: lconst_0       
        //  3260: lcmp           
        //  3261: iflt            3496
        //  3264: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cc:Z
        //  3267: ifne            3495
        //  3270: goto            3277
        //  3273: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3276: athrow         
        //  3277: aload_0        
        //  3278: aload           34
        //  3280: ifnull          3503
        //  3283: goto            3290
        //  3286: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3289: athrow         
        //  3290: lload_2        
        //  3291: lconst_0       
        //  3292: lcmp           
        //  3293: iflt            3496
        //  3296: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //  3299: ifne            3495
        //  3302: goto            3309
        //  3305: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3308: athrow         
        //  3309: aload_0        
        //  3310: aload           34
        //  3312: ifnull          3503
        //  3315: goto            3322
        //  3318: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3321: athrow         
        //  3322: lload_2        
        //  3323: lconst_0       
        //  3324: lcmp           
        //  3325: iflt            3496
        //  3328: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //  3331: ifne            3495
        //  3334: goto            3341
        //  3337: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3340: athrow         
        //  3341: aload_0        
        //  3342: aload           34
        //  3344: ifnull          3503
        //  3347: goto            3354
        //  3350: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3353: athrow         
        //  3354: lload_2        
        //  3355: lconst_0       
        //  3356: lcmp           
        //  3357: ifle            3496
        //  3360: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //  3363: ifne            3495
        //  3366: goto            3373
        //  3369: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3372: athrow         
        //  3373: aload_0        
        //  3374: aload           34
        //  3376: ifnull          3503
        //  3379: goto            3386
        //  3382: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3385: athrow         
        //  3386: lload_2        
        //  3387: lconst_0       
        //  3388: lcmp           
        //  3389: iflt            3496
        //  3392: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //  3395: ifne            3495
        //  3398: goto            3405
        //  3401: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3404: athrow         
        //  3405: aload_0        
        //  3406: aload           34
        //  3408: ifnull          3503
        //  3411: goto            3418
        //  3414: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3417: athrow         
        //  3418: lload_2        
        //  3419: lconst_0       
        //  3420: lcmp           
        //  3421: ifle            3496
        //  3424: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //  3427: ifne            3495
        //  3430: goto            3437
        //  3433: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3436: athrow         
        //  3437: aload_0        
        //  3438: aload           34
        //  3440: ifnull          3503
        //  3443: goto            3450
        //  3446: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3449: athrow         
        //  3450: lload_2        
        //  3451: lconst_0       
        //  3452: lcmp           
        //  3453: ifle            3496
        //  3456: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E4:Z
        //  3459: ifne            3495
        //  3462: goto            3469
        //  3465: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3468: athrow         
        //  3469: aload_0        
        //  3470: aload           34
        //  3472: ifnull          3503
        //  3475: goto            3482
        //  3478: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3481: athrow         
        //  3482: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //  3485: ifeq            3507
        //  3488: goto            3495
        //  3491: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3494: athrow         
        //  3495: aload_0        
        //  3496: goto            3503
        //  3499: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3502: athrow         
        //  3503: iconst_0       
        //  3504: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //  3507: return         
        //    StackMapTable: 00 E5 FF 00 91 00 13 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 01 07 01 CD 03 FC 00 0F 07 03 94 FC 00 23 07 03 1E 4C 07 01 FD 4B 07 01 CD F9 00 03 4B 07 01 CD 43 07 03 8E 51 07 01 CD 43 07 00 02 48 07 01 CD 03 FC 01 45 07 03 94 FF 00 30 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 01 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 5E 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 02 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 5E 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 07 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 05 07 00 02 01 07 03 1E 07 03 1E 07 01 FD 48 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 02 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 5E 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 07 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 05 07 00 02 01 07 03 1E 07 03 1E 07 01 FD 48 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 02 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 5E 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 01 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 05 07 00 02 01 07 03 1E 07 03 1E 07 01 FD 4E 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 07 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 05 07 00 02 01 07 03 1E 07 03 1E 07 01 FD 48 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 02 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 5E 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 47 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 04 07 00 02 01 07 03 1E 07 03 1E FF 00 02 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 43 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 07 03 1E 48 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 43 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 02 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FF 00 17 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 42 07 01 CD FF 00 03 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 02 07 00 02 01 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 03 1E 00 03 07 00 02 01 01 FA 03 EE FF 00 11 00 14 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 00 02 07 00 02 01 43 07 00 02 09 FF 00 61 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 04 CD 00 01 07 01 CD 43 01 45 07 01 CD 03 47 07 01 CD 03 44 01 FF 00 01 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 04 CD 00 02 01 07 01 FD 4E 07 01 CD 03 47 07 01 CD 03 44 01 FF 00 07 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 07 04 CD 00 02 01 07 01 FD 48 07 01 CD 03 47 07 01 CD 43 01 02 5D 07 01 CD 03 FA 00 04 5C 07 01 CD 43 01 4D 07 01 CD 03 FF 00 79 00 14 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 00 02 07 00 02 07 01 FC 46 07 00 02 FF 00 00 00 14 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 00 02 07 00 02 07 00 02 FF 00 18 00 14 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 07 03 94 00 02 07 00 02 07 01 FC FA 00 05 40 07 00 02 FF 00 01 00 13 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 01 FD 4B 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 48 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  130    142    145    149    Ljava/lang/RuntimeException;
        //  187    217    226    230    Ljava/lang/RuntimeException;
        //  230    239    242    246    Ljava/lang/RuntimeException;
        //  246    261    264    268    Ljava/lang/RuntimeException;
        //  249    274    277    281    Ljava/lang/RuntimeException;
        //  629    653    656    660    Ljava/lang/RuntimeException;
        //  645    664    664    668    Ljava/lang/RuntimeException;
        //  669    697    700    704    Ljava/lang/RuntimeException;
        //  694    709    712    716    Ljava/lang/RuntimeException;
        //  716    723    723    727    Ljava/lang/RuntimeException;
        //  728    755    755    759    Ljava/lang/RuntimeException;
        //  760    787    787    791    Ljava/lang/RuntimeException;
        //  792    819    819    823    Ljava/lang/RuntimeException;
        //  824    851    851    855    Ljava/lang/RuntimeException;
        //  856    883    883    887    Ljava/lang/RuntimeException;
        //  888    916    919    923    Ljava/lang/RuntimeException;
        //  913    928    931    935    Ljava/lang/RuntimeException;
        //  935    949    952    956    Ljava/lang/RuntimeException;
        //  946    961    964    968    Ljava/lang/RuntimeException;
        //  968    975    975    979    Ljava/lang/RuntimeException;
        //  980    1007   1007   1011   Ljava/lang/RuntimeException;
        //  1012   1040   1043   1047   Ljava/lang/RuntimeException;
        //  1037   1052   1055   1059   Ljava/lang/RuntimeException;
        //  1059   1073   1076   1080   Ljava/lang/RuntimeException;
        //  1070   1085   1088   1092   Ljava/lang/RuntimeException;
        //  1092   1099   1099   1103   Ljava/lang/RuntimeException;
        //  1104   1131   1131   1135   Ljava/lang/RuntimeException;
        //  1136   1163   1163   1167   Ljava/lang/RuntimeException;
        //  1168   1195   1195   1199   Ljava/lang/RuntimeException;
        //  1200   1228   1231   1235   Ljava/lang/RuntimeException;
        //  1225   1240   1243   1247   Ljava/lang/RuntimeException;
        //  1247   1261   1264   1268   Ljava/lang/RuntimeException;
        //  1258   1273   1276   1280   Ljava/lang/RuntimeException;
        //  1280   1294   1297   1301   Ljava/lang/RuntimeException;
        //  1291   1306   1309   1313   Ljava/lang/RuntimeException;
        //  1313   1320   1320   1324   Ljava/lang/RuntimeException;
        //  1325   1352   1352   1356   Ljava/lang/RuntimeException;
        //  1357   1384   1384   1388   Ljava/lang/RuntimeException;
        //  1389   1417   1420   1424   Ljava/lang/RuntimeException;
        //  1414   1429   1432   1436   Ljava/lang/RuntimeException;
        //  1436   1443   1443   1447   Ljava/lang/RuntimeException;
        //  1448   1475   1475   1479   Ljava/lang/RuntimeException;
        //  1480   1507   1507   1511   Ljava/lang/RuntimeException;
        //  1512   1586   1589   1593   Ljava/lang/RuntimeException;
        //  1569   1594   1597   1601   Ljava/lang/RuntimeException;
        //  1605   1632   1632   1636   Ljava/lang/RuntimeException;
        //  2698   2771   2774   2778   Ljava/lang/RuntimeException;
        //  2760   2781   2784   2788   Ljava/lang/RuntimeException;
        //  2778   2793   2796   2800   Ljava/lang/RuntimeException;
        //  2805   2819   2822   2826   Ljava/lang/RuntimeException;
        //  2816   2831   2834   2838   Ljava/lang/RuntimeException;
        //  2843   2857   2860   2864   Ljava/lang/RuntimeException;
        //  2854   2869   2872   2876   Ljava/lang/RuntimeException;
        //  2876   2906   2909   2913   Ljava/lang/RuntimeException;
        //  2918   2944   2947   2951   Ljava/lang/RuntimeException;
        //  2951   2962   2965   2969   Ljava/lang/RuntimeException;
        //  3131   3142   3145   3149   Ljava/lang/RuntimeException;
        //  3136   3155   3158   3162   Ljava/lang/RuntimeException;
        //  3149   3174   3177   3181   Ljava/lang/RuntimeException;
        //  3162   3187   3190   3194   Ljava/lang/RuntimeException;
        //  3181   3206   3209   3213   Ljava/lang/RuntimeException;
        //  3194   3219   3222   3226   Ljava/lang/RuntimeException;
        //  3213   3238   3241   3245   Ljava/lang/RuntimeException;
        //  3226   3251   3254   3258   Ljava/lang/RuntimeException;
        //  3245   3270   3273   3277   Ljava/lang/RuntimeException;
        //  3258   3283   3286   3290   Ljava/lang/RuntimeException;
        //  3277   3302   3305   3309   Ljava/lang/RuntimeException;
        //  3290   3315   3318   3322   Ljava/lang/RuntimeException;
        //  3309   3334   3337   3341   Ljava/lang/RuntimeException;
        //  3322   3347   3350   3354   Ljava/lang/RuntimeException;
        //  3341   3366   3369   3373   Ljava/lang/RuntimeException;
        //  3354   3379   3382   3386   Ljava/lang/RuntimeException;
        //  3373   3398   3401   3405   Ljava/lang/RuntimeException;
        //  3386   3411   3414   3418   Ljava/lang/RuntimeException;
        //  3405   3430   3433   3437   Ljava/lang/RuntimeException;
        //  3418   3443   3446   3450   Ljava/lang/RuntimeException;
        //  3437   3462   3465   3469   Ljava/lang/RuntimeException;
        //  3450   3475   3478   3482   Ljava/lang/RuntimeException;
        //  3469   3488   3491   3495   Ljava/lang/RuntimeException;
        //  3482   3496   3499   3503   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_1580:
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
    
    private void Vulcan_n8(final Object[] array) {
        final long n2;
        final long n = n2 = (Vulcan_QO.a ^ (long)array[0]);
        final long l = n2 ^ 0x908B0CE1C7EL;
        final long n3 = n2 ^ 0x23DD305435BDL;
        final long i = n2 ^ 0x77BCD7AF8166L;
        final long j = n2 ^ 0x3E7BCEB9A5CAL;
        final long k = n2 ^ 0x729F6D6A3DD6L;
        final long m = n2 ^ 0x5334EB562333L;
        final long l2 = n2 ^ 0x785C7F7390BCL;
        final long l3 = n2 ^ 0x7C4A5AEBD08BL;
        final long l4 = n2 ^ 0x771B67486C17L;
        final long l5 = n2 ^ 0x26784AF2DF0CL;
        final long l6 = n2 ^ 0x25DCA6C428B9L;
        final long l7 = n2 ^ 0x3A132C422D6AL;
        final String[] vulcan_D = Vulcan_D();
        this.Vulcan_jR = NumberConversions.floor(this.Vulcan_Cr);
        final String[] array2 = vulcan_D;
        boolean vulcan_T4 = false;
        Label_0966: {
            Label_0965: {
                Label_0962: {
                    Label_0946: {
                        boolean vulcan_T3 = false;
                        String[] array3 = null;
                        Label_0900: {
                            boolean b = false;
                            Label_0793: {
                                boolean vulcan_T2 = false;
                                Label_0792: {
                                    Label_0730: {
                                        boolean vulcan_T = false;
                                        Label_0729: {
                                            Label_0726: {
                                                try {
                                                    this.Vulcan_EN = NumberConversions.floor(this.Vulcan_C5);
                                                    this.Vulcan_CD = NumberConversions.floor(this.Vulcan_CK);
                                                    this.Vulcan_D = me.frep.vulcan.spigot.Vulcan_b.Vulcan_E(new Object[] { this.Vulcan_G, this.Vulcan_jR, this.Vulcan_EN, this.Vulcan_CD, j, 1 });
                                                    this.Vulcan_CP = Vulcan_eS.Vulcan_F(new Object[] { this.Vulcan_zj, l });
                                                    this.Vulcan_Ef = Vulcan_eS.Vulcan_D(new Object[] { m, this.Vulcan_zj });
                                                    this.Vulcan_I = Vulcan_eS.Vulcan_q(new Object[] { this.Vulcan_zj, l3 });
                                                    this.Vulcan_Cq = Vulcan_eS.Vulcan_k(new Object[] { this.Vulcan_zj, k });
                                                    this.Vulcan_C9 = me.frep.vulcan.spigot.Vulcan_b.Vulcan_H(new Object[] { this.Vulcan_G, l4, this.Vulcan_jR, NumberConversions.floor(this.Vulcan_C5 - 1.0), this.Vulcan_CD });
                                                    this.Vulcan_z8 = me.frep.vulcan.spigot.Vulcan_b.Vulcan_H(new Object[] { this.Vulcan_G, l4, this.Vulcan_jR, NumberConversions.floor(this.Vulcan_C5 - 2.0), this.Vulcan_CD });
                                                    this.Vulcan_C2 = me.frep.vulcan.spigot.Vulcan_b.Vulcan_H(new Object[] { this.Vulcan_G, l4, this.Vulcan_jR, NumberConversions.floor(this.Vulcan_C5 - 3.0), this.Vulcan_CD });
                                                    this.Vulcan_CY = Vulcan_eS.Vulcan_u(new Object[] { l7, this.Vulcan_zj });
                                                    this.Vulcan_Cz = Vulcan_eS.Vulcan_B(new Object[] { l5, this.Vulcan_zj });
                                                    this.Vulcan_E8 = Vulcan_eS.Vulcan__(new Object[] { l2, this.Vulcan_zj });
                                                    vulcan_T = Vulcan__m.Vulcan_T(new Object[] { n3, this.Vulcan_Ef, me.frep.vulcan.spigot.Vulcan_b::Vulcan_jt });
                                                    if (array2 == null) {
                                                        break Label_0726;
                                                    }
                                                    if (vulcan_T) {
                                                        break Label_0729;
                                                    }
                                                }
                                                catch (final RuntimeException ex) {
                                                    throw a(ex);
                                                }
                                            }
                                            break Label_0730;
                                        }
                                        try {
                                            this.Vulcan_EO = vulcan_T;
                                            vulcan_T2 = Vulcan__m.Vulcan_T(new Object[] { n3, this.Vulcan_I, me.frep.vulcan.spigot.Vulcan_b::Vulcan_jt });
                                            if (array2 == null) {
                                                break Label_0730;
                                            }
                                            if (vulcan_T2) {
                                                break Label_0792;
                                            }
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    break Label_0793;
                                }
                                try {
                                    this.Vulcan_CB = vulcan_T2;
                                    this.Vulcan_zW = Vulcan__m.Vulcan_v(new Object[] { i, this.Vulcan_D, me.frep.vulcan.spigot.Vulcan_b::Vulcan_jO });
                                    b = (vulcan_T3 = (vulcan_T4 = Vulcan__m.Vulcan_T(new Object[] { n3, this.Vulcan_I, me.frep.vulcan.spigot.Vulcan_b::Vulcan_jt })));
                                    array3 = array2;
                                    if (n < 0L) {
                                        break Label_0946;
                                    }
                                    if (array3 == null) {
                                        break Label_0946;
                                    }
                                    if (b) {
                                        break Label_0900;
                                    }
                                    break Label_0965;
                                }
                                catch (final RuntimeException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                if (!b) {
                                    break Label_0965;
                                }
                                vulcan_T4 = (vulcan_T3 = Vulcan__m.Vulcan_T(new Object[] { n3, this.Vulcan_CP, me.frep.vulcan.spigot.Vulcan_b::Vulcan_jt }));
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            if (array3 == null) {
                                break Label_0962;
                            }
                            if (!vulcan_T3) {
                                break Label_0965;
                            }
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    vulcan_T4 = true;
                }
                break Label_0966;
            }
            vulcan_T4 = false;
        }
        this.Vulcan_jX = vulcan_T4;
        this.Vulcan_n3(new Object[] { l6 });
    }
    
    private void Vulcan_n3(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          86923454897973
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          60120073336779
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          127896491210419
        //    37: lxor           
        //    38: lstore          8
        //    40: dup2           
        //    41: ldc2_w          11889541746083
        //    44: lxor           
        //    45: lstore          10
        //    47: dup2           
        //    48: ldc2_w          29950344366767
        //    51: lxor           
        //    52: lstore          12
        //    54: dup2           
        //    55: ldc2_w          32607430968841
        //    58: lxor           
        //    59: lstore          14
        //    61: dup2           
        //    62: ldc2_w          140279063985888
        //    65: lxor           
        //    66: lstore          16
        //    68: dup2           
        //    69: ldc2_w          90574296777774
        //    72: lxor           
        //    73: lstore          18
        //    75: dup2           
        //    76: ldc2_w          35026070892911
        //    79: lxor           
        //    80: lstore          20
        //    82: dup2           
        //    83: ldc2_w          6208022631379
        //    86: lxor           
        //    87: lstore          22
        //    89: dup2           
        //    90: ldc2_w          87687383940904
        //    93: lxor           
        //    94: lstore          24
        //    96: dup2           
        //    97: ldc2_w          84387737578982
        //   100: lxor           
        //   101: lstore          26
        //   103: dup2           
        //   104: ldc2_w          16582771307007
        //   107: lxor           
        //   108: lstore          28
        //   110: dup2           
        //   111: ldc2_w          75124114125318
        //   114: lxor           
        //   115: lstore          30
        //   117: dup2           
        //   118: ldc2_w          64649468020395
        //   121: lxor           
        //   122: lstore          32
        //   124: dup2           
        //   125: ldc2_w          25898038369828
        //   128: lxor           
        //   129: lstore          34
        //   131: dup2           
        //   132: ldc2_w          51518366961426
        //   135: lxor           
        //   136: lstore          36
        //   138: pop2           
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //   142: aload_0        
        //   143: aload_0        
        //   144: aload_0        
        //   145: aload_0        
        //   146: aload_0        
        //   147: aload_0        
        //   148: aload_0        
        //   149: aload_0        
        //   150: aload_0        
        //   151: aload_0        
        //   152: aload_0        
        //   153: aload_0        
        //   154: aload_0        
        //   155: aload_0        
        //   156: aload_0        
        //   157: aload_0        
        //   158: aload_0        
        //   159: aload_0        
        //   160: aload_0        
        //   161: aload_0        
        //   162: aload_0        
        //   163: aload_0        
        //   164: aload_0        
        //   165: aload_0        
        //   166: aload_0        
        //   167: aload_0        
        //   168: aload_0        
        //   169: aload_0        
        //   170: aload_0        
        //   171: aload_0        
        //   172: aload_0        
        //   173: aload_0        
        //   174: aload_0        
        //   175: aload_0        
        //   176: aload_0        
        //   177: aload_0        
        //   178: aload_0        
        //   179: aload_0        
        //   180: aload_0        
        //   181: aload_0        
        //   182: aload_0        
        //   183: aload_0        
        //   184: aload_0        
        //   185: iconst_0       
        //   186: dup_x1         
        //   187: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:Z
        //   190: dup_x1         
        //   191: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:Z
        //   194: dup_x1         
        //   195: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Co:Z
        //   198: dup_x1         
        //   199: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z:Z
        //   202: dup_x1         
        //   203: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:Z
        //   206: dup_x1         
        //   207: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CW:Z
        //   210: dup_x1         
        //   211: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:Z
        //   214: dup_x1         
        //   215: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ju:Z
        //   218: dup_x1         
        //   219: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jd:Z
        //   222: dup_x1         
        //   223: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:Z
        //   226: dup_x1         
        //   227: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //   230: dup_x1         
        //   231: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //   234: dup_x1         
        //   235: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //   238: dup_x1         
        //   239: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jn:Z
        //   242: dup_x1         
        //   243: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //   246: dup_x1         
        //   247: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //   250: dup_x1         
        //   251: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:Z
        //   254: dup_x1         
        //   255: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jo:Z
        //   258: dup_x1         
        //   259: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //   262: dup_x1         
        //   263: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:Z
        //   266: dup_x1         
        //   267: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //   270: dup_x1         
        //   271: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //   274: dup_x1         
        //   275: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jw:Z
        //   278: dup_x1         
        //   279: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_js:Z
        //   282: dup_x1         
        //   283: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:Z
        //   286: dup_x1         
        //   287: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //   290: dup_x1         
        //   291: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //   294: dup_x1         
        //   295: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:Z
        //   298: dup_x1         
        //   299: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E:Z
        //   302: dup_x1         
        //   303: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //   306: dup_x1         
        //   307: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //   310: dup_x1         
        //   311: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zg:Z
        //   314: dup_x1         
        //   315: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:Z
        //   318: dup_x1         
        //   319: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zm:Z
        //   322: dup_x1         
        //   323: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //   326: dup_x1         
        //   327: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //   330: dup_x1         
        //   331: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //   334: dup_x1         
        //   335: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //   338: dup_x1         
        //   339: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //   342: dup_x1         
        //   343: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //   346: dup_x1         
        //   347: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //   350: dup_x1         
        //   351: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //   354: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   357: astore          38
        //   359: aload_0        
        //   360: aload           38
        //   362: ifnull          1843
        //   365: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   368: ifnull          1842
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: aload_0        
        //   379: aload           38
        //   381: lload_2        
        //   382: lconst_0       
        //   383: lcmp           
        //   384: iflt            1845
        //   387: ifnull          1843
        //   390: goto            397
        //   393: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   396: athrow         
        //   397: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //   400: ifnull          1842
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: aload_0        
        //   411: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   414: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   419: astore          39
        //   421: aload           39
        //   423: invokeinterface java/util/Iterator.hasNext:()Z
        //   428: ifeq            1499
        //   431: aload           39
        //   433: lload_2        
        //   434: lconst_0       
        //   435: lcmp           
        //   436: ifle            1512
        //   439: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   444: checkcast       Lorg/bukkit/Material;
        //   447: astore          40
        //   449: aload_0        
        //   450: dup            
        //   451: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   454: aload           40
        //   456: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   459: ior            
        //   460: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   463: aload_0        
        //   464: dup            
        //   465: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //   468: aload           40
        //   470: iconst_1       
        //   471: anewarray       Ljava/lang/Object;
        //   474: dup_x1         
        //   475: swap           
        //   476: iconst_0       
        //   477: swap           
        //   478: aastore        
        //   479: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_d:([Ljava/lang/Object;)Z
        //   482: ior            
        //   483: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //   486: aload_0        
        //   487: dup            
        //   488: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //   491: aload           40
        //   493: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   496: ior            
        //   497: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //   500: aload_0        
        //   501: dup            
        //   502: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //   505: aload           40
        //   507: iconst_1       
        //   508: anewarray       Ljava/lang/Object;
        //   511: dup_x1         
        //   512: swap           
        //   513: iconst_0       
        //   514: swap           
        //   515: aastore        
        //   516: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_V:([Ljava/lang/Object;)Z
        //   519: ior            
        //   520: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //   523: aload_0        
        //   524: dup            
        //   525: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //   528: aload           40
        //   530: lload           34
        //   532: iconst_2       
        //   533: anewarray       Ljava/lang/Object;
        //   536: dup_x2         
        //   537: dup_x2         
        //   538: pop            
        //   539: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   542: iconst_1       
        //   543: swap           
        //   544: aastore        
        //   545: dup_x1         
        //   546: swap           
        //   547: iconst_0       
        //   548: swap           
        //   549: aastore        
        //   550: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jd:([Ljava/lang/Object;)Z
        //   553: ior            
        //   554: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //   557: aload_0        
        //   558: dup            
        //   559: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //   562: lload           26
        //   564: aload           40
        //   566: iconst_2       
        //   567: anewarray       Ljava/lang/Object;
        //   570: dup_x1         
        //   571: swap           
        //   572: iconst_1       
        //   573: swap           
        //   574: aastore        
        //   575: dup_x2         
        //   576: dup_x2         
        //   577: pop            
        //   578: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   581: iconst_0       
        //   582: swap           
        //   583: aastore        
        //   584: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jA:([Ljava/lang/Object;)Z
        //   587: ior            
        //   588: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //   591: aload_0        
        //   592: dup            
        //   593: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //   596: aload           40
        //   598: lload           24
        //   600: iconst_2       
        //   601: anewarray       Ljava/lang/Object;
        //   604: dup_x2         
        //   605: dup_x2         
        //   606: pop            
        //   607: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   610: iconst_1       
        //   611: swap           
        //   612: aastore        
        //   613: dup_x1         
        //   614: swap           
        //   615: iconst_0       
        //   616: swap           
        //   617: aastore        
        //   618: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_N:([Ljava/lang/Object;)Z
        //   621: ior            
        //   622: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //   625: aload_0        
        //   626: dup            
        //   627: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //   630: aload           40
        //   632: iconst_1       
        //   633: anewarray       Ljava/lang/Object;
        //   636: dup_x1         
        //   637: swap           
        //   638: iconst_0       
        //   639: swap           
        //   640: aastore        
        //   641: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_je:([Ljava/lang/Object;)Z
        //   644: ior            
        //   645: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //   648: aload_0        
        //   649: dup            
        //   650: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //   653: lload           28
        //   655: aload           40
        //   657: iconst_2       
        //   658: anewarray       Ljava/lang/Object;
        //   661: dup_x1         
        //   662: swap           
        //   663: iconst_1       
        //   664: swap           
        //   665: aastore        
        //   666: dup_x2         
        //   667: dup_x2         
        //   668: pop            
        //   669: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   672: iconst_0       
        //   673: swap           
        //   674: aastore        
        //   675: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jj:([Ljava/lang/Object;)Z
        //   678: ior            
        //   679: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //   682: aload_0        
        //   683: dup            
        //   684: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zm:Z
        //   687: aload           40
        //   689: lload           36
        //   691: iconst_2       
        //   692: anewarray       Ljava/lang/Object;
        //   695: dup_x2         
        //   696: dup_x2         
        //   697: pop            
        //   698: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   701: iconst_1       
        //   702: swap           
        //   703: aastore        
        //   704: dup_x1         
        //   705: swap           
        //   706: iconst_0       
        //   707: swap           
        //   708: aastore        
        //   709: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_m:([Ljava/lang/Object;)Z
        //   712: ior            
        //   713: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zm:Z
        //   716: aload_0        
        //   717: dup            
        //   718: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //   721: aload           40
        //   723: iconst_1       
        //   724: anewarray       Ljava/lang/Object;
        //   727: dup_x1         
        //   728: swap           
        //   729: iconst_0       
        //   730: swap           
        //   731: aastore        
        //   732: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_k:([Ljava/lang/Object;)Z
        //   735: ior            
        //   736: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //   739: aload_0        
        //   740: dup            
        //   741: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //   744: aload           40
        //   746: iconst_1       
        //   747: anewarray       Ljava/lang/Object;
        //   750: dup_x1         
        //   751: swap           
        //   752: iconst_0       
        //   753: swap           
        //   754: aastore        
        //   755: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_M:([Ljava/lang/Object;)Z
        //   758: ior            
        //   759: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //   762: aload_0        
        //   763: dup            
        //   764: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E:Z
        //   767: aload           40
        //   769: lload           22
        //   771: iconst_2       
        //   772: anewarray       Ljava/lang/Object;
        //   775: dup_x2         
        //   776: dup_x2         
        //   777: pop            
        //   778: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   781: iconst_1       
        //   782: swap           
        //   783: aastore        
        //   784: dup_x1         
        //   785: swap           
        //   786: iconst_0       
        //   787: swap           
        //   788: aastore        
        //   789: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jL:([Ljava/lang/Object;)Z
        //   792: ior            
        //   793: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E:Z
        //   796: aload_0        
        //   797: dup            
        //   798: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:Z
        //   801: aload           40
        //   803: iconst_1       
        //   804: anewarray       Ljava/lang/Object;
        //   807: dup_x1         
        //   808: swap           
        //   809: iconst_0       
        //   810: swap           
        //   811: aastore        
        //   812: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jm:([Ljava/lang/Object;)Z
        //   815: ior            
        //   816: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:Z
        //   819: aload_0        
        //   820: dup            
        //   821: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //   824: aload           40
        //   826: iconst_1       
        //   827: anewarray       Ljava/lang/Object;
        //   830: dup_x1         
        //   831: swap           
        //   832: iconst_0       
        //   833: swap           
        //   834: aastore        
        //   835: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jh:([Ljava/lang/Object;)Z
        //   838: ior            
        //   839: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //   842: aload_0        
        //   843: dup            
        //   844: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //   847: lload           30
        //   849: aload           40
        //   851: iconst_2       
        //   852: anewarray       Ljava/lang/Object;
        //   855: dup_x1         
        //   856: swap           
        //   857: iconst_1       
        //   858: swap           
        //   859: aastore        
        //   860: dup_x2         
        //   861: dup_x2         
        //   862: pop            
        //   863: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   866: iconst_0       
        //   867: swap           
        //   868: aastore        
        //   869: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   872: ior            
        //   873: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //   876: aload_0        
        //   877: dup            
        //   878: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:Z
        //   881: aload           40
        //   883: iconst_1       
        //   884: anewarray       Ljava/lang/Object;
        //   887: dup_x1         
        //   888: swap           
        //   889: iconst_0       
        //   890: swap           
        //   891: aastore        
        //   892: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_p:([Ljava/lang/Object;)Z
        //   895: ior            
        //   896: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:Z
        //   899: aload_0        
        //   900: dup            
        //   901: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_js:Z
        //   904: aload           40
        //   906: iconst_1       
        //   907: anewarray       Ljava/lang/Object;
        //   910: dup_x1         
        //   911: swap           
        //   912: iconst_0       
        //   913: swap           
        //   914: aastore        
        //   915: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_R:([Ljava/lang/Object;)Z
        //   918: ior            
        //   919: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_js:Z
        //   922: aload_0        
        //   923: dup            
        //   924: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jw:Z
        //   927: aload           40
        //   929: lload           12
        //   931: iconst_2       
        //   932: anewarray       Ljava/lang/Object;
        //   935: dup_x2         
        //   936: dup_x2         
        //   937: pop            
        //   938: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   941: iconst_1       
        //   942: swap           
        //   943: aastore        
        //   944: dup_x1         
        //   945: swap           
        //   946: iconst_0       
        //   947: swap           
        //   948: aastore        
        //   949: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_O:([Ljava/lang/Object;)Z
        //   952: ior            
        //   953: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jw:Z
        //   956: aload_0        
        //   957: dup            
        //   958: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //   961: lload           4
        //   963: aload           40
        //   965: iconst_2       
        //   966: anewarray       Ljava/lang/Object;
        //   969: dup_x1         
        //   970: swap           
        //   971: iconst_1       
        //   972: swap           
        //   973: aastore        
        //   974: dup_x2         
        //   975: dup_x2         
        //   976: pop            
        //   977: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   980: iconst_0       
        //   981: swap           
        //   982: aastore        
        //   983: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jJ:([Ljava/lang/Object;)Z
        //   986: ior            
        //   987: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //   990: aload_0        
        //   991: dup            
        //   992: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //   995: aload           40
        //   997: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //  1000: ior            
        //  1001: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //  1004: aload_0        
        //  1005: dup            
        //  1006: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jo:Z
        //  1009: aload           40
        //  1011: iconst_1       
        //  1012: anewarray       Ljava/lang/Object;
        //  1015: dup_x1         
        //  1016: swap           
        //  1017: iconst_0       
        //  1018: swap           
        //  1019: aastore        
        //  1020: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jx:([Ljava/lang/Object;)Z
        //  1023: ior            
        //  1024: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jo:Z
        //  1027: aload_0        
        //  1028: dup            
        //  1029: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:Z
        //  1032: aload           40
        //  1034: iconst_1       
        //  1035: anewarray       Ljava/lang/Object;
        //  1038: dup_x1         
        //  1039: swap           
        //  1040: iconst_0       
        //  1041: swap           
        //  1042: aastore        
        //  1043: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jY:([Ljava/lang/Object;)Z
        //  1046: ior            
        //  1047: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:Z
        //  1050: aload_0        
        //  1051: dup            
        //  1052: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //  1055: aload           40
        //  1057: lload           18
        //  1059: iconst_2       
        //  1060: anewarray       Ljava/lang/Object;
        //  1063: dup_x2         
        //  1064: dup_x2         
        //  1065: pop            
        //  1066: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1069: iconst_1       
        //  1070: swap           
        //  1071: aastore        
        //  1072: dup_x1         
        //  1073: swap           
        //  1074: iconst_0       
        //  1075: swap           
        //  1076: aastore        
        //  1077: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ji:([Ljava/lang/Object;)Z
        //  1080: ior            
        //  1081: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //  1084: aload_0        
        //  1085: dup            
        //  1086: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //  1089: aload           40
        //  1091: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_h:(Lorg/bukkit/Material;)Z
        //  1094: ior            
        //  1095: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //  1098: aload_0        
        //  1099: dup            
        //  1100: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jn:Z
        //  1103: aload           40
        //  1105: iconst_1       
        //  1106: anewarray       Ljava/lang/Object;
        //  1109: dup_x1         
        //  1110: swap           
        //  1111: iconst_0       
        //  1112: swap           
        //  1113: aastore        
        //  1114: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jg:([Ljava/lang/Object;)Z
        //  1117: ior            
        //  1118: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jn:Z
        //  1121: aload_0        
        //  1122: dup            
        //  1123: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //  1126: lload           14
        //  1128: aload           40
        //  1130: iconst_2       
        //  1131: anewarray       Ljava/lang/Object;
        //  1134: dup_x1         
        //  1135: swap           
        //  1136: iconst_1       
        //  1137: swap           
        //  1138: aastore        
        //  1139: dup_x2         
        //  1140: dup_x2         
        //  1141: pop            
        //  1142: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1145: iconst_0       
        //  1146: swap           
        //  1147: aastore        
        //  1148: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_y:([Ljava/lang/Object;)Z
        //  1151: ior            
        //  1152: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //  1155: aload_0        
        //  1156: dup            
        //  1157: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //  1160: lload           6
        //  1162: aload           40
        //  1164: iconst_2       
        //  1165: anewarray       Ljava/lang/Object;
        //  1168: dup_x1         
        //  1169: swap           
        //  1170: iconst_1       
        //  1171: swap           
        //  1172: aastore        
        //  1173: dup_x2         
        //  1174: dup_x2         
        //  1175: pop            
        //  1176: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1179: iconst_0       
        //  1180: swap           
        //  1181: aastore        
        //  1182: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_X:([Ljava/lang/Object;)Z
        //  1185: ior            
        //  1186: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //  1189: aload_0        
        //  1190: dup            
        //  1191: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //  1194: aload           40
        //  1196: iconst_1       
        //  1197: anewarray       Ljava/lang/Object;
        //  1200: dup_x1         
        //  1201: swap           
        //  1202: iconst_0       
        //  1203: swap           
        //  1204: aastore        
        //  1205: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j:([Ljava/lang/Object;)Z
        //  1208: ior            
        //  1209: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //  1212: aload_0        
        //  1213: dup            
        //  1214: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jd:Z
        //  1217: aload           40
        //  1219: lload           16
        //  1221: iconst_2       
        //  1222: anewarray       Ljava/lang/Object;
        //  1225: dup_x2         
        //  1226: dup_x2         
        //  1227: pop            
        //  1228: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1231: iconst_1       
        //  1232: swap           
        //  1233: aastore        
        //  1234: dup_x1         
        //  1235: swap           
        //  1236: iconst_0       
        //  1237: swap           
        //  1238: aastore        
        //  1239: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_a:([Ljava/lang/Object;)Z
        //  1242: ior            
        //  1243: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jd:Z
        //  1246: aload_0        
        //  1247: dup            
        //  1248: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ju:Z
        //  1251: aload           40
        //  1253: iconst_1       
        //  1254: anewarray       Ljava/lang/Object;
        //  1257: dup_x1         
        //  1258: swap           
        //  1259: iconst_0       
        //  1260: swap           
        //  1261: aastore        
        //  1262: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j5:([Ljava/lang/Object;)Z
        //  1265: ior            
        //  1266: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ju:Z
        //  1269: aload_0        
        //  1270: dup            
        //  1271: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:Z
        //  1274: aload           40
        //  1276: iconst_1       
        //  1277: anewarray       Ljava/lang/Object;
        //  1280: dup_x1         
        //  1281: swap           
        //  1282: iconst_0       
        //  1283: swap           
        //  1284: aastore        
        //  1285: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jW:([Ljava/lang/Object;)Z
        //  1288: ior            
        //  1289: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:Z
        //  1292: aload_0        
        //  1293: dup            
        //  1294: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zg:Z
        //  1297: aload           40
        //  1299: iconst_1       
        //  1300: anewarray       Ljava/lang/Object;
        //  1303: dup_x1         
        //  1304: swap           
        //  1305: iconst_0       
        //  1306: swap           
        //  1307: aastore        
        //  1308: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_E:([Ljava/lang/Object;)Z
        //  1311: ior            
        //  1312: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zg:Z
        //  1315: aload_0        
        //  1316: dup            
        //  1317: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:Z
        //  1320: aload           40
        //  1322: iconst_1       
        //  1323: anewarray       Ljava/lang/Object;
        //  1326: dup_x1         
        //  1327: swap           
        //  1328: iconst_0       
        //  1329: swap           
        //  1330: aastore        
        //  1331: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jf:([Ljava/lang/Object;)Z
        //  1334: ior            
        //  1335: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:Z
        //  1338: aload_0        
        //  1339: dup            
        //  1340: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:Z
        //  1343: aload           40
        //  1345: iconst_1       
        //  1346: anewarray       Ljava/lang/Object;
        //  1349: dup_x1         
        //  1350: swap           
        //  1351: iconst_0       
        //  1352: swap           
        //  1353: aastore        
        //  1354: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_L:([Ljava/lang/Object;)Z
        //  1357: ior            
        //  1358: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:Z
        //  1361: aload_0        
        //  1362: dup            
        //  1363: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CW:Z
        //  1366: aload           40
        //  1368: iconst_1       
        //  1369: anewarray       Ljava/lang/Object;
        //  1372: dup_x1         
        //  1373: swap           
        //  1374: iconst_0       
        //  1375: swap           
        //  1376: aastore        
        //  1377: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jc:([Ljava/lang/Object;)Z
        //  1380: ior            
        //  1381: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CW:Z
        //  1384: aload_0        
        //  1385: dup            
        //  1386: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:Z
        //  1389: aload           40
        //  1391: iconst_1       
        //  1392: anewarray       Ljava/lang/Object;
        //  1395: dup_x1         
        //  1396: swap           
        //  1397: iconst_0       
        //  1398: swap           
        //  1399: aastore        
        //  1400: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_n:([Ljava/lang/Object;)Z
        //  1403: ior            
        //  1404: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:Z
        //  1407: aload_0        
        //  1408: dup            
        //  1409: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z:Z
        //  1412: aload           40
        //  1414: iconst_1       
        //  1415: anewarray       Ljava/lang/Object;
        //  1418: dup_x1         
        //  1419: swap           
        //  1420: iconst_0       
        //  1421: swap           
        //  1422: aastore        
        //  1423: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j7:([Ljava/lang/Object;)Z
        //  1426: ior            
        //  1427: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z:Z
        //  1430: aload_0        
        //  1431: dup            
        //  1432: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Co:Z
        //  1435: aload           40
        //  1437: iconst_1       
        //  1438: anewarray       Ljava/lang/Object;
        //  1441: dup_x1         
        //  1442: swap           
        //  1443: iconst_0       
        //  1444: swap           
        //  1445: aastore        
        //  1446: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_J:([Ljava/lang/Object;)Z
        //  1449: ior            
        //  1450: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Co:Z
        //  1453: aload_0        
        //  1454: dup            
        //  1455: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:Z
        //  1458: aload           40
        //  1460: iconst_1       
        //  1461: anewarray       Ljava/lang/Object;
        //  1464: dup_x1         
        //  1465: swap           
        //  1466: iconst_0       
        //  1467: swap           
        //  1468: aastore        
        //  1469: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jo:([Ljava/lang/Object;)Z
        //  1472: ior            
        //  1473: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:Z
        //  1476: aload           38
        //  1478: ifnull          1510
        //  1481: aload           38
        //  1483: ifnonnull       421
        //  1486: lload_2        
        //  1487: lconst_0       
        //  1488: lcmp           
        //  1489: ifle            1476
        //  1492: goto            1499
        //  1495: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1498: athrow         
        //  1499: aload_0        
        //  1500: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //  1503: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  1508: astore          39
        //  1510: aload           39
        //  1512: lload_2        
        //  1513: lconst_0       
        //  1514: lcmp           
        //  1515: ifle            1533
        //  1518: invokeinterface java/util/Iterator.hasNext:()Z
        //  1523: ifeq            1712
        //  1526: aload           39
        //  1528: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1533: checkcast       Lorg/bukkit/entity/Entity;
        //  1536: astore          40
        //  1538: lload_2        
        //  1539: lconst_0       
        //  1540: lcmp           
        //  1541: ifle            1572
        //  1544: aload_0        
        //  1545: aload           38
        //  1547: ifnull          1639
        //  1550: dup            
        //  1551: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  1554: aload           40
        //  1556: iconst_1       
        //  1557: anewarray       Ljava/lang/Object;
        //  1560: dup_x1         
        //  1561: swap           
        //  1562: iconst_0       
        //  1563: swap           
        //  1564: aastore        
        //  1565: invokestatic    me/frep/vulcan/spigot/Vulcan_eF.Vulcan_L:([Ljava/lang/Object;)Z
        //  1568: ior            
        //  1569: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  1572: aload           40
        //  1574: instanceof      Lorg/bukkit/entity/EnderDragon;
        //  1577: lload_2        
        //  1578: lconst_0       
        //  1579: lcmp           
        //  1580: iflt            1858
        //  1583: aload           38
        //  1585: ifnull          1858
        //  1588: goto            1595
        //  1591: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1594: athrow         
        //  1595: ifne            1638
        //  1598: goto            1605
        //  1601: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1604: athrow         
        //  1605: aload           40
        //  1607: instanceof      Lorg/bukkit/entity/EnderDragonPart;
        //  1610: lload_2        
        //  1611: lconst_0       
        //  1612: lcmp           
        //  1613: iflt            1670
        //  1616: aload           38
        //  1618: ifnull          1670
        //  1621: goto            1628
        //  1624: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1627: athrow         
        //  1628: ifeq            1665
        //  1631: goto            1638
        //  1634: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1637: athrow         
        //  1638: aload_0        
        //  1639: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1642: iconst_0       
        //  1643: anewarray       Ljava/lang/Object;
        //  1646: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1649: iconst_0       
        //  1650: iconst_1       
        //  1651: anewarray       Ljava/lang/Object;
        //  1654: dup_x1         
        //  1655: swap           
        //  1656: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1659: iconst_0       
        //  1660: swap           
        //  1661: aastore        
        //  1662: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pv:([Ljava/lang/Object;)V
        //  1665: aload           40
        //  1667: instanceof      Lorg/bukkit/entity/TNTPrimed;
        //  1670: ifeq            1707
        //  1673: aload_0        
        //  1674: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1677: iconst_0       
        //  1678: anewarray       Ljava/lang/Object;
        //  1681: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1684: iconst_0       
        //  1685: iconst_1       
        //  1686: anewarray       Ljava/lang/Object;
        //  1689: dup_x1         
        //  1690: swap           
        //  1691: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1694: iconst_0       
        //  1695: swap           
        //  1696: aastore        
        //  1697: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pg:([Ljava/lang/Object;)V
        //  1700: goto            1707
        //  1703: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1706: athrow         
        //  1707: aload           38
        //  1709: ifnonnull       1510
        //  1712: aload_0        
        //  1713: aload_0        
        //  1714: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1717: lload           8
        //  1719: iconst_2       
        //  1720: anewarray       Ljava/lang/Object;
        //  1723: dup_x2         
        //  1724: dup_x2         
        //  1725: pop            
        //  1726: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1729: iconst_1       
        //  1730: swap           
        //  1731: aastore        
        //  1732: dup_x1         
        //  1733: swap           
        //  1734: iconst_0       
        //  1735: swap           
        //  1736: aastore        
        //  1737: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_I:([Ljava/lang/Object;)Z
        //  1740: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ce:Z
        //  1743: aload_0        
        //  1744: aload_0        
        //  1745: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1748: lload           10
        //  1750: iconst_2       
        //  1751: anewarray       Ljava/lang/Object;
        //  1754: dup_x2         
        //  1755: dup_x2         
        //  1756: pop            
        //  1757: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1760: iconst_1       
        //  1761: swap           
        //  1762: aastore        
        //  1763: dup_x1         
        //  1764: swap           
        //  1765: iconst_0       
        //  1766: swap           
        //  1767: aastore        
        //  1768: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_N:([Ljava/lang/Object;)Z
        //  1771: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CE:Z
        //  1774: aload_0        
        //  1775: aload_0        
        //  1776: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1779: lload           20
        //  1781: iconst_2       
        //  1782: anewarray       Ljava/lang/Object;
        //  1785: dup_x2         
        //  1786: dup_x2         
        //  1787: pop            
        //  1788: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1791: iconst_1       
        //  1792: swap           
        //  1793: aastore        
        //  1794: dup_x1         
        //  1795: swap           
        //  1796: iconst_0       
        //  1797: swap           
        //  1798: aastore        
        //  1799: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_C:([Ljava/lang/Object;)Z
        //  1802: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zR:Z
        //  1805: aload_0        
        //  1806: aload_0        
        //  1807: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1810: lload           32
        //  1812: iconst_2       
        //  1813: anewarray       Ljava/lang/Object;
        //  1816: dup_x2         
        //  1817: dup_x2         
        //  1818: pop            
        //  1819: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1822: iconst_1       
        //  1823: swap           
        //  1824: aastore        
        //  1825: dup_x1         
        //  1826: swap           
        //  1827: iconst_0       
        //  1828: swap           
        //  1829: aastore        
        //  1830: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)Z
        //  1833: lload_2        
        //  1834: lconst_0       
        //  1835: lcmp           
        //  1836: iflt            2152
        //  1839: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cw:Z
        //  1842: aload_0        
        //  1843: aload           38
        //  1845: ifnull          2151
        //  1848: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  1851: goto            1858
        //  1854: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1857: athrow         
        //  1858: ifne            2143
        //  1861: aload_0        
        //  1862: aload           38
        //  1864: ifnull          2151
        //  1867: goto            1874
        //  1870: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1873: athrow         
        //  1874: lload_2        
        //  1875: lconst_0       
        //  1876: lcmp           
        //  1877: iflt            2144
        //  1880: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  1883: ifne            2143
        //  1886: goto            1893
        //  1889: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1892: athrow         
        //  1893: aload_0        
        //  1894: aload           38
        //  1896: ifnull          2151
        //  1899: goto            1906
        //  1902: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1905: athrow         
        //  1906: lload_2        
        //  1907: lconst_0       
        //  1908: lcmp           
        //  1909: iflt            2144
        //  1912: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //  1915: ifne            2143
        //  1918: goto            1925
        //  1921: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1924: athrow         
        //  1925: aload_0        
        //  1926: aload           38
        //  1928: ifnull          2151
        //  1931: goto            1938
        //  1934: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1937: athrow         
        //  1938: lload_2        
        //  1939: lconst_0       
        //  1940: lcmp           
        //  1941: iflt            2144
        //  1944: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zG:Z
        //  1947: ifne            2143
        //  1950: goto            1957
        //  1953: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1956: athrow         
        //  1957: aload_0        
        //  1958: aload           38
        //  1960: ifnull          2151
        //  1963: goto            1970
        //  1966: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1969: athrow         
        //  1970: lload_2        
        //  1971: lconst_0       
        //  1972: lcmp           
        //  1973: ifle            2144
        //  1976: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:Z
        //  1979: ifne            2143
        //  1982: goto            1989
        //  1985: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1988: athrow         
        //  1989: aload_0        
        //  1990: aload           38
        //  1992: ifnull          2151
        //  1995: goto            2002
        //  1998: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2001: athrow         
        //  2002: lload_2        
        //  2003: lconst_0       
        //  2004: lcmp           
        //  2005: ifle            2144
        //  2008: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_f:Z
        //  2011: ifne            2143
        //  2014: goto            2021
        //  2017: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2020: athrow         
        //  2021: aload_0        
        //  2022: aload           38
        //  2024: ifnull          2151
        //  2027: goto            2034
        //  2030: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2033: athrow         
        //  2034: lload_2        
        //  2035: lconst_0       
        //  2036: lcmp           
        //  2037: ifle            2144
        //  2040: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:Z
        //  2043: ifne            2143
        //  2046: goto            2053
        //  2049: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2052: athrow         
        //  2053: aload_0        
        //  2054: aload           38
        //  2056: ifnull          2151
        //  2059: goto            2066
        //  2062: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2065: athrow         
        //  2066: lload_2        
        //  2067: lconst_0       
        //  2068: lcmp           
        //  2069: iflt            2144
        //  2072: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_B:Z
        //  2075: ifne            2143
        //  2078: goto            2085
        //  2081: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2084: athrow         
        //  2085: aload_0        
        //  2086: aload           38
        //  2088: ifnull          2151
        //  2091: goto            2098
        //  2094: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2097: athrow         
        //  2098: lload_2        
        //  2099: lconst_0       
        //  2100: lcmp           
        //  2101: ifle            2144
        //  2104: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:Z
        //  2107: ifne            2143
        //  2110: goto            2117
        //  2113: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2116: athrow         
        //  2117: aload_0        
        //  2118: aload           38
        //  2120: ifnull          2151
        //  2123: goto            2130
        //  2126: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2129: athrow         
        //  2130: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cf:Z
        //  2133: ifeq            2155
        //  2136: goto            2143
        //  2139: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2142: athrow         
        //  2143: aload_0        
        //  2144: goto            2151
        //  2147: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2150: athrow         
        //  2151: iconst_0       
        //  2152: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //  2155: return         
        //    StackMapTable: 00 4A FF 01 76 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 01 07 01 CD 03 4E 07 01 CD 43 07 00 02 48 07 01 CD 03 FC 00 0A 07 03 94 FC 04 1E 07 03 1E 52 07 01 CD FA 00 03 0A 41 07 03 94 54 07 00 04 FC 00 26 07 04 CD 52 07 01 CD 43 01 45 07 01 CD 03 52 07 01 CD 43 01 45 07 01 CD 03 40 07 00 02 19 44 01 60 07 01 CD 03 FA 00 04 FA 00 81 40 07 00 02 FF 00 01 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 01 FD 48 07 01 CD 43 01 4B 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 48 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 FF 00 00 00 15 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  359    371    374    378    Ljava/lang/RuntimeException;
        //  365    390    393    397    Ljava/lang/RuntimeException;
        //  378    403    406    410    Ljava/lang/RuntimeException;
        //  449    1486   1495   1499   Ljava/lang/RuntimeException;
        //  1538   1588   1591   1595   Ljava/lang/RuntimeException;
        //  1550   1598   1601   1605   Ljava/lang/RuntimeException;
        //  1595   1621   1624   1628   Ljava/lang/RuntimeException;
        //  1605   1631   1634   1638   Ljava/lang/RuntimeException;
        //  1670   1700   1703   1707   Ljava/lang/RuntimeException;
        //  1843   1851   1854   1858   Ljava/lang/RuntimeException;
        //  1858   1867   1870   1874   Ljava/lang/RuntimeException;
        //  1861   1886   1889   1893   Ljava/lang/RuntimeException;
        //  1874   1899   1902   1906   Ljava/lang/RuntimeException;
        //  1893   1918   1921   1925   Ljava/lang/RuntimeException;
        //  1906   1931   1934   1938   Ljava/lang/RuntimeException;
        //  1925   1950   1953   1957   Ljava/lang/RuntimeException;
        //  1938   1963   1966   1970   Ljava/lang/RuntimeException;
        //  1957   1982   1985   1989   Ljava/lang/RuntimeException;
        //  1970   1995   1998   2002   Ljava/lang/RuntimeException;
        //  1989   2014   2017   2021   Ljava/lang/RuntimeException;
        //  2002   2027   2030   2034   Ljava/lang/RuntimeException;
        //  2021   2046   2049   2053   Ljava/lang/RuntimeException;
        //  2034   2059   2062   2066   Ljava/lang/RuntimeException;
        //  2053   2078   2081   2085   Ljava/lang/RuntimeException;
        //  2066   2091   2094   2098   Ljava/lang/RuntimeException;
        //  2085   2110   2113   2117   Ljava/lang/RuntimeException;
        //  2098   2123   2126   2130   Ljava/lang/RuntimeException;
        //  2117   2136   2139   2143   Ljava/lang/RuntimeException;
        //  2130   2144   2147   2151   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0378:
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
    
    public void Vulcan_VT(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/vehiclemove/WrappedPacketInVehicleMove;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          104764531010630
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          73592558222385
        //    37: lxor           
        //    38: lstore          7
        //    40: dup2           
        //    41: ldc2_w          771058578215
        //    44: lxor           
        //    45: lstore          9
        //    47: dup2           
        //    48: ldc2_w          125677170046698
        //    51: lxor           
        //    52: lstore          11
        //    54: pop2           
        //    55: aload_0        
        //    56: dup            
        //    57: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jj:I
        //    60: iconst_1       
        //    61: iadd           
        //    62: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jj:I
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    68: aload_0        
        //    69: aload_0        
        //    70: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jQ:Lorg/bukkit/entity/Entity;
        //    73: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zY:Lorg/bukkit/entity/Entity;
        //    76: aload_0        
        //    77: aload_0        
        //    78: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    88: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //    93: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jQ:Lorg/bukkit/entity/Entity;
        //    96: astore          13
        //    98: aload_0        
        //    99: aload           13
        //   101: ifnull          233
        //   104: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zY:Lorg/bukkit/entity/Entity;
        //   107: aload_0        
        //   108: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jQ:Lorg/bukkit/entity/Entity;
        //   111: if_acmpeq       133
        //   114: goto            121
        //   117: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: aload_0        
        //   122: iconst_0       
        //   123: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jj:I
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_0        
        //   134: aload_2        
        //   135: iconst_0       
        //   136: anewarray       Ljava/lang/Object;
        //   139: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/vehiclemove/WrappedPacketInVehicleMove.Vulcan_F:([Ljava/lang/Object;)D
        //   142: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cl:D
        //   145: aload_0        
        //   146: aload_2        
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/vehiclemove/WrappedPacketInVehicleMove.Vulcan_a:([Ljava/lang/Object;)D
        //   154: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CJ:D
        //   157: aload_0        
        //   158: aload_2        
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/vehiclemove/WrappedPacketInVehicleMove.Vulcan_m:([Ljava/lang/Object;)D
        //   166: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cm:D
        //   169: aload_0        
        //   170: aload_0        
        //   171: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z7:D
        //   174: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zE:D
        //   177: aload_0        
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ee:D
        //   182: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:D
        //   185: aload_0        
        //   186: aload_0        
        //   187: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:D
        //   190: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C4:D
        //   193: aload_0        
        //   194: aload_0        
        //   195: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cl:D
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cn:D
        //   202: dsub           
        //   203: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z7:D
        //   206: aload_0        
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CJ:D
        //   211: aload_0        
        //   212: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ec:D
        //   215: dsub           
        //   216: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ee:D
        //   219: aload_0        
        //   220: aload_0        
        //   221: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cm:D
        //   224: aload_0        
        //   225: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:D
        //   228: dsub           
        //   229: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:D
        //   232: aload_0        
        //   233: lload_3        
        //   234: lconst_0       
        //   235: lcmp           
        //   236: iflt            408
        //   239: aload           13
        //   241: ifnull          408
        //   244: aload_0        
        //   245: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z7:D
        //   248: aload_0        
        //   249: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:D
        //   252: iconst_2       
        //   253: anewarray       Ljava/lang/Object;
        //   256: dup_x2         
        //   257: dup_x2         
        //   258: pop            
        //   259: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   262: iconst_1       
        //   263: swap           
        //   264: aastore        
        //   265: dup_x2         
        //   266: dup_x2         
        //   267: pop            
        //   268: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   271: iconst_0       
        //   272: swap           
        //   273: aastore        
        //   274: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   277: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jS:D
        //   280: iconst_0       
        //   281: anewarray       Ljava/lang/Object;
        //   284: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_U:([Ljava/lang/Object;)Z
        //   287: ifeq            407
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: iconst_0       
        //   298: anewarray       Ljava/lang/Object;
        //   301: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   304: ifeq            407
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   313: athrow         
        //   314: aload_0        
        //   315: aload_0        
        //   316: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:Lorg/bukkit/World;
        //   319: aload_0        
        //   320: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cl:D
        //   323: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   326: aload_0        
        //   327: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CJ:D
        //   330: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   333: aload_0        
        //   334: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cm:D
        //   337: invokestatic    org/bukkit/util/NumberConversions.floor:(D)I
        //   340: lload           7
        //   342: iconst_1       
        //   343: bipush          6
        //   345: anewarray       Ljava/lang/Object;
        //   348: dup_x1         
        //   349: swap           
        //   350: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   353: iconst_5       
        //   354: swap           
        //   355: aastore        
        //   356: dup_x2         
        //   357: dup_x2         
        //   358: pop            
        //   359: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   362: iconst_4       
        //   363: swap           
        //   364: aastore        
        //   365: dup_x1         
        //   366: swap           
        //   367: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   370: iconst_3       
        //   371: swap           
        //   372: aastore        
        //   373: dup_x1         
        //   374: swap           
        //   375: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   378: iconst_2       
        //   379: swap           
        //   380: aastore        
        //   381: dup_x1         
        //   382: swap           
        //   383: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   386: iconst_1       
        //   387: swap           
        //   388: aastore        
        //   389: dup_x1         
        //   390: swap           
        //   391: iconst_0       
        //   392: swap           
        //   393: aastore        
        //   394: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_E:([Ljava/lang/Object;)Ljava/util/List;
        //   397: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zJ:Ljava/util/List;
        //   400: goto            407
        //   403: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   406: athrow         
        //   407: aload_0        
        //   408: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zJ:Ljava/util/List;
        //   411: aload           13
        //   413: ifnull          726
        //   416: ifnull          694
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: aload_0        
        //   427: aload_0        
        //   428: aload_0        
        //   429: aload_0        
        //   430: aload_0        
        //   431: aload_0        
        //   432: iconst_0       
        //   433: dup_x1         
        //   434: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jM:Z
        //   437: dup_x1         
        //   438: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j3:Z
        //   441: dup_x1         
        //   442: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jP:Z
        //   445: dup_x1         
        //   446: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zQ:Z
        //   449: dup_x1         
        //   450: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cg:Z
        //   453: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:Z
        //   456: aload_0        
        //   457: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zJ:Ljava/util/List;
        //   460: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   465: astore          14
        //   467: aload           14
        //   469: invokeinterface java/util/Iterator.hasNext:()Z
        //   474: ifeq            651
        //   477: aload           14
        //   479: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   484: checkcast       Lorg/bukkit/Material;
        //   487: astore          15
        //   489: aload_0        
        //   490: dup            
        //   491: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:Z
        //   494: lload           11
        //   496: aload           15
        //   498: iconst_2       
        //   499: anewarray       Ljava/lang/Object;
        //   502: dup_x1         
        //   503: swap           
        //   504: iconst_1       
        //   505: swap           
        //   506: aastore        
        //   507: dup_x2         
        //   508: dup_x2         
        //   509: pop            
        //   510: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   513: iconst_0       
        //   514: swap           
        //   515: aastore        
        //   516: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   519: ior            
        //   520: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:Z
        //   523: aload_0        
        //   524: dup            
        //   525: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cg:Z
        //   528: aload           15
        //   530: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   533: ior            
        //   534: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cg:Z
        //   537: aload_0        
        //   538: dup            
        //   539: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zQ:Z
        //   542: aload           15
        //   544: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_h:(Lorg/bukkit/Material;)Z
        //   547: ior            
        //   548: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zQ:Z
        //   551: aload_0        
        //   552: dup            
        //   553: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jP:Z
        //   556: aload           15
        //   558: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   561: ior            
        //   562: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jP:Z
        //   565: aload_0        
        //   566: dup            
        //   567: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j3:Z
        //   570: aload           15
        //   572: iconst_1       
        //   573: anewarray       Ljava/lang/Object;
        //   576: dup_x1         
        //   577: swap           
        //   578: iconst_0       
        //   579: swap           
        //   580: aastore        
        //   581: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_e:([Ljava/lang/Object;)Z
        //   584: ior            
        //   585: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j3:Z
        //   588: aload_0        
        //   589: dup            
        //   590: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jM:Z
        //   593: lload           9
        //   595: aload           15
        //   597: iconst_2       
        //   598: anewarray       Ljava/lang/Object;
        //   601: dup_x1         
        //   602: swap           
        //   603: iconst_1       
        //   604: swap           
        //   605: aastore        
        //   606: dup_x2         
        //   607: dup_x2         
        //   608: pop            
        //   609: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   612: iconst_0       
        //   613: swap           
        //   614: aastore        
        //   615: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_X:([Ljava/lang/Object;)Z
        //   618: ior            
        //   619: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jM:Z
        //   622: lload_3        
        //   623: lconst_0       
        //   624: lcmp           
        //   625: iflt            704
        //   628: aload           13
        //   630: ifnull          704
        //   633: aload           13
        //   635: ifnonnull       467
        //   638: lload_3        
        //   639: lconst_0       
        //   640: lcmp           
        //   641: iflt            622
        //   644: goto            651
        //   647: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   650: athrow         
        //   651: aload_0        
        //   652: aload_0        
        //   653: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zJ:Ljava/util/List;
        //   656: lload           5
        //   658: dup2_x1        
        //   659: pop2           
        //   660: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   665: iconst_3       
        //   666: anewarray       Ljava/lang/Object;
        //   669: dup_x1         
        //   670: swap           
        //   671: iconst_2       
        //   672: swap           
        //   673: aastore        
        //   674: dup_x1         
        //   675: swap           
        //   676: iconst_1       
        //   677: swap           
        //   678: aastore        
        //   679: dup_x2         
        //   680: dup_x2         
        //   681: pop            
        //   682: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   685: iconst_0       
        //   686: swap           
        //   687: aastore        
        //   688: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   691: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j0:Z
        //   694: aload_0        
        //   695: iconst_0       
        //   696: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j7:I
        //   699: aload_0        
        //   700: iconst_0       
        //   701: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zA:Z
        //   704: aload_0        
        //   705: aload           13
        //   707: lload_3        
        //   708: lconst_0       
        //   709: lcmp           
        //   710: ifle            851
        //   713: ifnull          849
        //   716: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   725: athrow         
        //   726: ifnull          842
        //   729: aload_0        
        //   730: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jp:Ljava/util/List;
        //   733: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   738: astore          14
        //   740: aload           14
        //   742: invokeinterface java/util/Iterator.hasNext:()Z
        //   747: ifeq            842
        //   750: aload           14
        //   752: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   757: checkcast       Lorg/bukkit/entity/Entity;
        //   760: astore          15
        //   762: aload           15
        //   764: instanceof      Lorg/bukkit/entity/Boat;
        //   767: lload_3        
        //   768: lconst_0       
        //   769: lcmp           
        //   770: iflt            864
        //   773: aload           13
        //   775: ifnull          864
        //   778: aload           13
        //   780: ifnull          822
        //   783: goto            790
        //   786: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   789: athrow         
        //   790: ifeq            817
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: aload_0        
        //   801: dup            
        //   802: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j7:I
        //   805: iconst_1       
        //   806: iadd           
        //   807: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j7:I
        //   810: goto            817
        //   813: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   816: athrow         
        //   817: aload           15
        //   819: instanceof      Lorg/bukkit/entity/LivingEntity;
        //   822: ifeq            837
        //   825: aload_0        
        //   826: iconst_1       
        //   827: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zA:Z
        //   830: goto            837
        //   833: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   836: athrow         
        //   837: aload           13
        //   839: ifnonnull       740
        //   842: lload_3        
        //   843: lconst_0       
        //   844: lcmp           
        //   845: iflt            890
        //   848: aload_0        
        //   849: aload           13
        //   851: ifnull          898
        //   854: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:Z
        //   857: goto            864
        //   860: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   863: athrow         
        //   864: ifeq            890
        //   867: aload_0        
        //   868: iconst_0       
        //   869: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jl:I
        //   872: lload_3        
        //   873: lconst_0       
        //   874: lcmp           
        //   875: ifle            907
        //   878: aload           13
        //   880: ifnonnull       907
        //   883: goto            890
        //   886: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   889: athrow         
        //   890: aload_0        
        //   891: goto            898
        //   894: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   897: athrow         
        //   898: dup            
        //   899: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jl:I
        //   902: iconst_1       
        //   903: iadd           
        //   904: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jl:I
        //   907: aload_0        
        //   908: aload           13
        //   910: ifnull          957
        //   913: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zQ:Z
        //   916: ifeq            949
        //   919: goto            926
        //   922: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   925: athrow         
        //   926: aload_0        
        //   927: iconst_0       
        //   928: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:I
        //   931: lload_3        
        //   932: lconst_0       
        //   933: lcmp           
        //   934: ifle            966
        //   937: aload           13
        //   939: ifnonnull       966
        //   942: goto            949
        //   945: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   948: athrow         
        //   949: aload_0        
        //   950: goto            957
        //   953: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   956: athrow         
        //   957: dup            
        //   958: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:I
        //   961: iconst_1       
        //   962: iadd           
        //   963: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:I
        //   966: aload_0        
        //   967: aload           13
        //   969: ifnull          1016
        //   972: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jM:Z
        //   975: ifeq            1008
        //   978: goto            985
        //   981: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   984: athrow         
        //   985: aload_0        
        //   986: iconst_0       
        //   987: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan__:I
        //   990: lload_3        
        //   991: lconst_0       
        //   992: lcmp           
        //   993: ifle            1025
        //   996: aload           13
        //   998: ifnonnull       1025
        //  1001: goto            1008
        //  1004: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1007: athrow         
        //  1008: aload_0        
        //  1009: goto            1016
        //  1012: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1015: athrow         
        //  1016: dup            
        //  1017: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan__:I
        //  1020: iconst_1       
        //  1021: iadd           
        //  1022: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan__:I
        //  1025: aload_0        
        //  1026: aload           13
        //  1028: ifnull          1075
        //  1031: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cg:Z
        //  1034: ifeq            1067
        //  1037: goto            1044
        //  1040: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1043: athrow         
        //  1044: aload_0        
        //  1045: iconst_0       
        //  1046: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zn:I
        //  1049: lload_3        
        //  1050: lconst_0       
        //  1051: lcmp           
        //  1052: ifle            1084
        //  1055: aload           13
        //  1057: ifnonnull       1084
        //  1060: goto            1067
        //  1063: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1066: athrow         
        //  1067: aload_0        
        //  1068: goto            1075
        //  1071: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1074: athrow         
        //  1075: dup            
        //  1076: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zn:I
        //  1079: iconst_1       
        //  1080: iadd           
        //  1081: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zn:I
        //  1084: aload_0        
        //  1085: aload           13
        //  1087: ifnull          1134
        //  1090: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jP:Z
        //  1093: ifeq            1126
        //  1096: goto            1103
        //  1099: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1102: athrow         
        //  1103: aload_0        
        //  1104: iconst_0       
        //  1105: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Eo:I
        //  1108: lload_3        
        //  1109: lconst_0       
        //  1110: lcmp           
        //  1111: ifle            1143
        //  1114: aload           13
        //  1116: ifnonnull       1143
        //  1119: goto            1126
        //  1122: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1125: athrow         
        //  1126: aload_0        
        //  1127: goto            1134
        //  1130: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1133: athrow         
        //  1134: dup            
        //  1135: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Eo:I
        //  1138: iconst_1       
        //  1139: iadd           
        //  1140: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Eo:I
        //  1143: aload_0        
        //  1144: aload           13
        //  1146: ifnull          1193
        //  1149: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j3:Z
        //  1152: ifeq            1185
        //  1155: goto            1162
        //  1158: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1161: athrow         
        //  1162: aload_0        
        //  1163: iconst_0       
        //  1164: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CT:I
        //  1167: lload_3        
        //  1168: lconst_0       
        //  1169: lcmp           
        //  1170: iflt            1202
        //  1173: aload           13
        //  1175: ifnonnull       1202
        //  1178: goto            1185
        //  1181: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1184: athrow         
        //  1185: aload_0        
        //  1186: goto            1193
        //  1189: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1192: athrow         
        //  1193: dup            
        //  1194: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CT:I
        //  1197: iconst_1       
        //  1198: iadd           
        //  1199: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CT:I
        //  1202: aload_0        
        //  1203: aload           13
        //  1205: ifnull          1257
        //  1208: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j0:Z
        //  1211: ifeq            1249
        //  1214: goto            1221
        //  1217: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1220: athrow         
        //  1221: aload_0        
        //  1222: dup            
        //  1223: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jc:I
        //  1226: iconst_1       
        //  1227: iadd           
        //  1228: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jc:I
        //  1231: lload_3        
        //  1232: lconst_0       
        //  1233: lcmp           
        //  1234: iflt            1285
        //  1237: aload           13
        //  1239: ifnonnull       1261
        //  1242: goto            1249
        //  1245: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1248: athrow         
        //  1249: aload_0        
        //  1250: goto            1257
        //  1253: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1256: athrow         
        //  1257: iconst_0       
        //  1258: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jc:I
        //  1261: aload_0        
        //  1262: aload_0        
        //  1263: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cl:D
        //  1266: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cn:D
        //  1269: aload_0        
        //  1270: aload_0        
        //  1271: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CJ:D
        //  1274: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ec:D
        //  1277: aload_0        
        //  1278: aload_0        
        //  1279: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cm:D
        //  1282: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:D
        //  1285: return         
        //    StackMapTable: 00 55 FF 00 75 00 09 07 00 02 07 01 FC 07 05 80 04 04 04 04 04 07 01 FD 00 01 07 01 CD 03 47 07 01 CD 03 F7 00 63 07 00 02 7B 07 01 CD 03 4C 07 01 CD 03 F7 00 58 07 01 CD 03 40 07 00 02 4D 07 01 CD 03 FC 00 28 07 03 94 FC 00 9A 07 03 1E 58 07 01 CD FA 00 03 FA 00 2A 09 51 07 01 CD 43 07 03 8E FC 00 0D 07 03 94 FF 00 2D 00 0B 07 00 02 07 01 FC 07 05 80 04 04 04 04 04 07 01 FD 07 03 94 07 04 CD 00 01 07 01 CD 43 01 45 07 01 CD 03 4C 07 01 CD 03 44 01 4A 07 01 CD 03 F9 00 04 46 07 00 02 FF 00 01 00 09 07 00 02 07 01 FC 07 05 80 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 01 FD 48 07 01 CD 43 01 55 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 17
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  98     114    117    121    Ljava/lang/RuntimeException;
        //  104    126    129    133    Ljava/lang/RuntimeException;
        //  233    290    293    297    Ljava/lang/RuntimeException;
        //  244    307    310    314    Ljava/lang/RuntimeException;
        //  297    400    403    407    Ljava/lang/RuntimeException;
        //  408    419    422    426    Ljava/lang/RuntimeException;
        //  489    638    647    651    Ljava/lang/RuntimeException;
        //  704    719    722    726    Ljava/lang/RuntimeException;
        //  762    783    786    790    Ljava/lang/RuntimeException;
        //  778    793    796    800    Ljava/lang/RuntimeException;
        //  790    810    813    817    Ljava/lang/RuntimeException;
        //  822    830    833    837    Ljava/lang/RuntimeException;
        //  849    857    860    864    Ljava/lang/RuntimeException;
        //  864    883    886    890    Ljava/lang/RuntimeException;
        //  867    891    894    898    Ljava/lang/RuntimeException;
        //  907    919    922    926    Ljava/lang/RuntimeException;
        //  913    942    945    949    Ljava/lang/RuntimeException;
        //  926    950    953    957    Ljava/lang/RuntimeException;
        //  966    978    981    985    Ljava/lang/RuntimeException;
        //  972    1001   1004   1008   Ljava/lang/RuntimeException;
        //  985    1009   1012   1016   Ljava/lang/RuntimeException;
        //  1025   1037   1040   1044   Ljava/lang/RuntimeException;
        //  1031   1060   1063   1067   Ljava/lang/RuntimeException;
        //  1044   1068   1071   1075   Ljava/lang/RuntimeException;
        //  1084   1096   1099   1103   Ljava/lang/RuntimeException;
        //  1090   1119   1122   1126   Ljava/lang/RuntimeException;
        //  1103   1127   1130   1134   Ljava/lang/RuntimeException;
        //  1143   1155   1158   1162   Ljava/lang/RuntimeException;
        //  1149   1178   1181   1185   Ljava/lang/RuntimeException;
        //  1162   1186   1189   1193   Ljava/lang/RuntimeException;
        //  1202   1214   1217   1221   Ljava/lang/RuntimeException;
        //  1208   1242   1245   1249   Ljava/lang/RuntimeException;
        //  1221   1250   1253   1257   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0297:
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
    
    public void Vulcan_nE(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: aload_0        
        //    22: dup            
        //    23: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jz:I
        //    26: iconst_1       
        //    27: iadd           
        //    28: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jz:I
        //    31: aload_0        
        //    32: dup            
        //    33: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jg:I
        //    36: iconst_1       
        //    37: iadd           
        //    38: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jg:I
        //    41: astore          4
        //    43: aload_0        
        //    44: dup            
        //    45: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zf:I
        //    48: iconst_1       
        //    49: iadd           
        //    50: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zf:I
        //    53: aload_0        
        //    54: dup            
        //    55: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CR:I
        //    58: iconst_1       
        //    59: iadd           
        //    60: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CR:I
        //    63: aload_0        
        //    64: dup            
        //    65: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jE:I
        //    68: iconst_1       
        //    69: iadd           
        //    70: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jE:I
        //    73: aload_0        
        //    74: aload           4
        //    76: ifnull          128
        //    79: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z9:Z
        //    82: ifeq            120
        //    85: goto            92
        //    88: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: aload_0        
        //    93: dup            
        //    94: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cd:I
        //    97: iconst_1       
        //    98: iadd           
        //    99: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cd:I
        //   102: lload_2        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: iflt            132
        //   108: aload           4
        //   110: ifnonnull       132
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: goto            128
        //   124: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: iconst_0       
        //   129: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cd:I
        //   132: aload_0        
        //   133: aload           4
        //   135: ifnull          181
        //   138: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z9:Z
        //   141: ifne            173
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: aload_0        
        //   152: dup            
        //   153: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ei:I
        //   156: iconst_1       
        //   157: iadd           
        //   158: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ei:I
        //   161: aload           4
        //   163: ifnonnull       185
        //   166: goto            173
        //   169: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: aload_0        
        //   174: goto            181
        //   177: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: iconst_0       
        //   182: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ei:I
        //   185: return         
        //    StackMapTable: 00 0E FF 00 58 00 04 07 00 02 07 01 FC 04 07 01 FD 00 01 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 4E 07 01 CD 03 51 07 01 CD 03 43 07 01 CD 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  43     85     88     92     Ljava/lang/RuntimeException;
        //  79     113    116    120    Ljava/lang/RuntimeException;
        //  92     121    124    128    Ljava/lang/RuntimeException;
        //  132    144    147    151    Ljava/lang/RuntimeException;
        //  138    166    169    173    Ljava/lang/RuntimeException;
        //  151    174    177    181    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0092:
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
    
    public void Vulcan_nC(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          130759678983022
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          45941101514024
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          33389005756976
        //    37: lxor           
        //    38: lstore          8
        //    40: dup2           
        //    41: ldc2_w          81622030905067
        //    44: lxor           
        //    45: lstore          10
        //    47: dup2           
        //    48: ldc2_w          44184822478552
        //    51: lxor           
        //    52: lstore          12
        //    54: dup2           
        //    55: ldc2_w          18927911543356
        //    58: lxor           
        //    59: lstore          14
        //    61: dup2           
        //    62: ldc2_w          692406844478
        //    65: lxor           
        //    66: lstore          16
        //    68: pop2           
        //    69: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    72: aload_0        
        //    73: dup            
        //    74: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zk:I
        //    77: iconst_1       
        //    78: iadd           
        //    79: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zk:I
        //    82: astore          18
        //    84: aload_0        
        //    85: dup            
        //    86: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zt:I
        //    89: iconst_1       
        //    90: iadd           
        //    91: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zt:I
        //    94: aload_0        
        //    95: aload           18
        //    97: ifnull          149
        //   100: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jX:Z
        //   103: ifeq            141
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: aload_0        
        //   114: dup            
        //   115: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //   118: iconst_1       
        //   119: iadd           
        //   120: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //   123: lload_2        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: iflt            153
        //   129: aload           18
        //   131: ifnonnull       153
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_0        
        //   142: goto            149
        //   145: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: iconst_0       
        //   150: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //   153: aload_0        
        //   154: aload           18
        //   156: ifnull          208
        //   159: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cv:Z
        //   162: ifeq            200
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: aload_0        
        //   173: dup            
        //   174: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:I
        //   177: iconst_1       
        //   178: iadd           
        //   179: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:I
        //   182: aload           18
        //   184: lload_2        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            222
        //   190: ifnonnull       212
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: iconst_0       
        //   209: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:I
        //   212: lload_2        
        //   213: lconst_0       
        //   214: lcmp           
        //   215: ifle            344
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   225: ifeq            344
        //   228: aload_0        
        //   229: aload_0        
        //   230: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   233: lload_2        
        //   234: lconst_0       
        //   235: lcmp           
        //   236: ifle            272
        //   239: aload           18
        //   241: ifnull          272
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: ifnull          329
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   275: aload           18
        //   277: lload_2        
        //   278: lconst_0       
        //   279: lcmp           
        //   280: iflt            312
        //   283: ifnull          310
        //   286: ifeq            329
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: aload_0        
        //   297: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   300: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: aload           18
        //   312: ifnull          326
        //   315: ifne            329
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: iconst_1       
        //   326: goto            330
        //   329: iconst_0       
        //   330: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:Z
        //   333: lload_2        
        //   334: lconst_0       
        //   335: lcmp           
        //   336: iflt            449
        //   339: aload           18
        //   341: ifnonnull       449
        //   344: aload_0        
        //   345: aload_0        
        //   346: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   349: lload_2        
        //   350: lconst_0       
        //   351: lcmp           
        //   352: iflt            388
        //   355: aload           18
        //   357: ifnull          388
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: ifnull          445
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: aload_0        
        //   378: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   391: aload           18
        //   393: lload_2        
        //   394: lconst_0       
        //   395: lcmp           
        //   396: iflt            428
        //   399: ifnull          426
        //   402: ifeq            445
        //   405: goto            412
        //   408: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   411: athrow         
        //   412: aload_0        
        //   413: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   416: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: aload           18
        //   428: ifnull          442
        //   431: ifne            445
        //   434: goto            441
        //   437: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   440: athrow         
        //   441: iconst_1       
        //   442: goto            446
        //   445: iconst_0       
        //   446: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:Z
        //   449: aload_0        
        //   450: aload           18
        //   452: ifnull          504
        //   455: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:Z
        //   458: ifne            496
        //   461: goto            468
        //   464: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   467: athrow         
        //   468: aload_0        
        //   469: dup            
        //   470: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CX:I
        //   473: iconst_1       
        //   474: iadd           
        //   475: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CX:I
        //   478: lload_2        
        //   479: lconst_0       
        //   480: lcmp           
        //   481: ifle            508
        //   484: aload           18
        //   486: ifnonnull       508
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: aload_0        
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: iconst_0       
        //   505: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CX:I
        //   508: aload_0        
        //   509: aload           18
        //   511: ifnull          562
        //   514: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:F
        //   517: ldc_w           0.11
        //   520: fcmpl          
        //   521: ifle            554
        //   524: goto            531
        //   527: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: aload_0        
        //   532: iconst_0       
        //   533: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_n:I
        //   536: lload_2        
        //   537: lconst_0       
        //   538: lcmp           
        //   539: iflt            571
        //   542: aload           18
        //   544: ifnonnull       571
        //   547: goto            554
        //   550: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   553: athrow         
        //   554: aload_0        
        //   555: goto            562
        //   558: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   561: athrow         
        //   562: dup            
        //   563: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_n:I
        //   566: iconst_1       
        //   567: iadd           
        //   568: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_n:I
        //   571: aload_0        
        //   572: aload           18
        //   574: ifnull          1006
        //   577: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ze:Z
        //   580: ifne            998
        //   583: goto            590
        //   586: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   589: athrow         
        //   590: aload_0        
        //   591: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   594: aload           18
        //   596: lload_2        
        //   597: lconst_0       
        //   598: lcmp           
        //   599: iflt            676
        //   602: ifnull          674
        //   605: goto            612
        //   608: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   611: athrow         
        //   612: lload_2        
        //   613: lconst_0       
        //   614: lcmp           
        //   615: ifle            667
        //   618: ifnull          663
        //   621: goto            628
        //   624: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   627: athrow         
        //   628: aload_0        
        //   629: aload           18
        //   631: ifnull          1006
        //   634: goto            641
        //   637: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   640: athrow         
        //   641: lload_2        
        //   642: lconst_0       
        //   643: lcmp           
        //   644: ifle            999
        //   647: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   650: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   653: ifne            998
        //   656: goto            663
        //   659: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   662: athrow         
        //   663: aload_0        
        //   664: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z8:Lorg/bukkit/Material;
        //   667: goto            674
        //   670: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: aload           18
        //   676: lload_2        
        //   677: lconst_0       
        //   678: lcmp           
        //   679: iflt            743
        //   682: ifnull          741
        //   685: ifnull          730
        //   688: goto            695
        //   691: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   694: athrow         
        //   695: aload_0        
        //   696: aload           18
        //   698: ifnull          1006
        //   701: goto            708
        //   704: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   707: athrow         
        //   708: lload_2        
        //   709: lconst_0       
        //   710: lcmp           
        //   711: iflt            999
        //   714: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z8:Lorg/bukkit/Material;
        //   717: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   720: ifne            998
        //   723: goto            730
        //   726: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   729: athrow         
        //   730: aload_0        
        //   731: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C2:Lorg/bukkit/Material;
        //   734: goto            741
        //   737: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   740: athrow         
        //   741: aload           18
        //   743: lload_2        
        //   744: lconst_0       
        //   745: lcmp           
        //   746: iflt            810
        //   749: ifnull          808
        //   752: ifnull          797
        //   755: goto            762
        //   758: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   761: athrow         
        //   762: aload_0        
        //   763: aload           18
        //   765: ifnull          1006
        //   768: goto            775
        //   771: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   774: athrow         
        //   775: lload_2        
        //   776: lconst_0       
        //   777: lcmp           
        //   778: ifle            999
        //   781: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C2:Lorg/bukkit/Material;
        //   784: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   787: ifne            998
        //   790: goto            797
        //   793: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   796: athrow         
        //   797: aload_0        
        //   798: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   801: goto            808
        //   804: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   807: athrow         
        //   808: aload           18
        //   810: lload_2        
        //   811: lconst_0       
        //   812: lcmp           
        //   813: ifle            883
        //   816: ifnull          875
        //   819: ifnull          864
        //   822: goto            829
        //   825: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   828: athrow         
        //   829: aload_0        
        //   830: aload           18
        //   832: ifnull          1006
        //   835: goto            842
        //   838: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   841: athrow         
        //   842: lload_2        
        //   843: lconst_0       
        //   844: lcmp           
        //   845: iflt            999
        //   848: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   851: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   854: ifne            998
        //   857: goto            864
        //   860: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   863: athrow         
        //   864: aload_0        
        //   865: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //   868: goto            875
        //   871: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   874: athrow         
        //   875: lload_2        
        //   876: lconst_0       
        //   877: lcmp           
        //   878: ifle            960
        //   881: aload           18
        //   883: ifnull          960
        //   886: ifnull          937
        //   889: goto            896
        //   892: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   895: athrow         
        //   896: aload_0        
        //   897: lload_2        
        //   898: lconst_0       
        //   899: lcmp           
        //   900: ifle            1006
        //   903: aload           18
        //   905: ifnull          1006
        //   908: goto            915
        //   911: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   914: athrow         
        //   915: lload_2        
        //   916: lconst_0       
        //   917: lcmp           
        //   918: iflt            999
        //   921: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //   924: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   927: ifne            998
        //   930: goto            937
        //   933: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   936: athrow         
        //   937: aload_0        
        //   938: aload           18
        //   940: ifnull          1029
        //   943: goto            950
        //   946: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   949: athrow         
        //   950: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CO:Lorg/bukkit/Material;
        //   953: goto            960
        //   956: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   959: athrow         
        //   960: ifnull          1021
        //   963: aload_0        
        //   964: aload           18
        //   966: ifnull          1029
        //   969: goto            976
        //   972: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   975: athrow         
        //   976: lload_2        
        //   977: lconst_0       
        //   978: lcmp           
        //   979: ifle            1022
        //   982: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CO:Lorg/bukkit/Material;
        //   985: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_j2:(Lorg/bukkit/Material;)Z
        //   988: ifeq            1021
        //   991: goto            998
        //   994: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   997: athrow         
        //   998: aload_0        
        //   999: goto            1006
        //  1002: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1005: athrow         
        //  1006: iconst_0       
        //  1007: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cu:I
        //  1010: lload_2        
        //  1011: lconst_0       
        //  1012: lcmp           
        //  1013: iflt            1054
        //  1016: aload           18
        //  1018: ifnonnull       1038
        //  1021: aload_0        
        //  1022: goto            1029
        //  1025: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1028: athrow         
        //  1029: dup            
        //  1030: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cu:I
        //  1033: iconst_1       
        //  1034: iadd           
        //  1035: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cu:I
        //  1038: aload_0        
        //  1039: dup            
        //  1040: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jy:I
        //  1043: iconst_1       
        //  1044: iadd           
        //  1045: lload_2        
        //  1046: lconst_0       
        //  1047: lcmp           
        //  1048: ifle            1110
        //  1051: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jy:I
        //  1054: aload_0        
        //  1055: aload           18
        //  1057: ifnull          1104
        //  1060: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zX:Z
        //  1063: ifeq            1096
        //  1066: goto            1073
        //  1069: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1072: athrow         
        //  1073: aload_0        
        //  1074: iconst_0       
        //  1075: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jv:I
        //  1078: lload_2        
        //  1079: lconst_0       
        //  1080: lcmp           
        //  1081: ifle            1113
        //  1084: aload           18
        //  1086: ifnonnull       1113
        //  1089: goto            1096
        //  1092: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1095: athrow         
        //  1096: aload_0        
        //  1097: goto            1104
        //  1100: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1103: athrow         
        //  1104: dup            
        //  1105: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jv:I
        //  1108: iconst_1       
        //  1109: iadd           
        //  1110: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jv:I
        //  1113: aload_0        
        //  1114: aload           18
        //  1116: ifnull          1163
        //  1119: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jG:Z
        //  1122: ifeq            1155
        //  1125: goto            1132
        //  1128: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1131: athrow         
        //  1132: aload_0        
        //  1133: iconst_0       
        //  1134: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EB:I
        //  1137: lload_2        
        //  1138: lconst_0       
        //  1139: lcmp           
        //  1140: ifle            1172
        //  1143: aload           18
        //  1145: ifnonnull       1172
        //  1148: goto            1155
        //  1151: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1154: athrow         
        //  1155: aload_0        
        //  1156: goto            1163
        //  1159: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1162: athrow         
        //  1163: dup            
        //  1164: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EB:I
        //  1167: iconst_1       
        //  1168: iadd           
        //  1169: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EB:I
        //  1172: aload_0        
        //  1173: aload           18
        //  1175: ifnull          1222
        //  1178: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  1181: ifeq            1214
        //  1184: goto            1191
        //  1187: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1190: athrow         
        //  1191: aload_0        
        //  1192: iconst_0       
        //  1193: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CA:I
        //  1196: lload_2        
        //  1197: lconst_0       
        //  1198: lcmp           
        //  1199: ifle            1231
        //  1202: aload           18
        //  1204: ifnonnull       1231
        //  1207: goto            1214
        //  1210: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1213: athrow         
        //  1214: aload_0        
        //  1215: goto            1222
        //  1218: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1221: athrow         
        //  1222: dup            
        //  1223: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CA:I
        //  1226: iconst_1       
        //  1227: iadd           
        //  1228: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CA:I
        //  1231: aload_0        
        //  1232: lload_2        
        //  1233: lconst_0       
        //  1234: lcmp           
        //  1235: ifle            1324
        //  1238: aload           18
        //  1240: ifnull          1324
        //  1243: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1246: iconst_0       
        //  1247: anewarray       Ljava/lang/Object;
        //  1250: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1253: iconst_0       
        //  1254: anewarray       Ljava/lang/Object;
        //  1257: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  1260: ifne            1316
        //  1263: goto            1270
        //  1266: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1269: athrow         
        //  1270: aload_0        
        //  1271: aload           18
        //  1273: ifnull          1347
        //  1276: goto            1283
        //  1279: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1282: athrow         
        //  1283: lload_2        
        //  1284: lconst_0       
        //  1285: lcmp           
        //  1286: ifle            1340
        //  1289: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1292: iconst_0       
        //  1293: anewarray       Ljava/lang/Object;
        //  1296: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1299: iconst_0       
        //  1300: anewarray       Ljava/lang/Object;
        //  1303: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  1306: ifeq            1339
        //  1309: goto            1316
        //  1312: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1315: athrow         
        //  1316: aload_0        
        //  1317: goto            1324
        //  1320: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1323: athrow         
        //  1324: iconst_0       
        //  1325: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zK:I
        //  1328: aload           18
        //  1330: lload_2        
        //  1331: lconst_0       
        //  1332: lcmp           
        //  1333: ifle            1360
        //  1336: ifnonnull       1356
        //  1339: aload_0        
        //  1340: goto            1347
        //  1343: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1346: athrow         
        //  1347: dup            
        //  1348: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zK:I
        //  1351: iconst_1       
        //  1352: iadd           
        //  1353: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zK:I
        //  1356: iconst_0       
        //  1357: anewarray       Ljava/lang/Object;
        //  1360: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_L:([Ljava/lang/Object;)Z
        //  1363: ifeq            1436
        //  1366: aload_0        
        //  1367: aload           18
        //  1369: ifnull          1444
        //  1372: goto            1379
        //  1375: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1378: athrow         
        //  1379: lload_2        
        //  1380: lconst_0       
        //  1381: lcmp           
        //  1382: iflt            1437
        //  1385: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1388: iconst_0       
        //  1389: anewarray       Ljava/lang/Object;
        //  1392: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1395: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //  1400: getstatic       org/bukkit/GameMode.SPECTATOR:Lorg/bukkit/GameMode;
        //  1403: if_acmpne       1436
        //  1406: goto            1413
        //  1409: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1412: athrow         
        //  1413: aload_0        
        //  1414: iconst_0       
        //  1415: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zc:I
        //  1418: lload_2        
        //  1419: lconst_0       
        //  1420: lcmp           
        //  1421: iflt            1453
        //  1424: aload           18
        //  1426: ifnonnull       1453
        //  1429: goto            1436
        //  1432: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1435: athrow         
        //  1436: aload_0        
        //  1437: goto            1444
        //  1440: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1443: athrow         
        //  1444: dup            
        //  1445: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zc:I
        //  1448: iconst_1       
        //  1449: iadd           
        //  1450: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zc:I
        //  1453: aload_0        
        //  1454: aload           18
        //  1456: ifnull          1503
        //  1459: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:Z
        //  1462: ifeq            1495
        //  1465: goto            1472
        //  1468: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1471: athrow         
        //  1472: aload_0        
        //  1473: iconst_0       
        //  1474: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ci:I
        //  1477: lload_2        
        //  1478: lconst_0       
        //  1479: lcmp           
        //  1480: ifle            1512
        //  1483: aload           18
        //  1485: ifnonnull       1512
        //  1488: goto            1495
        //  1491: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1494: athrow         
        //  1495: aload_0        
        //  1496: goto            1503
        //  1499: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1502: athrow         
        //  1503: dup            
        //  1504: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ci:I
        //  1507: iconst_1       
        //  1508: iadd           
        //  1509: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ci:I
        //  1512: aload_0        
        //  1513: aload           18
        //  1515: ifnull          1562
        //  1518: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jC:Z
        //  1521: ifeq            1554
        //  1524: goto            1531
        //  1527: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1530: athrow         
        //  1531: aload_0        
        //  1532: iconst_0       
        //  1533: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j4:I
        //  1536: lload_2        
        //  1537: lconst_0       
        //  1538: lcmp           
        //  1539: ifle            1571
        //  1542: aload           18
        //  1544: ifnonnull       1571
        //  1547: goto            1554
        //  1550: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1553: athrow         
        //  1554: aload_0        
        //  1555: goto            1562
        //  1558: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1561: athrow         
        //  1562: dup            
        //  1563: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j4:I
        //  1566: iconst_1       
        //  1567: iadd           
        //  1568: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j4:I
        //  1571: aload_0        
        //  1572: aload           18
        //  1574: ifnull          1621
        //  1577: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CS:Z
        //  1580: ifeq            1613
        //  1583: goto            1590
        //  1586: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1589: athrow         
        //  1590: aload_0        
        //  1591: iconst_0       
        //  1592: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zF:I
        //  1595: lload_2        
        //  1596: lconst_0       
        //  1597: lcmp           
        //  1598: iflt            1630
        //  1601: aload           18
        //  1603: ifnonnull       1630
        //  1606: goto            1613
        //  1609: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1612: athrow         
        //  1613: aload_0        
        //  1614: goto            1621
        //  1617: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1620: athrow         
        //  1621: dup            
        //  1622: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zF:I
        //  1625: iconst_1       
        //  1626: iadd           
        //  1627: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zF:I
        //  1630: aload_0        
        //  1631: aload           18
        //  1633: ifnull          1680
        //  1636: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zS:Z
        //  1639: ifeq            1672
        //  1642: goto            1649
        //  1645: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1648: athrow         
        //  1649: aload_0        
        //  1650: iconst_0       
        //  1651: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zd:I
        //  1654: lload_2        
        //  1655: lconst_0       
        //  1656: lcmp           
        //  1657: iflt            1689
        //  1660: aload           18
        //  1662: ifnonnull       1689
        //  1665: goto            1672
        //  1668: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1671: athrow         
        //  1672: aload_0        
        //  1673: goto            1680
        //  1676: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1679: athrow         
        //  1680: dup            
        //  1681: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zd:I
        //  1684: iconst_1       
        //  1685: iadd           
        //  1686: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zd:I
        //  1689: aload_0        
        //  1690: aload           18
        //  1692: ifnull          1739
        //  1695: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_g:Z
        //  1698: ifeq            1731
        //  1701: goto            1708
        //  1704: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1707: athrow         
        //  1708: aload_0        
        //  1709: iconst_0       
        //  1710: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EQ:I
        //  1713: lload_2        
        //  1714: lconst_0       
        //  1715: lcmp           
        //  1716: iflt            1748
        //  1719: aload           18
        //  1721: ifnonnull       1748
        //  1724: goto            1731
        //  1727: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1730: athrow         
        //  1731: aload_0        
        //  1732: goto            1739
        //  1735: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1738: athrow         
        //  1739: dup            
        //  1740: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EQ:I
        //  1743: iconst_1       
        //  1744: iadd           
        //  1745: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EQ:I
        //  1748: aload_0        
        //  1749: lload_2        
        //  1750: lconst_0       
        //  1751: lcmp           
        //  1752: iflt            1841
        //  1755: aload           18
        //  1757: ifnull          1841
        //  1760: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1763: iconst_0       
        //  1764: anewarray       Ljava/lang/Object;
        //  1767: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1770: iconst_0       
        //  1771: anewarray       Ljava/lang/Object;
        //  1774: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Z
        //  1777: ifne            1833
        //  1780: goto            1787
        //  1783: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1786: athrow         
        //  1787: aload_0        
        //  1788: aload           18
        //  1790: ifnull          1864
        //  1793: goto            1800
        //  1796: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1799: athrow         
        //  1800: lload_2        
        //  1801: lconst_0       
        //  1802: lcmp           
        //  1803: iflt            1857
        //  1806: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1809: iconst_0       
        //  1810: anewarray       Ljava/lang/Object;
        //  1813: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1816: iconst_0       
        //  1817: anewarray       Ljava/lang/Object;
        //  1820: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)Z
        //  1823: ifeq            1856
        //  1826: goto            1833
        //  1829: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1832: athrow         
        //  1833: aload_0        
        //  1834: goto            1841
        //  1837: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1840: athrow         
        //  1841: iconst_0       
        //  1842: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cj:I
        //  1845: lload_2        
        //  1846: lconst_0       
        //  1847: lcmp           
        //  1848: ifle            1873
        //  1851: aload           18
        //  1853: ifnonnull       1873
        //  1856: aload_0        
        //  1857: goto            1864
        //  1860: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1863: athrow         
        //  1864: dup            
        //  1865: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cj:I
        //  1868: iconst_1       
        //  1869: iadd           
        //  1870: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cj:I
        //  1873: aload_0        
        //  1874: aload           18
        //  1876: ifnull          1923
        //  1879: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EO:Z
        //  1882: ifeq            1915
        //  1885: goto            1892
        //  1888: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1891: athrow         
        //  1892: aload_0        
        //  1893: iconst_0       
        //  1894: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zo:I
        //  1897: lload_2        
        //  1898: lconst_0       
        //  1899: lcmp           
        //  1900: ifle            1932
        //  1903: aload           18
        //  1905: ifnonnull       1932
        //  1908: goto            1915
        //  1911: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1914: athrow         
        //  1915: aload_0        
        //  1916: goto            1923
        //  1919: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1922: athrow         
        //  1923: dup            
        //  1924: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zo:I
        //  1927: iconst_1       
        //  1928: iadd           
        //  1929: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zo:I
        //  1932: aload_0        
        //  1933: aload           18
        //  1935: ifnull          1982
        //  1938: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CB:Z
        //  1941: ifeq            1974
        //  1944: goto            1951
        //  1947: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1950: athrow         
        //  1951: aload_0        
        //  1952: iconst_0       
        //  1953: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z5:I
        //  1956: lload_2        
        //  1957: lconst_0       
        //  1958: lcmp           
        //  1959: iflt            1991
        //  1962: aload           18
        //  1964: ifnonnull       1991
        //  1967: goto            1974
        //  1970: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1973: athrow         
        //  1974: aload_0        
        //  1975: goto            1982
        //  1978: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1981: athrow         
        //  1982: dup            
        //  1983: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z5:I
        //  1986: iconst_1       
        //  1987: iadd           
        //  1988: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z5:I
        //  1991: aload_0        
        //  1992: aload           18
        //  1994: ifnull          2041
        //  1997: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zZ:Z
        //  2000: ifeq            2033
        //  2003: goto            2010
        //  2006: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2009: athrow         
        //  2010: aload_0        
        //  2011: iconst_0       
        //  2012: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cs:I
        //  2015: lload_2        
        //  2016: lconst_0       
        //  2017: lcmp           
        //  2018: iflt            2050
        //  2021: aload           18
        //  2023: ifnonnull       2050
        //  2026: goto            2033
        //  2029: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2032: athrow         
        //  2033: aload_0        
        //  2034: goto            2041
        //  2037: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2040: athrow         
        //  2041: dup            
        //  2042: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cs:I
        //  2045: iconst_1       
        //  2046: iadd           
        //  2047: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cs:I
        //  2050: aload_0        
        //  2051: aload           18
        //  2053: ifnull          2100
        //  2056: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jF:Z
        //  2059: ifeq            2092
        //  2062: goto            2069
        //  2065: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2068: athrow         
        //  2069: aload_0        
        //  2070: iconst_0       
        //  2071: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:I
        //  2074: lload_2        
        //  2075: lconst_0       
        //  2076: lcmp           
        //  2077: ifle            2109
        //  2080: aload           18
        //  2082: ifnonnull       2109
        //  2085: goto            2092
        //  2088: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2091: athrow         
        //  2092: aload_0        
        //  2093: goto            2100
        //  2096: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2099: athrow         
        //  2100: dup            
        //  2101: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:I
        //  2104: iconst_1       
        //  2105: iadd           
        //  2106: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:I
        //  2109: aload_0        
        //  2110: aload           18
        //  2112: ifnull          2159
        //  2115: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CY:Z
        //  2118: ifeq            2151
        //  2121: goto            2128
        //  2124: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2127: athrow         
        //  2128: aload_0        
        //  2129: iconst_0       
        //  2130: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jU:I
        //  2133: lload_2        
        //  2134: lconst_0       
        //  2135: lcmp           
        //  2136: ifle            2168
        //  2139: aload           18
        //  2141: ifnonnull       2168
        //  2144: goto            2151
        //  2147: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2150: athrow         
        //  2151: aload_0        
        //  2152: goto            2159
        //  2155: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2158: athrow         
        //  2159: dup            
        //  2160: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jU:I
        //  2163: iconst_1       
        //  2164: iadd           
        //  2165: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jU:I
        //  2168: aload_0        
        //  2169: aload           18
        //  2171: ifnull          2218
        //  2174: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z_:Z
        //  2177: ifeq            2210
        //  2180: goto            2187
        //  2183: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2186: athrow         
        //  2187: aload_0        
        //  2188: iconst_0       
        //  2189: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z6:I
        //  2192: lload_2        
        //  2193: lconst_0       
        //  2194: lcmp           
        //  2195: ifle            2227
        //  2198: aload           18
        //  2200: ifnonnull       2227
        //  2203: goto            2210
        //  2206: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2209: athrow         
        //  2210: aload_0        
        //  2211: goto            2218
        //  2214: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2217: athrow         
        //  2218: dup            
        //  2219: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z6:I
        //  2222: iconst_1       
        //  2223: iadd           
        //  2224: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z6:I
        //  2227: aload_0        
        //  2228: aload           18
        //  2230: ifnull          2277
        //  2233: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jV:Z
        //  2236: ifeq            2269
        //  2239: goto            2246
        //  2242: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2245: athrow         
        //  2246: aload_0        
        //  2247: iconst_0       
        //  2248: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zv:I
        //  2251: lload_2        
        //  2252: lconst_0       
        //  2253: lcmp           
        //  2254: ifle            2286
        //  2257: aload           18
        //  2259: ifnonnull       2286
        //  2262: goto            2269
        //  2265: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2268: athrow         
        //  2269: aload_0        
        //  2270: goto            2277
        //  2273: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2276: athrow         
        //  2277: dup            
        //  2278: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zv:I
        //  2281: iconst_1       
        //  2282: iadd           
        //  2283: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zv:I
        //  2286: aload_0        
        //  2287: aload           18
        //  2289: ifnull          2336
        //  2292: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jA:Z
        //  2295: ifeq            2328
        //  2298: goto            2305
        //  2301: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2304: athrow         
        //  2305: aload_0        
        //  2306: iconst_0       
        //  2307: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_je:I
        //  2310: lload_2        
        //  2311: lconst_0       
        //  2312: lcmp           
        //  2313: ifle            2345
        //  2316: aload           18
        //  2318: ifnonnull       2345
        //  2321: goto            2328
        //  2324: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2327: athrow         
        //  2328: aload_0        
        //  2329: goto            2336
        //  2332: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2335: athrow         
        //  2336: dup            
        //  2337: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_je:I
        //  2340: iconst_1       
        //  2341: iadd           
        //  2342: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_je:I
        //  2345: aload_0        
        //  2346: lload_2        
        //  2347: lconst_0       
        //  2348: lcmp           
        //  2349: ifle            2410
        //  2352: aload           18
        //  2354: ifnull          2410
        //  2357: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cx:Z
        //  2360: ifne            2402
        //  2363: goto            2370
        //  2366: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2369: athrow         
        //  2370: aload_0        
        //  2371: aload           18
        //  2373: ifnull          2433
        //  2376: goto            2383
        //  2379: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2382: athrow         
        //  2383: lload_2        
        //  2384: lconst_0       
        //  2385: lcmp           
        //  2386: ifle            2426
        //  2389: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_E4:Z
        //  2392: ifeq            2425
        //  2395: goto            2402
        //  2398: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2401: athrow         
        //  2402: aload_0        
        //  2403: goto            2410
        //  2406: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2409: athrow         
        //  2410: iconst_0       
        //  2411: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EK:I
        //  2414: lload_2        
        //  2415: lconst_0       
        //  2416: lcmp           
        //  2417: iflt            2442
        //  2420: aload           18
        //  2422: ifnonnull       2442
        //  2425: aload_0        
        //  2426: goto            2433
        //  2429: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2432: athrow         
        //  2433: dup            
        //  2434: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EK:I
        //  2437: iconst_1       
        //  2438: iadd           
        //  2439: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EK:I
        //  2442: aload_0        
        //  2443: aload           18
        //  2445: ifnull          2492
        //  2448: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_v:Z
        //  2451: ifeq            2484
        //  2454: goto            2461
        //  2457: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2460: athrow         
        //  2461: aload_0        
        //  2462: iconst_0       
        //  2463: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jH:I
        //  2466: lload_2        
        //  2467: lconst_0       
        //  2468: lcmp           
        //  2469: ifle            2501
        //  2472: aload           18
        //  2474: ifnonnull       2501
        //  2477: goto            2484
        //  2480: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2483: athrow         
        //  2484: aload_0        
        //  2485: goto            2492
        //  2488: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2491: athrow         
        //  2492: dup            
        //  2493: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jH:I
        //  2496: iconst_1       
        //  2497: iadd           
        //  2498: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jH:I
        //  2501: aload_0        
        //  2502: aload           18
        //  2504: ifnull          2630
        //  2507: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zR:Z
        //  2510: ifne            2622
        //  2513: goto            2520
        //  2516: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2519: athrow         
        //  2520: aload_0        
        //  2521: aload           18
        //  2523: ifnull          2630
        //  2526: goto            2533
        //  2529: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2532: athrow         
        //  2533: lload_2        
        //  2534: lconst_0       
        //  2535: lcmp           
        //  2536: iflt            2623
        //  2539: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:Z
        //  2542: ifne            2622
        //  2545: goto            2552
        //  2548: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2551: athrow         
        //  2552: aload_0        
        //  2553: lload_2        
        //  2554: lconst_0       
        //  2555: lcmp           
        //  2556: iflt            2630
        //  2559: aload           18
        //  2561: ifnull          2630
        //  2564: goto            2571
        //  2567: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2570: athrow         
        //  2571: lload_2        
        //  2572: lconst_0       
        //  2573: lcmp           
        //  2574: iflt            2623
        //  2577: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j_:Z
        //  2580: ifne            2622
        //  2583: goto            2590
        //  2586: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2589: athrow         
        //  2590: aload_0        
        //  2591: aload           18
        //  2593: ifnull          2653
        //  2596: goto            2603
        //  2599: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2602: athrow         
        //  2603: lload_2        
        //  2604: lconst_0       
        //  2605: lcmp           
        //  2606: ifle            2646
        //  2609: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zr:Z
        //  2612: ifeq            2645
        //  2615: goto            2622
        //  2618: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2621: athrow         
        //  2622: aload_0        
        //  2623: goto            2630
        //  2626: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2629: athrow         
        //  2630: iconst_0       
        //  2631: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jB:I
        //  2634: lload_2        
        //  2635: lconst_0       
        //  2636: lcmp           
        //  2637: iflt            2662
        //  2640: aload           18
        //  2642: ifnonnull       2662
        //  2645: aload_0        
        //  2646: goto            2653
        //  2649: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2652: athrow         
        //  2653: dup            
        //  2654: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jB:I
        //  2657: iconst_1       
        //  2658: iadd           
        //  2659: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jB:I
        //  2662: aload_0        
        //  2663: aload           18
        //  2665: ifnull          2717
        //  2668: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ce:Z
        //  2671: ifeq            2709
        //  2674: goto            2681
        //  2677: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2680: athrow         
        //  2681: aload_0        
        //  2682: dup            
        //  2683: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:I
        //  2686: iconst_1       
        //  2687: iadd           
        //  2688: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:I
        //  2691: lload_2        
        //  2692: lconst_0       
        //  2693: lcmp           
        //  2694: ifle            2721
        //  2697: aload           18
        //  2699: ifnonnull       2721
        //  2702: goto            2709
        //  2705: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2708: athrow         
        //  2709: aload_0        
        //  2710: goto            2717
        //  2713: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2716: athrow         
        //  2717: iconst_0       
        //  2718: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:I
        //  2721: aload_0        
        //  2722: aload           18
        //  2724: ifnull          2771
        //  2727: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ck:Z
        //  2730: ifeq            2763
        //  2733: goto            2740
        //  2736: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2739: athrow         
        //  2740: aload_0        
        //  2741: iconst_0       
        //  2742: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jx:I
        //  2745: lload_2        
        //  2746: lconst_0       
        //  2747: lcmp           
        //  2748: ifle            2780
        //  2751: aload           18
        //  2753: ifnonnull       2780
        //  2756: goto            2763
        //  2759: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2762: athrow         
        //  2763: aload_0        
        //  2764: goto            2771
        //  2767: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2770: athrow         
        //  2771: dup            
        //  2772: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jx:I
        //  2775: iconst_1       
        //  2776: iadd           
        //  2777: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jx:I
        //  2780: aload_0        
        //  2781: aload           18
        //  2783: ifnull          2897
        //  2786: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //  2789: ifnull          2889
        //  2792: goto            2799
        //  2795: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2798: athrow         
        //  2799: aload_0        
        //  2800: aload           18
        //  2802: ifnull          2897
        //  2805: goto            2812
        //  2808: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2811: athrow         
        //  2812: lload_2        
        //  2813: lconst_0       
        //  2814: lcmp           
        //  2815: iflt            2890
        //  2818: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //  2821: lload           10
        //  2823: dup2_x1        
        //  2824: pop2           
        //  2825: invokedynamic   BootstrapMethod #2, test:()Ljava/util/function/Predicate;
        //  2830: iconst_3       
        //  2831: anewarray       Ljava/lang/Object;
        //  2834: dup_x1         
        //  2835: swap           
        //  2836: iconst_2       
        //  2837: swap           
        //  2838: aastore        
        //  2839: dup_x1         
        //  2840: swap           
        //  2841: iconst_1       
        //  2842: swap           
        //  2843: aastore        
        //  2844: dup_x2         
        //  2845: dup_x2         
        //  2846: pop            
        //  2847: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2850: iconst_0       
        //  2851: swap           
        //  2852: aastore        
        //  2853: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_v:([Ljava/lang/Object;)Z
        //  2856: ifeq            2889
        //  2859: goto            2866
        //  2862: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2865: athrow         
        //  2866: aload_0        
        //  2867: iconst_0       
        //  2868: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ja:I
        //  2871: lload_2        
        //  2872: lconst_0       
        //  2873: lcmp           
        //  2874: iflt            2906
        //  2877: aload           18
        //  2879: ifnonnull       2906
        //  2882: goto            2889
        //  2885: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2888: athrow         
        //  2889: aload_0        
        //  2890: goto            2897
        //  2893: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2896: athrow         
        //  2897: dup            
        //  2898: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ja:I
        //  2901: iconst_1       
        //  2902: iadd           
        //  2903: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ja:I
        //  2906: aload_0        
        //  2907: aload           18
        //  2909: ifnull          3023
        //  2912: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //  2915: ifnull          3015
        //  2918: goto            2925
        //  2921: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2924: athrow         
        //  2925: aload_0        
        //  2926: aload           18
        //  2928: ifnull          3023
        //  2931: goto            2938
        //  2934: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2937: athrow         
        //  2938: lload_2        
        //  2939: lconst_0       
        //  2940: lcmp           
        //  2941: iflt            3016
        //  2944: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //  2947: lload           10
        //  2949: dup2_x1        
        //  2950: pop2           
        //  2951: invokedynamic   BootstrapMethod #3, test:()Ljava/util/function/Predicate;
        //  2956: iconst_3       
        //  2957: anewarray       Ljava/lang/Object;
        //  2960: dup_x1         
        //  2961: swap           
        //  2962: iconst_2       
        //  2963: swap           
        //  2964: aastore        
        //  2965: dup_x1         
        //  2966: swap           
        //  2967: iconst_1       
        //  2968: swap           
        //  2969: aastore        
        //  2970: dup_x2         
        //  2971: dup_x2         
        //  2972: pop            
        //  2973: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2976: iconst_0       
        //  2977: swap           
        //  2978: aastore        
        //  2979: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_v:([Ljava/lang/Object;)Z
        //  2982: ifeq            3015
        //  2985: goto            2992
        //  2988: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2991: athrow         
        //  2992: aload_0        
        //  2993: iconst_0       
        //  2994: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CG:I
        //  2997: lload_2        
        //  2998: lconst_0       
        //  2999: lcmp           
        //  3000: ifle            3032
        //  3003: aload           18
        //  3005: ifnonnull       3032
        //  3008: goto            3015
        //  3011: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3014: athrow         
        //  3015: aload_0        
        //  3016: goto            3023
        //  3019: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3022: athrow         
        //  3023: dup            
        //  3024: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CG:I
        //  3027: iconst_1       
        //  3028: iadd           
        //  3029: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CG:I
        //  3032: aload_0        
        //  3033: aload           18
        //  3035: ifnull          3149
        //  3038: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //  3041: ifnull          3141
        //  3044: goto            3051
        //  3047: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3050: athrow         
        //  3051: aload_0        
        //  3052: aload           18
        //  3054: ifnull          3149
        //  3057: goto            3064
        //  3060: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3063: athrow         
        //  3064: lload_2        
        //  3065: lconst_0       
        //  3066: lcmp           
        //  3067: ifle            3142
        //  3070: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:Ljava/util/List;
        //  3073: lload           10
        //  3075: dup2_x1        
        //  3076: pop2           
        //  3077: invokedynamic   BootstrapMethod #4, test:()Ljava/util/function/Predicate;
        //  3082: iconst_3       
        //  3083: anewarray       Ljava/lang/Object;
        //  3086: dup_x1         
        //  3087: swap           
        //  3088: iconst_2       
        //  3089: swap           
        //  3090: aastore        
        //  3091: dup_x1         
        //  3092: swap           
        //  3093: iconst_1       
        //  3094: swap           
        //  3095: aastore        
        //  3096: dup_x2         
        //  3097: dup_x2         
        //  3098: pop            
        //  3099: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3102: iconst_0       
        //  3103: swap           
        //  3104: aastore        
        //  3105: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_v:([Ljava/lang/Object;)Z
        //  3108: ifeq            3141
        //  3111: goto            3118
        //  3114: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3117: athrow         
        //  3118: aload_0        
        //  3119: iconst_0       
        //  3120: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zM:I
        //  3123: lload_2        
        //  3124: lconst_0       
        //  3125: lcmp           
        //  3126: iflt            3158
        //  3129: aload           18
        //  3131: ifnonnull       3158
        //  3134: goto            3141
        //  3137: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3140: athrow         
        //  3141: aload_0        
        //  3142: goto            3149
        //  3145: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3148: athrow         
        //  3149: dup            
        //  3150: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zM:I
        //  3153: iconst_1       
        //  3154: iadd           
        //  3155: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zM:I
        //  3158: aload_0        
        //  3159: aload_0        
        //  3160: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //  3163: lload_2        
        //  3164: lconst_0       
        //  3165: lcmp           
        //  3166: iflt            3195
        //  3169: aload           18
        //  3171: ifnull          3195
        //  3174: ifnull          3249
        //  3177: goto            3184
        //  3180: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3183: athrow         
        //  3184: aload_0        
        //  3185: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //  3188: goto            3195
        //  3191: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3194: athrow         
        //  3195: invokedynamic   BootstrapMethod #5, test:()Ljava/util/function/Predicate;
        //  3200: lload           8
        //  3202: dup2_x2        
        //  3203: pop2           
        //  3204: iconst_3       
        //  3205: anewarray       Ljava/lang/Object;
        //  3208: dup_x1         
        //  3209: swap           
        //  3210: iconst_2       
        //  3211: swap           
        //  3212: aastore        
        //  3213: dup_x1         
        //  3214: swap           
        //  3215: iconst_1       
        //  3216: swap           
        //  3217: aastore        
        //  3218: dup_x2         
        //  3219: dup_x2         
        //  3220: pop            
        //  3221: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3224: iconst_0       
        //  3225: swap           
        //  3226: aastore        
        //  3227: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //  3230: aload           18
        //  3232: ifnull          3246
        //  3235: ifeq            3249
        //  3238: goto            3245
        //  3241: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3244: athrow         
        //  3245: iconst_1       
        //  3246: goto            3250
        //  3249: iconst_0       
        //  3250: lload_2        
        //  3251: lconst_0       
        //  3252: lcmp           
        //  3253: iflt            3315
        //  3256: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ET:Z
        //  3259: aload_0        
        //  3260: aload           18
        //  3262: ifnull          3314
        //  3265: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ET:Z
        //  3268: ifeq            3306
        //  3271: goto            3278
        //  3274: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3277: athrow         
        //  3278: aload_0        
        //  3279: dup            
        //  3280: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_a:I
        //  3283: iconst_1       
        //  3284: iadd           
        //  3285: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_a:I
        //  3288: lload_2        
        //  3289: lconst_0       
        //  3290: lcmp           
        //  3291: iflt            3318
        //  3294: aload           18
        //  3296: ifnonnull       3318
        //  3299: goto            3306
        //  3302: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3305: athrow         
        //  3306: aload_0        
        //  3307: goto            3314
        //  3310: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3313: athrow         
        //  3314: iconst_0       
        //  3315: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_a:I
        //  3318: aload_0        
        //  3319: lload_2        
        //  3320: lconst_0       
        //  3321: lcmp           
        //  3322: ifle            3407
        //  3325: aload           18
        //  3327: ifnull          3407
        //  3330: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3333: iconst_0       
        //  3334: anewarray       Ljava/lang/Object;
        //  3337: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3340: invokeinterface org/bukkit/entity/Player.isInsideVehicle:()Z
        //  3345: ifne            3399
        //  3348: goto            3355
        //  3351: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3354: athrow         
        //  3355: aload_0        
        //  3356: aload           18
        //  3358: ifnull          3430
        //  3361: goto            3368
        //  3364: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3367: athrow         
        //  3368: lload_2        
        //  3369: lconst_0       
        //  3370: lcmp           
        //  3371: ifle            3423
        //  3374: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3377: iconst_0       
        //  3378: anewarray       Ljava/lang/Object;
        //  3381: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3384: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  3389: ifnull          3422
        //  3392: goto            3399
        //  3395: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3398: athrow         
        //  3399: aload_0        
        //  3400: goto            3407
        //  3403: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3406: athrow         
        //  3407: iconst_0       
        //  3408: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z3:I
        //  3411: lload_2        
        //  3412: lconst_0       
        //  3413: lcmp           
        //  3414: ifle            3449
        //  3417: aload           18
        //  3419: ifnonnull       3439
        //  3422: aload_0        
        //  3423: goto            3430
        //  3426: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3429: athrow         
        //  3430: dup            
        //  3431: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z3:I
        //  3434: iconst_1       
        //  3435: iadd           
        //  3436: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z3:I
        //  3439: aload_0        
        //  3440: dup            
        //  3441: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CM:I
        //  3444: iconst_1       
        //  3445: iadd           
        //  3446: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CM:I
        //  3449: aload_0        
        //  3450: lload_2        
        //  3451: lconst_0       
        //  3452: lcmp           
        //  3453: iflt            3526
        //  3456: aload           18
        //  3458: ifnull          3526
        //  3461: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3464: iconst_0       
        //  3465: anewarray       Ljava/lang/Object;
        //  3468: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3471: invokeinterface org/bukkit/entity/Player.getAllowFlight:()Z
        //  3476: ifne            3518
        //  3479: goto            3486
        //  3482: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3485: athrow         
        //  3486: aload_0        
        //  3487: aload           18
        //  3489: ifnull          3549
        //  3492: goto            3499
        //  3495: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3498: athrow         
        //  3499: lload_2        
        //  3500: lconst_0       
        //  3501: lcmp           
        //  3502: iflt            3542
        //  3505: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zH:Z
        //  3508: ifeq            3541
        //  3511: goto            3518
        //  3514: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3517: athrow         
        //  3518: aload_0        
        //  3519: goto            3526
        //  3522: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3525: athrow         
        //  3526: iconst_0       
        //  3527: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ea:I
        //  3530: aload           18
        //  3532: lload_2        
        //  3533: lconst_0       
        //  3534: lcmp           
        //  3535: ifle            3562
        //  3538: ifnonnull       3558
        //  3541: aload_0        
        //  3542: goto            3549
        //  3545: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3548: athrow         
        //  3549: dup            
        //  3550: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ea:I
        //  3553: iconst_1       
        //  3554: iadd           
        //  3555: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ea:I
        //  3558: iconst_0       
        //  3559: anewarray       Ljava/lang/Object;
        //  3562: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  3565: lload_2        
        //  3566: lconst_0       
        //  3567: lcmp           
        //  3568: ifle            3629
        //  3571: aload           18
        //  3573: ifnull          3629
        //  3576: ifeq            4968
        //  3579: goto            3586
        //  3582: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3585: athrow         
        //  3586: aload_0        
        //  3587: lload_2        
        //  3588: lconst_0       
        //  3589: lcmp           
        //  3590: iflt            3686
        //  3593: aload           18
        //  3595: ifnull          3686
        //  3598: goto            3605
        //  3601: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3604: athrow         
        //  3605: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3608: iconst_0       
        //  3609: anewarray       Ljava/lang/Object;
        //  3612: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3615: iconst_0       
        //  3616: anewarray       Ljava/lang/Object;
        //  3619: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_N:([Ljava/lang/Object;)Z
        //  3622: goto            3629
        //  3625: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3628: athrow         
        //  3629: ifne            3678
        //  3632: aload_0        
        //  3633: aload           18
        //  3635: ifnull          3709
        //  3638: goto            3645
        //  3641: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3644: athrow         
        //  3645: lload_2        
        //  3646: lconst_0       
        //  3647: lcmp           
        //  3648: iflt            3702
        //  3651: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3654: iconst_0       
        //  3655: anewarray       Ljava/lang/Object;
        //  3658: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3661: iconst_0       
        //  3662: anewarray       Ljava/lang/Object;
        //  3665: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_z:([Ljava/lang/Object;)Z
        //  3668: ifeq            3701
        //  3671: goto            3678
        //  3674: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3677: athrow         
        //  3678: aload_0        
        //  3679: goto            3686
        //  3682: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3685: athrow         
        //  3686: iconst_0       
        //  3687: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ji:I
        //  3690: lload_2        
        //  3691: lconst_0       
        //  3692: lcmp           
        //  3693: ifle            3718
        //  3696: aload           18
        //  3698: ifnonnull       3718
        //  3701: aload_0        
        //  3702: goto            3709
        //  3705: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3708: athrow         
        //  3709: dup            
        //  3710: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ji:I
        //  3713: iconst_1       
        //  3714: iadd           
        //  3715: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ji:I
        //  3718: aload_0        
        //  3719: lload_2        
        //  3720: lconst_0       
        //  3721: lcmp           
        //  3722: ifle            3829
        //  3725: aload           18
        //  3727: ifnull          3829
        //  3730: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3733: iconst_0       
        //  3734: anewarray       Ljava/lang/Object;
        //  3737: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3740: lload           12
        //  3742: dup2_x1        
        //  3743: pop2           
        //  3744: iconst_2       
        //  3745: anewarray       Ljava/lang/Object;
        //  3748: dup_x1         
        //  3749: swap           
        //  3750: iconst_1       
        //  3751: swap           
        //  3752: aastore        
        //  3753: dup_x2         
        //  3754: dup_x2         
        //  3755: pop            
        //  3756: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3759: iconst_0       
        //  3760: swap           
        //  3761: aastore        
        //  3762: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_q:([Ljava/lang/Object;)Z
        //  3765: ifne            3821
        //  3768: goto            3775
        //  3771: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3774: athrow         
        //  3775: aload_0        
        //  3776: aload           18
        //  3778: ifnull          3852
        //  3781: goto            3788
        //  3784: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3787: athrow         
        //  3788: lload_2        
        //  3789: lconst_0       
        //  3790: lcmp           
        //  3791: ifle            3845
        //  3794: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3797: iconst_0       
        //  3798: anewarray       Ljava/lang/Object;
        //  3801: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3804: iconst_0       
        //  3805: anewarray       Ljava/lang/Object;
        //  3808: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_g:([Ljava/lang/Object;)Z
        //  3811: ifeq            3844
        //  3814: goto            3821
        //  3817: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3820: athrow         
        //  3821: aload_0        
        //  3822: goto            3829
        //  3825: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3828: athrow         
        //  3829: iconst_0       
        //  3830: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jI:I
        //  3833: lload_2        
        //  3834: lconst_0       
        //  3835: lcmp           
        //  3836: iflt            3861
        //  3839: aload           18
        //  3841: ifnonnull       3861
        //  3844: aload_0        
        //  3845: goto            3852
        //  3848: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3851: athrow         
        //  3852: dup            
        //  3853: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jI:I
        //  3856: iconst_1       
        //  3857: iadd           
        //  3858: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jI:I
        //  3861: aload_0        
        //  3862: lload_2        
        //  3863: lconst_0       
        //  3864: lcmp           
        //  3865: iflt            3954
        //  3868: aload           18
        //  3870: ifnull          3954
        //  3873: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3876: iconst_0       
        //  3877: anewarray       Ljava/lang/Object;
        //  3880: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3883: iconst_0       
        //  3884: anewarray       Ljava/lang/Object;
        //  3887: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //  3890: ifne            3946
        //  3893: goto            3900
        //  3896: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3899: athrow         
        //  3900: aload_0        
        //  3901: aload           18
        //  3903: ifnull          3977
        //  3906: goto            3913
        //  3909: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3912: athrow         
        //  3913: lload_2        
        //  3914: lconst_0       
        //  3915: lcmp           
        //  3916: ifle            3970
        //  3919: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3922: iconst_0       
        //  3923: anewarray       Ljava/lang/Object;
        //  3926: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3929: iconst_0       
        //  3930: anewarray       Ljava/lang/Object;
        //  3933: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p:([Ljava/lang/Object;)Z
        //  3936: ifeq            3969
        //  3939: goto            3946
        //  3942: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3945: athrow         
        //  3946: aload_0        
        //  3947: goto            3954
        //  3950: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3953: athrow         
        //  3954: iconst_0       
        //  3955: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zl:I
        //  3958: lload_2        
        //  3959: lconst_0       
        //  3960: lcmp           
        //  3961: iflt            3986
        //  3964: aload           18
        //  3966: ifnonnull       3986
        //  3969: aload_0        
        //  3970: goto            3977
        //  3973: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3976: athrow         
        //  3977: dup            
        //  3978: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zl:I
        //  3981: iconst_1       
        //  3982: iadd           
        //  3983: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zl:I
        //  3986: aload_0        
        //  3987: aload           18
        //  3989: ifnull          4073
        //  3992: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3995: iconst_0       
        //  3996: anewarray       Ljava/lang/Object;
        //  3999: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  4002: lload           4
        //  4004: dup2_x1        
        //  4005: pop2           
        //  4006: iconst_2       
        //  4007: anewarray       Ljava/lang/Object;
        //  4010: dup_x1         
        //  4011: swap           
        //  4012: iconst_1       
        //  4013: swap           
        //  4014: aastore        
        //  4015: dup_x2         
        //  4016: dup_x2         
        //  4017: pop            
        //  4018: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4021: iconst_0       
        //  4022: swap           
        //  4023: aastore        
        //  4024: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_U:([Ljava/lang/Object;)Z
        //  4027: ifeq            4065
        //  4030: goto            4037
        //  4033: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4036: athrow         
        //  4037: aload_0        
        //  4038: dup            
        //  4039: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zp:I
        //  4042: iconst_1       
        //  4043: iadd           
        //  4044: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zp:I
        //  4047: aload           18
        //  4049: lload_2        
        //  4050: lconst_0       
        //  4051: lcmp           
        //  4052: iflt            4110
        //  4055: ifnonnull       4077
        //  4058: goto            4065
        //  4061: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4064: athrow         
        //  4065: aload_0        
        //  4066: goto            4073
        //  4069: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4072: athrow         
        //  4073: iconst_0       
        //  4074: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zp:I
        //  4077: aload_0        
        //  4078: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4081: iconst_0       
        //  4082: anewarray       Ljava/lang/Object;
        //  4085: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  4088: lload           4
        //  4090: dup2_x1        
        //  4091: pop2           
        //  4092: iconst_2       
        //  4093: anewarray       Ljava/lang/Object;
        //  4096: dup_x1         
        //  4097: swap           
        //  4098: iconst_1       
        //  4099: swap           
        //  4100: aastore        
        //  4101: dup_x2         
        //  4102: dup_x2         
        //  4103: pop            
        //  4104: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4107: iconst_0       
        //  4108: swap           
        //  4109: aastore        
        //  4110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_U:([Ljava/lang/Object;)Z
        //  4113: aload           18
        //  4115: lload_2        
        //  4116: lconst_0       
        //  4117: lcmp           
        //  4118: ifle            4164
        //  4121: ifnull          4156
        //  4124: ifeq            4149
        //  4127: goto            4134
        //  4130: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4133: athrow         
        //  4134: aload_0        
        //  4135: aload_0        
        //  4136: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:D
        //  4139: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C1:D
        //  4142: goto            4149
        //  4145: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4148: athrow         
        //  4149: iconst_0       
        //  4150: anewarray       Ljava/lang/Object;
        //  4153: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4156: lload_2        
        //  4157: lconst_0       
        //  4158: lcmp           
        //  4159: iflt            4200
        //  4162: aload           18
        //  4164: ifnull          4200
        //  4167: ifeq            4324
        //  4170: goto            4177
        //  4173: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4176: athrow         
        //  4177: aload_0        
        //  4178: aload           18
        //  4180: ifnull          4332
        //  4183: goto            4190
        //  4186: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4189: athrow         
        //  4190: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ca:Z
        //  4193: goto            4200
        //  4196: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4199: athrow         
        //  4200: ifeq            4324
        //  4203: aload_0        
        //  4204: aload           18
        //  4206: ifnull          4332
        //  4209: goto            4216
        //  4212: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4215: athrow         
        //  4216: lload_2        
        //  4217: lconst_0       
        //  4218: lcmp           
        //  4219: ifle            4325
        //  4222: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4225: iconst_0       
        //  4226: anewarray       Ljava/lang/Object;
        //  4229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4232: iconst_0       
        //  4233: anewarray       Ljava/lang/Object;
        //  4236: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Lorg/bukkit/inventory/ItemStack;
        //  4239: ifnull          4324
        //  4242: goto            4249
        //  4245: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4248: athrow         
        //  4249: aload_0        
        //  4250: aload           18
        //  4252: ifnull          4332
        //  4255: goto            4262
        //  4258: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4261: athrow         
        //  4262: lload_2        
        //  4263: lconst_0       
        //  4264: lcmp           
        //  4265: ifle            4325
        //  4268: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4271: iconst_0       
        //  4272: anewarray       Ljava/lang/Object;
        //  4275: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4278: iconst_0       
        //  4279: anewarray       Ljava/lang/Object;
        //  4282: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Lorg/bukkit/inventory/ItemStack;
        //  4285: getstatic       org/bukkit/enchantments/Enchantment.SOUL_SPEED:Lorg/bukkit/enchantments/Enchantment;
        //  4288: invokevirtual   org/bukkit/inventory/ItemStack.getEnchantmentLevel:(Lorg/bukkit/enchantments/Enchantment;)I
        //  4291: ifle            4324
        //  4294: goto            4301
        //  4297: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4300: athrow         
        //  4301: aload_0        
        //  4302: iconst_0       
        //  4303: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jL:I
        //  4306: lload_2        
        //  4307: lconst_0       
        //  4308: lcmp           
        //  4309: ifle            4341
        //  4312: aload           18
        //  4314: ifnonnull       4341
        //  4317: goto            4324
        //  4320: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4323: athrow         
        //  4324: aload_0        
        //  4325: goto            4332
        //  4328: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4331: athrow         
        //  4332: dup            
        //  4333: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jL:I
        //  4336: iconst_1       
        //  4337: iadd           
        //  4338: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jL:I
        //  4341: aload_0        
        //  4342: aload           18
        //  4344: ifnull          4405
        //  4347: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4350: iconst_0       
        //  4351: anewarray       Ljava/lang/Object;
        //  4354: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4357: iconst_0       
        //  4358: anewarray       Ljava/lang/Object;
        //  4361: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)Z
        //  4364: ifeq            4397
        //  4367: goto            4374
        //  4370: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4373: athrow         
        //  4374: aload_0        
        //  4375: iconst_0       
        //  4376: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_d:I
        //  4379: lload_2        
        //  4380: lconst_0       
        //  4381: lcmp           
        //  4382: ifle            4414
        //  4385: aload           18
        //  4387: ifnonnull       4414
        //  4390: goto            4397
        //  4393: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4396: athrow         
        //  4397: aload_0        
        //  4398: goto            4405
        //  4401: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4404: athrow         
        //  4405: dup            
        //  4406: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_d:I
        //  4409: iconst_1       
        //  4410: iadd           
        //  4411: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_d:I
        //  4414: aload_0        
        //  4415: aload           18
        //  4417: ifnull          4496
        //  4420: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4423: iconst_0       
        //  4424: anewarray       Ljava/lang/Object;
        //  4427: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  4430: lload           14
        //  4432: dup2_x1        
        //  4433: pop2           
        //  4434: iconst_2       
        //  4435: anewarray       Ljava/lang/Object;
        //  4438: dup_x1         
        //  4439: swap           
        //  4440: iconst_1       
        //  4441: swap           
        //  4442: aastore        
        //  4443: dup_x2         
        //  4444: dup_x2         
        //  4445: pop            
        //  4446: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4449: iconst_0       
        //  4450: swap           
        //  4451: aastore        
        //  4452: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_a:([Ljava/lang/Object;)Z
        //  4455: ifeq            4488
        //  4458: goto            4465
        //  4461: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4464: athrow         
        //  4465: aload_0        
        //  4466: iconst_0       
        //  4467: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zz:I
        //  4470: lload_2        
        //  4471: lconst_0       
        //  4472: lcmp           
        //  4473: ifle            4505
        //  4476: aload           18
        //  4478: ifnonnull       4505
        //  4481: goto            4488
        //  4484: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4487: athrow         
        //  4488: aload_0        
        //  4489: goto            4496
        //  4492: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4495: athrow         
        //  4496: dup            
        //  4497: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zz:I
        //  4500: iconst_1       
        //  4501: iadd           
        //  4502: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zz:I
        //  4505: aload_0        
        //  4506: aload           18
        //  4508: ifnull          4555
        //  4511: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_r:Z
        //  4514: ifeq            4547
        //  4517: goto            4524
        //  4520: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4523: athrow         
        //  4524: aload_0        
        //  4525: iconst_0       
        //  4526: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zB:I
        //  4529: lload_2        
        //  4530: lconst_0       
        //  4531: lcmp           
        //  4532: ifle            4564
        //  4535: aload           18
        //  4537: ifnonnull       4564
        //  4540: goto            4547
        //  4543: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4546: athrow         
        //  4547: aload_0        
        //  4548: goto            4555
        //  4551: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4554: athrow         
        //  4555: dup            
        //  4556: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zB:I
        //  4559: iconst_1       
        //  4560: iadd           
        //  4561: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zB:I
        //  4564: aload_0        
        //  4565: lload_2        
        //  4566: lconst_0       
        //  4567: lcmp           
        //  4568: iflt            4657
        //  4571: aload           18
        //  4573: ifnull          4657
        //  4576: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4579: iconst_0       
        //  4580: anewarray       Ljava/lang/Object;
        //  4583: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4586: iconst_0       
        //  4587: anewarray       Ljava/lang/Object;
        //  4590: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)Z
        //  4593: ifne            4649
        //  4596: goto            4603
        //  4599: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4602: athrow         
        //  4603: aload_0        
        //  4604: aload           18
        //  4606: ifnull          4680
        //  4609: goto            4616
        //  4612: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4615: athrow         
        //  4616: lload_2        
        //  4617: lconst_0       
        //  4618: lcmp           
        //  4619: ifle            4673
        //  4622: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4625: iconst_0       
        //  4626: anewarray       Ljava/lang/Object;
        //  4629: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4632: iconst_0       
        //  4633: anewarray       Ljava/lang/Object;
        //  4636: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:([Ljava/lang/Object;)Z
        //  4639: ifeq            4672
        //  4642: goto            4649
        //  4645: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4648: athrow         
        //  4649: aload_0        
        //  4650: goto            4657
        //  4653: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4656: athrow         
        //  4657: iconst_0       
        //  4658: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EE:I
        //  4661: lload_2        
        //  4662: lconst_0       
        //  4663: lcmp           
        //  4664: ifle            4689
        //  4667: aload           18
        //  4669: ifnonnull       4689
        //  4672: aload_0        
        //  4673: goto            4680
        //  4676: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4679: athrow         
        //  4680: dup            
        //  4681: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EE:I
        //  4684: iconst_1       
        //  4685: iadd           
        //  4686: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EE:I
        //  4689: aload_0        
        //  4690: aload           18
        //  4692: ifnull          4771
        //  4695: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4698: iconst_0       
        //  4699: anewarray       Ljava/lang/Object;
        //  4702: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  4705: lload           6
        //  4707: dup2_x1        
        //  4708: pop2           
        //  4709: iconst_2       
        //  4710: anewarray       Ljava/lang/Object;
        //  4713: dup_x1         
        //  4714: swap           
        //  4715: iconst_1       
        //  4716: swap           
        //  4717: aastore        
        //  4718: dup_x2         
        //  4719: dup_x2         
        //  4720: pop            
        //  4721: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4724: iconst_0       
        //  4725: swap           
        //  4726: aastore        
        //  4727: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_i:([Ljava/lang/Object;)Z
        //  4730: ifeq            4763
        //  4733: goto            4740
        //  4736: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4739: athrow         
        //  4740: aload_0        
        //  4741: iconst_0       
        //  4742: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zi:I
        //  4745: lload_2        
        //  4746: lconst_0       
        //  4747: lcmp           
        //  4748: ifle            4780
        //  4751: aload           18
        //  4753: ifnonnull       4780
        //  4756: goto            4763
        //  4759: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4762: athrow         
        //  4763: aload_0        
        //  4764: goto            4771
        //  4767: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4770: athrow         
        //  4771: dup            
        //  4772: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zi:I
        //  4775: iconst_1       
        //  4776: iadd           
        //  4777: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zi:I
        //  4780: aload_0        
        //  4781: lload_2        
        //  4782: lconst_0       
        //  4783: lcmp           
        //  4784: ifle            4845
        //  4787: aload           18
        //  4789: ifnull          4845
        //  4792: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j_:Z
        //  4795: ifne            4837
        //  4798: goto            4805
        //  4801: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4804: athrow         
        //  4805: aload_0        
        //  4806: aload           18
        //  4808: ifnull          4868
        //  4811: goto            4818
        //  4814: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4817: athrow         
        //  4818: lload_2        
        //  4819: lconst_0       
        //  4820: lcmp           
        //  4821: iflt            4861
        //  4824: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zr:Z
        //  4827: ifeq            4860
        //  4830: goto            4837
        //  4833: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4836: athrow         
        //  4837: aload_0        
        //  4838: goto            4845
        //  4841: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4844: athrow         
        //  4845: iconst_0       
        //  4846: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:I
        //  4849: lload_2        
        //  4850: lconst_0       
        //  4851: lcmp           
        //  4852: ifle            4877
        //  4855: aload           18
        //  4857: ifnonnull       4877
        //  4860: aload_0        
        //  4861: goto            4868
        //  4864: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4867: athrow         
        //  4868: dup            
        //  4869: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:I
        //  4872: iconst_1       
        //  4873: iadd           
        //  4874: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:I
        //  4877: aload_0        
        //  4878: aload           18
        //  4880: ifnull          4959
        //  4883: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4886: iconst_0       
        //  4887: anewarray       Ljava/lang/Object;
        //  4890: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  4893: lload           16
        //  4895: dup2_x1        
        //  4896: pop2           
        //  4897: iconst_2       
        //  4898: anewarray       Ljava/lang/Object;
        //  4901: dup_x1         
        //  4902: swap           
        //  4903: iconst_1       
        //  4904: swap           
        //  4905: aastore        
        //  4906: dup_x2         
        //  4907: dup_x2         
        //  4908: pop            
        //  4909: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4912: iconst_0       
        //  4913: swap           
        //  4914: aastore        
        //  4915: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_e:([Ljava/lang/Object;)Z
        //  4918: ifeq            4951
        //  4921: goto            4928
        //  4924: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4927: athrow         
        //  4928: aload_0        
        //  4929: iconst_0       
        //  4930: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Er:I
        //  4933: lload_2        
        //  4934: lconst_0       
        //  4935: lcmp           
        //  4936: ifle            4968
        //  4939: aload           18
        //  4941: ifnonnull       4968
        //  4944: goto            4951
        //  4947: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4950: athrow         
        //  4951: aload_0        
        //  4952: goto            4959
        //  4955: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4958: athrow         
        //  4959: dup            
        //  4960: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Er:I
        //  4963: iconst_1       
        //  4964: iadd           
        //  4965: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Er:I
        //  4968: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //  4971: lload_2        
        //  4972: lconst_0       
        //  4973: lcmp           
        //  4974: iflt            4981
        //  4977: ifeq            4994
        //  4980: iconst_5       
        //  4981: anewarray       Ljava/lang/String;
        //  4984: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/String;)V
        //  4987: goto            4994
        //  4990: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4993: athrow         
        //  4994: return         
        //    StackMapTable: 02 2B FF 00 6D 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 01 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 4E 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 49 07 01 FC 58 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 03 1E 45 07 01 CD 43 07 00 02 46 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 03 1E 53 07 01 CD 43 07 00 02 49 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 FF 00 01 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 03 07 00 02 01 07 01 FD 48 07 01 CD 43 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 0D 52 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 03 1E 45 07 01 CD 43 07 00 02 46 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 03 1E 53 07 01 CD 43 07 00 02 49 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 FF 00 01 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 03 07 00 02 01 07 01 FD 48 07 01 CD 43 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 02 4E 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 52 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 51 07 01 CD 43 07 03 1E 4B 07 01 CD 03 48 07 01 CD 43 07 00 02 51 07 01 CD 03 43 07 03 1E 42 07 01 CD 43 07 03 1E FF 00 01 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 03 1E 07 01 FD 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 51 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 01 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 03 1E 07 01 FD 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 51 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 01 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 03 1E 07 01 FD 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 51 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 07 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 03 1E 07 01 FD 48 07 01 CD 03 4E 07 01 CD 43 07 00 02 51 07 01 CD 03 48 07 01 CD 43 07 00 02 45 07 01 CD 43 07 03 1E 4B 07 01 CD 43 07 00 02 51 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 0F 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 FF 00 05 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 02 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 62 07 01 CD 03 48 07 01 CD 43 07 00 02 5C 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 43 07 01 FC 4E 07 01 CD 43 07 00 02 5D 07 01 CD 03 52 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 62 07 01 CD 03 48 07 01 CD 43 07 00 02 5C 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 54 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 4E 07 01 CD 43 07 00 02 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 71 07 01 CD 03 52 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 71 07 01 CD 03 52 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 48 07 01 CD 43 07 00 02 71 07 01 CD 03 52 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 08 55 07 01 CD 43 07 00 02 46 07 01 CD FF 00 03 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 07 03 8E 6D 07 01 CD 43 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 57 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 FF 00 00 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 07 00 02 01 02 60 07 01 CD 03 48 07 01 CD 43 07 00 02 5A 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 09 60 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 43 07 01 FC 53 07 01 CD 03 4E 07 01 CD 43 07 00 02 53 07 01 CD 43 01 4B 07 01 CD 43 07 00 02 5C 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 74 07 01 CD 03 48 07 01 CD 43 07 00 02 5C 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 62 07 01 CD 03 48 07 01 CD 43 07 00 02 5C 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 6E 07 01 CD 03 57 07 01 CD 03 43 07 01 CD 43 07 00 02 03 60 07 01 FC 53 07 01 CD 03 4A 07 01 CD 03 46 01 FF 00 07 00 0B 07 00 02 07 01 FC 04 04 04 04 04 04 04 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 48 07 01 CD 43 07 00 02 45 07 01 CD 43 01 4B 07 01 CD 43 07 00 02 5C 07 01 CD 03 48 07 01 CD 43 07 00 02 62 07 01 CD 03 52 07 01 CD 03 40 07 00 02 42 07 01 CD 43 07 00 02 08 5C 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 6E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 62 07 01 CD 03 48 07 01 CD 43 07 00 02 5C 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 6E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 54 07 01 CD 03 48 07 01 CD 43 07 00 02 4E 07 01 CD 03 43 07 01 CD 43 07 00 02 0E 40 07 00 02 42 07 01 CD 43 07 00 02 08 6E 07 01 CD 03 52 07 01 CD 03 43 07 01 CD 43 07 00 02 08 4C 01 48 07 01 CD 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  84     106    109    113    Ljava/lang/RuntimeException;
        //  100    134    137    141    Ljava/lang/RuntimeException;
        //  113    142    145    149    Ljava/lang/RuntimeException;
        //  153    165    168    172    Ljava/lang/RuntimeException;
        //  159    193    196    200    Ljava/lang/RuntimeException;
        //  172    201    204    208    Ljava/lang/RuntimeException;
        //  212    244    247    251    Ljava/lang/RuntimeException;
        //  228    254    257    261    Ljava/lang/RuntimeException;
        //  251    265    268    272    Ljava/lang/RuntimeException;
        //  272    289    292    296    Ljava/lang/RuntimeException;
        //  286    303    306    310    Ljava/lang/RuntimeException;
        //  310    318    321    325    Ljava/lang/RuntimeException;
        //  330    360    363    367    Ljava/lang/RuntimeException;
        //  344    370    373    377    Ljava/lang/RuntimeException;
        //  367    381    384    388    Ljava/lang/RuntimeException;
        //  388    405    408    412    Ljava/lang/RuntimeException;
        //  402    419    422    426    Ljava/lang/RuntimeException;
        //  426    434    437    441    Ljava/lang/RuntimeException;
        //  449    461    464    468    Ljava/lang/RuntimeException;
        //  455    489    492    496    Ljava/lang/RuntimeException;
        //  468    497    500    504    Ljava/lang/RuntimeException;
        //  508    524    527    531    Ljava/lang/RuntimeException;
        //  514    547    550    554    Ljava/lang/RuntimeException;
        //  531    555    558    562    Ljava/lang/RuntimeException;
        //  571    583    586    590    Ljava/lang/RuntimeException;
        //  577    605    608    612    Ljava/lang/RuntimeException;
        //  590    621    624    628    Ljava/lang/RuntimeException;
        //  612    634    637    641    Ljava/lang/RuntimeException;
        //  628    656    659    663    Ljava/lang/RuntimeException;
        //  641    667    670    674    Ljava/lang/RuntimeException;
        //  674    688    691    695    Ljava/lang/RuntimeException;
        //  685    701    704    708    Ljava/lang/RuntimeException;
        //  695    723    726    730    Ljava/lang/RuntimeException;
        //  708    734    737    741    Ljava/lang/RuntimeException;
        //  741    755    758    762    Ljava/lang/RuntimeException;
        //  752    768    771    775    Ljava/lang/RuntimeException;
        //  762    790    793    797    Ljava/lang/RuntimeException;
        //  775    801    804    808    Ljava/lang/RuntimeException;
        //  808    822    825    829    Ljava/lang/RuntimeException;
        //  819    835    838    842    Ljava/lang/RuntimeException;
        //  829    857    860    864    Ljava/lang/RuntimeException;
        //  842    868    871    875    Ljava/lang/RuntimeException;
        //  875    889    892    896    Ljava/lang/RuntimeException;
        //  886    908    911    915    Ljava/lang/RuntimeException;
        //  896    930    933    937    Ljava/lang/RuntimeException;
        //  915    943    946    950    Ljava/lang/RuntimeException;
        //  937    953    956    960    Ljava/lang/RuntimeException;
        //  960    969    972    976    Ljava/lang/RuntimeException;
        //  963    991    994    998    Ljava/lang/RuntimeException;
        //  976    999    1002   1006   Ljava/lang/RuntimeException;
        //  1006   1022   1025   1029   Ljava/lang/RuntimeException;
        //  1038   1066   1069   1073   Ljava/lang/RuntimeException;
        //  1060   1089   1092   1096   Ljava/lang/RuntimeException;
        //  1073   1097   1100   1104   Ljava/lang/RuntimeException;
        //  1113   1125   1128   1132   Ljava/lang/RuntimeException;
        //  1119   1148   1151   1155   Ljava/lang/RuntimeException;
        //  1132   1156   1159   1163   Ljava/lang/RuntimeException;
        //  1172   1184   1187   1191   Ljava/lang/RuntimeException;
        //  1178   1207   1210   1214   Ljava/lang/RuntimeException;
        //  1191   1215   1218   1222   Ljava/lang/RuntimeException;
        //  1231   1263   1266   1270   Ljava/lang/RuntimeException;
        //  1243   1276   1279   1283   Ljava/lang/RuntimeException;
        //  1270   1309   1312   1316   Ljava/lang/RuntimeException;
        //  1283   1317   1320   1324   Ljava/lang/RuntimeException;
        //  1324   1340   1343   1347   Ljava/lang/RuntimeException;
        //  1356   1372   1375   1379   Ljava/lang/RuntimeException;
        //  1366   1406   1409   1413   Ljava/lang/RuntimeException;
        //  1379   1429   1432   1436   Ljava/lang/RuntimeException;
        //  1413   1437   1440   1444   Ljava/lang/RuntimeException;
        //  1453   1465   1468   1472   Ljava/lang/RuntimeException;
        //  1459   1488   1491   1495   Ljava/lang/RuntimeException;
        //  1472   1496   1499   1503   Ljava/lang/RuntimeException;
        //  1512   1524   1527   1531   Ljava/lang/RuntimeException;
        //  1518   1547   1550   1554   Ljava/lang/RuntimeException;
        //  1531   1555   1558   1562   Ljava/lang/RuntimeException;
        //  1571   1583   1586   1590   Ljava/lang/RuntimeException;
        //  1577   1606   1609   1613   Ljava/lang/RuntimeException;
        //  1590   1614   1617   1621   Ljava/lang/RuntimeException;
        //  1630   1642   1645   1649   Ljava/lang/RuntimeException;
        //  1636   1665   1668   1672   Ljava/lang/RuntimeException;
        //  1649   1673   1676   1680   Ljava/lang/RuntimeException;
        //  1689   1701   1704   1708   Ljava/lang/RuntimeException;
        //  1695   1724   1727   1731   Ljava/lang/RuntimeException;
        //  1708   1732   1735   1739   Ljava/lang/RuntimeException;
        //  1748   1780   1783   1787   Ljava/lang/RuntimeException;
        //  1760   1793   1796   1800   Ljava/lang/RuntimeException;
        //  1787   1826   1829   1833   Ljava/lang/RuntimeException;
        //  1800   1834   1837   1841   Ljava/lang/RuntimeException;
        //  1841   1857   1860   1864   Ljava/lang/RuntimeException;
        //  1873   1885   1888   1892   Ljava/lang/RuntimeException;
        //  1879   1908   1911   1915   Ljava/lang/RuntimeException;
        //  1892   1916   1919   1923   Ljava/lang/RuntimeException;
        //  1932   1944   1947   1951   Ljava/lang/RuntimeException;
        //  1938   1967   1970   1974   Ljava/lang/RuntimeException;
        //  1951   1975   1978   1982   Ljava/lang/RuntimeException;
        //  1991   2003   2006   2010   Ljava/lang/RuntimeException;
        //  1997   2026   2029   2033   Ljava/lang/RuntimeException;
        //  2010   2034   2037   2041   Ljava/lang/RuntimeException;
        //  2050   2062   2065   2069   Ljava/lang/RuntimeException;
        //  2056   2085   2088   2092   Ljava/lang/RuntimeException;
        //  2069   2093   2096   2100   Ljava/lang/RuntimeException;
        //  2109   2121   2124   2128   Ljava/lang/RuntimeException;
        //  2115   2144   2147   2151   Ljava/lang/RuntimeException;
        //  2128   2152   2155   2159   Ljava/lang/RuntimeException;
        //  2168   2180   2183   2187   Ljava/lang/RuntimeException;
        //  2174   2203   2206   2210   Ljava/lang/RuntimeException;
        //  2187   2211   2214   2218   Ljava/lang/RuntimeException;
        //  2227   2239   2242   2246   Ljava/lang/RuntimeException;
        //  2233   2262   2265   2269   Ljava/lang/RuntimeException;
        //  2246   2270   2273   2277   Ljava/lang/RuntimeException;
        //  2286   2298   2301   2305   Ljava/lang/RuntimeException;
        //  2292   2321   2324   2328   Ljava/lang/RuntimeException;
        //  2305   2329   2332   2336   Ljava/lang/RuntimeException;
        //  2345   2363   2366   2370   Ljava/lang/RuntimeException;
        //  2357   2376   2379   2383   Ljava/lang/RuntimeException;
        //  2370   2395   2398   2402   Ljava/lang/RuntimeException;
        //  2383   2403   2406   2410   Ljava/lang/RuntimeException;
        //  2410   2426   2429   2433   Ljava/lang/RuntimeException;
        //  2442   2454   2457   2461   Ljava/lang/RuntimeException;
        //  2448   2477   2480   2484   Ljava/lang/RuntimeException;
        //  2461   2485   2488   2492   Ljava/lang/RuntimeException;
        //  2501   2513   2516   2520   Ljava/lang/RuntimeException;
        //  2507   2526   2529   2533   Ljava/lang/RuntimeException;
        //  2520   2545   2548   2552   Ljava/lang/RuntimeException;
        //  2533   2564   2567   2571   Ljava/lang/RuntimeException;
        //  2552   2583   2586   2590   Ljava/lang/RuntimeException;
        //  2571   2596   2599   2603   Ljava/lang/RuntimeException;
        //  2590   2615   2618   2622   Ljava/lang/RuntimeException;
        //  2603   2623   2626   2630   Ljava/lang/RuntimeException;
        //  2630   2646   2649   2653   Ljava/lang/RuntimeException;
        //  2662   2674   2677   2681   Ljava/lang/RuntimeException;
        //  2668   2702   2705   2709   Ljava/lang/RuntimeException;
        //  2681   2710   2713   2717   Ljava/lang/RuntimeException;
        //  2721   2733   2736   2740   Ljava/lang/RuntimeException;
        //  2727   2756   2759   2763   Ljava/lang/RuntimeException;
        //  2740   2764   2767   2771   Ljava/lang/RuntimeException;
        //  2780   2792   2795   2799   Ljava/lang/RuntimeException;
        //  2786   2805   2808   2812   Ljava/lang/RuntimeException;
        //  2799   2859   2862   2866   Ljava/lang/RuntimeException;
        //  2812   2882   2885   2889   Ljava/lang/RuntimeException;
        //  2866   2890   2893   2897   Ljava/lang/RuntimeException;
        //  2906   2918   2921   2925   Ljava/lang/RuntimeException;
        //  2912   2931   2934   2938   Ljava/lang/RuntimeException;
        //  2925   2985   2988   2992   Ljava/lang/RuntimeException;
        //  2938   3008   3011   3015   Ljava/lang/RuntimeException;
        //  2992   3016   3019   3023   Ljava/lang/RuntimeException;
        //  3032   3044   3047   3051   Ljava/lang/RuntimeException;
        //  3038   3057   3060   3064   Ljava/lang/RuntimeException;
        //  3051   3111   3114   3118   Ljava/lang/RuntimeException;
        //  3064   3134   3137   3141   Ljava/lang/RuntimeException;
        //  3118   3142   3145   3149   Ljava/lang/RuntimeException;
        //  3158   3177   3180   3184   Ljava/lang/RuntimeException;
        //  3174   3188   3191   3195   Ljava/lang/RuntimeException;
        //  3195   3238   3241   3245   Ljava/lang/RuntimeException;
        //  3250   3271   3274   3278   Ljava/lang/RuntimeException;
        //  3265   3299   3302   3306   Ljava/lang/RuntimeException;
        //  3278   3307   3310   3314   Ljava/lang/RuntimeException;
        //  3318   3348   3351   3355   Ljava/lang/RuntimeException;
        //  3330   3361   3364   3368   Ljava/lang/RuntimeException;
        //  3355   3392   3395   3399   Ljava/lang/RuntimeException;
        //  3368   3400   3403   3407   Ljava/lang/RuntimeException;
        //  3407   3423   3426   3430   Ljava/lang/RuntimeException;
        //  3439   3479   3482   3486   Ljava/lang/RuntimeException;
        //  3461   3492   3495   3499   Ljava/lang/RuntimeException;
        //  3486   3511   3514   3518   Ljava/lang/RuntimeException;
        //  3499   3519   3522   3526   Ljava/lang/RuntimeException;
        //  3526   3542   3545   3549   Ljava/lang/RuntimeException;
        //  3558   3579   3582   3586   Ljava/lang/RuntimeException;
        //  3576   3598   3601   3605   Ljava/lang/RuntimeException;
        //  3586   3622   3625   3629   Ljava/lang/RuntimeException;
        //  3629   3638   3641   3645   Ljava/lang/RuntimeException;
        //  3632   3671   3674   3678   Ljava/lang/RuntimeException;
        //  3645   3679   3682   3686   Ljava/lang/RuntimeException;
        //  3686   3702   3705   3709   Ljava/lang/RuntimeException;
        //  3718   3768   3771   3775   Ljava/lang/RuntimeException;
        //  3730   3781   3784   3788   Ljava/lang/RuntimeException;
        //  3775   3814   3817   3821   Ljava/lang/RuntimeException;
        //  3788   3822   3825   3829   Ljava/lang/RuntimeException;
        //  3829   3845   3848   3852   Ljava/lang/RuntimeException;
        //  3861   3893   3896   3900   Ljava/lang/RuntimeException;
        //  3873   3906   3909   3913   Ljava/lang/RuntimeException;
        //  3900   3939   3942   3946   Ljava/lang/RuntimeException;
        //  3913   3947   3950   3954   Ljava/lang/RuntimeException;
        //  3954   3970   3973   3977   Ljava/lang/RuntimeException;
        //  3986   4030   4033   4037   Ljava/lang/RuntimeException;
        //  3992   4058   4061   4065   Ljava/lang/RuntimeException;
        //  4037   4066   4069   4073   Ljava/lang/RuntimeException;
        //  4077   4127   4130   4134   Ljava/lang/RuntimeException;
        //  4124   4142   4145   4149   Ljava/lang/RuntimeException;
        //  4156   4170   4173   4177   Ljava/lang/RuntimeException;
        //  4167   4183   4186   4190   Ljava/lang/RuntimeException;
        //  4177   4193   4196   4200   Ljava/lang/RuntimeException;
        //  4200   4209   4212   4216   Ljava/lang/RuntimeException;
        //  4203   4242   4245   4249   Ljava/lang/RuntimeException;
        //  4216   4255   4258   4262   Ljava/lang/RuntimeException;
        //  4249   4294   4297   4301   Ljava/lang/RuntimeException;
        //  4262   4317   4320   4324   Ljava/lang/RuntimeException;
        //  4301   4325   4328   4332   Ljava/lang/RuntimeException;
        //  4341   4367   4370   4374   Ljava/lang/RuntimeException;
        //  4347   4390   4393   4397   Ljava/lang/RuntimeException;
        //  4374   4398   4401   4405   Ljava/lang/RuntimeException;
        //  4414   4458   4461   4465   Ljava/lang/RuntimeException;
        //  4420   4481   4484   4488   Ljava/lang/RuntimeException;
        //  4465   4489   4492   4496   Ljava/lang/RuntimeException;
        //  4505   4517   4520   4524   Ljava/lang/RuntimeException;
        //  4511   4540   4543   4547   Ljava/lang/RuntimeException;
        //  4524   4548   4551   4555   Ljava/lang/RuntimeException;
        //  4564   4596   4599   4603   Ljava/lang/RuntimeException;
        //  4576   4609   4612   4616   Ljava/lang/RuntimeException;
        //  4603   4642   4645   4649   Ljava/lang/RuntimeException;
        //  4616   4650   4653   4657   Ljava/lang/RuntimeException;
        //  4657   4673   4676   4680   Ljava/lang/RuntimeException;
        //  4689   4733   4736   4740   Ljava/lang/RuntimeException;
        //  4695   4756   4759   4763   Ljava/lang/RuntimeException;
        //  4740   4764   4767   4771   Ljava/lang/RuntimeException;
        //  4780   4798   4801   4805   Ljava/lang/RuntimeException;
        //  4792   4811   4814   4818   Ljava/lang/RuntimeException;
        //  4805   4830   4833   4837   Ljava/lang/RuntimeException;
        //  4818   4838   4841   4845   Ljava/lang/RuntimeException;
        //  4845   4861   4864   4868   Ljava/lang/RuntimeException;
        //  4877   4921   4924   4928   Ljava/lang/RuntimeException;
        //  4883   4944   4947   4951   Ljava/lang/RuntimeException;
        //  4928   4952   4955   4959   Ljava/lang/RuntimeException;
        //  4968   4987   4990   4994   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0113:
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
    
    public void Vulcan_D_(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          10606716532757
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    37: astore          7
        //    39: iconst_0       
        //    40: anewarray       Ljava/lang/Object;
        //    43: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //    46: ifeq            397
        //    49: aload_2        
        //    50: lload           5
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.RELEASE_USE_ITEM:Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //    71: if_acmpne       397
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jB:I
        //    85: aload           7
        //    87: ifnull          151
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: lload_3        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: iflt            144
        //   103: bipush          30
        //   105: if_icmplt       143
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload_0        
        //   116: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jy:I
        //   119: aload           7
        //   121: ifnull          151
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: bipush          30
        //   133: if_icmpge       154
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: iconst_1       
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: goto            155
        //   154: iconst_0       
        //   155: istore          8
        //   157: aload_0        
        //   158: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   168: invokeinterface org/bukkit/entity/Player.getPlayerWeather:()Lorg/bukkit/WeatherType;
        //   173: getstatic       org/bukkit/WeatherType.DOWNFALL:Lorg/bukkit/WeatherType;
        //   176: if_acmpne       187
        //   179: iconst_1       
        //   180: goto            188
        //   183: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: iconst_0       
        //   188: istore          9
        //   190: aload_0        
        //   191: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   201: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   206: invokeinterface org/bukkit/World.hasStorm:()Z
        //   211: istore          10
        //   213: aload_0        
        //   214: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   217: iconst_0       
        //   218: anewarray       Ljava/lang/Object;
        //   221: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   224: iconst_0       
        //   225: anewarray       Ljava/lang/Object;
        //   228: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tZ:([Ljava/lang/Object;)I
        //   231: aload           7
        //   233: ifnull          256
        //   236: bipush          20
        //   238: if_icmpge       259
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: iconst_1       
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: goto            260
        //   259: iconst_0       
        //   260: istore          11
        //   262: iload           8
        //   264: aload           7
        //   266: ifnull          380
        //   269: ifne            357
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: iload           10
        //   281: aload           7
        //   283: ifnull          380
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: ifne            357
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: iload           9
        //   305: aload           7
        //   307: ifnull          380
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: ifne            357
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: iload           11
        //   329: lload_3        
        //   330: lconst_0       
        //   331: lcmp           
        //   332: iflt            380
        //   335: aload           7
        //   337: ifnull          380
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: ifeq            397
        //   350: goto            357
        //   353: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   356: athrow         
        //   357: aload_0        
        //   358: aload           7
        //   360: ifnull          393
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Er:I
        //   373: goto            380
        //   376: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: bipush          20
        //   382: if_icmpge       397
        //   385: aload_0        
        //   386: goto            393
        //   389: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: iconst_0       
        //   394: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zz:I
        //   397: return         
        //    StackMapTable: 00 2D FF 00 4D 00 06 07 00 02 07 01 FC 07 06 3B 04 04 07 01 FD 00 01 07 01 CD 03 4B 07 01 CD 43 01 4D 07 01 CD 03 4B 07 01 CD 43 01 47 07 01 CD 03 40 01 42 07 01 CD 43 01 02 40 01 FF 00 1B 00 07 07 00 02 07 01 FC 07 06 3B 04 04 07 01 FD 01 00 01 07 01 CD 03 40 01 FF 00 37 00 09 07 00 02 07 01 FC 07 06 3B 04 04 07 01 FD 01 01 01 00 01 07 01 CD 03 43 07 01 CD 43 01 02 40 01 FF 00 0E 00 0A 07 00 02 07 01 FC 07 06 3B 04 04 07 01 FD 01 01 01 01 00 01 07 01 CD 03 49 07 01 CD 43 01 45 07 01 CD 03 49 07 01 CD 43 01 45 07 01 CD 03 4F 07 01 CD 43 01 45 07 01 CD 03 48 07 01 CD 43 07 00 02 45 07 01 CD 43 01 48 07 01 CD 43 07 00 02 FF 00 03 00 06 07 00 02 07 01 FC 07 06 3B 04 04 07 01 FD 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     74     77     81     Ljava/lang/RuntimeException;
        //  49     90     93     97     Ljava/lang/RuntimeException;
        //  81     108    111    115    Ljava/lang/RuntimeException;
        //  97     124    127    131    Ljava/lang/RuntimeException;
        //  115    136    139    143    Ljava/lang/RuntimeException;
        //  131    144    147    151    Ljava/lang/RuntimeException;
        //  157    183    183    187    Ljava/lang/RuntimeException;
        //  213    241    244    248    Ljava/lang/RuntimeException;
        //  236    249    252    256    Ljava/lang/RuntimeException;
        //  262    272    275    279    Ljava/lang/RuntimeException;
        //  269    286    289    293    Ljava/lang/RuntimeException;
        //  279    296    299    303    Ljava/lang/RuntimeException;
        //  293    310    313    317    Ljava/lang/RuntimeException;
        //  303    320    323    327    Ljava/lang/RuntimeException;
        //  317    340    343    347    Ljava/lang/RuntimeException;
        //  327    350    353    357    Ljava/lang/RuntimeException;
        //  347    363    366    370    Ljava/lang/RuntimeException;
        //  357    373    376    380    Ljava/lang/RuntimeException;
        //  380    386    389    393    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0081:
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
    
    public boolean Vulcan_K(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: astore          4
        //    23: iconst_0       
        //    24: anewarray       Ljava/lang/Object;
        //    27: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //    30: ifeq            161
        //    33: aload_0        
        //    34: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //    37: aload           4
        //    39: lload_2        
        //    40: lconst_0       
        //    41: lcmp           
        //    42: ifle            84
        //    45: ifnull          76
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: ifnull          282
        //    58: goto            65
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload_0        
        //    66: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: lload_2        
        //    77: lconst_0       
        //    78: lcmp           
        //    79: ifle            108
        //    82: aload           4
        //    84: ifnull          108
        //    87: ifnull          282
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   111: aload           4
        //   113: ifnull          156
        //   116: ifeq            155
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_0        
        //   127: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   133: aload           4
        //   135: ifnull          156
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifne            159
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: iconst_1       
        //   156: goto            160
        //   159: iconst_0       
        //   160: ireturn        
        //   161: aload_0        
        //   162: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   165: aload           4
        //   167: lload_2        
        //   168: lconst_0       
        //   169: lcmp           
        //   170: ifle            205
        //   173: ifnull          197
        //   176: ifnull          282
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: aload_0        
        //   187: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z8:Lorg/bukkit/Material;
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: lload_2        
        //   198: lconst_0       
        //   199: lcmp           
        //   200: iflt            229
        //   203: aload           4
        //   205: ifnull          229
        //   208: ifnull          282
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C9:Lorg/bukkit/Material;
        //   222: goto            229
        //   225: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   232: aload           4
        //   234: ifnull          277
        //   237: ifeq            276
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: aload_0        
        //   248: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z8:Lorg/bukkit/Material;
        //   251: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   254: aload           4
        //   256: ifnull          277
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: ifne            280
        //   269: goto            276
        //   272: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   275: athrow         
        //   276: iconst_1       
        //   277: goto            281
        //   280: iconst_0       
        //   281: ireturn        
        //   282: iconst_0       
        //   283: ireturn        
        //    StackMapTable: 00 28 FF 00 33 00 04 07 00 02 07 01 FC 04 07 01 FD 00 01 07 01 CD 43 07 03 1E 45 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 07 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 07 03 1E 07 01 FD 48 07 01 CD 03 46 07 01 CD 43 07 03 1E 4D 07 01 CD 03 4E 07 01 CD 43 01 45 07 01 CD 03 40 01 02 40 01 00 54 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 07 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 07 03 1E 07 01 FD 48 07 01 CD 03 46 07 01 CD 43 07 03 1E 4D 07 01 CD 03 4E 07 01 CD 43 01 45 07 01 CD 03 40 01 02 40 01 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     48     51     55     Ljava/lang/RuntimeException;
        //  33     58     61     65     Ljava/lang/RuntimeException;
        //  55     69     72     76     Ljava/lang/RuntimeException;
        //  76     90     93     97     Ljava/lang/RuntimeException;
        //  87     101    104    108    Ljava/lang/RuntimeException;
        //  108    119    122    126    Ljava/lang/RuntimeException;
        //  116    138    141    145    Ljava/lang/RuntimeException;
        //  126    148    151    155    Ljava/lang/RuntimeException;
        //  161    179    182    186    Ljava/lang/RuntimeException;
        //  176    190    193    197    Ljava/lang/RuntimeException;
        //  197    211    214    218    Ljava/lang/RuntimeException;
        //  208    222    225    229    Ljava/lang/RuntimeException;
        //  229    240    243    247    Ljava/lang/RuntimeException;
        //  237    259    262    266    Ljava/lang/RuntimeException;
        //  247    269    272    276    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    
    public void Vulcan_nH(final Object[] array) {
        final long n = Vulcan_QO.a ^ (long)array[0];
        final String[] vulcan_D = Vulcan_D();
        Vulcan_QO vulcan_QO = null;
        Label_0166: {
            boolean b2 = false;
            Label_0115: {
                Label_0103: {
                    boolean contains = false;
                    Label_0088: {
                        Label_0045: {
                            boolean b;
                            try {
                                b = (contains = (b2 = Vulcan_sT.Vulcan_i(new Object[0])));
                                if (vulcan_D == null) {
                                    break Label_0088;
                                }
                                if (b) {
                                    break Label_0045;
                                }
                                return;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (!b) {
                                    return;
                                }
                                b2 = (contains = this.Vulcan_zj.Vulcan_h(new Object[0]).getInventory().getItemInMainHand().getType().toString().contains(Vulcan_QO.b[8]));
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            if (vulcan_D == null) {
                                break Label_0115;
                            }
                            if (contains) {
                                break Label_0103;
                            }
                            break Label_0115;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (contains) {
                            this.Vulcan_CM = 0;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    vulcan_QO = this;
                    if (vulcan_D == null) {
                        break Label_0166;
                    }
                    b2 = this.Vulcan_zj.Vulcan_h(new Object[0]).getInventory().getItemInOffHand().getType().toString().contains(Vulcan_QO.b[5]);
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            if (!b2) {
                return;
            }
            vulcan_QO = this;
        }
        vulcan_QO.Vulcan_CM = 0;
    }
    
    public boolean Vulcan_y5(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //    27: aload           4
        //    29: ifnull          53
        //    32: ifnull          199
        //    35: goto            42
        //    38: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: aload_0        
        //    43: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //    46: goto            53
        //    49: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload           4
        //    55: lload_2        
        //    56: lconst_0       
        //    57: lcmp           
        //    58: ifle            93
        //    61: ifnull          85
        //    64: ifnull          199
        //    67: goto            74
        //    70: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: aload_0        
        //    75: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CO:Lorg/bukkit/Material;
        //    78: goto            85
        //    81: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: lload_2        
        //    86: lconst_0       
        //    87: lcmp           
        //    88: iflt            117
        //    91: aload           4
        //    93: ifnull          117
        //    96: ifnull          199
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_0        
        //   107: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:Lorg/bukkit/Material;
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   120: aload           4
        //   122: ifnull          194
        //   125: ifeq            193
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_0        
        //   136: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cb:Lorg/bukkit/Material;
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   142: aload           4
        //   144: ifnull          194
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: ifeq            193
        //   157: goto            164
        //   160: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: aload_0        
        //   165: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CO:Lorg/bukkit/Material;
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   171: aload           4
        //   173: ifnull          194
        //   176: goto            183
        //   179: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: ifne            197
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: iconst_1       
        //   194: goto            198
        //   197: iconst_0       
        //   198: ireturn        
        //   199: iconst_0       
        //   200: ireturn        
        //    StackMapTable: 00 1B FF 00 26 00 04 07 00 02 07 01 FC 04 07 01 FD 00 01 07 01 CD 03 46 07 01 CD 43 07 03 1E 50 07 01 CD 03 46 07 01 CD 43 07 03 1E FF 00 07 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 07 03 1E 07 01 FD 48 07 01 CD 03 46 07 01 CD 43 07 03 1E 4D 07 01 CD 03 4E 07 01 CD 43 01 45 07 01 CD 03 4E 07 01 CD 43 01 45 07 01 CD 03 40 01 02 40 01 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  32     46     49     53     Ljava/lang/RuntimeException;
        //  53     67     70     74     Ljava/lang/RuntimeException;
        //  64     78     81     85     Ljava/lang/RuntimeException;
        //  85     99     102    106    Ljava/lang/RuntimeException;
        //  96     110    113    117    Ljava/lang/RuntimeException;
        //  117    128    131    135    Ljava/lang/RuntimeException;
        //  125    147    150    154    Ljava/lang/RuntimeException;
        //  135    157    160    164    Ljava/lang/RuntimeException;
        //  154    176    179    183    Ljava/lang/RuntimeException;
        //  164    186    189    193    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0135:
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
    
    public boolean Vulcan_w(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: pop            
        //    23: lload_2        
        //    24: bipush          16
        //    26: lshl           
        //    27: iload           4
        //    29: i2l            
        //    30: bipush          48
        //    32: lshl           
        //    33: bipush          48
        //    35: lushr          
        //    36: lor            
        //    37: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    40: lxor           
        //    41: lstore          5
        //    43: lload           5
        //    45: dup2           
        //    46: ldc2_w          35045329615881
        //    49: lxor           
        //    50: lstore          7
        //    52: pop2           
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    56: astore          9
        //    58: iconst_0       
        //    59: anewarray       Ljava/lang/Object;
        //    62: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //    65: ifeq            265
        //    68: aload_0        
        //    69: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //    72: aload           9
        //    74: lload_2        
        //    75: lconst_0       
        //    76: lcmp           
        //    77: iflt            118
        //    80: ifnull          111
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: ifnull          263
        //    93: goto            100
        //    96: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_El:Ljava/util/List;
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: iload           4
        //   113: ifgt            142
        //   116: aload           9
        //   118: ifnull          142
        //   121: ifnull          263
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //   135: goto            142
        //   138: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   147: lload           7
        //   149: dup2_x2        
        //   150: pop2           
        //   151: iconst_3       
        //   152: anewarray       Ljava/lang/Object;
        //   155: dup_x1         
        //   156: swap           
        //   157: iconst_2       
        //   158: swap           
        //   159: aastore        
        //   160: dup_x1         
        //   161: swap           
        //   162: iconst_1       
        //   163: swap           
        //   164: aastore        
        //   165: dup_x2         
        //   166: dup_x2         
        //   167: pop            
        //   168: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   171: iconst_0       
        //   172: swap           
        //   173: aastore        
        //   174: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   177: aload           9
        //   179: lload_2        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: iflt            246
        //   185: ifnull          244
        //   188: ifeq            263
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_El:Ljava/util/List;
        //   202: lload           7
        //   204: dup2_x1        
        //   205: pop2           
        //   206: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   211: iconst_3       
        //   212: anewarray       Ljava/lang/Object;
        //   215: dup_x1         
        //   216: swap           
        //   217: iconst_2       
        //   218: swap           
        //   219: aastore        
        //   220: dup_x1         
        //   221: swap           
        //   222: iconst_1       
        //   223: swap           
        //   224: aastore        
        //   225: dup_x2         
        //   226: dup_x2         
        //   227: pop            
        //   228: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   231: iconst_0       
        //   232: swap           
        //   233: aastore        
        //   234: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: aload           9
        //   246: ifnull          260
        //   249: ifeq            263
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: iconst_1       
        //   260: goto            264
        //   263: iconst_0       
        //   264: ireturn        
        //   265: aload_0        
        //   266: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //   269: iload           4
        //   271: ifgt            300
        //   274: aload           9
        //   276: ifnull          300
        //   279: ifnull          354
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: aload_0        
        //   290: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CP:Ljava/util/List;
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   305: lload           7
        //   307: dup2_x2        
        //   308: pop2           
        //   309: iconst_3       
        //   310: anewarray       Ljava/lang/Object;
        //   313: dup_x1         
        //   314: swap           
        //   315: iconst_2       
        //   316: swap           
        //   317: aastore        
        //   318: dup_x1         
        //   319: swap           
        //   320: iconst_1       
        //   321: swap           
        //   322: aastore        
        //   323: dup_x2         
        //   324: dup_x2         
        //   325: pop            
        //   326: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   329: iconst_0       
        //   330: swap           
        //   331: aastore        
        //   332: invokestatic    me/frep/vulcan/spigot/Vulcan__m.Vulcan_T:([Ljava/lang/Object;)Z
        //   335: aload           9
        //   337: ifnull          351
        //   340: ifeq            354
        //   343: goto            350
        //   346: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   349: athrow         
        //   350: iconst_1       
        //   351: goto            355
        //   354: iconst_0       
        //   355: ireturn        
        //    StackMapTable: 00 1F FF 00 56 00 07 07 00 02 07 01 FC 04 01 04 04 07 01 FD 00 01 07 01 CD 43 07 03 8E 45 07 01 CD 03 46 07 01 CD 43 07 03 8E FF 00 06 00 07 07 00 02 07 01 FC 04 01 04 04 07 01 FD 00 02 07 03 8E 07 01 FD 48 07 01 CD 03 46 07 01 CD 43 07 03 8E 73 07 01 CD 03 69 07 01 CD 43 01 FF 00 01 00 07 07 00 02 07 01 FC 04 01 04 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 40 01 02 40 01 00 53 07 01 CD 03 46 07 01 CD 43 07 03 8E 6D 07 01 CD 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  58     83     86     90     Ljava/lang/RuntimeException;
        //  68     93     96     100    Ljava/lang/RuntimeException;
        //  90     104    107    111    Ljava/lang/RuntimeException;
        //  111    124    127    131    Ljava/lang/RuntimeException;
        //  121    135    138    142    Ljava/lang/RuntimeException;
        //  142    191    194    198    Ljava/lang/RuntimeException;
        //  188    237    240    244    Ljava/lang/RuntimeException;
        //  244    252    255    259    Ljava/lang/RuntimeException;
        //  265    282    285    289    Ljava/lang/RuntimeException;
        //  279    293    296    300    Ljava/lang/RuntimeException;
        //  300    343    346    350    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public double Vulcan_c(final Object[] array) {
        return Math.abs(this.Vulcan_y - this.Vulcan_Q);
    }
    
    public void Vulcan_U(final Object[] array) {
        this.Vulcan_Ct = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
        this.Vulcan_zf = 0;
    }
    
    public void Vulcan_nY(final Object[] array) {
        this.Vulcan_jy = 0;
        this.Vulcan_zh = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    private void Vulcan_no(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          136185847533779
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          86298315291492
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          64499645999676
        //    37: lxor           
        //    38: lstore          8
        //    40: pop2           
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    44: astore          10
        //    46: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yl:Z
        //    49: aload           10
        //    51: ifnull          93
        //    54: ifeq            108
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: lload           6
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //    82: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_q9:D
        //    85: dcmpg          
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: aload           10
        //    95: ifnull          193
        //    98: ifge            109
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: return         
        //   109: aload_0        
        //   110: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/Object;
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //   120: bipush          7
        //   122: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   125: dup            
        //   126: iconst_0       
        //   127: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   130: aastore        
        //   131: dup            
        //   132: iconst_1       
        //   133: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   136: aastore        
        //   137: dup            
        //   138: iconst_2       
        //   139: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND_MODERN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   142: aastore        
        //   143: dup            
        //   144: iconst_3       
        //   145: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   148: aastore        
        //   149: dup            
        //   150: iconst_4       
        //   151: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   154: aastore        
        //   155: dup            
        //   156: iconst_5       
        //   157: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   160: aastore        
        //   161: dup            
        //   162: bipush          6
        //   164: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   167: aastore        
        //   168: lload           4
        //   170: dup2_x1        
        //   171: pop2           
        //   172: iconst_2       
        //   173: anewarray       Ljava/lang/Object;
        //   176: dup_x1         
        //   177: swap           
        //   178: iconst_1       
        //   179: swap           
        //   180: aastore        
        //   181: dup_x2         
        //   182: dup_x2         
        //   183: pop            
        //   184: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   187: iconst_0       
        //   188: swap           
        //   189: aastore        
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //   193: istore          11
        //   195: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qU:Z
        //   198: aload           10
        //   200: lload_2        
        //   201: lconst_0       
        //   202: lcmp           
        //   203: ifle            265
        //   206: ifnull          263
        //   209: ifeq            260
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload_0        
        //   220: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   223: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   226: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   229: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   232: bipush          12
        //   234: aaload         
        //   235: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   238: aload           10
        //   240: ifnull          379
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: ifne            378
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iT:Z
        //   263: aload           10
        //   265: lload_2        
        //   266: lconst_0       
        //   267: lcmp           
        //   268: ifle            365
        //   271: ifnull          363
        //   274: ifeq            328
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: aload_0        
        //   285: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   288: iconst_0       
        //   289: anewarray       Ljava/lang/Object;
        //   292: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   295: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   300: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y:Ljava/lang/String;
        //   303: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   306: aload           10
        //   308: ifnull          379
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: ifne            378
        //   321: goto            328
        //   324: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: aload_0        
        //   329: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   332: iconst_0       
        //   333: anewarray       Ljava/lang/Object;
        //   336: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   339: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   344: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        //   347: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   350: bipush          14
        //   352: aaload         
        //   353: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: aload           10
        //   365: ifnull          379
        //   368: ifeq            382
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: iconst_1       
        //   379: goto            383
        //   382: iconst_0       
        //   383: istore          12
        //   385: aload_0        
        //   386: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //   389: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rC:I
        //   392: aload           10
        //   394: lload_2        
        //   395: lconst_0       
        //   396: lcmp           
        //   397: ifle            427
        //   400: ifnull          425
        //   403: if_icmple       471
        //   406: goto            413
        //   409: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: aload_0        
        //   414: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Cd:I
        //   417: iconst_1       
        //   418: goto            425
        //   421: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   424: athrow         
        //   425: aload           10
        //   427: ifnull          464
        //   430: if_icmplt       471
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: aload_0        
        //   441: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:I
        //   444: aload           10
        //   446: ifnull          468
        //   449: goto            456
        //   452: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   455: athrow         
        //   456: iconst_1       
        //   457: goto            464
        //   460: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   463: athrow         
        //   464: if_icmplt       471
        //   467: iconst_1       
        //   468: goto            472
        //   471: iconst_0       
        //   472: istore          13
        //   474: iload           13
        //   476: aload           10
        //   478: ifnull          1214
        //   481: ifeq            1189
        //   484: goto            491
        //   487: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   490: athrow         
        //   491: iload           11
        //   493: aload           10
        //   495: ifnull          1214
        //   498: goto            505
        //   501: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   504: athrow         
        //   505: ifne            1189
        //   508: goto            515
        //   511: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   514: athrow         
        //   515: iload           12
        //   517: aload           10
        //   519: ifnull          1214
        //   522: goto            529
        //   525: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   528: athrow         
        //   529: ifne            1189
        //   532: goto            539
        //   535: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   538: athrow         
        //   539: aload_0        
        //   540: dup            
        //   541: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z4:D
        //   544: dconst_1       
        //   545: dadd           
        //   546: dup2_x1        
        //   547: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z4:D
        //   550: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_U:D
        //   553: dcmpl          
        //   554: aload           10
        //   556: lload_2        
        //   557: lconst_0       
        //   558: lcmp           
        //   559: iflt            587
        //   562: ifnull          585
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: ifle            1229
        //   575: goto            582
        //   578: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   581: athrow         
        //   582: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rb:Z
        //   585: aload           10
        //   587: ifnull          660
        //   590: ifeq            657
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: new             Lme/frep/vulcan/api/event/VulcanGhostBlockEvent;
        //   603: dup            
        //   604: aload_0        
        //   605: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   608: iconst_0       
        //   609: anewarray       Ljava/lang/Object;
        //   612: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   615: invokespecial   me/frep/vulcan/api/event/VulcanGhostBlockEvent.<init>:(Lorg/bukkit/entity/Player;)V
        //   618: astore          14
        //   620: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   623: aload           14
        //   625: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //   630: aload           14
        //   632: invokevirtual   me/frep/vulcan/api/event/VulcanGhostBlockEvent.isCancelled:()Z
        //   635: aload           10
        //   637: lload_2        
        //   638: lconst_0       
        //   639: lcmp           
        //   640: iflt            662
        //   643: ifnull          660
        //   646: ifeq            657
        //   649: goto            656
        //   652: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   655: athrow         
        //   656: return         
        //   657: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yv:Z
        //   660: aload           10
        //   662: ifnull          706
        //   665: ifeq            703
        //   668: goto            675
        //   671: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   674: athrow         
        //   675: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   678: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   681: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   684: aload_0        
        //   685: invokedynamic   BootstrapMethod #6, run:(Lme/frep/vulcan/spigot/Vulcan_QO;)Ljava/lang/Runnable;
        //   690: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   695: pop            
        //   696: goto            703
        //   699: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   702: athrow         
        //   703: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iH:Z
        //   706: ifne            712
        //   709: goto            754
        //   712: aload_0        
        //   713: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   716: iconst_1       
        //   717: iconst_1       
        //   718: anewarray       Ljava/lang/Object;
        //   721: dup_x1         
        //   722: swap           
        //   723: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   726: iconst_0       
        //   727: swap           
        //   728: aastore        
        //   729: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_r:([Ljava/lang/Object;)V
        //   732: aload_0        
        //   733: iconst_0       
        //   734: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jg:I
        //   737: aload_0        
        //   738: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   741: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   744: iconst_0       
        //   745: anewarray       Ljava/lang/Object;
        //   748: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   751: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C7:I
        //   754: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ML:Z
        //   757: aload           10
        //   759: lload_2        
        //   760: lconst_0       
        //   761: lcmp           
        //   762: iflt            838
        //   765: ifnull          830
        //   768: ifeq            827
        //   771: goto            778
        //   774: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   777: athrow         
        //   778: aload_0        
        //   779: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   782: iconst_0       
        //   783: anewarray       Ljava/lang/Object;
        //   786: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   789: lload           8
        //   791: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qT:Ljava/lang/String;
        //   794: iconst_2       
        //   795: anewarray       Ljava/lang/Object;
        //   798: dup_x1         
        //   799: swap           
        //   800: iconst_1       
        //   801: swap           
        //   802: aastore        
        //   803: dup_x2         
        //   804: dup_x2         
        //   805: pop            
        //   806: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   809: iconst_0       
        //   810: swap           
        //   811: aastore        
        //   812: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   815: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   820: goto            827
        //   823: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   826: athrow         
        //   827: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iA:Z
        //   830: lload_2        
        //   831: lconst_0       
        //   832: lcmp           
        //   833: iflt            1000
        //   836: aload           10
        //   838: ifnull          1000
        //   841: ifeq            997
        //   844: goto            851
        //   847: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   850: athrow         
        //   851: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   854: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   857: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iI:Ljava/lang/String;
        //   860: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   863: iconst_3       
        //   864: aaload         
        //   865: aload_0        
        //   866: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jR:I
        //   869: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   872: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   875: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   878: bipush          7
        //   880: aaload         
        //   881: aload_0        
        //   882: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EN:I
        //   885: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   888: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   891: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   894: bipush          9
        //   896: aaload         
        //   897: aload_0        
        //   898: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CD:I
        //   901: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   904: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   907: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   910: bipush          13
        //   912: aaload         
        //   913: aload_0        
        //   914: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //   917: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   920: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   923: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   926: bipush          15
        //   928: aaload         
        //   929: aload_0        
        //   930: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   933: iconst_0       
        //   934: anewarray       Ljava/lang/Object;
        //   937: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   940: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   945: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
        //   950: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   953: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   956: bipush          6
        //   958: aaload         
        //   959: aload_0        
        //   960: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   963: iconst_0       
        //   964: anewarray       Ljava/lang/Object;
        //   967: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   970: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   975: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   978: iconst_1       
        //   979: anewarray       Ljava/lang/Object;
        //   982: dup_x1         
        //   983: swap           
        //   984: iconst_0       
        //   985: swap           
        //   986: aastore        
        //   987: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //   990: goto            997
        //   993: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   996: athrow         
        //   997: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r5:Z
        //  1000: ifeq            1168
        //  1003: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1006: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1009: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getLogger:()Ljava/util/logging/Logger;
        //  1012: getstatic       java/util/logging/Level.INFO:Ljava/util/logging/Level;
        //  1015: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iw:Ljava/lang/String;
        //  1018: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //  1021: iconst_0       
        //  1022: aaload         
        //  1023: aload_0        
        //  1024: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //  1027: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1030: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1033: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //  1036: bipush          11
        //  1038: aaload         
        //  1039: aload_0        
        //  1040: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1043: iconst_0       
        //  1044: anewarray       Ljava/lang/Object;
        //  1047: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1050: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1055: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1058: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //  1061: iconst_1       
        //  1062: aaload         
        //  1063: aload_0        
        //  1064: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1067: iconst_0       
        //  1068: anewarray       Ljava/lang/Object;
        //  1071: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1074: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //  1079: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
        //  1084: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1087: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //  1090: iconst_2       
        //  1091: aaload         
        //  1092: aload_0        
        //  1093: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CD:I
        //  1096: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1099: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1102: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //  1105: bipush          10
        //  1107: aaload         
        //  1108: aload_0        
        //  1109: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EN:I
        //  1112: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1115: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1118: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //  1121: iconst_4       
        //  1122: aaload         
        //  1123: aload_0        
        //  1124: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jR:I
        //  1127: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1130: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1133: lload           8
        //  1135: dup2_x1        
        //  1136: pop2           
        //  1137: iconst_2       
        //  1138: anewarray       Ljava/lang/Object;
        //  1141: dup_x1         
        //  1142: swap           
        //  1143: iconst_1       
        //  1144: swap           
        //  1145: aastore        
        //  1146: dup_x2         
        //  1147: dup_x2         
        //  1148: pop            
        //  1149: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1152: iconst_0       
        //  1153: swap           
        //  1154: aastore        
        //  1155: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  1158: invokevirtual   java/util/logging/Logger.log:(Ljava/util/logging/Level;Ljava/lang/String;)V
        //  1161: goto            1168
        //  1164: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1167: athrow         
        //  1168: aload_0        
        //  1169: iconst_0       
        //  1170: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //  1173: aload_0        
        //  1174: dconst_0       
        //  1175: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z4:D
        //  1178: lload_2        
        //  1179: lconst_0       
        //  1180: lcmp           
        //  1181: iflt            1189
        //  1184: aload           10
        //  1186: ifnonnull       1229
        //  1189: aload_0        
        //  1190: aload           10
        //  1192: ifnull          1218
        //  1195: goto            1202
        //  1198: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1201: athrow         
        //  1202: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z4:D
        //  1205: dconst_0       
        //  1206: dcmpl          
        //  1207: goto            1214
        //  1210: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1213: athrow         
        //  1214: ifle            1229
        //  1217: aload_0        
        //  1218: dup            
        //  1219: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z4:D
        //  1222: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qB:D
        //  1225: dsub           
        //  1226: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z4:D
        //  1229: return         
        //    StackMapTable: 00 5E FF 00 3C 00 07 07 00 02 07 01 FC 04 04 04 04 07 01 FD 00 01 07 01 CD 03 58 07 01 CD 43 01 4A 07 01 CD 03 00 F7 00 53 01 FF 00 15 00 08 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 00 01 07 01 CD 03 5A 07 01 CD 43 01 45 07 01 CD 03 42 01 FF 00 01 00 08 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 00 02 01 07 01 FD 4E 07 01 CD 03 5D 07 01 CD 43 01 45 07 01 CD 03 5E 07 01 CD 43 01 FF 00 01 00 08 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 00 02 01 07 01 FD 48 07 01 CD 03 40 01 02 40 01 FF 00 19 00 09 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 00 01 07 01 CD 03 47 07 01 CD FF 00 03 00 09 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 00 02 01 01 FF 00 01 00 09 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 00 03 01 01 07 01 FD 48 07 01 CD 03 4B 07 01 CD 43 01 43 07 01 CD FF 00 03 00 09 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 00 02 01 01 43 01 02 40 01 FF 00 0E 00 0A 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 01 00 01 07 01 CD 03 49 07 01 CD 43 01 45 07 01 CD 03 49 07 01 CD 43 01 45 07 01 CD 03 5C 07 01 CD 43 01 45 07 01 CD 03 42 01 FF 00 01 00 0A 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 01 00 02 01 07 01 FD 48 07 01 CD 03 FF 00 33 00 0B 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 01 07 06 D4 00 01 07 01 CD 03 FA 00 00 42 01 FF 00 01 00 0A 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 01 00 02 01 07 01 FD 48 07 01 CD 03 57 07 01 CD 03 42 01 05 29 53 07 01 CD 03 6C 07 01 CD 03 42 01 FF 00 07 00 0A 07 00 02 07 01 FC 04 04 04 04 07 01 FD 01 01 01 00 02 01 07 01 FD 48 07 01 CD 03 F7 00 8D 07 01 CD 03 42 01 F7 00 A3 07 01 CD 03 14 48 07 01 CD 43 07 00 02 47 07 01 CD 43 01 43 07 00 02 0A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     57     60     64     Ljava/lang/RuntimeException;
        //  54     86     89     93     Ljava/lang/RuntimeException;
        //  93     101    104    108    Ljava/lang/RuntimeException;
        //  195    212    215    219    Ljava/lang/RuntimeException;
        //  209    243    246    250    Ljava/lang/RuntimeException;
        //  219    253    256    260    Ljava/lang/RuntimeException;
        //  263    277    280    284    Ljava/lang/RuntimeException;
        //  274    311    314    318    Ljava/lang/RuntimeException;
        //  284    321    324    328    Ljava/lang/RuntimeException;
        //  318    356    359    363    Ljava/lang/RuntimeException;
        //  363    371    374    378    Ljava/lang/RuntimeException;
        //  385    406    409    413    Ljava/lang/RuntimeException;
        //  403    418    421    425    Ljava/lang/RuntimeException;
        //  425    433    436    440    Ljava/lang/RuntimeException;
        //  430    449    452    456    Ljava/lang/RuntimeException;
        //  440    457    460    464    Ljava/lang/RuntimeException;
        //  474    484    487    491    Ljava/lang/RuntimeException;
        //  481    498    501    505    Ljava/lang/RuntimeException;
        //  491    508    511    515    Ljava/lang/RuntimeException;
        //  505    522    525    529    Ljava/lang/RuntimeException;
        //  515    532    535    539    Ljava/lang/RuntimeException;
        //  529    565    568    572    Ljava/lang/RuntimeException;
        //  539    575    578    582    Ljava/lang/RuntimeException;
        //  585    593    596    600    Ljava/lang/RuntimeException;
        //  620    649    652    656    Ljava/lang/RuntimeException;
        //  660    668    671    675    Ljava/lang/RuntimeException;
        //  665    696    699    703    Ljava/lang/RuntimeException;
        //  754    771    774    778    Ljava/lang/RuntimeException;
        //  768    820    823    827    Ljava/lang/RuntimeException;
        //  830    844    847    851    Ljava/lang/RuntimeException;
        //  841    990    993    997    Ljava/lang/RuntimeException;
        //  1000   1161   1164   1168   Ljava/lang/RuntimeException;
        //  1168   1195   1198   1202   Ljava/lang/RuntimeException;
        //  1189   1207   1210   1214   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0219:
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
    
    public void Vulcan_F2(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketInTransaction wrappedPacketInTransaction = (WrappedPacketInTransaction)array[1];
        final long n = Vulcan_QO.a ^ longValue;
        final long l = n ^ 0x14A2B35C641AL;
        final long i = n ^ 0x18EB528F9C26L;
        final long j = n ^ 0x23E33E7FDE90L;
        final String[] vulcan_D = Vulcan_D();
        Map map2 = null;
        Short n3 = null;
        Label_0088: {
            Map map;
            Short n2;
            try {
                map = (map2 = this.Vulcan_Eh);
                n2 = (n3 = wrappedPacketInTransaction.Vulcan_g(new Object[0]));
                if (vulcan_D == null) {
                    break Label_0088;
                }
                final boolean b = map.containsKey(n2);
                if (b) {
                    break Label_0088;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = map.containsKey(n2);
                if (!b) {
                    return;
                }
                this.Vulcan_Ea = 0;
                map2 = this.Vulcan_Eh;
                n3 = wrappedPacketInTransaction.Vulcan_g(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = map2.get(n3);
        Label_0143: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities2 = wrappedPacketOutAbilities;
                if (vulcan_D == null) {
                    return;
                }
                if (wrappedPacketOutAbilities2 != null) {
                    break Label_0143;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
            return;
        }
        this.Vulcan_jf = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
        this.Vulcan_zH = wrappedPacketOutAbilities.Vulcan_B(new Object[] { j });
        this.Vulcan_CF = wrappedPacketOutAbilities.Vulcan_D(new Object[] { l }) * 2.0f;
        this.Vulcan_u = wrappedPacketOutAbilities.Vulcan_G(new Object[] { i }) * 2.0f;
        this.Vulcan_Eh.remove(wrappedPacketInTransaction.Vulcan_g(new Object[0]));
    }
    
    public void Vulcan_gg(final Object[] array) {
        final WrappedPacketInPong wrappedPacketInPong = (WrappedPacketInPong)array[0];
        final long n = Vulcan_QO.a ^ (long)array[1];
        final long l = n ^ 0x6B826CABAD49L;
        final long i = n ^ 0x61915C9E5A1FL;
        final long j = n ^ 0x67CB8D785575L;
        final long k = n ^ 0x5CC3E18817C3L;
        final String[] vulcan_D = Vulcan_D();
        final short s = (short)wrappedPacketInPong.Vulcan__(new Object[] { i });
        final String[] array2 = vulcan_D;
        Map map2 = null;
        Short n3 = null;
        Label_0111: {
            Map map;
            Short n2;
            try {
                map = (map2 = this.Vulcan_Eh);
                n2 = (n3 = s);
                if (array2 == null) {
                    break Label_0111;
                }
                final boolean b = map.containsKey(n2);
                if (b) {
                    break Label_0111;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = map.containsKey(n2);
                if (!b) {
                    return;
                }
                this.Vulcan_Ea = 0;
                map2 = this.Vulcan_Eh;
                n3 = s;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = map2.get(n3);
        Label_0160: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities2 = wrappedPacketOutAbilities;
                if (array2 == null) {
                    return;
                }
                if (wrappedPacketOutAbilities2 != null) {
                    break Label_0160;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
            return;
        }
        this.Vulcan_jf = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
        this.Vulcan_zH = wrappedPacketOutAbilities.Vulcan_B(new Object[] { k });
        this.Vulcan_CF = wrappedPacketOutAbilities.Vulcan_D(new Object[] { l }) * 2.0f;
        this.Vulcan_u = wrappedPacketOutAbilities.Vulcan_G(new Object[] { j }) * 2.0f;
        this.Vulcan_Eh.remove(s);
    }
    
    public void Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = (WrappedPacketOutAbilities)array[1];
        final long n2;
        final long n = n2 = (Vulcan_QO.a ^ longValue);
        final long l = n2 ^ 0x45CC8CC8FDD9L;
        final long n3 = n2 ^ 0x35629AF5567BL;
        ++this.Vulcan_U;
        final String[] vulcan_D = Vulcan_D();
        ++this.Vulcan_C8;
        final String[] array2 = vulcan_D;
        Label_0209: {
            Label_0154: {
                Label_0130: {
                    short n5 = 0;
                    short n7 = 0;
                    Label_0105: {
                        Label_0091: {
                            short n4;
                            short n6;
                            try {
                                n4 = (n5 = this.Vulcan_U);
                                n6 = (n7 = -29769);
                                if (array2 == null) {
                                    break Label_0130;
                                }
                                if (n4 > n6) {
                                    break Label_0091;
                                }
                                break Label_0105;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (n4 > n6) {
                                    this.Vulcan_U = -30768;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            final short vulcan_G = n5 = this.Vulcan_C8;
                            if (n <= 0L || array2 == null) {
                                break Label_0154;
                            }
                            n7 = -29769;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n5 > n7) {
                            this.Vulcan_C8 = -30768;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                final short vulcan_G = (short)(Vulcan_sT.Vulcan_G(new Object[0]) ? 1 : 0);
                try {
                    if (vulcan_G == 0) {
                        break Label_0209;
                    }
                    final Vulcan_QO vulcan_QO = this;
                    final Vulcan_eR vulcan_eR = vulcan_QO.Vulcan_zj;
                    final Vulcan_QO vulcan_QO2 = this;
                    final short n8 = vulcan_QO2.Vulcan_C8;
                    final long n9 = n3;
                    final int n10 = 2;
                    final Object[] array3 = new Object[n10];
                    final Long n11 = n9;
                    final int n12 = 1;
                    array3[n12] = n11;
                    final Integer n13 = (Integer)n8;
                    final int n14 = 0;
                    array3[n14] = n13;
                    vulcan_eR.Vulcan_d(array3);
                    final String[] array4 = array2;
                    final long n15 = n;
                    final long n16 = 0L;
                    final long n17 = lcmp(n15, n16);
                    if (n17 < 0) {
                        return;
                    }
                    if (array4 == null) {
                        break Label_0209;
                    }
                    break Label_0209;
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            try {
                final Vulcan_QO vulcan_QO = this;
                final Vulcan_eR vulcan_eR = vulcan_QO.Vulcan_zj;
                final Vulcan_QO vulcan_QO2 = this;
                final short n8 = vulcan_QO2.Vulcan_C8;
                final long n9 = n3;
                final int n10 = 2;
                final Object[] array3 = new Object[n10];
                final Long n11 = n9;
                final int n12 = 1;
                array3[n12] = n11;
                final Integer n13 = (Integer)n8;
                final int n14 = 0;
                array3[n14] = n13;
                vulcan_eR.Vulcan_d(array3);
                final String[] array4 = array2;
                final long n15 = n;
                final long n16 = 0L;
                final long n17 = lcmp(n15, n16);
                if (n17 < 0) {
                    return;
                }
                if (array4 == null) {
                    this.Vulcan_zj.Vulcan_R(new Object[] { this.Vulcan_U, l });
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
        this.Vulcan_Eh.put(this.Vulcan_U, wrappedPacketOutAbilities);
    }
    
    public boolean Vulcan_s(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: astore          4
        //    23: iconst_0       
        //    24: anewarray       Ljava/lang/Object;
        //    27: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //    30: ifeq            156
        //    33: aload_0        
        //    34: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //    37: lload_2        
        //    38: lconst_0       
        //    39: lcmp           
        //    40: ifle            76
        //    43: aload           4
        //    45: ifnull          76
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: ifnull          154
        //    58: goto            65
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload_0        
        //    66: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: invokeinterface java/util/List.isEmpty:()Z
        //    81: aload           4
        //    83: lload_2        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: iflt            137
        //    89: ifnull          135
        //    92: ifne            154
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //   106: bipush          16
        //   108: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   113: checkcast       Lorg/bukkit/Material;
        //   116: iconst_1       
        //   117: anewarray       Ljava/lang/Object;
        //   120: dup_x1         
        //   121: swap           
        //   122: iconst_0       
        //   123: swap           
        //   124: aastore        
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jP:([Ljava/lang/Object;)Z
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload           4
        //   137: ifnull          151
        //   140: ifeq            154
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: iconst_1       
        //   151: goto            155
        //   154: iconst_0       
        //   155: ireturn        
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: ifle            192
        //   166: aload           4
        //   168: ifnull          192
        //   171: ifnull          270
        //   174: goto            181
        //   177: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_0        
        //   182: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: invokeinterface java/util/List.isEmpty:()Z
        //   197: aload           4
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: ifle            253
        //   205: ifnull          251
        //   208: ifne            270
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   222: bipush          16
        //   224: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   229: checkcast       Lorg/bukkit/Material;
        //   232: iconst_1       
        //   233: anewarray       Ljava/lang/Object;
        //   236: dup_x1         
        //   237: swap           
        //   238: iconst_0       
        //   239: swap           
        //   240: aastore        
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jP:([Ljava/lang/Object;)Z
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: aload           4
        //   253: ifnull          267
        //   256: ifeq            270
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: iconst_1       
        //   267: goto            271
        //   270: iconst_0       
        //   271: ireturn        
        //    StackMapTable: 00 1F FF 00 33 00 04 07 00 02 07 01 FC 04 07 01 FD 00 01 07 01 CD 43 07 03 8E 45 07 01 CD 03 46 07 01 CD 43 07 03 8E 55 07 01 CD 03 5C 07 01 CD 43 01 FF 00 01 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 40 01 02 40 01 00 54 07 01 CD 03 46 07 01 CD 43 07 03 8E 55 07 01 CD 03 5C 07 01 CD 43 01 FF 00 01 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     48     51     55     Ljava/lang/RuntimeException;
        //  33     58     61     65     Ljava/lang/RuntimeException;
        //  55     69     72     76     Ljava/lang/RuntimeException;
        //  76     95     98     102    Ljava/lang/RuntimeException;
        //  92     128    131    135    Ljava/lang/RuntimeException;
        //  135    143    146    150    Ljava/lang/RuntimeException;
        //  156    174    177    181    Ljava/lang/RuntimeException;
        //  171    185    188    192    Ljava/lang/RuntimeException;
        //  192    211    214    218    Ljava/lang/RuntimeException;
        //  208    244    247    251    Ljava/lang/RuntimeException;
        //  251    259    262    266    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    
    public boolean Vulcan_J(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: astore          4
        //    23: iconst_0       
        //    24: anewarray       Ljava/lang/Object;
        //    27: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //    30: ifeq            156
        //    33: aload_0        
        //    34: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //    37: lload_2        
        //    38: lconst_0       
        //    39: lcmp           
        //    40: ifle            76
        //    43: aload           4
        //    45: ifnull          76
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: ifnull          154
        //    58: goto            65
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload_0        
        //    66: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: invokeinterface java/util/List.isEmpty:()Z
        //    81: aload           4
        //    83: lload_2        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: iflt            137
        //    89: ifnull          135
        //    92: ifne            154
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zV:Ljava/util/List;
        //   106: bipush          16
        //   108: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   113: checkcast       Lorg/bukkit/Material;
        //   116: iconst_1       
        //   117: anewarray       Ljava/lang/Object;
        //   120: dup_x1         
        //   121: swap           
        //   122: iconst_0       
        //   123: swap           
        //   124: aastore        
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Q:([Ljava/lang/Object;)Z
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload           4
        //   137: ifnull          151
        //   140: ifeq            154
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: iconst_1       
        //   151: goto            155
        //   154: iconst_0       
        //   155: ireturn        
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: ifle            192
        //   166: aload           4
        //   168: ifnull          192
        //   171: ifnull          270
        //   174: goto            181
        //   177: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_0        
        //   182: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: invokeinterface java/util/List.isEmpty:()Z
        //   197: aload           4
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: ifle            253
        //   205: ifnull          251
        //   208: ifne            270
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:Ljava/util/List;
        //   222: bipush          16
        //   224: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   229: checkcast       Lorg/bukkit/Material;
        //   232: iconst_1       
        //   233: anewarray       Ljava/lang/Object;
        //   236: dup_x1         
        //   237: swap           
        //   238: iconst_0       
        //   239: swap           
        //   240: aastore        
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_Q:([Ljava/lang/Object;)Z
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: aload           4
        //   253: ifnull          267
        //   256: ifeq            270
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: iconst_1       
        //   267: goto            271
        //   270: iconst_0       
        //   271: ireturn        
        //    StackMapTable: 00 1F FF 00 33 00 04 07 00 02 07 01 FC 04 07 01 FD 00 01 07 01 CD 43 07 03 8E 45 07 01 CD 03 46 07 01 CD 43 07 03 8E 55 07 01 CD 03 5C 07 01 CD 43 01 FF 00 01 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 40 01 02 40 01 00 54 07 01 CD 03 46 07 01 CD 43 07 03 8E 55 07 01 CD 03 5C 07 01 CD 43 01 FF 00 01 00 04 07 00 02 07 01 FC 04 07 01 FD 00 02 01 07 01 FD 48 07 01 CD 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     48     51     55     Ljava/lang/RuntimeException;
        //  33     58     61     65     Ljava/lang/RuntimeException;
        //  55     69     72     76     Ljava/lang/RuntimeException;
        //  76     95     98     102    Ljava/lang/RuntimeException;
        //  92     128    131    135    Ljava/lang/RuntimeException;
        //  135    143    146    150    Ljava/lang/RuntimeException;
        //  156    174    177    181    Ljava/lang/RuntimeException;
        //  171    185    188    192    Ljava/lang/RuntimeException;
        //  192    211    214    218    Ljava/lang/RuntimeException;
        //  208    244    247    251    Ljava/lang/RuntimeException;
        //  251    259    262    266    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    
    public void Vulcan_h(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          77
        //    29: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C5:D
        //    32: aload_0        
        //    33: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j2:D
        //    36: dcmpg          
        //    37: ifge            71
        //    40: goto            47
        //    43: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    46: athrow         
        //    47: lload_2        
        //    48: lconst_0       
        //    49: lcmp           
        //    50: ifle            76
        //    53: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yj:Z
        //    56: ifeq            71
        //    59: goto            66
        //    62: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: return         
        //    67: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: aload_0        
        //    72: iconst_0       
        //    73: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jE:I
        //    76: aload_0        
        //    77: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    80: iconst_1       
        //    81: iconst_1       
        //    82: anewarray       Ljava/lang/Object;
        //    85: dup_x1         
        //    86: swap           
        //    87: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    90: iconst_0       
        //    91: swap           
        //    92: aastore        
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_r:([Ljava/lang/Object;)V
        //    96: return         
        //    StackMapTable: 00 08 FF 00 2B 00 04 07 00 02 07 01 FC 04 07 01 FD 00 01 07 01 CD 03 4E 07 01 CD 03 40 07 01 CD 03 04 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     40     43     47     Ljava/lang/RuntimeException;
        //  29     59     62     66     Ljava/lang/RuntimeException;
        //  47     67     67     71     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0047:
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
    
    public void Vulcan_nK(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QO.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          95284052449652
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    30: astore          6
        //    32: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iu:Z
        //    35: aload           6
        //    37: ifnull          156
        //    40: ifne            51
        //    43: goto            50
        //    46: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: return         
        //    51: aload_0        
        //    52: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    55: iconst_0       
        //    56: anewarray       Ljava/lang/Object;
        //    59: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //    62: bipush          10
        //    64: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //    67: dup            
        //    68: iconst_0       
        //    69: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //    72: aastore        
        //    73: dup            
        //    74: iconst_1       
        //    75: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //    78: aastore        
        //    79: dup            
        //    80: iconst_2       
        //    81: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //    84: aastore        
        //    85: dup            
        //    86: iconst_3       
        //    87: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //    90: aastore        
        //    91: dup            
        //    92: iconst_4       
        //    93: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    96: aastore        
        //    97: dup            
        //    98: iconst_5       
        //    99: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   102: aastore        
        //   103: dup            
        //   104: bipush          6
        //   106: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   109: aastore        
        //   110: dup            
        //   111: bipush          7
        //   113: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   116: aastore        
        //   117: dup            
        //   118: bipush          8
        //   120: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   123: aastore        
        //   124: dup            
        //   125: bipush          9
        //   127: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   130: aastore        
        //   131: lload           4
        //   133: dup2_x1        
        //   134: pop2           
        //   135: iconst_2       
        //   136: anewarray       Ljava/lang/Object;
        //   139: dup_x1         
        //   140: swap           
        //   141: iconst_1       
        //   142: swap           
        //   143: aastore        
        //   144: dup_x2         
        //   145: dup_x2         
        //   146: pop            
        //   147: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //   156: aload           6
        //   158: ifnull          254
        //   161: ifne            253
        //   164: goto            171
        //   167: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: aload_0        
        //   172: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   175: iconst_0       
        //   176: anewarray       Ljava/lang/Object;
        //   179: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tn:([Ljava/lang/Object;)I
        //   189: aload           6
        //   191: ifnull          254
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: bipush          20
        //   203: if_icmplt       253
        //   206: goto            213
        //   209: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: aload_0        
        //   214: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   217: iconst_0       
        //   218: anewarray       Ljava/lang/Object;
        //   221: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   224: iconst_0       
        //   225: anewarray       Ljava/lang/Object;
        //   228: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_e:([Ljava/lang/Object;)Z
        //   231: aload           6
        //   233: ifnull          254
        //   236: goto            243
        //   239: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: ifeq            257
        //   246: goto            253
        //   249: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: iconst_1       
        //   254: goto            258
        //   257: iconst_0       
        //   258: istore          7
        //   260: aload_0        
        //   261: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jb:D
        //   264: invokestatic    java/lang/Math.abs:(D)D
        //   267: ldc2_w          0.09800000190734881
        //   270: dsub           
        //   271: invokestatic    java/lang/Math.abs:(D)D
        //   274: dstore          8
        //   276: aload_0        
        //   277: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jb:D
        //   280: ldc2_w          -0.09000000357627869
        //   283: dcmpg          
        //   284: aload           6
        //   286: lload_2        
        //   287: lconst_0       
        //   288: lcmp           
        //   289: iflt            318
        //   292: ifnull          316
        //   295: ifge            753
        //   298: goto            305
        //   301: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   304: athrow         
        //   305: aload_0        
        //   306: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_z9:Z
        //   309: goto            316
        //   312: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   315: athrow         
        //   316: aload           6
        //   318: lload_2        
        //   319: lconst_0       
        //   320: lcmp           
        //   321: ifle            341
        //   324: ifnull          339
        //   327: ifne            753
        //   330: goto            337
        //   333: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   336: athrow         
        //   337: iload           7
        //   339: aload           6
        //   341: lload_2        
        //   342: lconst_0       
        //   343: lcmp           
        //   344: ifle            375
        //   347: ifnull          373
        //   350: ifne            753
        //   353: goto            360
        //   356: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   359: athrow         
        //   360: dload           8
        //   362: ldc2_w          0.005
        //   365: dcmpg          
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: aload           6
        //   375: lload_2        
        //   376: lconst_0       
        //   377: lcmp           
        //   378: iflt            419
        //   381: ifnull          417
        //   384: ifge            753
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: aload_0        
        //   395: dup            
        //   396: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jW:D
        //   399: dconst_1       
        //   400: dadd           
        //   401: dup2_x1        
        //   402: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jW:D
        //   405: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MQ:I
        //   408: i2d            
        //   409: dcmpl          
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: aload           6
        //   419: ifnull          738
        //   422: ifle            713
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: aload_0        
        //   433: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   436: iconst_0       
        //   437: anewarray       Ljava/lang/Object;
        //   440: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   443: iconst_0       
        //   444: anewarray       Ljava/lang/Object;
        //   447: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //   450: fstore          10
        //   452: aload_0        
        //   453: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   456: iconst_0       
        //   457: anewarray       Ljava/lang/Object;
        //   460: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   463: iconst_0       
        //   464: anewarray       Ljava/lang/Object;
        //   467: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   470: fstore          11
        //   472: new             Lorg/bukkit/Location;
        //   475: dup            
        //   476: aload_0        
        //   477: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:Lorg/bukkit/World;
        //   480: aload_0        
        //   481: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zD:D
        //   484: aload_0        
        //   485: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j2:D
        //   488: aload_0        
        //   489: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zL:D
        //   492: fload           10
        //   494: fload           11
        //   496: invokespecial   org/bukkit/Location.<init>:(Lorg/bukkit/World;DDDFF)V
        //   499: astore          12
        //   501: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   504: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   507: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   510: aload_0        
        //   511: aload           12
        //   513: invokedynamic   BootstrapMethod #7, run:(Lme/frep/vulcan/spigot/Vulcan_QO;Lorg/bukkit/Location;)Ljava/lang/Runnable;
        //   518: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   523: pop            
        //   524: aload           6
        //   526: lload_2        
        //   527: lconst_0       
        //   528: lcmp           
        //   529: ifle            710
        //   532: ifnull          702
        //   535: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qI:Ljava/lang/String;
        //   538: ldc_w           ""
        //   541: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   544: ifne            697
        //   547: goto            554
        //   550: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   553: athrow         
        //   554: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   557: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   560: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qI:Ljava/lang/String;
        //   563: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   566: iconst_4       
        //   567: aaload         
        //   568: aload_0        
        //   569: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jR:I
        //   572: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   575: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   578: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   581: bipush          10
        //   583: aaload         
        //   584: aload_0        
        //   585: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_EN:I
        //   588: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   591: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   597: iconst_2       
        //   598: aaload         
        //   599: aload_0        
        //   600: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CD:I
        //   603: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   606: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   609: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   612: iconst_0       
        //   613: aaload         
        //   614: aload_0        
        //   615: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_CQ:I
        //   618: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   621: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   624: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   627: iconst_1       
        //   628: aaload         
        //   629: aload_0        
        //   630: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   633: iconst_0       
        //   634: anewarray       Ljava/lang/Object;
        //   637: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   640: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   645: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
        //   650: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   653: getstatic       me/frep/vulcan/spigot/Vulcan_QO.b:[Ljava/lang/String;
        //   656: bipush          11
        //   658: aaload         
        //   659: aload_0        
        //   660: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_zj:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   663: iconst_0       
        //   664: anewarray       Ljava/lang/Object;
        //   667: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   670: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   675: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   678: iconst_1       
        //   679: anewarray       Ljava/lang/Object;
        //   682: dup_x1         
        //   683: swap           
        //   684: iconst_0       
        //   685: swap           
        //   686: aastore        
        //   687: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //   690: goto            697
        //   693: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   696: athrow         
        //   697: aload_0        
        //   698: dconst_0       
        //   699: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jW:D
        //   702: lload_2        
        //   703: lconst_0       
        //   704: lcmp           
        //   705: iflt            713
        //   708: aload           6
        //   710: ifnonnull       753
        //   713: aload_0        
        //   714: aload           6
        //   716: ifnull          742
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   725: athrow         
        //   726: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jW:D
        //   729: dconst_0       
        //   730: dcmpl          
        //   731: goto            738
        //   734: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   737: athrow         
        //   738: ifle            753
        //   741: aload_0        
        //   742: dup            
        //   743: getfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jW:D
        //   746: ldc2_w          0.025
        //   749: dsub           
        //   750: putfield        me/frep/vulcan/spigot/Vulcan_QO.Vulcan_jW:D
        //   753: return         
        //    StackMapTable: 00 33 FF 00 2E 00 05 07 00 02 07 01 FC 04 04 07 01 FD 00 01 07 01 CD 03 00 F7 00 68 01 4A 07 01 CD 03 59 07 01 CD 43 01 47 07 01 CD 03 59 07 01 CD 43 01 45 07 01 CD 03 40 01 02 40 01 FF 00 2A 00 07 07 00 02 07 01 FC 04 04 07 01 FD 01 03 00 01 07 01 CD 03 46 07 01 CD 43 01 FF 00 01 00 07 07 00 02 07 01 FC 04 04 07 01 FD 01 03 00 02 01 07 01 FD 4E 07 01 CD 03 41 01 FF 00 01 00 07 07 00 02 07 01 FC 04 04 07 01 FD 01 03 00 02 01 07 01 FD 4E 07 01 CD 03 48 07 01 CD 43 01 FF 00 01 00 07 07 00 02 07 01 FC 04 04 07 01 FD 01 03 00 02 01 07 01 FD 4E 07 01 CD 03 52 07 01 CD 43 01 FF 00 01 00 07 07 00 02 07 01 FC 04 04 07 01 FD 01 03 00 02 01 07 01 FD 48 07 01 CD 03 FF 00 75 00 0A 07 00 02 07 01 FC 04 04 07 01 FD 01 03 02 02 07 01 B4 00 01 07 01 CD 03 F7 00 8A 07 01 CD 03 04 47 07 01 FD F8 00 02 48 07 01 CD 43 07 00 02 47 07 01 CD 43 01 43 07 00 02 0A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     43     46     50     Ljava/lang/RuntimeException;
        //  156    164    167    171    Ljava/lang/RuntimeException;
        //  161    194    197    201    Ljava/lang/RuntimeException;
        //  171    206    209    213    Ljava/lang/RuntimeException;
        //  201    236    239    243    Ljava/lang/RuntimeException;
        //  213    246    249    253    Ljava/lang/RuntimeException;
        //  276    298    301    305    Ljava/lang/RuntimeException;
        //  295    309    312    316    Ljava/lang/RuntimeException;
        //  316    330    333    337    Ljava/lang/RuntimeException;
        //  339    353    356    360    Ljava/lang/RuntimeException;
        //  350    366    369    373    Ljava/lang/RuntimeException;
        //  373    387    390    394    Ljava/lang/RuntimeException;
        //  384    410    413    417    Ljava/lang/RuntimeException;
        //  417    425    428    432    Ljava/lang/RuntimeException;
        //  501    547    550    554    Ljava/lang/RuntimeException;
        //  535    690    693    697    Ljava/lang/RuntimeException;
        //  702    719    722    726    Ljava/lang/RuntimeException;
        //  713    731    734    738    Ljava/lang/RuntimeException;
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
    
    public Vulcan_eR Vulcan_c(final Object[] array) {
        return this.Vulcan_zj;
    }
    
    public boolean Vulcan_t(final Object[] array) {
        return this.Vulcan_jF;
    }
    
    public boolean Vulcan_ya(final Object[] array) {
        return this.Vulcan_s;
    }
    
    public boolean Vulcan_yR(final Object[] array) {
        return this.Vulcan_ze;
    }
    
    public boolean Vulcan_p(final Object[] array) {
        return this.Vulcan_Ca;
    }
    
    public boolean Vulcan_O(final Object[] array) {
        return this.Vulcan_jA;
    }
    
    public boolean Vulcan_e(final Object[] array) {
        return this.Vulcan_jV;
    }
    
    public boolean Vulcan__(final Object[] array) {
        return this.Vulcan_O;
    }
    
    public boolean Vulcan_b(final Object[] array) {
        return this.Vulcan_i;
    }
    
    public boolean Vulcan_yD(final Object[] array) {
        return this.Vulcan_q;
    }
    
    public boolean Vulcan_g(final Object[] array) {
        return this.Vulcan_E;
    }
    
    public boolean Vulcan_G(final Object[] array) {
        return this.Vulcan_Ck;
    }
    
    public boolean Vulcan_yy(final Object[] array) {
        return this.Vulcan_CS;
    }
    
    public boolean Vulcan_U(final Object[] array) {
        return this.Vulcan_r;
    }
    
    public boolean Vulcan_u(final Object[] array) {
        return this.Vulcan_v;
    }
    
    public boolean Vulcan_H(final Object[] array) {
        return this.Vulcan_z_;
    }
    
    public boolean Vulcan_yU(final Object[] array) {
        return this.Vulcan_B;
    }
    
    public boolean Vulcan_yH(final Object[] array) {
        return this.Vulcan_zm;
    }
    
    public boolean Vulcan_y8(final Object[] array) {
        return this.Vulcan_Cc;
    }
    
    public boolean Vulcan_yY(final Object[] array) {
        return this.Vulcan_c;
    }
    
    public boolean Vulcan_yL(final Object[] array) {
        return this.Vulcan_E4;
    }
    
    public boolean Vulcan_yq(final Object[] array) {
        return this.Vulcan_j3;
    }
    
    public boolean Vulcan_d(final Object[] array) {
        return this.Vulcan_js;
    }
    
    public boolean Vulcan_y4(final Object[] array) {
        return this.Vulcan_jw;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        return this.Vulcan_zU;
    }
    
    public boolean Vulcan_yw(final Object[] array) {
        return this.Vulcan_zy;
    }
    
    public boolean Vulcan_A(final Object[] array) {
        return this.Vulcan_zS;
    }
    
    public boolean Vulcan_yA(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public boolean Vulcan_pE(final Object[] array) {
        return this.Vulcan_jX;
    }
    
    public boolean Vulcan_yW(final Object[] array) {
        return this.Vulcan_w;
    }
    
    public boolean Vulcan_yG(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public boolean Vulcan_E(final Object[] array) {
        return this.Vulcan_jo;
    }
    
    public boolean Vulcan_pc(final Object[] array) {
        return this.Vulcan_Y;
    }
    
    public boolean Vulcan_c(final Object[] array) {
        return this.Vulcan_Cf;
    }
    
    public boolean Vulcan_yl(final Object[] array) {
        return this.Vulcan_Ce;
    }
    
    public boolean Vulcan_yV(final Object[] array) {
        return this.Vulcan_CE;
    }
    
    public boolean Vulcan_yk(final Object[] array) {
        return this.Vulcan_j_;
    }
    
    public boolean Vulcan_yh(final Object[] array) {
        return this.Vulcan_Cw;
    }
    
    public boolean Vulcan_x(final Object[] array) {
        return this.Vulcan_zR;
    }
    
    public boolean Vulcan_yn(final Object[] array) {
        return this.Vulcan_EO;
    }
    
    public boolean Vulcan_i(final Object[] array) {
        return this.Vulcan_zs;
    }
    
    public boolean Vulcan_yZ(final Object[] array) {
        return this.Vulcan_Cz;
    }
    
    public boolean Vulcan_R(final Object[] array) {
        return this.Vulcan_E8;
    }
    
    public boolean Vulcan_o(final Object[] array) {
        return this.Vulcan_CY;
    }
    
    public boolean Vulcan_h(final Object[] array) {
        return this.Vulcan_z9;
    }
    
    public boolean Vulcan_T(final Object[] array) {
        return this.Vulcan_Cv;
    }
    
    public boolean Vulcan_yg(final Object[] array) {
        return this.Vulcan_Cx;
    }
    
    public boolean Vulcan_yx(final Object[] array) {
        return this.Vulcan_jG;
    }
    
    public boolean Vulcan_y2(final Object[] array) {
        return this.Vulcan_CC;
    }
    
    public boolean Vulcan_y_(final Object[] array) {
        return this.Vulcan_R;
    }
    
    public boolean Vulcan_yO(final Object[] array) {
        return this.Vulcan_zG;
    }
    
    public boolean Vulcan_q(final Object[] array) {
        return this.Vulcan_C_;
    }
    
    public boolean Vulcan_V(final Object[] array) {
        return this.Vulcan_N;
    }
    
    public boolean Vulcan_l(final Object[] array) {
        return this.Vulcan_V;
    }
    
    public boolean Vulcan_S(final Object[] array) {
        return this.Vulcan_zX;
    }
    
    public boolean Vulcan_yX(final Object[] array) {
        return this.Vulcan_Em;
    }
    
    public boolean Vulcan_j(final Object[] array) {
        return this.Vulcan_CB;
    }
    
    public boolean Vulcan_yc(final Object[] array) {
        return this.Vulcan_f;
    }
    
    public boolean Vulcan_r(final Object[] array) {
        return this.Vulcan_zW;
    }
    
    public boolean Vulcan_f(final Object[] array) {
        return this.Vulcan_jn;
    }
    
    public boolean Vulcan_z(final Object[] array) {
        return this.Vulcan_Z;
    }
    
    public boolean Vulcan_y0(final Object[] array) {
        return this.Vulcan_Cg;
    }
    
    public boolean Vulcan_yE(final Object[] array) {
        return this.Vulcan_jP;
    }
    
    public boolean Vulcan_yT(final Object[] array) {
        return this.Vulcan_j0;
    }
    
    public boolean Vulcan_a(final Object[] array) {
        return this.Vulcan_jD;
    }
    
    public boolean Vulcan_N(final Object[] array) {
        return this.Vulcan_zZ;
    }
    
    public boolean Vulcan_v(final Object[] array) {
        return this.Vulcan_zr;
    }
    
    public boolean Vulcan_m(final Object[] array) {
        return this.Vulcan_jC;
    }
    
    public boolean Vulcan_yu(final Object[] array) {
        return this.Vulcan_jY;
    }
    
    public boolean Vulcan_yI(final Object[] array) {
        return this.Vulcan_zH;
    }
    
    public boolean Vulcan_L(final Object[] array) {
        return this.Vulcan_j1;
    }
    
    public boolean Vulcan_B(final Object[] array) {
        return this.Vulcan_jd;
    }
    
    public boolean Vulcan_W(final Object[] array) {
        return this.Vulcan_zQ;
    }
    
    public boolean Vulcan_yJ(final Object[] array) {
        return this.Vulcan_ju;
    }
    
    public boolean Vulcan_yB(final Object[] array) {
        return this.Vulcan_jM;
    }
    
    public boolean Vulcan_Y(final Object[] array) {
        return this.Vulcan_Co;
    }
    
    public boolean Vulcan_yt(final Object[] array) {
        return this.Vulcan_zx;
    }
    
    public boolean Vulcan_yj(final Object[] array) {
        return this.Vulcan_z1;
    }
    
    public boolean Vulcan_yS(final Object[] array) {
        return this.Vulcan_zN;
    }
    
    public boolean Vulcan_y7(final Object[] array) {
        return this.Vulcan_g;
    }
    
    public boolean Vulcan_y9(final Object[] array) {
        return this.Vulcan_jJ;
    }
    
    public boolean Vulcan_pX(final Object[] array) {
        return this.Vulcan_zA;
    }
    
    public boolean Vulcan_yQ(final Object[] array) {
        return this.Vulcan_X;
    }
    
    public boolean Vulcan_F(final Object[] array) {
        return this.Vulcan_zg;
    }
    
    public boolean Vulcan_yC(final Object[] array) {
        return this.Vulcan_z2;
    }
    
    public boolean Vulcan_ys(final Object[] array) {
        return this.Vulcan_H;
    }
    
    public boolean Vulcan_yN(final Object[] array) {
        return this.Vulcan_zw;
    }
    
    public boolean Vulcan_yo(final Object[] array) {
        return this.Vulcan_h;
    }
    
    public boolean Vulcan_pM(final Object[] array) {
        return this.Vulcan_CW;
    }
    
    public boolean Vulcan_X(final Object[] array) {
        return this.Vulcan_t;
    }
    
    public boolean Vulcan_Z(final Object[] array) {
        return this.Vulcan_zO;
    }
    
    public boolean Vulcan_y(final Object[] array) {
        return this.Vulcan_z;
    }
    
    public boolean Vulcan_I(final Object[] array) {
        return this.Vulcan_CH;
    }
    
    public boolean Vulcan_yK(final Object[] array) {
        return this.Vulcan_Cp;
    }
    
    public boolean Vulcan_n(final Object[] array) {
        return this.Vulcan_x;
    }
    
    public boolean Vulcan_yF(final Object[] array) {
        return this.Vulcan_ET;
    }
    
    public boolean Vulcan_ym(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public boolean Vulcan_y1(final Object[] array) {
        return this.Vulcan_zb;
    }
    
    public boolean Vulcan_yp(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public Location Vulcan_t(final Object[] array) {
        return this.Vulcan_CN;
    }
    
    public Location Vulcan_H(final Object[] array) {
        return this.Vulcan_j6;
    }
    
    public short Vulcan_H(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public short Vulcan_P(final Object[] array) {
        return this.Vulcan_C8;
    }
    
    public Map Vulcan_F(final Object[] array) {
        return this.Vulcan_Eh;
    }
    
    public boolean Vulcan_yf(final Object[] array) {
        return this.Vulcan_C;
    }
    
    public List Vulcan_K(final Object[] array) {
        return this.Vulcan_jp;
    }
    
    public Material Vulcan_G(final Object[] array) {
        return this.Vulcan_C9;
    }
    
    public Material Vulcan_L(final Object[] array) {
        return this.Vulcan_z8;
    }
    
    public Material Vulcan_n(final Object[] array) {
        return this.Vulcan_C2;
    }
    
    public List Vulcan_w(final Object[] array) {
        return this.Vulcan_D;
    }
    
    public List Vulcan_p(final Object[] array) {
        return this.Vulcan_CP;
    }
    
    public List Vulcan_t(final Object[] array) {
        return this.Vulcan_Ef;
    }
    
    public List Vulcan_U(final Object[] array) {
        return this.Vulcan_I;
    }
    
    public List Vulcan_k(final Object[] array) {
        return this.Vulcan_Cq;
    }
    
    public List Vulcan_y(final Object[] array) {
        return this.Vulcan_zV;
    }
    
    public List Vulcan_Q(final Object[] array) {
        return this.Vulcan_zJ;
    }
    
    public List Vulcan_m(final Object[] array) {
        return this.Vulcan_El;
    }
    
    public Material Vulcan_o(final Object[] array) {
        return this.Vulcan_b;
    }
    
    public Material Vulcan_h(final Object[] array) {
        return this.Vulcan_Cb;
    }
    
    public Material Vulcan_i(final Object[] array) {
        return this.Vulcan_CO;
    }
    
    public double Vulcan_u(final Object[] array) {
        return this.Vulcan_Cr;
    }
    
    public double Vulcan_l(final Object[] array) {
        return this.Vulcan_C5;
    }
    
    public double Vulcan_K(final Object[] array) {
        return this.Vulcan_CK;
    }
    
    public double Vulcan_n(final Object[] array) {
        return this.Vulcan_J;
    }
    
    public double Vulcan_b(final Object[] array) {
        return this.Vulcan_jt;
    }
    
    public double Vulcan_j(final Object[] array) {
        return this.Vulcan_EG;
    }
    
    public double Vulcan_Q(final Object[] array) {
        return this.Vulcan_jK;
    }
    
    public double Vulcan_F(final Object[] array) {
        return this.Vulcan_jb;
    }
    
    public double Vulcan_A(final Object[] array) {
        return this.Vulcan_C3;
    }
    
    public double Vulcan_I(final Object[] array) {
        return this.Vulcan_y;
    }
    
    public double Vulcan_q(final Object[] array) {
        return this.Vulcan_jT;
    }
    
    public double Vulcan_J(final Object[] array) {
        return this.Vulcan_jh;
    }
    
    public double Vulcan_m(final Object[] array) {
        return this.Vulcan_zC;
    }
    
    public double Vulcan_C(final Object[] array) {
        return this.Vulcan_M;
    }
    
    public double Vulcan_T(final Object[] array) {
        return this.Vulcan_Q;
    }
    
    public double Vulcan_a(final Object[] array) {
        return this.Vulcan_Cl;
    }
    
    public double Vulcan_Y(final Object[] array) {
        return this.Vulcan_CJ;
    }
    
    public double Vulcan__(final Object[] array) {
        return this.Vulcan_Cm;
    }
    
    public double Vulcan_z(final Object[] array) {
        return this.Vulcan_Cn;
    }
    
    public double Vulcan_U(final Object[] array) {
        return this.Vulcan_Ec;
    }
    
    public double Vulcan_L(final Object[] array) {
        return this.Vulcan_T;
    }
    
    public double Vulcan_B(final Object[] array) {
        return this.Vulcan_zE;
    }
    
    public double Vulcan_W(final Object[] array) {
        return this.Vulcan_k;
    }
    
    public double Vulcan_O(final Object[] array) {
        return this.Vulcan_C4;
    }
    
    public double Vulcan_h(final Object[] array) {
        return this.Vulcan_z7;
    }
    
    public double Vulcan_M(final Object[] array) {
        return this.Vulcan_Ee;
    }
    
    public double Vulcan_S(final Object[] array) {
        return this.Vulcan_S;
    }
    
    public double Vulcan_i(final Object[] array) {
        return this.Vulcan_jS;
    }
    
    public double Vulcan_d(final Object[] array) {
        return this.Vulcan_j;
    }
    
    public double Vulcan_t(final Object[] array) {
        return this.Vulcan_j5;
    }
    
    public double Vulcan_V(final Object[] array) {
        return this.Vulcan_C6;
    }
    
    public double Vulcan_R(final Object[] array) {
        return this.Vulcan_zD;
    }
    
    public double Vulcan_G(final Object[] array) {
        return this.Vulcan_j2;
    }
    
    public double Vulcan_k(final Object[] array) {
        return this.Vulcan_zL;
    }
    
    public double Vulcan_w(final Object[] array) {
        return this.Vulcan_z4;
    }
    
    public double Vulcan_s(final Object[] array) {
        return this.Vulcan_EY;
    }
    
    public double Vulcan_X(final Object[] array) {
        return this.Vulcan_Eg;
    }
    
    public double Vulcan_N(final Object[] array) {
        return this.Vulcan_j9;
    }
    
    public double Vulcan_v(final Object[] array) {
        return this.Vulcan_jq;
    }
    
    public double Vulcan_f(final Object[] array) {
        return this.Vulcan_jN;
    }
    
    public double Vulcan_e(final Object[] array) {
        return this.Vulcan_zP;
    }
    
    public double Vulcan_x(final Object[] array) {
        return this.Vulcan_Cy;
    }
    
    public double Vulcan_H(final Object[] array) {
        return this.Vulcan_z0;
    }
    
    public double Vulcan_p(final Object[] array) {
        return this.Vulcan_jr;
    }
    
    public double Vulcan_E(final Object[] array) {
        return this.Vulcan_jW;
    }
    
    public double Vulcan_g(final Object[] array) {
        return this.Vulcan_C1;
    }
    
    public int Vulcan_K(final Object[] array) {
        return this.Vulcan_z3;
    }
    
    public int Vulcan_L(final Object[] array) {
        return this.Vulcan_Ea;
    }
    
    public int Vulcan_HV(final Object[] array) {
        return this.Vulcan_z6;
    }
    
    public int Vulcan_q(final Object[] array) {
        return this.Vulcan_Ei;
    }
    
    public int Vulcan_HH(final Object[] array) {
        return this.Vulcan_Cd;
    }
    
    public int Vulcan_z(final Object[] array) {
        return this.Vulcan_jI;
    }
    
    public int Vulcan_I(final Object[] array) {
        return this.Vulcan_zz;
    }
    
    public int Vulcan_HT(final Object[] array) {
        return this.Vulcan_zl;
    }
    
    public int Vulcan_W(final Object[] array) {
        return this.Vulcan_jU;
    }
    
    public int Vulcan_C(final Object[] array) {
        return this.Vulcan_zi;
    }
    
    public int Vulcan_g(final Object[] array) {
        return this.Vulcan_EE;
    }
    
    public int Vulcan_Hr(final Object[] array) {
        return this.Vulcan_o;
    }
    
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan_zp;
    }
    
    public int Vulcan_V(final Object[] array) {
        return this.Vulcan_ji;
    }
    
    public int Vulcan_He(final Object[] array) {
        return this.Vulcan_CQ;
    }
    
    public int Vulcan_HI(final Object[] array) {
        return this.Vulcan_L;
    }
    
    public int Vulcan_HK(final Object[] array) {
        return this.Vulcan_zv;
    }
    
    public int Vulcan__(final Object[] array) {
        return this.Vulcan_jB;
    }
    
    public int Vulcan_Hs(final Object[] array) {
        return this.Vulcan_K;
    }
    
    public int Vulcan_b(final Object[] array) {
        return this.Vulcan_Cj;
    }
    
    public int Vulcan_c(final Object[] array) {
        return this.Vulcan_Cu;
    }
    
    public int Vulcan_k(final Object[] array) {
        return this.Vulcan_zB;
    }
    
    public int Vulcan_H2(final Object[] array) {
        return this.Vulcan_zo;
    }
    
    public int Vulcan_J(final Object[] array) {
        return this.Vulcan_W;
    }
    
    public int Vulcan_HF(final Object[] array) {
        return this.Vulcan_jL;
    }
    
    public int Vulcan_D(final Object[] array) {
        return this.Vulcan_Ci;
    }
    
    public int Vulcan_Hw(final Object[] array) {
        return this.Vulcan_Ct;
    }
    
    public int Vulcan_S(final Object[] array) {
        return this.Vulcan_jj;
    }
    
    public int Vulcan_HG(final Object[] array) {
        return this.Vulcan_CM;
    }
    
    public int Vulcan_H9(final Object[] array) {
        return this.Vulcan_jv;
    }
    
    public int Vulcan_d(final Object[] array) {
        return this.Vulcan_zd;
    }
    
    public int Vulcan_n(final Object[] array) {
        return this.Vulcan_zh;
    }
    
    public int Vulcan_M(final Object[] array) {
        return this.Vulcan_zK;
    }
    
    public int Vulcan_h(final Object[] array) {
        return this.Vulcan_jO;
    }
    
    public int Vulcan_j(final Object[] array) {
        return this.Vulcan_ja;
    }
    
    public int Vulcan_r(final Object[] array) {
        return this.Vulcan_CG;
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.Vulcan_jl;
    }
    
    public int Vulcan_Ht(final Object[] array) {
        return this.Vulcan_zn;
    }
    
    public int Vulcan_s(final Object[] array) {
        return this.Vulcan_Eo;
    }
    
    public int Vulcan_H1(final Object[] array) {
        return this.Vulcan_CT;
    }
    
    public int Vulcan_f(final Object[] array) {
        return this.Vulcan_jR;
    }
    
    public int Vulcan_E(final Object[] array) {
        return this.Vulcan_EN;
    }
    
    public int Vulcan_HQ(final Object[] array) {
        return this.Vulcan_CD;
    }
    
    public int Vulcan_H(final Object[] array) {
        return this.Vulcan_Cs;
    }
    
    public int Vulcan_Hg(final Object[] array) {
        return this.Vulcan_jH;
    }
    
    public int Vulcan_HW(final Object[] array) {
        return this.Vulcan_jg;
    }
    
    public int Vulcan_o(final Object[] array) {
        return this.Vulcan_jf;
    }
    
    public int Vulcan_p(final Object[] array) {
        return this.Vulcan_jc;
    }
    
    public int Vulcan_x(final Object[] array) {
        return this.Vulcan_EK;
    }
    
    public int Vulcan_a(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public int Vulcan_X(final Object[] array) {
        return this.Vulcan_C7;
    }
    
    public int Vulcan_y(final Object[] array) {
        return this.Vulcan_j4;
    }
    
    public int Vulcan_Ho(final Object[] array) {
        return this.Vulcan_jx;
    }
    
    public int Vulcan_u(final Object[] array) {
        return this.Vulcan_zF;
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_EQ;
    }
    
    public int Vulcan_Y(final Object[] array) {
        return this.Vulcan_m;
    }
    
    public int Vulcan_R(final Object[] array) {
        return this.Vulcan_zf;
    }
    
    public int Vulcan_l(final Object[] array) {
        return this.Vulcan_CR;
    }
    
    public int Vulcan_Hy(final Object[] array) {
        return this.Vulcan_n;
    }
    
    public int Vulcan_Z(final Object[] array) {
        return this.Vulcan_zM;
    }
    
    public int Vulcan_U(final Object[] array) {
        return this.Vulcan__;
    }
    
    public int Vulcan_HO(final Object[] array) {
        return this.Vulcan_jy;
    }
    
    public int Vulcan_B(final Object[] array) {
        return this.Vulcan_jz;
    }
    
    public int Vulcan_v(final Object[] array) {
        return this.Vulcan_je;
    }
    
    public int Vulcan_A(final Object[] array) {
        return this.Vulcan_j7;
    }
    
    public int Vulcan_t(final Object[] array) {
        return this.Vulcan_jE;
    }
    
    public int Vulcan_Hm(final Object[] array) {
        return this.Vulcan_z5;
    }
    
    public int Vulcan_F(final Object[] array) {
        return this.Vulcan_zk;
    }
    
    public int Vulcan_w(final Object[] array) {
        return this.Vulcan_zt;
    }
    
    public int Vulcan_P(final Object[] array) {
        return this.Vulcan_zc;
    }
    
    public int Vulcan_i(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public int Vulcan_e(final Object[] array) {
        return this.Vulcan_CX;
    }
    
    public int Vulcan_G(final Object[] array) {
        return this.Vulcan_EB;
    }
    
    public int Vulcan_Q(final Object[] array) {
        return this.Vulcan_CA;
    }
    
    public int Vulcan_T(final Object[] array) {
        return this.Vulcan_Er;
    }
    
    public World Vulcan_q(final Object[] array) {
        return this.Vulcan_G;
    }
    
    public Entity Vulcan_v(final Object[] array) {
        return this.Vulcan_jQ;
    }
    
    public Entity Vulcan_I(final Object[] array) {
        return this.Vulcan_zY;
    }
    
    public float Vulcan_s(final Object[] array) {
        return this.Vulcan_CF;
    }
    
    public float Vulcan_h(final Object[] array) {
        return this.Vulcan_u;
    }
    
    public boolean Vulcan_C(final Object[] array) {
        return this.Vulcan_E9;
    }
    
    public boolean Vulcan_yv(final Object[] array) {
        return this.Vulcan_zI;
    }
    
    public boolean Vulcan_yM(final Object[] array) {
        return this.Vulcan_CV;
    }
    
    public boolean Vulcan_ps(final Object[] array) {
        return this.Vulcan_l;
    }
    
    public boolean Vulcan_P(final Object[] array) {
        return this.Vulcan_zT;
    }
    
    public boolean Vulcan_yi(final Object[] array) {
        return this.Vulcan_j8;
    }
    
    public boolean Vulcan_y6(final Object[] array) {
        return this.Vulcan_zq;
    }
    
    public boolean Vulcan_yz(final Object[] array) {
        return this.Vulcan_za;
    }
    
    public boolean Vulcan_Q(final Object[] array) {
        return this.Vulcan_CU;
    }
    
    public boolean Vulcan_M(final Object[] array) {
        return this.Vulcan_jk;
    }
    
    public boolean Vulcan_pU(final Object[] array) {
        return this.Vulcan_CZ;
    }
    
    public boolean Vulcan_yb(final Object[] array) {
        return this.Vulcan_zu;
    }
    
    public boolean Vulcan_ye(final Object[] array) {
        return this.Vulcan_P;
    }
    
    public boolean Vulcan_yd(final Object[] array) {
        return this.Vulcan_jZ;
    }
    
    public boolean Vulcan_k(final Object[] array) {
        return this.Vulcan_C0;
    }
    
    public boolean Vulcan_yP(final Object[] array) {
        return this.Vulcan_Ch;
    }
    
    public boolean Vulcan_y3(final Object[] array) {
        return this.Vulcan_CI;
    }
    
    public boolean Vulcan_yr(final Object[] array) {
        return this.Vulcan_jm;
    }
    
    public void Vulcan_Rw(final Object[] array) {
        this.Vulcan_jF = (boolean)array[0];
    }
    
    public void Vulcan_Ro(final Object[] array) {
        this.Vulcan_s = (boolean)array[0];
    }
    
    public void Vulcan_R0(final Object[] array) {
        this.Vulcan_ze = (boolean)array[0];
    }
    
    public void Vulcan_n7(final Object[] array) {
        this.Vulcan_Ca = (boolean)array[0];
    }
    
    public void Vulcan_nX(final Object[] array) {
        this.Vulcan_jA = (boolean)array[0];
    }
    
    public void Vulcan_R3(final Object[] array) {
        this.Vulcan_jV = (boolean)array[0];
    }
    
    public void Vulcan_n4(final Object[] array) {
        this.Vulcan_O = (boolean)array[0];
    }
    
    public void Vulcan_nL(final Object[] array) {
        this.Vulcan_i = (boolean)array[0];
    }
    
    public void Vulcan_Rz(final Object[] array) {
        this.Vulcan_q = (boolean)array[0];
    }
    
    public void Vulcan_R2(final Object[] array) {
        this.Vulcan_E = (boolean)array[0];
    }
    
    public void Vulcan_RA(final Object[] array) {
        this.Vulcan_Ck = (boolean)array[0];
    }
    
    public void Vulcan_L(final Object[] array) {
        this.Vulcan_CS = (boolean)array[0];
    }
    
    public void Vulcan_Ry(final Object[] array) {
        this.Vulcan_r = (boolean)array[0];
    }
    
    public void Vulcan_Ra(final Object[] array) {
        this.Vulcan_v = (boolean)array[0];
    }
    
    public void Vulcan_Rd(final Object[] array) {
        this.Vulcan_z_ = (boolean)array[0];
    }
    
    public void Vulcan_RB(final Object[] array) {
        this.Vulcan_B = (boolean)array[0];
    }
    
    public void Vulcan_R9(final Object[] array) {
        this.Vulcan_zm = (boolean)array[0];
    }
    
    public void Vulcan_Rx(final Object[] array) {
        this.Vulcan_Cc = (boolean)array[0];
    }
    
    public void Vulcan_p(final Object[] array) {
        this.Vulcan_c = (boolean)array[0];
    }
    
    public void Vulcan_nk(final Object[] array) {
        this.Vulcan_E4 = (boolean)array[0];
    }
    
    public void Vulcan_RW(final Object[] array) {
        this.Vulcan_j3 = (boolean)array[0];
    }
    
    public void Vulcan_RK(final Object[] array) {
        this.Vulcan_js = (boolean)array[0];
    }
    
    public void Vulcan_Rk(final Object[] array) {
        this.Vulcan_jw = (boolean)array[0];
    }
    
    public void Vulcan_Rp(final Object[] array) {
        this.Vulcan_zU = (boolean)array[0];
    }
    
    public void Vulcan_n2(final Object[] array) {
        this.Vulcan_zy = (boolean)array[0];
    }
    
    public void Vulcan_nz(final Object[] array) {
        this.Vulcan_zS = (boolean)array[0];
    }
    
    public void Vulcan_nl(final Object[] array) {
        this.Vulcan_e = (boolean)array[0];
    }
    
    public void Vulcan_RT(final Object[] array) {
        this.Vulcan_jX = (boolean)array[0];
    }
    
    public void Vulcan_Rm(final Object[] array) {
        this.Vulcan_w = (boolean)array[0];
    }
    
    public void Vulcan_RU(final Object[] array) {
        this.Vulcan_F = (boolean)array[0];
    }
    
    public void Vulcan_Rs(final Object[] array) {
        this.Vulcan_jo = (boolean)array[0];
    }
    
    public void Vulcan_R4(final Object[] array) {
        this.Vulcan_Y = (boolean)array[0];
    }
    
    public void Vulcan_w(final Object[] array) {
        this.Vulcan_Cf = (boolean)array[0];
    }
    
    public void Vulcan__(final Object[] array) {
        this.Vulcan_Ce = (boolean)array[0];
    }
    
    public void Vulcan_Rr(final Object[] array) {
        this.Vulcan_CE = (boolean)array[0];
    }
    
    public void Vulcan_nI(final Object[] array) {
        this.Vulcan_j_ = (boolean)array[0];
    }
    
    public void Vulcan_f(final Object[] array) {
        this.Vulcan_Cw = (boolean)array[0];
    }
    
    public void Vulcan_nx(final Object[] array) {
        this.Vulcan_zR = (boolean)array[0];
    }
    
    public void Vulcan_j(final Object[] array) {
        this.Vulcan_EO = (boolean)array[0];
    }
    
    public void Vulcan_RR(final Object[] array) {
        this.Vulcan_zs = (boolean)array[0];
    }
    
    public void Vulcan_RO(final Object[] array) {
        this.Vulcan_Cz = (boolean)array[0];
    }
    
    public void Vulcan_RD(final Object[] array) {
        this.Vulcan_E8 = (boolean)array[0];
    }
    
    public void Vulcan_m(final Object[] array) {
        this.Vulcan_CY = (boolean)array[0];
    }
    
    public void Vulcan_R5(final Object[] array) {
        this.Vulcan_z9 = (boolean)array[0];
    }
    
    public void Vulcan_Rb(final Object[] array) {
        this.Vulcan_Cv = (boolean)array[0];
    }
    
    public void Vulcan_R(final Object[] array) {
        this.Vulcan_Cx = (boolean)array[0];
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_jG = (boolean)array[0];
    }
    
    public void Vulcan_Rf(final Object[] array) {
        this.Vulcan_CC = (boolean)array[0];
    }
    
    public void Vulcan_nb(final Object[] array) {
        this.Vulcan_R = (boolean)array[0];
    }
    
    public void Vulcan_nF(final Object[] array) {
        this.Vulcan_zG = (boolean)array[0];
    }
    
    public void Vulcan_i(final Object[] array) {
        this.Vulcan_C_ = (boolean)array[0];
    }
    
    public void Vulcan_RP(final Object[] array) {
        this.Vulcan_N = (boolean)array[0];
    }
    
    public void Vulcan_RL(final Object[] array) {
        this.Vulcan_V = (boolean)array[0];
    }
    
    public void Vulcan_O(final Object[] array) {
        this.Vulcan_zX = (boolean)array[0];
    }
    
    public void Vulcan_nP(final Object[] array) {
        this.Vulcan_Em = (boolean)array[0];
    }
    
    public void Vulcan_RF(final Object[] array) {
        this.Vulcan_CB = (boolean)array[0];
    }
    
    public void Vulcan_Z(final Object[] array) {
        this.Vulcan_f = (boolean)array[0];
    }
    
    public void Vulcan_Ru(final Object[] array) {
        this.Vulcan_zW = (boolean)array[0];
    }
    
    public void Vulcan_RC(final Object[] array) {
        this.Vulcan_jn = (boolean)array[0];
    }
    
    public void Vulcan_Rj(final Object[] array) {
        this.Vulcan_Z = (boolean)array[0];
    }
    
    public void Vulcan_RZ(final Object[] array) {
        this.Vulcan_Cg = (boolean)array[0];
    }
    
    public void Vulcan_nT(final Object[] array) {
        this.Vulcan_jP = (boolean)array[0];
    }
    
    public void Vulcan_Rg(final Object[] array) {
        this.Vulcan_j0 = (boolean)array[0];
    }
    
    public void Vulcan_R1(final Object[] array) {
        this.Vulcan_jD = (boolean)array[0];
    }
    
    public void Vulcan_RY(final Object[] array) {
        this.Vulcan_zZ = (boolean)array[0];
    }
    
    public void Vulcan_Rl(final Object[] array) {
        this.Vulcan_zr = (boolean)array[0];
    }
    
    public void Vulcan_A(final Object[] array) {
        this.Vulcan_jC = (boolean)array[0];
    }
    
    public void Vulcan_Rt(final Object[] array) {
        this.Vulcan_jY = (boolean)array[0];
    }
    
    public void Vulcan_Ri(final Object[] array) {
        this.Vulcan_zH = (boolean)array[0];
    }
    
    public void Vulcan_RE(final Object[] array) {
        this.Vulcan_j1 = (boolean)array[0];
    }
    
    public void Vulcan_X(final Object[] array) {
        this.Vulcan_jd = (boolean)array[0];
    }
    
    public void Vulcan_na(final Object[] array) {
        this.Vulcan_zQ = (boolean)array[0];
    }
    
    public void Vulcan_a(final Object[] array) {
        this.Vulcan_ju = (boolean)array[0];
    }
    
    public void Vulcan_RX(final Object[] array) {
        this.Vulcan_jM = (boolean)array[0];
    }
    
    public void Vulcan_nd(final Object[] array) {
        this.Vulcan_Co = (boolean)array[0];
    }
    
    public void Vulcan_nO(final Object[] array) {
        this.Vulcan_zx = (boolean)array[0];
    }
    
    public void Vulcan_n(final Object[] array) {
        this.Vulcan_z1 = (boolean)array[0];
    }
    
    public void Vulcan_RH(final Object[] array) {
        this.Vulcan_zN = (boolean)array[0];
    }
    
    public void Vulcan_nZ(final Object[] array) {
        this.Vulcan_g = (boolean)array[0];
    }
    
    public void Vulcan_n6(final Object[] array) {
        this.Vulcan_jJ = (boolean)array[0];
    }
    
    public void Vulcan_V(final Object[] array) {
        this.Vulcan_zA = (boolean)array[0];
    }
    
    public void Vulcan_Rn(final Object[] array) {
        this.Vulcan_X = (boolean)array[0];
    }
    
    public void Vulcan_Re(final Object[] array) {
        this.Vulcan_zg = (boolean)array[0];
    }
    
    public void Vulcan_nW(final Object[] array) {
        this.Vulcan_z2 = (boolean)array[0];
    }
    
    public void Vulcan_RG(final Object[] array) {
        this.Vulcan_H = (boolean)array[0];
    }
    
    public void Vulcan_F(final Object[] array) {
        this.Vulcan_zw = (boolean)array[0];
    }
    
    public void Vulcan_RJ(final Object[] array) {
        this.Vulcan_h = (boolean)array[0];
    }
    
    public void Vulcan_x(final Object[] array) {
        this.Vulcan_CW = (boolean)array[0];
    }
    
    public void Vulcan_nw(final Object[] array) {
        this.Vulcan_t = (boolean)array[0];
    }
    
    public void Vulcan_n0(final Object[] array) {
        this.Vulcan_zO = (boolean)array[0];
    }
    
    public void Vulcan_I(final Object[] array) {
        this.Vulcan_z = (boolean)array[0];
    }
    
    public void Vulcan_r(final Object[] array) {
        this.Vulcan_CH = (boolean)array[0];
    }
    
    public void Vulcan_RN(final Object[] array) {
        this.Vulcan_Cp = (boolean)array[0];
    }
    
    public void Vulcan_nS(final Object[] array) {
        this.Vulcan_x = (boolean)array[0];
    }
    
    public void Vulcan_RM(final Object[] array) {
        this.Vulcan_ET = (boolean)array[0];
    }
    
    public void Vulcan_RI(final Object[] array) {
        this.Vulcan_A = (boolean)array[0];
    }
    
    public void Vulcan_nm(final Object[] array) {
        this.Vulcan_zb = (boolean)array[0];
    }
    
    public void Vulcan_nt(final Object[] array) {
        this.Vulcan_p = (boolean)array[0];
    }
    
    public void Vulcan_rb(final Object[] array) {
        this.Vulcan_CN = (Location)array[0];
    }
    
    public void Vulcan_rw(final Object[] array) {
        this.Vulcan_j6 = (Location)array[0];
    }
    
    public void Vulcan_EP(final Object[] array) {
        this.Vulcan_U = (short)(int)array[0];
    }
    
    public void Vulcan_El(final Object[] array) {
        this.Vulcan_C8 = (short)(int)array[0];
    }
    
    public void Vulcan_tZ(final Object[] array) {
        this.Vulcan_C9 = (Material)array[0];
    }
    
    public void Vulcan_v(final Object[] array) {
        this.Vulcan_z8 = (Material)array[0];
    }
    
    public void Vulcan_tE(final Object[] array) {
        this.Vulcan_C2 = (Material)array[0];
    }
    
    public void Vulcan_zW(final Object[] array) {
        this.Vulcan_D = (List)array[0];
    }
    
    public void Vulcan_z(final Object[] array) {
        this.Vulcan_CP = (List)array[0];
    }
    
    public void Vulcan_E(final Object[] array) {
        this.Vulcan_Ef = (List)array[0];
    }
    
    public void Vulcan_z0(final Object[] array) {
        this.Vulcan_I = (List)array[0];
    }
    
    public void Vulcan_zY(final Object[] array) {
        this.Vulcan_Cq = (List)array[0];
    }
    
    public void Vulcan_N(final Object[] array) {
        this.Vulcan_Cr = (double)array[0];
    }
    
    public void Vulcan_oO(final Object[] array) {
        this.Vulcan_C5 = (double)array[0];
    }
    
    public void Vulcan_o3(final Object[] array) {
        this.Vulcan_CK = (double)array[0];
    }
    
    public void Vulcan_oj(final Object[] array) {
        this.Vulcan_J = (double)array[0];
    }
    
    public void Vulcan_ok(final Object[] array) {
        this.Vulcan_jt = (double)array[0];
    }
    
    public void Vulcan_om(final Object[] array) {
        this.Vulcan_EG = (double)array[0];
    }
    
    public void Vulcan_ot(final Object[] array) {
        this.Vulcan_jK = (double)array[0];
    }
    
    public void Vulcan_oq(final Object[] array) {
        this.Vulcan_jb = (double)array[0];
    }
    
    public void Vulcan_oy(final Object[] array) {
        this.Vulcan_C3 = (double)array[0];
    }
    
    public void Vulcan_ox(final Object[] array) {
        this.Vulcan_y = (double)array[0];
    }
    
    public void Vulcan_oN(final Object[] array) {
        this.Vulcan_jT = (double)array[0];
    }
    
    public void Vulcan_oE(final Object[] array) {
        this.Vulcan_jh = (double)array[0];
    }
    
    public void Vulcan_oT(final Object[] array) {
        this.Vulcan_zC = (double)array[0];
    }
    
    public void Vulcan_C(final Object[] array) {
        this.Vulcan_M = (double)array[0];
    }
    
    public void Vulcan_l(final Object[] array) {
        this.Vulcan_Q = (double)array[0];
    }
    
    public void Vulcan_ol(final Object[] array) {
        this.Vulcan_Cl = (double)array[0];
    }
    
    public void Vulcan_o2(final Object[] array) {
        this.Vulcan_CJ = (double)array[0];
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_Cm = (double)array[0];
    }
    
    public void Vulcan_Y(final Object[] array) {
        this.Vulcan_Cn = (double)array[0];
    }
    
    public void Vulcan_Q(final Object[] array) {
        this.Vulcan_Ec = (double)array[0];
    }
    
    public void Vulcan_o1(final Object[] array) {
        this.Vulcan_T = (double)array[0];
    }
    
    public void Vulcan_on(final Object[] array) {
        this.Vulcan_zE = (double)array[0];
    }
    
    public void Vulcan_oA(final Object[] array) {
        this.Vulcan_k = (double)array[0];
    }
    
    public void Vulcan_W(final Object[] array) {
        this.Vulcan_C4 = (double)array[0];
    }
    
    public void Vulcan_oW(final Object[] array) {
        this.Vulcan_z7 = (double)array[0];
    }
    
    public void Vulcan_o(final Object[] array) {
        this.Vulcan_Ee = (double)array[0];
    }
    
    public void Vulcan_og(final Object[] array) {
        this.Vulcan_S = (double)array[0];
    }
    
    public void Vulcan_oU(final Object[] array) {
        this.Vulcan_jS = (double)array[0];
    }
    
    public void Vulcan_oH(final Object[] array) {
        this.Vulcan_j = (double)array[0];
    }
    
    public void Vulcan_q(final Object[] array) {
        this.Vulcan_j5 = (double)array[0];
    }
    
    public void Vulcan_oS(final Object[] array) {
        this.Vulcan_C6 = (double)array[0];
    }
    
    public void Vulcan_oV(final Object[] array) {
        this.Vulcan_zD = (double)array[0];
    }
    
    public void Vulcan_oI(final Object[] array) {
        this.Vulcan_j2 = (double)array[0];
    }
    
    public void Vulcan_oe(final Object[] array) {
        this.Vulcan_zL = (double)array[0];
    }
    
    public void Vulcan_ow(final Object[] array) {
        this.Vulcan_z4 = (double)array[0];
    }
    
    public void Vulcan_oi(final Object[] array) {
        this.Vulcan_EY = (double)array[0];
    }
    
    public void Vulcan_oo(final Object[] array) {
        this.Vulcan_Eg = (double)array[0];
    }
    
    public void Vulcan_oa(final Object[] array) {
        this.Vulcan_j9 = (double)array[0];
    }
    
    public void Vulcan_o0(final Object[] array) {
        this.Vulcan_jq = (double)array[0];
    }
    
    public void Vulcan_oC(final Object[] array) {
        this.Vulcan_jN = (double)array[0];
    }
    
    public void Vulcan_o4(final Object[] array) {
        this.Vulcan_zP = (double)array[0];
    }
    
    public void Vulcan_oG(final Object[] array) {
        this.Vulcan_Cy = (double)array[0];
    }
    
    public void Vulcan_oz(final Object[] array) {
        this.Vulcan_z0 = (double)array[0];
    }
    
    public void Vulcan_oh(final Object[] array) {
        this.Vulcan_jr = (double)array[0];
    }
    
    public void Vulcan_oc(final Object[] array) {
        this.Vulcan_jW = (double)array[0];
    }
    
    public void Vulcan_o8(final Object[] array) {
        this.Vulcan_C1 = (double)array[0];
    }
    
    public void Vulcan_Md(final Object[] array) {
        this.Vulcan_z3 = (int)array[0];
    }
    
    public void Vulcan_Mo(final Object[] array) {
        this.Vulcan_Ea = (int)array[0];
    }
    
    public void Vulcan_H(final Object[] array) {
        this.Vulcan_z6 = (int)array[0];
    }
    
    public void Vulcan_MT(final Object[] array) {
        this.Vulcan_Ei = (int)array[0];
    }
    
    public void Vulcan_Mw(final Object[] array) {
        this.Vulcan_Cd = (int)array[0];
    }
    
    public void Vulcan_MO(final Object[] array) {
        this.Vulcan_jI = (int)array[0];
    }
    
    public void Vulcan_M8(final Object[] array) {
        this.Vulcan_zz = (int)array[0];
    }
    
    public void Vulcan_MW(final Object[] array) {
        this.Vulcan_zl = (int)array[0];
    }
    
    public void Vulcan_MG(final Object[] array) {
        this.Vulcan_jU = (int)array[0];
    }
    
    public void Vulcan_Mq(final Object[] array) {
        this.Vulcan_zi = (int)array[0];
    }
    
    public void Vulcan_S(final Object[] array) {
        this.Vulcan_EE = (int)array[0];
    }
    
    public void Vulcan_e(final Object[] array) {
        this.Vulcan_o = (int)array[0];
    }
    
    public void Vulcan_Mv(final Object[] array) {
        this.Vulcan_zp = (int)array[0];
    }
    
    public void Vulcan_MJ(final Object[] array) {
        this.Vulcan_ji = (int)array[0];
    }
    
    public void Vulcan_P(final Object[] array) {
        this.Vulcan_CQ = (int)array[0];
    }
    
    public void Vulcan_MC(final Object[] array) {
        this.Vulcan_L = (int)array[0];
    }
    
    public void Vulcan_B(final Object[] array) {
        this.Vulcan_zv = (int)array[0];
    }
    
    public void Vulcan_ML(final Object[] array) {
        this.Vulcan_jB = (int)array[0];
    }
    
    public void Vulcan_MV(final Object[] array) {
        this.Vulcan_K = (int)array[0];
    }
    
    public void Vulcan_c(final Object[] array) {
        this.Vulcan_Cj = (int)array[0];
    }
    
    public void Vulcan_s(final Object[] array) {
        this.Vulcan_Cu = (int)array[0];
    }
    
    public void Vulcan_K(final Object[] array) {
        this.Vulcan_zB = (int)array[0];
    }
    
    public void Vulcan_M9(final Object[] array) {
        this.Vulcan_zo = (int)array[0];
    }
    
    public void Vulcan_MI(final Object[] array) {
        this.Vulcan_W = (int)array[0];
    }
    
    public void Vulcan_Mg(final Object[] array) {
        this.Vulcan_jL = (int)array[0];
    }
    
    public void Vulcan_MR(final Object[] array) {
        this.Vulcan_Ci = (int)array[0];
    }
    
    public void Vulcan_Ms(final Object[] array) {
        this.Vulcan_Ct = (int)array[0];
    }
    
    public void Vulcan_Mb(final Object[] array) {
        this.Vulcan_jj = (int)array[0];
    }
    
    public void Vulcan_y(final Object[] array) {
        this.Vulcan_CM = (int)array[0];
    }
    
    public void Vulcan_MQ(final Object[] array) {
        this.Vulcan_jv = (int)array[0];
    }
    
    public void Vulcan_MN(final Object[] array) {
        this.Vulcan_zd = (int)array[0];
    }
    
    public void Vulcan_Mh(final Object[] array) {
        this.Vulcan_zh = (int)array[0];
    }
    
    public void Vulcan_M_(final Object[] array) {
        this.Vulcan_zK = (int)array[0];
    }
    
    public void Vulcan_d(final Object[] array) {
        this.Vulcan_jO = (int)array[0];
    }
    
    public void Vulcan_Mx(final Object[] array) {
        this.Vulcan_ja = (int)array[0];
    }
    
    public void Vulcan_Mu(final Object[] array) {
        this.Vulcan_CG = (int)array[0];
    }
    
    public void Vulcan_M3(final Object[] array) {
        this.Vulcan_jl = (int)array[0];
    }
    
    public void Vulcan_Mz(final Object[] array) {
        this.Vulcan_zn = (int)array[0];
    }
    
    public void Vulcan_M0(final Object[] array) {
        this.Vulcan_Eo = (int)array[0];
    }
    
    public void Vulcan_Mn(final Object[] array) {
        this.Vulcan_CT = (int)array[0];
    }
    
    public void Vulcan_Mm(final Object[] array) {
        this.Vulcan_jR = (int)array[0];
    }
    
    public void Vulcan_Mt(final Object[] array) {
        this.Vulcan_EN = (int)array[0];
    }
    
    public void Vulcan_Mp(final Object[] array) {
        this.Vulcan_CD = (int)array[0];
    }
    
    public void Vulcan_M4(final Object[] array) {
        this.Vulcan_Cs = (int)array[0];
    }
    
    public void Vulcan_M(final Object[] array) {
        this.Vulcan_jH = (int)array[0];
    }
    
    public void Vulcan_Mf(final Object[] array) {
        this.Vulcan_jg = (int)array[0];
    }
    
    public void Vulcan_Mi(final Object[] array) {
        this.Vulcan_jf = (int)array[0];
    }
    
    public void Vulcan_Mj(final Object[] array) {
        this.Vulcan_jc = (int)array[0];
    }
    
    public void Vulcan_G(final Object[] array) {
        this.Vulcan_EK = (int)array[0];
    }
    
    public void Vulcan_Ma(final Object[] array) {
        this.Vulcan_d = (int)array[0];
    }
    
    public void Vulcan_MY(final Object[] array) {
        this.Vulcan_C7 = (int)array[0];
    }
    
    public void Vulcan_g(final Object[] array) {
        this.Vulcan_j4 = (int)array[0];
    }
    
    public void Vulcan_MP(final Object[] array) {
        this.Vulcan_jx = (int)array[0];
    }
    
    public void Vulcan_MU(final Object[] array) {
        this.Vulcan_zF = (int)array[0];
    }
    
    public void Vulcan_MK(final Object[] array) {
        this.Vulcan_EQ = (int)array[0];
    }
    
    public void Vulcan_Mc(final Object[] array) {
        this.Vulcan_m = (int)array[0];
    }
    
    public void Vulcan_J(final Object[] array) {
        this.Vulcan_zf = (int)array[0];
    }
    
    public void Vulcan_M7(final Object[] array) {
        this.Vulcan_CR = (int)array[0];
    }
    
    public void Vulcan_Mr(final Object[] array) {
        this.Vulcan_n = (int)array[0];
    }
    
    public void Vulcan_M2(final Object[] array) {
        this.Vulcan_zM = (int)array[0];
    }
    
    public void Vulcan_b(final Object[] array) {
        this.Vulcan__ = (int)array[0];
    }
    
    public void Vulcan_MM(final Object[] array) {
        this.Vulcan_jy = (int)array[0];
    }
    
    public void Vulcan_MF(final Object[] array) {
        this.Vulcan_jz = (int)array[0];
    }
    
    public void Vulcan_Ml(final Object[] array) {
        this.Vulcan_je = (int)array[0];
    }
    
    public void Vulcan_MD(final Object[] array) {
        this.Vulcan_j7 = (int)array[0];
    }
    
    public void Vulcan_Me(final Object[] array) {
        this.Vulcan_jE = (int)array[0];
    }
    
    public void Vulcan_Mk(final Object[] array) {
        this.Vulcan_z5 = (int)array[0];
    }
    
    public void Vulcan_MZ(final Object[] array) {
        this.Vulcan_zk = (int)array[0];
    }
    
    public void Vulcan_ME(final Object[] array) {
        this.Vulcan_zt = (int)array[0];
    }
    
    public void Vulcan_MH(final Object[] array) {
        this.Vulcan_zc = (int)array[0];
    }
    
    public void Vulcan_MA(final Object[] array) {
        this.Vulcan_a = (int)array[0];
    }
    
    public void Vulcan_MX(final Object[] array) {
        this.Vulcan_CX = (int)array[0];
    }
    
    public void Vulcan_MS(final Object[] array) {
        this.Vulcan_EB = (int)array[0];
    }
    
    public void Vulcan_MB(final Object[] array) {
        this.Vulcan_CA = (int)array[0];
    }
    
    public void Vulcan_M1(final Object[] array) {
        this.Vulcan_Er = (int)array[0];
    }
    
    public void Vulcan_KP(final Object[] array) {
        this.Vulcan_G = (World)array[0];
    }
    
    public void Vulcan_OO(final Object[] array) {
        this.Vulcan_jQ = (Entity)array[0];
    }
    
    public void Vulcan_O3(final Object[] array) {
        this.Vulcan_zY = (Entity)array[0];
    }
    
    public void Vulcan_DJ(final Object[] array) {
        this.Vulcan_CF = (float)array[0];
    }
    
    public void Vulcan_Df(final Object[] array) {
        this.Vulcan_u = (float)array[0];
    }
    
    public void Vulcan_R7(final Object[] array) {
        this.Vulcan_E9 = (boolean)array[0];
    }
    
    public void Vulcan_ng(final Object[] array) {
        this.Vulcan_zI = (boolean)array[0];
    }
    
    public void Vulcan_nJ(final Object[] array) {
        this.Vulcan_CV = (boolean)array[0];
    }
    
    public void Vulcan_Rc(final Object[] array) {
        this.Vulcan_l = (boolean)array[0];
    }
    
    public void Vulcan_nn(final Object[] array) {
        this.Vulcan_zT = (boolean)array[0];
    }
    
    public void Vulcan_Rh(final Object[] array) {
        this.Vulcan_j8 = (boolean)array[0];
    }
    
    public void Vulcan_RS(final Object[] array) {
        this.Vulcan_zq = (boolean)array[0];
    }
    
    public void Vulcan_n1(final Object[] array) {
        this.Vulcan_za = (boolean)array[0];
    }
    
    public void Vulcan_Rq(final Object[] array) {
        this.Vulcan_CU = (boolean)array[0];
    }
    
    public void Vulcan_RV(final Object[] array) {
        this.Vulcan_jk = (boolean)array[0];
    }
    
    public void Vulcan_R6(final Object[] array) {
        this.Vulcan_CZ = (boolean)array[0];
    }
    
    public void Vulcan_nG(final Object[] array) {
        this.Vulcan_zu = (boolean)array[0];
    }
    
    public void Vulcan_RQ(final Object[] array) {
        this.Vulcan_P = (boolean)array[0];
    }
    
    public void Vulcan_t(final Object[] array) {
        this.Vulcan_jZ = (boolean)array[0];
    }
    
    public void Vulcan_R_(final Object[] array) {
        this.Vulcan_C0 = (boolean)array[0];
    }
    
    public void Vulcan_R8(final Object[] array) {
        this.Vulcan_Ch = (boolean)array[0];
    }
    
    public void Vulcan_n9(final Object[] array) {
        this.Vulcan_CI = (boolean)array[0];
    }
    
    public void Vulcan_nN(final Object[] array) {
        this.Vulcan_jm = (boolean)array[0];
    }
    
    public void Vulcan_Rv(final Object[] array) {
        this.Vulcan_C = (boolean)array[0];
    }
    
    public void Vulcan_zo(final Object[] array) {
        this.Vulcan_jp = (List)array[0];
    }
    
    public void Vulcan_zs(final Object[] array) {
        this.Vulcan_zV = (List)array[0];
    }
    
    public void Vulcan_u(final Object[] array) {
        this.Vulcan_zJ = (List)array[0];
    }
    
    public void Vulcan_z8(final Object[] array) {
        this.Vulcan_El = (List)array[0];
    }
    
    public void Vulcan_tu(final Object[] array) {
        this.Vulcan_b = (Material)array[0];
    }
    
    public void Vulcan_t_(final Object[] array) {
        this.Vulcan_Cb = (Material)array[0];
    }
    
    public void Vulcan_to(final Object[] array) {
        this.Vulcan_CO = (Material)array[0];
    }
    
    private void lambda$handleUnloadedChunk$1(final Location location) {
        this.Vulcan_zj.Vulcan_h(new Object[0]).teleport(location, PlayerTeleportEvent$TeleportCause.UNKNOWN);
    }
    
    private void lambda$handleGhostBlock$0() {
        final long l = Vulcan_QO.a ^ 0x12BE95AFD26DL ^ 0x79A14D95CB88L;
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)this.Vulcan_jR, (double)(this.Vulcan_EN - 1), (double)this.Vulcan_CD), this.Vulcan_G.getBlockAt(this.Vulcan_jR, this.Vulcan_EN - 1, this.Vulcan_CD).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange2 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)(this.Vulcan_jR + 1), (double)(this.Vulcan_EN - 1), (double)this.Vulcan_CD), this.Vulcan_G.getBlockAt(this.Vulcan_jR + 1, this.Vulcan_EN - 1, this.Vulcan_CD).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange3 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)(this.Vulcan_jR - 1), (double)(this.Vulcan_EN - 1), (double)this.Vulcan_CD), this.Vulcan_G.getBlockAt(this.Vulcan_jR - 1, this.Vulcan_EN - 1, this.Vulcan_CD).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange4 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)this.Vulcan_jR, (double)(this.Vulcan_EN - 1), (double)(this.Vulcan_CD + 1)), this.Vulcan_G.getBlockAt(this.Vulcan_jR, this.Vulcan_EN - 1, this.Vulcan_CD + 1).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange5 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)this.Vulcan_jR, (double)(this.Vulcan_EN - 1), (double)(this.Vulcan_CD - 1)), this.Vulcan_G.getBlockAt(this.Vulcan_jR, this.Vulcan_EN - 1, this.Vulcan_CD - 1).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange6 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)(this.Vulcan_jR - 1), (double)(this.Vulcan_EN - 1), (double)(this.Vulcan_CD - 1)), this.Vulcan_G.getBlockAt(this.Vulcan_jR - 1, this.Vulcan_EN - 1, this.Vulcan_CD - 1).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange7 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)(this.Vulcan_jR - 1), (double)(this.Vulcan_EN - 1), (double)(this.Vulcan_CD + 1)), this.Vulcan_G.getBlockAt(this.Vulcan_jR - 1, this.Vulcan_EN - 1, this.Vulcan_CD + 1).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange8 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)(this.Vulcan_jR + 1), (double)(this.Vulcan_EN - 1), (double)(this.Vulcan_CD + 1)), this.Vulcan_G.getBlockAt(this.Vulcan_jR - 1, this.Vulcan_EN - 1, this.Vulcan_CD + 1).getType());
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange9 = new WrappedPacketOutBlockChange(new Location(this.Vulcan_G, (double)(this.Vulcan_jR + 1), (double)(this.Vulcan_EN - 1), (double)(this.Vulcan_CD - 1)), this.Vulcan_G.getBlockAt(this.Vulcan_jR + 1, this.Vulcan_EN - 1, this.Vulcan_CD - 1).getType());
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange2 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange3 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange4 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange5 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange6 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange7 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange8 });
        Vulcan_eS.Vulcan_o(new Object[] { l, this.Vulcan_zj.Vulcan_h(new Object[0]), wrappedPacketOutBlockChange9 });
    }
    
    public static void Vulcan_F(final String[] vulcan_CL) {
        Vulcan_QO.Vulcan_CL = vulcan_CL;
    }
    
    public static String[] Vulcan_D() {
        return Vulcan_QO.Vulcan_CL;
    }
    
    static {
        a = Vulcan_a.a(-6478845445661707987L, -7050700295994233968L, MethodHandles.lookup().lookupClass()).a(201353859527270L);
        final String[] array = new String[3];
        final long n = Vulcan_QO.a ^ 0x58FC94DCC738L;
        Vulcan_F(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[16];
        int n2 = 0;
        String s;
        int n3 = (s = "b\u00e3¼\u00d1\u008f\u000502\b&I\u00db\u0016\u00f6 \u0002¨\bT´\u0006\u0081(\u00fc\u00ec\u0088\b\u00fe\u0086OmPG\u0001\u00eb\b\u00fe\u0086OmPG\u0001\u00eb\u0010¼i|\u0089/£{\u0005\u0006\u001b\u00cc\u00e5X\u00e0\u000f£\u0010t\u0089\u00d6\u00f2 1\u00e0\u00fb¤O9 \u0015¢\u0088\u00d9\bb$\u00f6\u0016`\u0018\u001c\u009c\u0010¼i|\u0089/£{\u0005\u0006\u001b\u00cc\u00e5X\u00e0\u000f£\bT´\u0006\u0081(\u00fc\u00ec\u0088\bb$\u00f6\u0016`\u0018\u001c\u009c\u0010t\u0089\u00d6\u00f2 1\u00e0\u00fb¤O9 \u0015¢\u0088\u00d9\b\u0014)\u001d\u0006\u0096\u0010w\u00fa\bb\u00e3¼\u00d1\u008f\u000502").length();
        int n4 = 8;
        int n5 = -1;
    Label_0150:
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
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0150;
                            }
                            n3 = (s = "P,\u0088\u00e0bW\u00c4\u0080\b&I\u00db\u0016\u00f6 \u0002¨").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0150;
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
        b = b2;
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
