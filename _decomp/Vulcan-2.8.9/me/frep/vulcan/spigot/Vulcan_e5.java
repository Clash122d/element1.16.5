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
import io.github.repooper.packetevents.utils.vector.Vector3f;
import io.github.repooper.packetevents.packetwrappers.play.out.explosion.WrappedPacketOutExplosion;
import org.bukkit.event.block.BlockPlaceEvent;
import io.github.repooper.packetevents.packetwrappers.play.out.abilities.WrappedPacketOutAbilities;
import io.github.repooper.packetevents.packetwrappers.play.in.pong.WrappedPacketInPong;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import io.github.repooper.packetevents.packetwrappers.play.out.position.WrappedPacketOutPosition;
import io.github.repooper.packetevents.packetwrappers.play.in.transaction.WrappedPacketInTransaction;
import io.github.repooper.packetevents.packetwrappers.play.out.gamestatechange.WrappedPacketOutGameStateChange;
import io.github.repooper.packetevents.packetwrappers.play.out.removeentityeffect.WrappedPacketOutRemoveEntityEffect;
import io.github.repooper.packetevents.packetwrappers.play.out.entityeffect.WrappedPacketOutEntityEffect;
import io.github.repooper.packetevents.packetwrappers.play.in.clientcommand.WrappedPacketInClientCommand$ClientCommand;
import io.github.repooper.packetevents.packetwrappers.play.in.clientcommand.WrappedPacketInClientCommand;
import java.util.Iterator;
import io.github.repooper.packetevents.utils.attributesnapshot.AttributeModifierWrapper$Operation;
import io.github.repooper.packetevents.utils.attributesnapshot.AttributeModifierWrapper;
import java.util.function.Predicate;
import java.util.ArrayList;
import io.github.repooper.packetevents.utils.attributesnapshot.AttributeSnapshotWrapper;
import io.github.repooper.packetevents.packetwrappers.play.out.updateattributes.WrappedPacketOutUpdateAttributes;
import java.util.HashMap;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import org.bukkit.GameMode;

public class Vulcan_e5
{
    private final Vulcan_eR Vulcan_PK;
    private boolean Vulcan_F6;
    private boolean Vulcan_L;
    private boolean Vulcan_F5;
    private boolean Vulcan_P0;
    private boolean Vulcan_P9;
    private boolean Vulcan_PD;
    private boolean Vulcan_Fq;
    private boolean Vulcan_PN;
    private boolean Vulcan_FI;
    private boolean Vulcan_Pz;
    private boolean Vulcan_u;
    private boolean Vulcan_c;
    private boolean Vulcan_A;
    private boolean Vulcan_FG;
    private boolean Vulcan_j;
    private boolean Vulcan_PY;
    private boolean Vulcan_Pq;
    private boolean Vulcan_Ps;
    private boolean Vulcan_Pm;
    private boolean Vulcan_J;
    private boolean Vulcan_F2;
    private boolean Vulcan_Pt;
    private boolean Vulcan_Pi;
    private boolean Vulcan_PB;
    private boolean Vulcan_d;
    private boolean Vulcan_Pb;
    private boolean Vulcan_P_;
    private boolean Vulcan_FO;
    private boolean Vulcan_Y;
    private boolean Vulcan_Pa;
    private boolean Vulcan_Po;
    private boolean Vulcan_b;
    private double Vulcan_i;
    private boolean Vulcan_PI;
    private int Vulcan_Ft;
    private int Vulcan_Pp;
    private int Vulcan_U;
    private int Vulcan_Fz;
    private int Vulcan_R;
    private int Vulcan_FH;
    private int Vulcan_PQ;
    private int Vulcan_z;
    private int Vulcan_PF;
    private int Vulcan_P4;
    private int Vulcan_t;
    private int Vulcan_F0;
    private int Vulcan_PS;
    private int Vulcan_P8;
    private int Vulcan_S;
    private int Vulcan_Fi;
    private int Vulcan_FV;
    private int Vulcan_FC;
    private int Vulcan_PO;
    private int Vulcan_q;
    private int Vulcan_Py;
    private int Vulcan_P7;
    private int Vulcan_r;
    private int Vulcan_I;
    private int Vulcan_Pg;
    private int Vulcan_l;
    private int Vulcan_s;
    private int Vulcan_h;
    private int Vulcan_G;
    private int Vulcan_Pc;
    private int Vulcan_F9;
    private int Vulcan_F7;
    private int Vulcan_k;
    private int Vulcan_Pl;
    private int Vulcan_PV;
    private int Vulcan_PE;
    private int Vulcan_Fp;
    private int Vulcan_y;
    private int Vulcan_m;
    private int Vulcan_FX;
    private int Vulcan_Fx;
    private int Vulcan_Pj;
    private int Vulcan__;
    private int Vulcan_PP;
    private int Vulcan_Fn;
    private int Vulcan_a;
    private int Vulcan_w;
    private int Vulcan_v;
    private int Vulcan_Ff;
    private int Vulcan_FZ;
    private int Vulcan_Fs;
    private int Vulcan_FM;
    private int Vulcan_PC;
    private int Vulcan_Pf;
    private int Vulcan_X;
    private int Vulcan_E;
    private int Vulcan_PM;
    private int Vulcan_Fm;
    private int Vulcan_Pu;
    private int Vulcan_Pe;
    private int Vulcan_M;
    private int Vulcan_p;
    private int Vulcan_g;
    private int Vulcan_Q;
    private int Vulcan_FT;
    private int Vulcan_PH;
    private int Vulcan_Pn;
    private int Vulcan_PA;
    private int Vulcan_P2;
    private int Vulcan_W;
    private int Vulcan_FQ;
    private int Vulcan_F8;
    private int Vulcan_Fk;
    private int Vulcan_O;
    private int Vulcan_PL;
    private int Vulcan_f;
    private int Vulcan_Pd;
    private int Vulcan_D;
    private int Vulcan_P3;
    private int Vulcan_PR;
    private int Vulcan_Fc;
    private double Vulcan_PJ;
    private double Vulcan_Fg;
    private double Vulcan_Z;
    private double Vulcan_F3;
    private double Vulcan_V;
    private double Vulcan_Px;
    private double Vulcan_Pw;
    private double Vulcan_o;
    private double Vulcan_C;
    private double Vulcan_P1;
    private double Vulcan_PW;
    private double Vulcan_Fv;
    private double Vulcan_PG;
    private double Vulcan_FN;
    private double Vulcan_PX;
    private double Vulcan_Pk;
    private double Vulcan_FS;
    private long Vulcan_FA;
    private long Vulcan_Fh;
    private long Vulcan_Fu;
    private GameMode Vulcan_x;
    private short Vulcan_Fr;
    private short Vulcan_n;
    private short Vulcan_Ph;
    private short Vulcan_H;
    private short Vulcan_B;
    private short Vulcan_Pv;
    private short Vulcan_Pr;
    private short Vulcan_N;
    private final Map Vulcan_Fe;
    private final Map Vulcan_Fj;
    private final Map Vulcan_FL;
    private final Map Vulcan_P6;
    private ItemStack Vulcan_P5;
    private ItemStack Vulcan_PZ;
    private ItemStack Vulcan_PU;
    private ItemStack Vulcan_T;
    private ItemStack Vulcan_K;
    private ItemStack Vulcan_e;
    final Vulcan_sR Vulcan_F;
    public final String Vulcan_Fb;
    public final String Vulcan_PT;
    public final UUID Vulcan_P;
    private static int Vulcan_FW;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_e5(final Vulcan_eR vulcan_PK) {
        this.Vulcan_i = 0.0;
        this.Vulcan_R = 0;
        this.Vulcan_t = 100;
        this.Vulcan_F0 = 1000;
        this.Vulcan_PO = 100;
        this.Vulcan_Pg = 100;
        this.Vulcan_l = 100;
        this.Vulcan_s = 100;
        this.Vulcan_Pl = 100;
        this.Vulcan_PV = 100;
        this.Vulcan_PE = 100;
        this.Vulcan_Fp = 100;
        this.Vulcan_y = 150;
        this.Vulcan_m = 100;
        this.Vulcan_FX = 100;
        this.Vulcan_Pj = 100;
        this.Vulcan__ = 100;
        this.Vulcan_PP = 100;
        this.Vulcan_Fs = 100;
        this.Vulcan_FM = 100;
        this.Vulcan_PC = 0;
        this.Vulcan_Pf = 0;
        this.Vulcan_X = 0;
        this.Vulcan_E = 0;
        this.Vulcan_PM = 0;
        this.Vulcan_Fm = 100;
        this.Vulcan_Pu = 100;
        this.Vulcan_Pe = 100;
        this.Vulcan_M = 100;
        this.Vulcan_p = 100;
        this.Vulcan_g = 100;
        this.Vulcan_Q = 100;
        this.Vulcan_FT = 100;
        this.Vulcan_PH = 0;
        this.Vulcan_PA = 0;
        this.Vulcan_P2 = 100;
        this.Vulcan_W = 500;
        this.Vulcan_FQ = 1000;
        this.Vulcan_F8 = 1000;
        this.Vulcan_Fk = 100;
        this.Vulcan_O = 100;
        this.Vulcan_PL = 100;
        this.Vulcan_f = 100;
        this.Vulcan_Pd = 100;
        this.Vulcan_D = 100;
        this.Vulcan_P3 = 100;
        this.Vulcan_PR = 0;
        this.Vulcan_Fc = 0;
        this.Vulcan_x = GameMode.SURVIVAL;
        this.Vulcan_Fr = -29768;
        this.Vulcan_n = -28768;
        this.Vulcan_Ph = -27768;
        this.Vulcan_H = -26768;
        this.Vulcan_B = -29768;
        this.Vulcan_Pv = -28768;
        this.Vulcan_Pr = -27768;
        this.Vulcan_N = -26768;
        this.Vulcan_Fe = new HashMap();
        this.Vulcan_Fj = new HashMap();
        this.Vulcan_FL = new HashMap();
        this.Vulcan_P6 = new HashMap();
        this.Vulcan_F = new Vulcan_sR(15);
        final String[] b = Vulcan_e5.b;
        this.Vulcan_Fb = b[0];
        this.Vulcan_PT = b[1];
        this.Vulcan_P = UUID.fromString(b[3]);
        this.Vulcan_PK = vulcan_PK;
    }
    
    public void Vulcan_Px(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          31387339760742
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    37: aload_0        
        //    38: iconst_1       
        //    39: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F5:Z
        //    42: astore          7
        //    44: aload           7
        //    46: ifnull          128
        //    49: getstatic       me/frep/vulcan/spigot/Vulcan_sb.Vulcan_U:[I
        //    52: aload_2        
        //    53: lload           5
        //    55: iconst_1       
        //    56: anewarray       Ljava/lang/Object;
        //    59: dup_x2         
        //    60: dup_x2         
        //    61: pop            
        //    62: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    65: iconst_0       
        //    66: swap           
        //    67: aastore        
        //    68: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //    71: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.ordinal:()I
        //    74: iaload         
        //    75: tableswitch {
        //                2: 116
        //                3: 139
        //                4: 156
        //                5: 173
        //                6: 190
        //                7: 202
        //          default: 214
        //        }
        //   112: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_0        
        //   117: iconst_1       
        //   118: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F6:Z
        //   121: goto            128
        //   124: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: aload           7
        //   130: lload_3        
        //   131: lconst_0       
        //   132: lcmp           
        //   133: iflt            146
        //   136: ifnonnull       214
        //   139: aload_0        
        //   140: iconst_0       
        //   141: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F6:Z
        //   144: aload           7
        //   146: ifnonnull       214
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: aload_0        
        //   157: iconst_1       
        //   158: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_L:Z
        //   161: aload           7
        //   163: ifnonnull       214
        //   166: goto            173
        //   169: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: aload_0        
        //   174: iconst_0       
        //   175: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_L:Z
        //   178: aload           7
        //   180: ifnonnull       214
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: aload           7
        //   192: ifnonnull       214
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: aload_0        
        //   203: iconst_0       
        //   204: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_g:I
        //   207: goto            214
        //   210: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: return         
        //    StackMapTable: 00 10 FF 00 70 00 06 07 00 02 07 01 7C 07 01 57 04 04 07 01 7D 00 01 07 01 55 03 47 07 01 55 03 0A 46 07 01 7D 45 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 47 07 01 55 03 47 07 01 55 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  44     112    112    116    Ljava/lang/RuntimeException;
        //  49     121    124    128    Ljava/lang/RuntimeException;
        //  128    149    152    156    Ljava/lang/RuntimeException;
        //  139    166    169    173    Ljava/lang/RuntimeException;
        //  156    183    186    190    Ljava/lang/RuntimeException;
        //  173    195    198    202    Ljava/lang/RuntimeException;
        //  190    207    210    214    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0139:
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
    
    public void Vulcan_Bq(final Object[] array) {
        final WrappedPacketOutUpdateAttributes wrappedPacketOutUpdateAttributes = (WrappedPacketOutUpdateAttributes)array[0];
        final long n2;
        final long n = n2 = (Vulcan_e5.a ^ (long)array[1]);
        final long l = n2 ^ 0x3F6DF3E5901L;
        final long i = n2 ^ 0x1B8F4FE5D73BL;
        final long j = n2 ^ 0x10E86A600770L;
        final long n3 = n2 ^ 0x718954C0CD6CL;
        final long k = n2 ^ 0x27B09AB9FA0AL;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        final Iterator iterator = wrappedPacketOutUpdateAttributes.Vulcan_t(new Object[] { l }).iterator();
        final String[] array2 = vulcan_D;
        while (iterator.hasNext()) {
            Object o = iterator.next();
        Label_0501_Outer:
            while (true) {
                final AttributeSnapshotWrapper attributeSnapshotWrapper = (AttributeSnapshotWrapper)o;
                if (!attributeSnapshotWrapper.Vulcan_A(new Object[] { i }).equals(Vulcan_sT.Vulcan_H(new Object[0]) ? Vulcan_e5.b[2] : Vulcan_e5.b[7])) {
                    break;
                }
                double vulcan_F = attributeSnapshotWrapper.Vulcan_F(new Object[0]);
                final ArrayList list = new ArrayList(attributeSnapshotWrapper.Vulcan_N(new Object[] { j }));
                list.removeIf((Predicate)this::lambda$handleUpdateAttributes$0);
                for (final AttributeModifierWrapper attributeModifierWrapper : list) {
                    final AttributeModifierWrapper$Operation attributeModifierWrapper$Operation = (AttributeModifierWrapper$Operation)(o = attributeModifierWrapper.Vulcan_R(new Object[] { n3 }));
                    if (array2 == null) {
                        continue Label_0501_Outer;
                    }
                    if (attributeModifierWrapper$Operation == AttributeModifierWrapper$Operation.ADDITION) {
                        vulcan_F += attributeModifierWrapper.Vulcan_n(new Object[0]);
                    }
                    if (array2 == null) {
                        break;
                    }
                }
                float n4 = (float)attributeSnapshotWrapper.Vulcan_F(new Object[0]);
                final Iterator iterator3 = (Iterator)(o = list.iterator());
                if (n >= 0L) {
                    final Iterator iterator4 = iterator3;
                    Iterator iterator5 = null;
                Label_0350_Outer:
                    while (true) {
                        while (true) {
                            Label_0410: {
                                if (!iterator4.hasNext()) {
                                    break Label_0410;
                                }
                                final Object o2 = iterator4.next();
                                final AttributeModifierWrapper attributeModifierWrapper2 = (AttributeModifierWrapper)o2;
                                final AttributeModifierWrapper$Operation attributeModifierWrapper$Operation2 = (AttributeModifierWrapper$Operation)(o = attributeModifierWrapper2.Vulcan_R(new Object[] { n3 }));
                                if (array2 == null) {
                                    continue Label_0501_Outer;
                                }
                                if (attributeModifierWrapper$Operation2 == AttributeModifierWrapper$Operation.MULTIPLY_BASE) {
                                    n4 += (float)(vulcan_F * attributeModifierWrapper2.Vulcan_n(new Object[0]));
                                }
                                if (array2 != null) {
                                    continue Label_0350_Outer;
                                }
                            }
                            Object o2;
                            iterator5 = (Iterator)(o2 = list.iterator());
                            if (n >= 0L) {
                                break;
                            }
                            continue Label_0501_Outer;
                        }
                    }
                    final Iterator iterator6 = iterator5;
                Label_0501:
                    while (true) {
                        while (iterator6.hasNext()) {
                            n4 *= (float)(1.0 + ((AttributeModifierWrapper)iterator6.next()).Vulcan_n(new Object[0]));
                            final Object[] array4;
                            Label_0528: {
                                try {
                                    do {
                                        final String[] array3 = array2;
                                        if (n <= 0L) {
                                            break Label_0528;
                                        }
                                        if (array3 == null) {
                                            break Label_0501;
                                        }
                                        if (array2 == null) {
                                            continue Label_0501_Outer;
                                        }
                                        continue Label_0501;
                                    } while (n < 0L);
                                }
                                catch (final RuntimeException ex) {
                                    throw a(ex);
                                }
                                break;
                                array4 = new Object[] { this.Vulcan_i, k };
                            }
                            Vulcan_sT.Vulcan_x(array4);
                            break Label_0501_Outer;
                        }
                        this.Vulcan_i = n4;
                        continue Label_0501;
                    }
                }
            }
            if (array2 == null) {
                break;
            }
        }
    }
    
    public void Vulcan_DD(final Object[] array) {
        this.Vulcan_S = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_Dj(final Object[] array) {
        this.Vulcan_Ft = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_oF(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          54184191111321
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          67902565621578
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    45: aload_0        
        //    46: iconst_1       
        //    47: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PN:Z
        //    50: astore          9
        //    52: aload           9
        //    54: ifnull          147
        //    57: getstatic       me/frep/vulcan/spigot/Vulcan_sb.Vulcan_N:[I
        //    60: aload           4
        //    62: lload           7
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //    80: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.ordinal:()I
        //    83: iaload         
        //    84: tableswitch {
        //                2: 128
        //                3: 158
        //                4: 188
        //                5: 218
        //                6: 241
        //                7: 241
        //          default: 265
        //        }
        //   124: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: aload_0        
        //   129: iconst_1       
        //   130: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P9:Z
        //   133: aload_0        
        //   134: invokestatic    java/lang/System.currentTimeMillis:()J
        //   137: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FA:J
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: lload_2        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: ifle            265
        //   153: aload           9
        //   155: ifnonnull       265
        //   158: aload_0        
        //   159: invokestatic    java/lang/System.currentTimeMillis:()J
        //   162: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fh:J
        //   165: aload_0        
        //   166: iconst_0       
        //   167: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P9:Z
        //   170: lload_2        
        //   171: lconst_0       
        //   172: lcmp           
        //   173: ifle            265
        //   176: aload           9
        //   178: ifnonnull       265
        //   181: goto            188
        //   184: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: aload_0        
        //   189: invokestatic    java/lang/System.currentTimeMillis:()J
        //   192: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fu:J
        //   195: aload_0        
        //   196: iconst_0       
        //   197: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P9:Z
        //   200: lload_2        
        //   201: lconst_0       
        //   202: lcmp           
        //   203: iflt            265
        //   206: aload           9
        //   208: ifnonnull       265
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: iconst_1       
        //   220: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PD:Z
        //   223: lload_2        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            265
        //   229: aload           9
        //   231: ifnonnull       265
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: aload_0        
        //   242: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   245: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   248: iconst_0       
        //   249: anewarray       Ljava/lang/Object;
        //   252: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   255: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pp:I
        //   258: goto            265
        //   261: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: lload_2        
        //   266: lconst_0       
        //   267: lcmp           
        //   268: ifle            361
        //   271: aload           4
        //   273: lload           7
        //   275: iconst_1       
        //   276: anewarray       Ljava/lang/Object;
        //   279: dup_x2         
        //   280: dup_x2         
        //   281: pop            
        //   282: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   285: iconst_0       
        //   286: swap           
        //   287: aastore        
        //   288: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   291: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.ABORT_DESTROY_BLOCK:Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   294: if_acmpne       368
        //   297: aload_0        
        //   298: aload           4
        //   300: lload           5
        //   302: iconst_1       
        //   303: anewarray       Ljava/lang/Object;
        //   306: dup_x2         
        //   307: dup_x2         
        //   308: pop            
        //   309: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   312: iconst_0       
        //   313: swap           
        //   314: aastore        
        //   315: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_P:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   318: iconst_0       
        //   319: anewarray       Ljava/lang/Object;
        //   322: invokevirtual   io/github/repooper/packetevents/utils/vector/Vector3i.Vulcan_t:([Ljava/lang/Object;)I
        //   325: i2d            
        //   326: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PJ:D
        //   329: aload_0        
        //   330: aload           4
        //   332: lload           5
        //   334: iconst_1       
        //   335: anewarray       Ljava/lang/Object;
        //   338: dup_x2         
        //   339: dup_x2         
        //   340: pop            
        //   341: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_P:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   io/github/repooper/packetevents/utils/vector/Vector3i.Vulcan_U:([Ljava/lang/Object;)I
        //   357: i2d            
        //   358: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fg:D
        //   361: goto            368
        //   364: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   367: athrow         
        //   368: return         
        //    StackMapTable: 00 10 FF 00 7C 00 07 07 00 02 07 01 7C 04 07 02 03 04 04 07 01 7D 00 01 07 01 55 03 4E 07 01 55 03 0A 59 07 01 55 03 59 07 01 55 03 52 07 01 55 03 53 07 01 55 03 FB 00 5F 42 07 01 55 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  52     124    124    128    Ljava/lang/RuntimeException;
        //  57     140    143    147    Ljava/lang/RuntimeException;
        //  147    181    184    188    Ljava/lang/RuntimeException;
        //  158    211    214    218    Ljava/lang/RuntimeException;
        //  188    234    237    241    Ljava/lang/RuntimeException;
        //  218    258    261    265    Ljava/lang/RuntimeException;
        //  265    361    364    368    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0158:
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
    
    public void Vulcan_nV(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/entity/EntityType;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    28: astore          5
        //    30: getstatic       me/frep/vulcan/spigot/Vulcan_sb.Vulcan_v:[I
        //    33: aload_2        
        //    34: invokevirtual   org/bukkit/entity/EntityType.ordinal:()I
        //    37: iaload         
        //    38: aload           5
        //    40: ifnull          203
        //    43: tableswitch {
        //                2: 92
        //                3: 115
        //                4: 138
        //                5: 138
        //                6: 138
        //                7: 161
        //                8: 161
        //                9: 184
        //          default: 196
        //        }
        //    88: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: aload_0        
        //    93: iconst_0       
        //    94: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PO:I
        //    97: aload           5
        //    99: lload_3        
        //   100: lconst_0       
        //   101: lcmp           
        //   102: ifle            200
        //   105: ifnonnull       196
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload_0        
        //   116: iconst_0       
        //   117: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fn:I
        //   120: aload           5
        //   122: lload_3        
        //   123: lconst_0       
        //   124: lcmp           
        //   125: ifle            200
        //   128: ifnonnull       196
        //   131: goto            138
        //   134: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload_0        
        //   139: iconst_0       
        //   140: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FM:I
        //   143: aload           5
        //   145: lload_3        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: ifle            200
        //   151: ifnonnull       196
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: aload_0        
        //   162: iconst_0       
        //   163: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fk:I
        //   166: aload           5
        //   168: lload_3        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: ifle            200
        //   174: ifnonnull       196
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: aload_0        
        //   185: iconst_0       
        //   186: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:I
        //   189: goto            196
        //   192: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   195: athrow         
        //   196: iconst_0       
        //   197: anewarray       Ljava/lang/Object;
        //   200: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //   203: lload_3        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            257
        //   209: aload           5
        //   211: ifnull          257
        //   214: ifeq            250
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload_2        
        //   225: getstatic       org/bukkit/entity/EntityType.HOGLIN:Lorg/bukkit/entity/EntityType;
        //   228: if_acmpne       250
        //   231: goto            238
        //   234: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: aload_0        
        //   239: iconst_0       
        //   240: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pn:I
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: iconst_0       
        //   251: anewarray       Ljava/lang/Object;
        //   254: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_y:([Ljava/lang/Object;)Z
        //   257: ifeq            286
        //   260: aload_2        
        //   261: getstatic       org/bukkit/entity/EntityType.RAVAGER:Lorg/bukkit/entity/EntityType;
        //   264: if_acmpne       286
        //   267: goto            274
        //   270: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   273: athrow         
        //   274: aload_0        
        //   275: iconst_0       
        //   276: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F8:I
        //   279: goto            286
        //   282: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   285: athrow         
        //   286: return         
        //    StackMapTable: 00 19 FF 00 58 00 05 07 00 02 07 01 7C 07 02 36 04 07 01 7D 00 01 07 01 55 03 52 07 01 55 03 52 07 01 55 03 52 07 01 55 03 52 07 01 55 03 47 07 01 55 03 43 07 01 7C 42 01 50 07 01 55 03 49 07 01 55 03 47 07 01 55 03 46 01 4C 07 01 55 03 47 07 01 55 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     88     88     92     Ljava/lang/RuntimeException;
        //  43     108    111    115    Ljava/lang/RuntimeException;
        //  92     131    134    138    Ljava/lang/RuntimeException;
        //  115    154    157    161    Ljava/lang/RuntimeException;
        //  138    177    180    184    Ljava/lang/RuntimeException;
        //  161    189    192    196    Ljava/lang/RuntimeException;
        //  203    217    220    224    Ljava/lang/RuntimeException;
        //  214    231    234    238    Ljava/lang/RuntimeException;
        //  224    243    246    250    Ljava/lang/RuntimeException;
        //  257    267    270    274    Ljava/lang/RuntimeException;
        //  260    279    282    286    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_D9(final Object[] array) {
        this.Vulcan_FV = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
        this.Vulcan_Fm = 0;
    }
    
    public void Vulcan_j(final Object[] array) {
        this.Vulcan_Fi = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_F(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketInClientCommand wrappedPacketInClientCommand = (WrappedPacketInClientCommand)array[1];
        final long n = Vulcan_e5.a ^ longValue;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        Label_0107: {
            Label_0084: {
                try {
                    if (vulcan_D == null) {
                        break Label_0107;
                    }
                    final int[] array2 = Vulcan_sb.Vulcan_Z;
                    final WrappedPacketInClientCommand wrappedPacketInClientCommand2 = wrappedPacketInClientCommand;
                    final int n2 = 0;
                    final Object[] array3 = new Object[n2];
                    final WrappedPacketInClientCommand$ClientCommand wrappedPacketInClientCommand$ClientCommand = wrappedPacketInClientCommand2.Vulcan_K(array3);
                    final int n3 = wrappedPacketInClientCommand$ClientCommand.ordinal();
                    final int n4 = array2[n3];
                    switch (n4) {
                        case 1: {
                            break Label_0084;
                            break Label_0084;
                        }
                        case 2: {
                            break Label_0107;
                            break Label_0107;
                        }
                        default: {
                            return;
                        }
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int[] array2 = Vulcan_sb.Vulcan_Z;
                    final WrappedPacketInClientCommand wrappedPacketInClientCommand2 = wrappedPacketInClientCommand;
                    final int n2 = 0;
                    final Object[] array3 = new Object[n2];
                    final WrappedPacketInClientCommand$ClientCommand wrappedPacketInClientCommand$ClientCommand = wrappedPacketInClientCommand2.Vulcan_K(array3);
                    final int n3 = wrappedPacketInClientCommand$ClientCommand.ordinal();
                    final int n4 = array2[n3];
                    switch (n4) {
                        case 1: {
                            this.Vulcan_Fq = true;
                            break;
                        }
                        case 2: {
                            break Label_0107;
                            break Label_0107;
                        }
                        default: {
                            return;
                        }
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n >= 0L) {
                    if (vulcan_D == null) {
                        this.Vulcan_Py = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public void Vulcan_DH(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: aload_0        
        //    22: iconst_1       
        //    23: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P0:Z
        //    26: astore          4
        //    28: iconst_0       
        //    29: anewarray       Ljava/lang/Object;
        //    32: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //    35: aload           4
        //    37: ifnull          105
        //    40: ifeq            205
        //    43: goto            50
        //    46: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: aload_0        
        //    51: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    54: aload           4
        //    56: ifnull          182
        //    59: goto            66
        //    62: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: iconst_0       
        //    67: anewarray       Ljava/lang/Object;
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    73: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //    78: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand:()Lorg/bukkit/inventory/ItemStack;
        //    83: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //    86: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    89: getstatic       me/frep/vulcan/spigot/Vulcan_e5.b:[Ljava/lang/String;
        //    92: bipush          6
        //    94: aaload         
        //    95: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: ifne            171
        //   108: aload_0        
        //   109: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   112: aload           4
        //   114: lload_2        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: iflt            186
        //   120: ifnull          182
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   137: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   142: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   147: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   150: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   153: getstatic       me/frep/vulcan/spigot/Vulcan_e5.b:[Ljava/lang/String;
        //   156: iconst_5       
        //   157: aaload         
        //   158: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   161: ifeq            205
        //   164: goto            171
        //   167: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: aload_0        
        //   172: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   175: goto            182
        //   178: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   189: iconst_0       
        //   190: iconst_1       
        //   191: anewarray       Ljava/lang/Object;
        //   194: dup_x1         
        //   195: swap           
        //   196: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   199: iconst_0       
        //   200: swap           
        //   201: aastore        
        //   202: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)V
        //   205: return         
        //    StackMapTable: 00 0E FF 00 2E 00 04 07 00 02 07 01 7C 04 07 01 7D 00 01 07 01 55 03 4B 07 01 55 43 07 02 60 62 07 01 55 43 01 54 07 01 55 43 07 02 60 64 07 01 55 03 46 07 01 55 43 07 02 60 FF 00 03 00 04 07 00 02 07 01 7C 04 07 01 7D 00 02 07 02 60 07 01 7C 12
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  28     43     46     50     Ljava/lang/RuntimeException;
        //  40     59     62     66     Ljava/lang/RuntimeException;
        //  50     98     101    105    Ljava/lang/RuntimeException;
        //  105    123    126    130    Ljava/lang/RuntimeException;
        //  108    164    167    171    Ljava/lang/RuntimeException;
        //  130    175    178    182    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0050:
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
    
    public void Vulcan_Dx(final Object[] array) {
        this.Vulcan_Fq = false;
    }
    
    public void Vulcan_Di(final Object[] array) {
        this.Vulcan_FH = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_DJ(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P9:Z
        //    27: aload           4
        //    29: ifnull          84
        //    32: ifeq            71
        //    35: goto            42
        //    38: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: aload_0        
        //    43: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    56: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:I
        //    59: aload           4
        //    61: ifnonnull       280
        //    64: goto            71
        //    67: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: aload_0        
        //    72: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PJ:D
        //    75: dconst_0       
        //    76: dcmpl          
        //    77: goto            84
        //    80: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: lload_2        
        //    85: lconst_0       
        //    86: lcmp           
        //    87: ifle            130
        //    90: aload           4
        //    92: ifnull          130
        //    95: ifeq            280
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload_0        
        //   106: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fg:D
        //   109: aload           4
        //   111: ifnull          158
        //   114: goto            121
        //   117: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: dconst_0       
        //   122: dcmpl          
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: ifeq            280
        //   133: aload_0        
        //   134: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Object;
        //   141: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   151: goto            158
        //   154: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: dstore          5
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   178: dstore          7
        //   180: aload_0        
        //   181: dload           5
        //   183: aload_0        
        //   184: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PJ:D
        //   187: dsub           
        //   188: invokestatic    java/lang/Math.abs:(D)D
        //   191: dload           7
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fg:D
        //   197: dsub           
        //   198: invokestatic    java/lang/Math.abs:(D)D
        //   201: iconst_2       
        //   202: anewarray       Ljava/lang/Object;
        //   205: dup_x2         
        //   206: dup_x2         
        //   207: pop            
        //   208: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   211: iconst_1       
        //   212: swap           
        //   213: aastore        
        //   214: dup_x2         
        //   215: dup_x2         
        //   216: pop            
        //   217: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   226: lload_2        
        //   227: lconst_0       
        //   228: lcmp           
        //   229: iflt            277
        //   232: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Z:D
        //   235: aload_0        
        //   236: aload           4
        //   238: ifnull          266
        //   241: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Z:D
        //   244: ldc2_w          12.0
        //   247: dcmpl          
        //   248: ifle            280
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: aload_0        
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: aload_0        
        //   267: aload_0        
        //   268: dconst_0       
        //   269: dup2_x1        
        //   270: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Z:D
        //   273: dup2_x1        
        //   274: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fg:D
        //   277: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PJ:D
        //   280: return         
        //    StackMapTable: 00 14 FF 00 26 00 04 07 00 02 07 01 7C 04 07 01 7D 00 01 07 01 55 03 58 07 01 55 03 48 07 01 55 43 01 50 07 01 55 03 4B 07 01 55 43 03 44 07 01 55 43 01 57 07 01 55 43 03 FF 00 5F 00 06 07 00 02 07 01 7C 04 07 01 7D 03 03 00 01 07 01 55 03 43 07 01 55 43 07 00 02 FF 00 0A 00 06 07 00 02 07 01 7C 04 07 01 7D 03 03 00 02 07 00 02 03 F9 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  32     64     67     71     Ljava/lang/RuntimeException;
        //  42     77     80     84     Ljava/lang/RuntimeException;
        //  84     98     101    105    Ljava/lang/RuntimeException;
        //  95     114    117    121    Ljava/lang/RuntimeException;
        //  105    123    126    130    Ljava/lang/RuntimeException;
        //  130    151    154    158    Ljava/lang/RuntimeException;
        //  180    251    254    258    Ljava/lang/RuntimeException;
        //  241    259    262    266    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_D5(final Object[] array) {
        this.Vulcan_PE = 0;
    }
    
    public void Vulcan_DQ(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    21: aload_0        
        //    22: aload_0        
        //    23: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    26: iconst_0       
        //    27: anewarray       Ljava/lang/Object;
        //    30: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    33: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //    38: invokevirtual   org/bukkit/inventory/ItemStack.getAmount:()I
        //    41: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PQ:I
        //    44: aload_0        
        //    45: aload_0        
        //    46: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    56: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //    61: invokeinterface org/bukkit/inventory/PlayerInventory.getHeldItemSlot:()I
        //    66: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PF:I
        //    69: astore          4
        //    71: aload_0        
        //    72: aload           4
        //    74: ifnull          157
        //    77: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PQ:I
        //    80: aload_0        
        //    81: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_z:I
        //    84: if_icmpne       148
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: lload_2        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: iflt            164
        //   100: aload_0        
        //   101: aload           4
        //   103: ifnull          157
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: lload_2        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: ifle            149
        //   119: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PF:I
        //   122: aload_0        
        //   123: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P4:I
        //   126: if_icmpne       148
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: aload_0        
        //   137: iconst_0       
        //   138: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_m:I
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: aload_0        
        //   149: aload_0        
        //   150: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PF:I
        //   153: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P4:I
        //   156: aload_0        
        //   157: aload_0        
        //   158: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PQ:I
        //   161: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_z:I
        //   164: return         
        //    StackMapTable: 00 0B FF 00 5A 00 04 07 00 02 07 01 7C 04 07 01 7D 00 01 07 01 55 03 4E 07 01 55 43 07 00 02 52 07 01 55 03 47 07 01 55 03 40 07 00 02 47 07 00 02 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  71     87     90     94     Ljava/lang/RuntimeException;
        //  77     106    109    113    Ljava/lang/RuntimeException;
        //  94     129    132    136    Ljava/lang/RuntimeException;
        //  113    141    144    148    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_Os(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        this.Vulcan_FT = 0;
        this.Vulcan_F3 = doubleValue;
        this.Vulcan_V = doubleValue2;
        this.Vulcan_Px = doubleValue3;
    }
    
    public void Vulcan_DL(final Object[] array) {
        this.Vulcan_Pj = 0;
    }
    
    public void Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          79887551884278
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          31627913010305
        //    37: lxor           
        //    38: lstore          7
        //    40: dup2           
        //    41: ldc2_w          61599815254100
        //    44: lxor           
        //    45: lstore          9
        //    47: pop2           
        //    48: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    51: aload_0        
        //    52: dup            
        //    53: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fr:S
        //    56: iconst_1       
        //    57: iadd           
        //    58: i2s            
        //    59: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fr:S
        //    62: astore          11
        //    64: aload_0        
        //    65: dup            
        //    66: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:S
        //    69: iconst_1       
        //    70: iadd           
        //    71: i2s            
        //    72: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:S
        //    75: aload_0        
        //    76: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fr:S
        //    79: sipush          -28769
        //    82: aload           11
        //    84: ifnull          136
        //    87: if_icmple       111
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: sipush          -29768
        //   101: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fr:S
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: lload_3        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: ifle            158
        //   117: aload_0        
        //   118: aload           11
        //   120: ifnull          154
        //   123: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:S
        //   126: sipush          -28769
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: if_icmple       153
        //   139: aload_0        
        //   140: sipush          -29768
        //   143: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:S
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_0        
        //   154: iconst_0       
        //   155: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:I
        //   158: new             Lorg/bukkit/util/Vector;
        //   161: dup            
        //   162: aload_2        
        //   163: lload           7
        //   165: iconst_1       
        //   166: anewarray       Ljava/lang/Object;
        //   169: dup_x2         
        //   170: dup_x2         
        //   171: pop            
        //   172: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   175: iconst_0       
        //   176: swap           
        //   177: aastore        
        //   178: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_t:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Object;
        //   185: invokevirtual   io/github/repooper/packetevents/utils/vector/Vector3d.Vulcan_B:([Ljava/lang/Object;)D
        //   188: aload_2        
        //   189: lload           7
        //   191: iconst_1       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x2         
        //   196: dup_x2         
        //   197: pop            
        //   198: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   201: iconst_0       
        //   202: swap           
        //   203: aastore        
        //   204: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_t:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   207: iconst_0       
        //   208: anewarray       Ljava/lang/Object;
        //   211: invokevirtual   io/github/repooper/packetevents/utils/vector/Vector3d.Vulcan_v:([Ljava/lang/Object;)D
        //   214: aload_2        
        //   215: lload           7
        //   217: iconst_1       
        //   218: anewarray       Ljava/lang/Object;
        //   221: dup_x2         
        //   222: dup_x2         
        //   223: pop            
        //   224: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_t:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   233: iconst_0       
        //   234: anewarray       Ljava/lang/Object;
        //   237: invokevirtual   io/github/repooper/packetevents/utils/vector/Vector3d.Vulcan_i:([Ljava/lang/Object;)D
        //   240: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   243: astore          12
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: iflt            266
        //   251: aload_0        
        //   252: aload           11
        //   254: ifnull          343
        //   257: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   260: aload           12
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   265: pop            
        //   266: iconst_0       
        //   267: anewarray       Ljava/lang/Object;
        //   270: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_G:([Ljava/lang/Object;)Z
        //   273: ifeq            335
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: aload_0        
        //   284: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   287: aload_0        
        //   288: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:S
        //   291: lload           9
        //   293: iconst_2       
        //   294: anewarray       Ljava/lang/Object;
        //   297: dup_x2         
        //   298: dup_x2         
        //   299: pop            
        //   300: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   303: iconst_1       
        //   304: swap           
        //   305: aastore        
        //   306: dup_x1         
        //   307: swap           
        //   308: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   311: iconst_0       
        //   312: swap           
        //   313: aastore        
        //   314: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_d:([Ljava/lang/Object;)V
        //   317: aload           11
        //   319: lload_3        
        //   320: lconst_0       
        //   321: lcmp           
        //   322: iflt            393
        //   325: ifnonnull       376
        //   328: goto            335
        //   331: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   334: athrow         
        //   335: aload_0        
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   346: aload_0        
        //   347: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fr:S
        //   350: lload           5
        //   352: iconst_2       
        //   353: anewarray       Ljava/lang/Object;
        //   356: dup_x2         
        //   357: dup_x2         
        //   358: pop            
        //   359: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   362: iconst_1       
        //   363: swap           
        //   364: aastore        
        //   365: dup_x1         
        //   366: swap           
        //   367: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   370: iconst_0       
        //   371: swap           
        //   372: aastore        
        //   373: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)V
        //   376: aload_0        
        //   377: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P6:Ljava/util/Map;
        //   380: aload_0        
        //   381: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fr:S
        //   384: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   387: aload_2        
        //   388: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   393: pop            
        //   394: return         
        //    StackMapTable: 00 13 FF 00 5D 00 08 07 00 02 07 01 7C 07 02 C6 04 04 04 04 07 01 7D 00 01 07 01 55 03 49 07 01 55 03 54 07 01 55 FF 00 03 00 08 07 00 02 07 01 7C 07 02 C6 04 04 04 04 07 01 7D 00 02 01 01 4C 07 01 55 03 40 07 00 02 03 FC 00 6B 07 02 CE 4C 07 01 55 03 6F 07 01 55 03 43 07 01 55 43 07 00 02 20 50 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  64     90     93     97     Ljava/lang/RuntimeException;
        //  87     104    107    111    Ljava/lang/RuntimeException;
        //  111    129    132    136    Ljava/lang/RuntimeException;
        //  136    146    149    153    Ljava/lang/RuntimeException;
        //  245    276    279    283    Ljava/lang/RuntimeException;
        //  257    328    331    335    Ljava/lang/RuntimeException;
        //  283    336    339    343    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_vt(final Object[] array) {
        final WrappedPacketOutEntityEffect wrappedPacketOutEntityEffect = (WrappedPacketOutEntityEffect)array[0];
        final long n2;
        final long n = n2 = (Vulcan_e5.a ^ (long)array[1]);
        final long l = n2 ^ 0x1E3470CB1F35L;
        final long n3 = n2 ^ 0x6E9A66F6B497L;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        ++this.Vulcan_n;
        ++this.Vulcan_Pv;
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
                                n4 = (n5 = this.Vulcan_n);
                                n6 = (n7 = -27769);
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
                                    this.Vulcan_n = -28768;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            final short vulcan_G = n5 = this.Vulcan_Pv;
                            if (n <= 0L || array2 == null) {
                                break Label_0154;
                            }
                            n7 = -27769;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n5 > n7) {
                            this.Vulcan_Pv = -28768;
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
                    final Vulcan_e5 vulcan_e5 = this;
                    final Vulcan_eR vulcan_eR = vulcan_e5.Vulcan_PK;
                    final Vulcan_e5 vulcan_e6 = this;
                    final short n8 = vulcan_e6.Vulcan_Pv;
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
                    if (n17 <= 0) {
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
                final Vulcan_e5 vulcan_e5 = this;
                final Vulcan_eR vulcan_eR = vulcan_e5.Vulcan_PK;
                final Vulcan_e5 vulcan_e6 = this;
                final short n8 = vulcan_e6.Vulcan_Pv;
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
                if (n17 <= 0) {
                    return;
                }
                if (array4 == null) {
                    this.Vulcan_PK.Vulcan_R(new Object[] { this.Vulcan_n, l });
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
        this.Vulcan_Fe.put(this.Vulcan_n, wrappedPacketOutEntityEffect);
    }
    
    public void Vulcan_me(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketOutRemoveEntityEffect wrappedPacketOutRemoveEntityEffect = (WrappedPacketOutRemoveEntityEffect)array[1];
        final long n2;
        final long n = n2 = (Vulcan_e5.a ^ longValue);
        final long l = n2 ^ 0x4BF46634BC4CL;
        final long n3 = n2 ^ 0x3B5A700917EEL;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        ++this.Vulcan_Ph;
        ++this.Vulcan_Pr;
        final String[] array2 = vulcan_D;
        Label_0208: {
            Label_0153: {
                Label_0129: {
                    short n5 = 0;
                    short n7 = 0;
                    Label_0104: {
                        Label_0090: {
                            short n4;
                            short n6;
                            try {
                                n4 = (n5 = this.Vulcan_Ph);
                                n6 = (n7 = -26769);
                                if (array2 == null) {
                                    break Label_0129;
                                }
                                if (n4 > n6) {
                                    break Label_0090;
                                }
                                break Label_0104;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (n4 > n6) {
                                    this.Vulcan_Ph = -27768;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            final short vulcan_G = n5 = this.Vulcan_Pr;
                            if (n < 0L || array2 == null) {
                                break Label_0153;
                            }
                            n7 = -26769;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n5 > n7) {
                            this.Vulcan_Pr = -27768;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                final short vulcan_G = (short)(Vulcan_sT.Vulcan_G(new Object[0]) ? 1 : 0);
                try {
                    if (vulcan_G == 0) {
                        break Label_0208;
                    }
                    final Vulcan_e5 vulcan_e5 = this;
                    final Vulcan_eR vulcan_eR = vulcan_e5.Vulcan_PK;
                    final Vulcan_e5 vulcan_e6 = this;
                    final short n8 = vulcan_e6.Vulcan_Pr;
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
                        break Label_0208;
                    }
                    break Label_0208;
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            try {
                final Vulcan_e5 vulcan_e5 = this;
                final Vulcan_eR vulcan_eR = vulcan_e5.Vulcan_PK;
                final Vulcan_e5 vulcan_e6 = this;
                final short n8 = vulcan_e6.Vulcan_Pr;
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
                    this.Vulcan_PK.Vulcan_R(new Object[] { this.Vulcan_Ph, l });
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
        this.Vulcan_Fj.put(this.Vulcan_Ph, wrappedPacketOutRemoveEntityEffect);
    }
    
    public void Vulcan_RL(final Object[] array) {
        final WrappedPacketOutGameStateChange wrappedPacketOutGameStateChange = (WrappedPacketOutGameStateChange)array[0];
        final long n2;
        final long n = n2 = (Vulcan_e5.a ^ (long)array[1]);
        final long l = n2 ^ 0x5C14FB2277D7L;
        final long n3 = n2 ^ 0x2CBAED1FDC75L;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        ++this.Vulcan_H;
        ++this.Vulcan_N;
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
                                n4 = (n5 = this.Vulcan_H);
                                n6 = (n7 = -25769);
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
                                    this.Vulcan_H = -26768;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            final short vulcan_G = n5 = this.Vulcan_N;
                            if (n <= 0L || array2 == null) {
                                break Label_0154;
                            }
                            n7 = -25769;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n5 > n7) {
                            this.Vulcan_N = -26768;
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
                    final Vulcan_e5 vulcan_e5 = this;
                    final Vulcan_eR vulcan_eR = vulcan_e5.Vulcan_PK;
                    final Vulcan_e5 vulcan_e6 = this;
                    final short n8 = vulcan_e6.Vulcan_N;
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
                final Vulcan_e5 vulcan_e5 = this;
                final Vulcan_eR vulcan_eR = vulcan_e5.Vulcan_PK;
                final Vulcan_e5 vulcan_e6 = this;
                final short n8 = vulcan_e6.Vulcan_N;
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
                    this.Vulcan_PK.Vulcan_R(new Object[] { this.Vulcan_H, l });
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
        this.Vulcan_FL.put(this.Vulcan_H, wrappedPacketOutGameStateChange);
    }
    
    private void Vulcan_pU(final Object[] array) {
        final WrappedPacketInTransaction wrappedPacketInTransaction = (WrappedPacketInTransaction)array[0];
        final long l = Vulcan_e5.a ^ (long)array[1] ^ 0x579058E5BD5L;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        Map map2 = null;
        Short n2 = null;
        Label_0076: {
            Map map;
            Short n;
            try {
                map = (map2 = this.Vulcan_P6);
                n = (n2 = wrappedPacketInTransaction.Vulcan_g(new Object[0]));
                if (vulcan_D == null) {
                    break Label_0076;
                }
                final boolean b = map.containsKey(n);
                if (b) {
                    break Label_0076;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = map.containsKey(n);
                if (!b) {
                    return;
                }
                map2 = this.Vulcan_P6;
                n2 = wrappedPacketInTransaction.Vulcan_g(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final Vector3d vulcan_t = map2.get(n2).Vulcan_t(new Object[] { l });
        this.Vulcan_PG = vulcan_t.Vulcan_B(new Object[0]);
        this.Vulcan_FN = vulcan_t.Vulcan_v(new Object[0]);
        this.Vulcan_PX = vulcan_t.Vulcan_i(new Object[0]);
        this.Vulcan_t = 0;
        this.Vulcan_P6.remove(wrappedPacketInTransaction.Vulcan_g(new Object[0]));
    }
    
    public void Vulcan_kU(final Object[] array) {
        final WrappedPacketInPong wrappedPacketInPong = (WrappedPacketInPong)array[0];
        final long n = Vulcan_e5.a ^ (long)array[1];
        final long l = n ^ 0x4AFA42F9CA68L;
        final long i = n ^ 0x68A0C1F74FFCL;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        final short s = (short)wrappedPacketInPong.Vulcan__(new Object[] { l });
        final String[] array2 = vulcan_D;
        Map map2 = null;
        Short n3 = null;
        Label_0099: {
            Map map;
            Short n2;
            try {
                map = (map2 = this.Vulcan_P6);
                n2 = (n3 = s);
                if (array2 == null) {
                    break Label_0099;
                }
                final boolean b = map.containsKey(n2);
                if (b) {
                    break Label_0099;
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
                map2 = this.Vulcan_P6;
                n3 = s;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final Vector3d vulcan_t = map2.get(n3).Vulcan_t(new Object[] { i });
        this.Vulcan_PG = vulcan_t.Vulcan_B(new Object[0]);
        this.Vulcan_FN = vulcan_t.Vulcan_v(new Object[0]);
        this.Vulcan_PX = vulcan_t.Vulcan_i(new Object[0]);
        this.Vulcan_t = 0;
        this.Vulcan_P6.remove(s);
    }
    
    private void Vulcan_pX(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          138942771342420
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          75790625528485
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    44: astore          9
        //    46: aload_0        
        //    47: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fe:Ljava/util/Map;
        //    50: aload_2        
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //    58: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    61: aload           9
        //    63: ifnull          103
        //    66: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    71: ifeq            781
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fe:Ljava/util/Map;
        //    85: aload_2        
        //    86: iconst_0       
        //    87: anewarray       Ljava/lang/Object;
        //    90: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //    93: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   108: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect;
        //   111: astore          10
        //   113: aload           10
        //   115: aload           9
        //   117: lload_3        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: ifle            154
        //   123: ifnull          139
        //   126: ifnonnull       137
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: return         
        //   137: aload           10
        //   139: lload           7
        //   141: iconst_1       
        //   142: anewarray       Ljava/lang/Object;
        //   145: dup_x2         
        //   146: dup_x2         
        //   147: pop            
        //   148: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_A:([Ljava/lang/Object;)I
        //   157: iconst_1       
        //   158: iadd           
        //   159: istore          11
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_S:([Ljava/lang/Object;)Z
        //   168: lload_3        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: ifle            514
        //   174: aload           9
        //   176: ifnull          514
        //   179: ifeq            475
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: lload_3        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: ifle            464
        //   195: aload           10
        //   197: lload           5
        //   199: iconst_1       
        //   200: anewarray       Ljava/lang/Object;
        //   203: dup_x2         
        //   204: dup_x2         
        //   205: pop            
        //   206: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   209: iconst_0       
        //   210: swap           
        //   211: aastore        
        //   212: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_f:([Ljava/lang/Object;)I
        //   215: lookupswitch {
        //                0: 284
        //                1: 313
        //                7: 336
        //               24: 365
        //               27: 394
        //               28: 423
        //               29: 446
        //          default: 464
        //        }
        //   280: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: aload_0        
        //   285: iload           11
        //   287: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   290: aload_0        
        //   291: iconst_1       
        //   292: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   295: aload           9
        //   297: lload_3        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: iflt            472
        //   303: ifnonnull       464
        //   306: goto            313
        //   309: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: aload_0        
        //   314: iconst_1       
        //   315: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ps:Z
        //   318: aload           9
        //   320: lload_3        
        //   321: lconst_0       
        //   322: lcmp           
        //   323: ifle            472
        //   326: ifnonnull       464
        //   329: goto            336
        //   332: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: aload_0        
        //   337: iload           11
        //   339: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   342: aload_0        
        //   343: iconst_1       
        //   344: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   347: aload           9
        //   349: lload_3        
        //   350: lconst_0       
        //   351: lcmp           
        //   352: ifle            472
        //   355: ifnonnull       464
        //   358: goto            365
        //   361: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   364: athrow         
        //   365: aload_0        
        //   366: iload           11
        //   368: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   371: aload_0        
        //   372: iconst_1       
        //   373: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   376: aload           9
        //   378: lload_3        
        //   379: lconst_0       
        //   380: lcmp           
        //   381: ifle            472
        //   384: ifnonnull       464
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: aload_0        
        //   395: iload           11
        //   397: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   400: aload_0        
        //   401: iconst_1       
        //   402: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   405: aload           9
        //   407: lload_3        
        //   408: lconst_0       
        //   409: lcmp           
        //   410: ifle            472
        //   413: ifnonnull       464
        //   416: goto            423
        //   419: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: aload_0        
        //   424: iconst_1       
        //   425: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   428: aload           9
        //   430: lload_3        
        //   431: lconst_0       
        //   432: lcmp           
        //   433: iflt            472
        //   436: ifnonnull       464
        //   439: goto            446
        //   442: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: aload_0        
        //   447: iload           11
        //   449: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   452: aload_0        
        //   453: iconst_1       
        //   454: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   457: goto            464
        //   460: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   463: athrow         
        //   464: lload_3        
        //   465: lconst_0       
        //   466: lcmp           
        //   467: ifle            475
        //   470: aload           9
        //   472: ifnonnull       760
        //   475: aload           10
        //   477: aload           9
        //   479: ifnull          780
        //   482: goto            489
        //   485: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   488: athrow         
        //   489: lload           5
        //   491: iconst_1       
        //   492: anewarray       Ljava/lang/Object;
        //   495: dup_x2         
        //   496: dup_x2         
        //   497: pop            
        //   498: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   501: iconst_0       
        //   502: swap           
        //   503: aastore        
        //   504: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_f:([Ljava/lang/Object;)I
        //   507: goto            514
        //   510: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   513: athrow         
        //   514: lookupswitch {
        //                1: 580
        //                2: 609
        //                8: 632
        //               25: 661
        //               28: 690
        //               29: 719
        //               30: 742
        //          default: 760
        //        }
        //   580: aload_0        
        //   581: iload           11
        //   583: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   586: aload_0        
        //   587: lload_3        
        //   588: lconst_0       
        //   589: lcmp           
        //   590: iflt            761
        //   593: iconst_1       
        //   594: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   597: aload           9
        //   599: ifnonnull       760
        //   602: goto            609
        //   605: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   608: athrow         
        //   609: aload_0        
        //   610: lload_3        
        //   611: lconst_0       
        //   612: lcmp           
        //   613: iflt            761
        //   616: iconst_1       
        //   617: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ps:Z
        //   620: aload           9
        //   622: ifnonnull       760
        //   625: goto            632
        //   628: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   631: athrow         
        //   632: aload_0        
        //   633: iload           11
        //   635: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   638: aload_0        
        //   639: lload_3        
        //   640: lconst_0       
        //   641: lcmp           
        //   642: iflt            761
        //   645: iconst_1       
        //   646: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   649: aload           9
        //   651: ifnonnull       760
        //   654: goto            661
        //   657: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   660: athrow         
        //   661: aload_0        
        //   662: iload           11
        //   664: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   667: aload_0        
        //   668: lload_3        
        //   669: lconst_0       
        //   670: lcmp           
        //   671: iflt            761
        //   674: iconst_1       
        //   675: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   678: aload           9
        //   680: ifnonnull       760
        //   683: goto            690
        //   686: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   689: athrow         
        //   690: aload_0        
        //   691: iload           11
        //   693: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   696: aload_0        
        //   697: lload_3        
        //   698: lconst_0       
        //   699: lcmp           
        //   700: ifle            761
        //   703: iconst_1       
        //   704: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   707: aload           9
        //   709: ifnonnull       760
        //   712: goto            719
        //   715: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   718: athrow         
        //   719: aload_0        
        //   720: lload_3        
        //   721: lconst_0       
        //   722: lcmp           
        //   723: ifle            761
        //   726: iconst_1       
        //   727: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   730: aload           9
        //   732: ifnonnull       760
        //   735: goto            742
        //   738: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   741: athrow         
        //   742: aload_0        
        //   743: iload           11
        //   745: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   748: aload_0        
        //   749: iconst_1       
        //   750: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   753: goto            760
        //   756: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   759: athrow         
        //   760: aload_0        
        //   761: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fe:Ljava/util/Map;
        //   764: aload_2        
        //   765: iconst_0       
        //   766: anewarray       Ljava/lang/Object;
        //   769: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //   772: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   775: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //   780: pop            
        //   781: return         
        //    StackMapTable: 00 33 FF 00 4D 00 07 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 00 01 07 01 55 03 51 07 01 55 FF 00 03 00 07 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 00 02 07 02 EC 07 02 E7 FF 00 1C 00 08 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 07 02 F3 00 01 07 01 55 03 00 41 07 02 F3 FF 00 0E 00 08 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 07 02 F3 00 02 07 02 F3 07 01 7C FF 00 1E 00 09 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 07 02 F3 01 00 01 07 01 55 03 F7 00 5A 07 01 55 03 58 07 01 55 03 52 07 01 55 03 58 07 01 55 03 58 07 01 55 03 58 07 01 55 03 52 07 01 55 03 4D 07 01 55 03 47 07 01 7D 02 49 07 01 55 43 07 02 F3 54 07 01 55 43 01 FB 00 41 58 07 01 55 03 52 07 01 55 03 58 07 01 55 03 58 07 01 55 03 58 07 01 55 03 52 07 01 55 03 4D 07 01 55 03 40 07 00 02 52 07 00 04 F9 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     74     77     81     Ljava/lang/RuntimeException;
        //  66     96     99     103    Ljava/lang/RuntimeException;
        //  113    129    132    136    Ljava/lang/RuntimeException;
        //  161    182    185    189    Ljava/lang/RuntimeException;
        //  179    280    280    284    Ljava/lang/RuntimeException;
        //  189    306    309    313    Ljava/lang/RuntimeException;
        //  284    329    332    336    Ljava/lang/RuntimeException;
        //  313    358    361    365    Ljava/lang/RuntimeException;
        //  336    387    390    394    Ljava/lang/RuntimeException;
        //  365    416    419    423    Ljava/lang/RuntimeException;
        //  394    439    442    446    Ljava/lang/RuntimeException;
        //  423    457    460    464    Ljava/lang/RuntimeException;
        //  464    482    485    489    Ljava/lang/RuntimeException;
        //  475    507    510    514    Ljava/lang/RuntimeException;
        //  514    602    605    609    Ljava/lang/RuntimeException;
        //  580    625    628    632    Ljava/lang/RuntimeException;
        //  609    654    657    661    Ljava/lang/RuntimeException;
        //  632    683    686    690    Ljava/lang/RuntimeException;
        //  661    712    715    719    Ljava/lang/RuntimeException;
        //  690    735    738    742    Ljava/lang/RuntimeException;
        //  719    753    756    760    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0189:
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
    
    private void Vulcan_k6(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          90864629042389
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          19395227769477
        //    37: lxor           
        //    38: lstore          7
        //    40: dup2           
        //    41: ldc2_w          47362993106036
        //    44: lxor           
        //    45: lstore          9
        //    47: pop2           
        //    48: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    51: aload_2        
        //    52: lload           5
        //    54: iconst_1       
        //    55: anewarray       Ljava/lang/Object;
        //    58: dup_x2         
        //    59: dup_x2         
        //    60: pop            
        //    61: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    64: iconst_0       
        //    65: swap           
        //    66: aastore        
        //    67: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong.Vulcan__:([Ljava/lang/Object;)I
        //    70: i2s            
        //    71: istore          12
        //    73: astore          11
        //    75: aload_0        
        //    76: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fe:Ljava/util/Map;
        //    79: iload           12
        //    81: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    84: aload           11
        //    86: ifnull          120
        //    89: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    94: ifeq            978
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fe:Ljava/util/Map;
        //   108: iload           12
        //   110: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   125: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect;
        //   128: astore          13
        //   130: aload           13
        //   132: aload           11
        //   134: lload_3        
        //   135: lconst_0       
        //   136: lcmp           
        //   137: ifle            171
        //   140: ifnull          156
        //   143: ifnonnull       154
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: return         
        //   154: aload           13
        //   156: lload           9
        //   158: iconst_1       
        //   159: anewarray       Ljava/lang/Object;
        //   162: dup_x2         
        //   163: dup_x2         
        //   164: pop            
        //   165: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   168: iconst_0       
        //   169: swap           
        //   170: aastore        
        //   171: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_A:([Ljava/lang/Object;)I
        //   174: iconst_1       
        //   175: iadd           
        //   176: istore          14
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_S:([Ljava/lang/Object;)Z
        //   185: lload_3        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: ifle            625
        //   191: aload           11
        //   193: ifnull          625
        //   196: ifeq            586
        //   199: goto            206
        //   202: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: lload_3        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: ifle            575
        //   212: aload           13
        //   214: lload           7
        //   216: iconst_1       
        //   217: anewarray       Ljava/lang/Object;
        //   220: dup_x2         
        //   221: dup_x2         
        //   222: pop            
        //   223: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   226: iconst_0       
        //   227: swap           
        //   228: aastore        
        //   229: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_f:([Ljava/lang/Object;)I
        //   232: tableswitch {
        //                0: 372
        //                1: 401
        //                2: 424
        //                3: 575
        //                4: 575
        //                5: 575
        //                6: 575
        //                7: 447
        //                8: 575
        //                9: 575
        //               10: 575
        //               11: 575
        //               12: 575
        //               13: 575
        //               14: 575
        //               15: 575
        //               16: 575
        //               17: 575
        //               18: 575
        //               19: 575
        //               20: 575
        //               21: 575
        //               22: 575
        //               23: 575
        //               24: 476
        //               25: 575
        //               26: 575
        //               27: 505
        //               28: 534
        //               29: 557
        //          default: 575
        //        }
        //   368: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: aload_0        
        //   373: iload           14
        //   375: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   378: aload_0        
        //   379: iconst_1       
        //   380: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   383: aload           11
        //   385: lload_3        
        //   386: lconst_0       
        //   387: lcmp           
        //   388: ifle            583
        //   391: ifnonnull       575
        //   394: goto            401
        //   397: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   400: athrow         
        //   401: aload_0        
        //   402: iconst_1       
        //   403: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ps:Z
        //   406: aload           11
        //   408: lload_3        
        //   409: lconst_0       
        //   410: lcmp           
        //   411: iflt            583
        //   414: ifnonnull       575
        //   417: goto            424
        //   420: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   423: athrow         
        //   424: aload_0        
        //   425: iconst_1       
        //   426: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FO:Z
        //   429: aload           11
        //   431: lload_3        
        //   432: lconst_0       
        //   433: lcmp           
        //   434: iflt            583
        //   437: ifnonnull       575
        //   440: goto            447
        //   443: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   446: athrow         
        //   447: aload_0        
        //   448: iload           14
        //   450: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   453: aload_0        
        //   454: iconst_1       
        //   455: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   458: aload           11
        //   460: lload_3        
        //   461: lconst_0       
        //   462: lcmp           
        //   463: ifle            583
        //   466: ifnonnull       575
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: aload_0        
        //   477: iload           14
        //   479: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   482: aload_0        
        //   483: iconst_1       
        //   484: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   487: aload           11
        //   489: lload_3        
        //   490: lconst_0       
        //   491: lcmp           
        //   492: iflt            583
        //   495: ifnonnull       575
        //   498: goto            505
        //   501: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   504: athrow         
        //   505: aload_0        
        //   506: iload           14
        //   508: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   511: aload_0        
        //   512: iconst_1       
        //   513: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   516: aload           11
        //   518: lload_3        
        //   519: lconst_0       
        //   520: lcmp           
        //   521: iflt            583
        //   524: ifnonnull       575
        //   527: goto            534
        //   530: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   533: athrow         
        //   534: aload_0        
        //   535: iconst_1       
        //   536: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   539: aload           11
        //   541: lload_3        
        //   542: lconst_0       
        //   543: lcmp           
        //   544: ifle            583
        //   547: ifnonnull       575
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: aload_0        
        //   558: iload           14
        //   560: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   563: aload_0        
        //   564: iconst_1       
        //   565: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   568: goto            575
        //   571: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   574: athrow         
        //   575: lload_3        
        //   576: lconst_0       
        //   577: lcmp           
        //   578: ifle            586
        //   581: aload           11
        //   583: ifnonnull       963
        //   586: aload           13
        //   588: aload           11
        //   590: ifnull          977
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: lload           7
        //   602: iconst_1       
        //   603: anewarray       Ljava/lang/Object;
        //   606: dup_x2         
        //   607: dup_x2         
        //   608: pop            
        //   609: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   612: iconst_0       
        //   613: swap           
        //   614: aastore        
        //   615: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_f:([Ljava/lang/Object;)I
        //   618: goto            625
        //   621: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   624: athrow         
        //   625: tableswitch {
        //                2: 760
        //                3: 789
        //                4: 812
        //                5: 963
        //                6: 963
        //                7: 963
        //                8: 963
        //                9: 835
        //               10: 963
        //               11: 963
        //               12: 963
        //               13: 963
        //               14: 963
        //               15: 963
        //               16: 963
        //               17: 963
        //               18: 963
        //               19: 963
        //               20: 963
        //               21: 963
        //               22: 963
        //               23: 963
        //               24: 963
        //               25: 963
        //               26: 864
        //               27: 963
        //               28: 963
        //               29: 893
        //               30: 922
        //               31: 945
        //          default: 963
        //        }
        //   760: aload_0        
        //   761: iload           14
        //   763: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   766: aload_0        
        //   767: lload_3        
        //   768: lconst_0       
        //   769: lcmp           
        //   770: iflt            964
        //   773: iconst_1       
        //   774: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   777: aload           11
        //   779: ifnonnull       963
        //   782: goto            789
        //   785: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   788: athrow         
        //   789: aload_0        
        //   790: lload_3        
        //   791: lconst_0       
        //   792: lcmp           
        //   793: ifle            964
        //   796: iconst_1       
        //   797: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ps:Z
        //   800: aload           11
        //   802: ifnonnull       963
        //   805: goto            812
        //   808: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   811: athrow         
        //   812: aload_0        
        //   813: lload_3        
        //   814: lconst_0       
        //   815: lcmp           
        //   816: iflt            964
        //   819: iconst_0       
        //   820: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FO:Z
        //   823: aload           11
        //   825: ifnonnull       963
        //   828: goto            835
        //   831: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   834: athrow         
        //   835: aload_0        
        //   836: iload           14
        //   838: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   841: aload_0        
        //   842: lload_3        
        //   843: lconst_0       
        //   844: lcmp           
        //   845: ifle            964
        //   848: iconst_1       
        //   849: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   852: aload           11
        //   854: ifnonnull       963
        //   857: goto            864
        //   860: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   863: athrow         
        //   864: aload_0        
        //   865: iload           14
        //   867: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   870: aload_0        
        //   871: lload_3        
        //   872: lconst_0       
        //   873: lcmp           
        //   874: iflt            964
        //   877: iconst_1       
        //   878: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   881: aload           11
        //   883: ifnonnull       963
        //   886: goto            893
        //   889: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   892: athrow         
        //   893: aload_0        
        //   894: iload           14
        //   896: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   899: aload_0        
        //   900: lload_3        
        //   901: lconst_0       
        //   902: lcmp           
        //   903: ifle            964
        //   906: iconst_1       
        //   907: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   910: aload           11
        //   912: ifnonnull       963
        //   915: goto            922
        //   918: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: aload_0        
        //   923: lload_3        
        //   924: lconst_0       
        //   925: lcmp           
        //   926: ifle            964
        //   929: iconst_1       
        //   930: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   933: aload           11
        //   935: ifnonnull       963
        //   938: goto            945
        //   941: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   944: athrow         
        //   945: aload_0        
        //   946: iload           14
        //   948: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   951: aload_0        
        //   952: iconst_1       
        //   953: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   956: goto            963
        //   959: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   962: athrow         
        //   963: aload_0        
        //   964: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fe:Ljava/util/Map;
        //   967: iload           12
        //   969: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   972: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //   977: pop            
        //   978: return         
        //    StackMapTable: 00 37 FF 00 64 00 09 07 00 02 07 01 7C 07 03 20 04 04 04 04 07 01 7D 01 00 01 07 01 55 03 4B 07 01 55 FF 00 03 00 09 07 00 02 07 01 7C 07 03 20 04 04 04 04 07 01 7D 01 00 02 07 02 EC 07 02 E7 FF 00 1C 00 0A 07 00 02 07 01 7C 07 03 20 04 04 04 04 07 01 7D 01 07 02 F3 00 01 07 01 55 03 00 41 07 02 F3 FF 00 0E 00 0A 07 00 02 07 01 7C 07 03 20 04 04 04 04 07 01 7D 01 07 02 F3 00 02 07 02 F3 07 01 7C FF 00 1E 00 0B 07 00 02 07 01 7C 07 03 20 04 04 04 04 07 01 7D 01 07 02 F3 01 00 01 07 01 55 03 F7 00 A1 07 01 55 03 58 07 01 55 03 52 07 01 55 03 52 07 01 55 03 58 07 01 55 03 58 07 01 55 03 58 07 01 55 03 52 07 01 55 03 4D 07 01 55 03 47 07 01 7D 02 49 07 01 55 43 07 02 F3 54 07 01 55 43 01 FB 00 86 58 07 01 55 03 52 07 01 55 03 52 07 01 55 03 58 07 01 55 03 58 07 01 55 03 58 07 01 55 03 52 07 01 55 03 4D 07 01 55 03 40 07 00 02 4C 07 00 04 F9 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  75     97     100    104    Ljava/lang/RuntimeException;
        //  89     113    116    120    Ljava/lang/RuntimeException;
        //  130    146    149    153    Ljava/lang/RuntimeException;
        //  178    199    202    206    Ljava/lang/RuntimeException;
        //  196    368    368    372    Ljava/lang/RuntimeException;
        //  206    394    397    401    Ljava/lang/RuntimeException;
        //  372    417    420    424    Ljava/lang/RuntimeException;
        //  401    440    443    447    Ljava/lang/RuntimeException;
        //  424    469    472    476    Ljava/lang/RuntimeException;
        //  447    498    501    505    Ljava/lang/RuntimeException;
        //  476    527    530    534    Ljava/lang/RuntimeException;
        //  505    550    553    557    Ljava/lang/RuntimeException;
        //  534    568    571    575    Ljava/lang/RuntimeException;
        //  575    593    596    600    Ljava/lang/RuntimeException;
        //  586    618    621    625    Ljava/lang/RuntimeException;
        //  625    782    785    789    Ljava/lang/RuntimeException;
        //  760    805    808    812    Ljava/lang/RuntimeException;
        //  789    828    831    835    Ljava/lang/RuntimeException;
        //  812    857    860    864    Ljava/lang/RuntimeException;
        //  835    886    889    893    Ljava/lang/RuntimeException;
        //  864    915    918    922    Ljava/lang/RuntimeException;
        //  893    938    941    945    Ljava/lang/RuntimeException;
        //  922    956    959    963    Ljava/lang/RuntimeException;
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
    
    private void Vulcan_ki(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          102772297002213
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          49256004339800
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    45: aload           4
        //    47: lload           5
        //    49: iconst_1       
        //    50: anewarray       Ljava/lang/Object;
        //    53: dup_x2         
        //    54: dup_x2         
        //    55: pop            
        //    56: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    59: iconst_0       
        //    60: swap           
        //    61: aastore        
        //    62: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong.Vulcan__:([Ljava/lang/Object;)I
        //    65: i2s            
        //    66: istore          10
        //    68: astore          9
        //    70: aload_0        
        //    71: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fj:Ljava/util/Map;
        //    74: iload           10
        //    76: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    79: aload           9
        //    81: ifnull          115
        //    84: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    89: ifeq            980
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: aload_0        
        //   100: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fj:Ljava/util/Map;
        //   103: iload           10
        //   105: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   120: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect;
        //   123: astore          11
        //   125: lload_2        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: iflt            141
        //   131: aload           11
        //   133: ifnonnull       141
        //   136: return         
        //   137: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: iconst_0       
        //   142: anewarray       Ljava/lang/Object;
        //   145: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_S:([Ljava/lang/Object;)Z
        //   148: lload_2        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            607
        //   154: aload           9
        //   156: ifnull          607
        //   159: ifeq            568
        //   162: goto            169
        //   165: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: lload_2        
        //   170: lconst_0       
        //   171: lcmp           
        //   172: ifle            557
        //   175: aload           11
        //   177: lload           7
        //   179: iconst_1       
        //   180: anewarray       Ljava/lang/Object;
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   189: iconst_0       
        //   190: swap           
        //   191: aastore        
        //   192: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.Vulcan_h:([Ljava/lang/Object;)I
        //   195: tableswitch {
        //                0: 332
        //                1: 387
        //                2: 410
        //                3: 557
        //                4: 557
        //                5: 557
        //                6: 557
        //                7: 433
        //                8: 557
        //                9: 557
        //               10: 557
        //               11: 557
        //               12: 557
        //               13: 557
        //               14: 557
        //               15: 557
        //               16: 557
        //               17: 557
        //               18: 557
        //               19: 557
        //               20: 557
        //               21: 557
        //               22: 557
        //               23: 557
        //               24: 461
        //               25: 557
        //               26: 557
        //               27: 489
        //               28: 517
        //               29: 540
        //          default: 557
        //        }
        //   328: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: aload_0        
        //   333: iconst_0       
        //   334: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   337: aload_0        
        //   338: iconst_0       
        //   339: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   342: aload_0        
        //   343: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   346: iconst_0       
        //   347: anewarray       Ljava/lang/Object;
        //   350: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   353: iconst_0       
        //   354: iconst_1       
        //   355: anewarray       Ljava/lang/Object;
        //   358: dup_x1         
        //   359: swap           
        //   360: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   363: iconst_0       
        //   364: swap           
        //   365: aastore        
        //   366: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M_:([Ljava/lang/Object;)V
        //   369: aload           9
        //   371: lload_2        
        //   372: lconst_0       
        //   373: lcmp           
        //   374: iflt            565
        //   377: ifnonnull       557
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: aload_0        
        //   388: iconst_0       
        //   389: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ps:Z
        //   392: aload           9
        //   394: lload_2        
        //   395: lconst_0       
        //   396: lcmp           
        //   397: iflt            565
        //   400: ifnonnull       557
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: aload_0        
        //   411: iconst_0       
        //   412: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FO:Z
        //   415: aload           9
        //   417: lload_2        
        //   418: lconst_0       
        //   419: lcmp           
        //   420: iflt            565
        //   423: ifnonnull       557
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   432: athrow         
        //   433: aload_0        
        //   434: iconst_0       
        //   435: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   438: aload_0        
        //   439: iconst_0       
        //   440: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   443: aload           9
        //   445: lload_2        
        //   446: lconst_0       
        //   447: lcmp           
        //   448: iflt            565
        //   451: ifnonnull       557
        //   454: goto            461
        //   457: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   460: athrow         
        //   461: aload_0        
        //   462: iconst_0       
        //   463: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   466: aload_0        
        //   467: iconst_0       
        //   468: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   471: aload           9
        //   473: lload_2        
        //   474: lconst_0       
        //   475: lcmp           
        //   476: iflt            565
        //   479: ifnonnull       557
        //   482: goto            489
        //   485: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   488: athrow         
        //   489: aload_0        
        //   490: iconst_0       
        //   491: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   494: aload_0        
        //   495: iconst_0       
        //   496: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   499: aload           9
        //   501: lload_2        
        //   502: lconst_0       
        //   503: lcmp           
        //   504: iflt            565
        //   507: ifnonnull       557
        //   510: goto            517
        //   513: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   516: athrow         
        //   517: aload_0        
        //   518: iconst_0       
        //   519: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   522: aload           9
        //   524: lload_2        
        //   525: lconst_0       
        //   526: lcmp           
        //   527: ifle            565
        //   530: ifnonnull       557
        //   533: goto            540
        //   536: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   539: athrow         
        //   540: aload_0        
        //   541: iconst_0       
        //   542: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   545: aload_0        
        //   546: iconst_0       
        //   547: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: lload_2        
        //   558: lconst_0       
        //   559: lcmp           
        //   560: iflt            568
        //   563: aload           9
        //   565: ifnonnull       965
        //   568: aload           11
        //   570: aload           9
        //   572: ifnull          979
        //   575: goto            582
        //   578: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   581: athrow         
        //   582: lload           7
        //   584: iconst_1       
        //   585: anewarray       Ljava/lang/Object;
        //   588: dup_x2         
        //   589: dup_x2         
        //   590: pop            
        //   591: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   594: iconst_0       
        //   595: swap           
        //   596: aastore        
        //   597: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.Vulcan_h:([Ljava/lang/Object;)I
        //   600: goto            607
        //   603: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   606: athrow         
        //   607: tableswitch {
        //                2: 740
        //                3: 795
        //                4: 818
        //                5: 965
        //                6: 965
        //                7: 965
        //                8: 965
        //                9: 841
        //               10: 965
        //               11: 965
        //               12: 965
        //               13: 965
        //               14: 965
        //               15: 965
        //               16: 965
        //               17: 965
        //               18: 965
        //               19: 965
        //               20: 965
        //               21: 965
        //               22: 965
        //               23: 965
        //               24: 965
        //               25: 965
        //               26: 869
        //               27: 965
        //               28: 965
        //               29: 897
        //               30: 925
        //               31: 948
        //          default: 965
        //        }
        //   740: aload_0        
        //   741: iconst_0       
        //   742: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   745: aload_0        
        //   746: iconst_0       
        //   747: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   750: aload_0        
        //   751: lload_2        
        //   752: lconst_0       
        //   753: lcmp           
        //   754: ifle            966
        //   757: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   760: iconst_0       
        //   761: anewarray       Ljava/lang/Object;
        //   764: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   767: iconst_0       
        //   768: iconst_1       
        //   769: anewarray       Ljava/lang/Object;
        //   772: dup_x1         
        //   773: swap           
        //   774: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   777: iconst_0       
        //   778: swap           
        //   779: aastore        
        //   780: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M_:([Ljava/lang/Object;)V
        //   783: aload           9
        //   785: ifnonnull       965
        //   788: goto            795
        //   791: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   794: athrow         
        //   795: aload_0        
        //   796: lload_2        
        //   797: lconst_0       
        //   798: lcmp           
        //   799: ifle            966
        //   802: iconst_0       
        //   803: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ps:Z
        //   806: aload           9
        //   808: ifnonnull       965
        //   811: goto            818
        //   814: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   817: athrow         
        //   818: aload_0        
        //   819: lload_2        
        //   820: lconst_0       
        //   821: lcmp           
        //   822: ifle            966
        //   825: iconst_0       
        //   826: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FO:Z
        //   829: aload           9
        //   831: ifnonnull       965
        //   834: goto            841
        //   837: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   840: athrow         
        //   841: aload_0        
        //   842: iconst_0       
        //   843: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   846: aload_0        
        //   847: lload_2        
        //   848: lconst_0       
        //   849: lcmp           
        //   850: ifle            966
        //   853: iconst_0       
        //   854: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   857: aload           9
        //   859: ifnonnull       965
        //   862: goto            869
        //   865: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   868: athrow         
        //   869: aload_0        
        //   870: iconst_0       
        //   871: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   874: aload_0        
        //   875: lload_2        
        //   876: lconst_0       
        //   877: lcmp           
        //   878: iflt            966
        //   881: iconst_0       
        //   882: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   885: aload           9
        //   887: ifnonnull       965
        //   890: goto            897
        //   893: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   896: athrow         
        //   897: aload_0        
        //   898: iconst_0       
        //   899: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   902: aload_0        
        //   903: lload_2        
        //   904: lconst_0       
        //   905: lcmp           
        //   906: ifle            966
        //   909: iconst_0       
        //   910: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   913: aload           9
        //   915: ifnonnull       965
        //   918: goto            925
        //   921: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   924: athrow         
        //   925: aload_0        
        //   926: lload_2        
        //   927: lconst_0       
        //   928: lcmp           
        //   929: iflt            966
        //   932: iconst_0       
        //   933: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   936: aload           9
        //   938: ifnonnull       965
        //   941: goto            948
        //   944: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   947: athrow         
        //   948: aload_0        
        //   949: iconst_0       
        //   950: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   953: aload_0        
        //   954: iconst_0       
        //   955: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   958: goto            965
        //   961: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   964: athrow         
        //   965: aload_0        
        //   966: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fj:Ljava/util/Map;
        //   969: iload           10
        //   971: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   974: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //   979: pop            
        //   980: return         
        //    StackMapTable: 00 34 FF 00 5F 00 08 07 00 02 07 01 7C 04 07 03 20 04 04 07 01 7D 01 00 01 07 01 55 03 4B 07 01 55 FF 00 03 00 08 07 00 02 07 01 7C 04 07 03 20 04 04 07 01 7D 01 00 02 07 02 EC 07 02 E7 FF 00 15 00 09 07 00 02 07 01 7C 04 07 03 20 04 04 07 01 7D 01 07 02 FA 00 01 07 01 55 03 57 07 01 55 03 F7 00 9E 07 01 55 03 72 07 01 55 03 52 07 01 55 03 52 07 01 55 03 57 07 01 55 03 57 07 01 55 03 57 07 01 55 03 52 07 01 55 03 4C 07 01 55 03 47 07 01 7D 02 49 07 01 55 43 07 02 FA 54 07 01 55 43 01 FB 00 84 72 07 01 55 03 52 07 01 55 03 52 07 01 55 03 57 07 01 55 03 57 07 01 55 03 57 07 01 55 03 52 07 01 55 03 4C 07 01 55 03 40 07 00 02 4C 07 00 04 FA 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  70     92     95     99     Ljava/lang/RuntimeException;
        //  84     108    111    115    Ljava/lang/RuntimeException;
        //  125    137    137    141    Ljava/lang/RuntimeException;
        //  141    162    165    169    Ljava/lang/RuntimeException;
        //  159    328    328    332    Ljava/lang/RuntimeException;
        //  169    380    383    387    Ljava/lang/RuntimeException;
        //  332    403    406    410    Ljava/lang/RuntimeException;
        //  387    426    429    433    Ljava/lang/RuntimeException;
        //  410    454    457    461    Ljava/lang/RuntimeException;
        //  433    482    485    489    Ljava/lang/RuntimeException;
        //  461    510    513    517    Ljava/lang/RuntimeException;
        //  489    533    536    540    Ljava/lang/RuntimeException;
        //  517    550    553    557    Ljava/lang/RuntimeException;
        //  557    575    578    582    Ljava/lang/RuntimeException;
        //  568    600    603    607    Ljava/lang/RuntimeException;
        //  607    788    791    795    Ljava/lang/RuntimeException;
        //  740    811    814    818    Ljava/lang/RuntimeException;
        //  795    834    837    841    Ljava/lang/RuntimeException;
        //  818    862    865    869    Ljava/lang/RuntimeException;
        //  841    890    893    897    Ljava/lang/RuntimeException;
        //  869    918    921    925    Ljava/lang/RuntimeException;
        //  897    941    944    948    Ljava/lang/RuntimeException;
        //  925    958    961    965    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0169:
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
    
    private void Vulcan_pp(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          131510923574650
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    37: astore          7
        //    39: aload_0        
        //    40: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fj:Ljava/util/Map;
        //    43: aload_2        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //    51: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    54: aload           7
        //    56: ifnull          96
        //    59: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    64: ifeq            455
        //    67: goto            74
        //    70: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: aload_0        
        //    75: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fj:Ljava/util/Map;
        //    78: aload_2        
        //    79: iconst_0       
        //    80: anewarray       Ljava/lang/Object;
        //    83: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //    86: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    89: goto            96
        //    92: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   101: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect;
        //   104: astore          8
        //   106: aload           8
        //   108: aload           7
        //   110: lload_3        
        //   111: lconst_0       
        //   112: lcmp           
        //   113: ifle            134
        //   116: ifnull          132
        //   119: ifnonnull       130
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: return         
        //   130: aload           8
        //   132: aload           7
        //   134: lload_3        
        //   135: lconst_0       
        //   136: lcmp           
        //   137: iflt            158
        //   140: ifnull          454
        //   143: lload           5
        //   145: iconst_1       
        //   146: anewarray       Ljava/lang/Object;
        //   149: dup_x2         
        //   150: dup_x2         
        //   151: pop            
        //   152: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   155: iconst_0       
        //   156: swap           
        //   157: aastore        
        //   158: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/removeentityeffect/WrappedPacketOutRemoveEntityEffect.Vulcan_h:([Ljava/lang/Object;)I
        //   161: lookupswitch {
        //                1: 232
        //                3: 287
        //                8: 310
        //               25: 338
        //               28: 366
        //               29: 394
        //               30: 417
        //          default: 434
        //        }
        //   228: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: aload_0        
        //   233: iconst_0       
        //   234: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PC:I
        //   237: aload_0        
        //   238: iconst_0       
        //   239: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pz:Z
        //   242: aload_0        
        //   243: lload_3        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: iflt            435
        //   249: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   259: iconst_0       
        //   260: iconst_1       
        //   261: anewarray       Ljava/lang/Object;
        //   264: dup_x1         
        //   265: swap           
        //   266: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   269: iconst_0       
        //   270: swap           
        //   271: aastore        
        //   272: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M_:([Ljava/lang/Object;)V
        //   275: aload           7
        //   277: ifnonnull       434
        //   280: goto            287
        //   283: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: aload_0        
        //   288: lload_3        
        //   289: lconst_0       
        //   290: lcmp           
        //   291: ifle            435
        //   294: iconst_0       
        //   295: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FO:Z
        //   298: aload           7
        //   300: ifnonnull       434
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: aload_0        
        //   311: iconst_0       
        //   312: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pf:I
        //   315: aload_0        
        //   316: lload_3        
        //   317: lconst_0       
        //   318: lcmp           
        //   319: iflt            435
        //   322: iconst_0       
        //   323: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:Z
        //   326: aload           7
        //   328: ifnonnull       434
        //   331: goto            338
        //   334: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   337: athrow         
        //   338: aload_0        
        //   339: iconst_0       
        //   340: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_X:I
        //   343: aload_0        
        //   344: lload_3        
        //   345: lconst_0       
        //   346: lcmp           
        //   347: ifle            435
        //   350: iconst_0       
        //   351: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:Z
        //   354: aload           7
        //   356: ifnonnull       434
        //   359: goto            366
        //   362: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: aload_0        
        //   367: iconst_0       
        //   368: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   371: aload_0        
        //   372: lload_3        
        //   373: lconst_0       
        //   374: lcmp           
        //   375: iflt            435
        //   378: iconst_0       
        //   379: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   382: aload           7
        //   384: ifnonnull       434
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: aload_0        
        //   395: lload_3        
        //   396: lconst_0       
        //   397: lcmp           
        //   398: ifle            435
        //   401: iconst_0       
        //   402: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   405: aload           7
        //   407: ifnonnull       434
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: aload_0        
        //   418: iconst_0       
        //   419: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   422: aload_0        
        //   423: iconst_0       
        //   424: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   427: goto            434
        //   430: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   433: athrow         
        //   434: aload_0        
        //   435: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fj:Ljava/util/Map;
        //   438: aload_2        
        //   439: iconst_0       
        //   440: anewarray       Ljava/lang/Object;
        //   443: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //   446: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   449: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //   454: pop            
        //   455: return         
        //    StackMapTable: 00 1D FF 00 46 00 06 07 00 02 07 01 7C 07 03 08 04 04 07 01 7D 00 01 07 01 55 03 51 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 07 03 08 04 04 07 01 7D 00 02 07 02 EC 07 02 E7 FF 00 1C 00 07 07 00 02 07 01 7C 07 03 08 04 04 07 01 7D 07 02 FA 00 01 07 01 55 03 00 41 07 02 FA FF 00 01 00 07 07 00 02 07 01 7C 07 03 08 04 04 07 01 7D 07 02 FA 00 02 07 02 FA 07 01 7D FF 00 17 00 07 07 00 02 07 01 7C 07 03 08 04 04 07 01 7D 07 02 FA 00 02 07 02 FA 07 01 7C F7 00 45 07 01 55 03 72 07 01 55 03 52 07 01 55 03 57 07 01 55 03 57 07 01 55 03 57 07 01 55 03 52 07 01 55 03 4C 07 01 55 03 40 07 00 02 52 07 00 04 FA 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     67     70     74     Ljava/lang/RuntimeException;
        //  59     89     92     96     Ljava/lang/RuntimeException;
        //  106    122    125    129    Ljava/lang/RuntimeException;
        //  132    228    228    232    Ljava/lang/RuntimeException;
        //  143    280    283    287    Ljava/lang/RuntimeException;
        //  232    303    306    310    Ljava/lang/RuntimeException;
        //  287    331    334    338    Ljava/lang/RuntimeException;
        //  310    359    362    366    Ljava/lang/RuntimeException;
        //  338    387    390    394    Ljava/lang/RuntimeException;
        //  366    410    413    417    Ljava/lang/RuntimeException;
        //  394    427    430    434    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0158:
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
    
    private void Vulcan_k3(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          136746201527695
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          13365022570448
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          119837414701392
        //    45: lxor           
        //    46: lstore          9
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    52: aload           4
        //    54: lload           5
        //    56: iconst_1       
        //    57: anewarray       Ljava/lang/Object;
        //    60: dup_x2         
        //    61: dup_x2         
        //    62: pop            
        //    63: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    66: iconst_0       
        //    67: swap           
        //    68: aastore        
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong.Vulcan__:([Ljava/lang/Object;)I
        //    72: i2s            
        //    73: istore          12
        //    75: astore          11
        //    77: aload_0        
        //    78: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FL:Ljava/util/Map;
        //    81: iload           12
        //    83: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    86: aload           11
        //    88: ifnull          122
        //    91: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    96: ifeq            385
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_0        
        //   107: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FL:Ljava/util/Map;
        //   110: iload           12
        //   112: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   127: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange;
        //   130: astore          13
        //   132: aload           13
        //   134: aload           11
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            160
        //   142: ifnull          158
        //   145: ifnonnull       156
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: return         
        //   156: aload           13
        //   158: aload           11
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: ifle            184
        //   166: ifnull          384
        //   169: lload           7
        //   171: iconst_1       
        //   172: anewarray       Ljava/lang/Object;
        //   175: dup_x2         
        //   176: dup_x2         
        //   177: pop            
        //   178: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   181: iconst_0       
        //   182: swap           
        //   183: aastore        
        //   184: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_y:([Ljava/lang/Object;)I
        //   187: iconst_3       
        //   188: if_icmpne       370
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload           13
        //   200: aload           11
        //   202: ifnull          384
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: lload           9
        //   214: iconst_1       
        //   215: anewarray       Ljava/lang/Object;
        //   218: dup_x2         
        //   219: dup_x2         
        //   220: pop            
        //   221: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_A:([Ljava/lang/Object;)D
        //   230: d2i            
        //   231: tableswitch {
        //                0: 264
        //                1: 289
        //                2: 314
        //                3: 339
        //          default: 370
        //        }
        //   260: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: aload_0        
        //   265: lload_2        
        //   266: lconst_0       
        //   267: lcmp           
        //   268: iflt            371
        //   271: getstatic       org/bukkit/GameMode.SURVIVAL:Lorg/bukkit/GameMode;
        //   274: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   277: aload           11
        //   279: ifnonnull       370
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: aload_0        
        //   290: lload_2        
        //   291: lconst_0       
        //   292: lcmp           
        //   293: ifle            371
        //   296: getstatic       org/bukkit/GameMode.CREATIVE:Lorg/bukkit/GameMode;
        //   299: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   302: aload           11
        //   304: ifnonnull       370
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   313: athrow         
        //   314: aload_0        
        //   315: lload_2        
        //   316: lconst_0       
        //   317: lcmp           
        //   318: ifle            371
        //   321: getstatic       org/bukkit/GameMode.ADVENTURE:Lorg/bukkit/GameMode;
        //   324: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   327: aload           11
        //   329: ifnonnull       370
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: iconst_0       
        //   340: anewarray       Ljava/lang/Object;
        //   343: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan__:([Ljava/lang/Object;)Z
        //   346: ifeq            370
        //   349: goto            356
        //   352: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: aload_0        
        //   357: getstatic       org/bukkit/GameMode.SPECTATOR:Lorg/bukkit/GameMode;
        //   360: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: aload_0        
        //   371: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FL:Ljava/util/Map;
        //   374: iload           12
        //   376: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   379: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //   384: pop            
        //   385: return         
        //    StackMapTable: 00 1D FF 00 66 00 09 07 00 02 07 01 7C 04 07 03 20 04 04 04 07 01 7D 01 00 01 07 01 55 03 4B 07 01 55 FF 00 03 00 09 07 00 02 07 01 7C 04 07 03 20 04 04 04 07 01 7D 01 00 02 07 02 EC 07 02 E7 FF 00 1C 00 0A 07 00 02 07 01 7C 04 07 03 20 04 04 04 07 01 7D 01 07 03 01 00 01 07 01 55 03 00 41 07 03 01 FF 00 01 00 0A 07 00 02 07 01 7C 04 07 03 20 04 04 04 07 01 7D 01 07 03 01 00 02 07 03 01 07 01 7D FF 00 17 00 0A 07 00 02 07 01 7C 04 07 03 20 04 04 04 07 01 7D 01 07 03 01 00 02 07 03 01 07 01 7C 49 07 01 55 03 49 07 01 55 43 07 03 01 6F 07 01 55 03 54 07 01 55 03 54 07 01 55 03 54 07 01 55 03 4C 07 01 55 03 49 07 01 55 03 40 07 00 02 4C 07 00 04 FA 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  77     99     102    106    Ljava/lang/RuntimeException;
        //  91     115    118    122    Ljava/lang/RuntimeException;
        //  132    148    151    155    Ljava/lang/RuntimeException;
        //  158    191    194    198    Ljava/lang/RuntimeException;
        //  169    205    208    212    Ljava/lang/RuntimeException;
        //  198    260    260    264    Ljava/lang/RuntimeException;
        //  212    282    285    289    Ljava/lang/RuntimeException;
        //  264    307    310    314    Ljava/lang/RuntimeException;
        //  289    332    335    339    Ljava/lang/RuntimeException;
        //  314    349    352    356    Ljava/lang/RuntimeException;
        //  339    363    366    370    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0184:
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
    
    private void Vulcan_x(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          52225923338356
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          87573586206452
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    44: astore          9
        //    46: aload_0        
        //    47: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FL:Ljava/util/Map;
        //    50: aload_2        
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //    58: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    61: aload           9
        //    63: ifnull          103
        //    66: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    71: ifeq            375
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FL:Ljava/util/Map;
        //    85: aload_2        
        //    86: iconst_0       
        //    87: anewarray       Ljava/lang/Object;
        //    90: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //    93: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   108: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange;
        //   111: astore          10
        //   113: aload           10
        //   115: aload           9
        //   117: lload_3        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: ifle            141
        //   123: ifnull          139
        //   126: ifnonnull       137
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: return         
        //   137: aload           10
        //   139: aload           9
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            165
        //   147: ifnull          374
        //   150: lload           5
        //   152: iconst_1       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x2         
        //   157: dup_x2         
        //   158: pop            
        //   159: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   162: iconst_0       
        //   163: swap           
        //   164: aastore        
        //   165: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_y:([Ljava/lang/Object;)I
        //   168: iconst_3       
        //   169: if_icmpne       354
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload           10
        //   181: aload           9
        //   183: ifnull          374
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: lload           7
        //   195: iconst_1       
        //   196: anewarray       Ljava/lang/Object;
        //   199: dup_x2         
        //   200: dup_x2         
        //   201: pop            
        //   202: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   205: iconst_0       
        //   206: swap           
        //   207: aastore        
        //   208: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_A:([Ljava/lang/Object;)D
        //   211: d2i            
        //   212: tableswitch {
        //                0: 248
        //                1: 273
        //                2: 298
        //                3: 323
        //          default: 354
        //        }
        //   244: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: aload_0        
        //   249: lload_3        
        //   250: lconst_0       
        //   251: lcmp           
        //   252: iflt            355
        //   255: getstatic       org/bukkit/GameMode.SURVIVAL:Lorg/bukkit/GameMode;
        //   258: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   261: aload           9
        //   263: ifnonnull       354
        //   266: goto            273
        //   269: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   272: athrow         
        //   273: aload_0        
        //   274: lload_3        
        //   275: lconst_0       
        //   276: lcmp           
        //   277: ifle            355
        //   280: getstatic       org/bukkit/GameMode.CREATIVE:Lorg/bukkit/GameMode;
        //   283: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   286: aload           9
        //   288: ifnonnull       354
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: aload_0        
        //   299: lload_3        
        //   300: lconst_0       
        //   301: lcmp           
        //   302: iflt            355
        //   305: getstatic       org/bukkit/GameMode.ADVENTURE:Lorg/bukkit/GameMode;
        //   308: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   311: aload           9
        //   313: ifnonnull       354
        //   316: goto            323
        //   319: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: iconst_0       
        //   324: anewarray       Ljava/lang/Object;
        //   327: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan__:([Ljava/lang/Object;)Z
        //   330: ifeq            354
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: aload_0        
        //   341: getstatic       org/bukkit/GameMode.SPECTATOR:Lorg/bukkit/GameMode;
        //   344: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:Lorg/bukkit/GameMode;
        //   347: goto            354
        //   350: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   353: athrow         
        //   354: aload_0        
        //   355: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FL:Ljava/util/Map;
        //   358: aload_2        
        //   359: iconst_0       
        //   360: anewarray       Ljava/lang/Object;
        //   363: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.Vulcan_g:([Ljava/lang/Object;)S
        //   366: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   369: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //   374: pop            
        //   375: return         
        //    StackMapTable: 00 1D FF 00 4D 00 07 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 00 01 07 01 55 03 51 07 01 55 FF 00 03 00 07 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 00 02 07 02 EC 07 02 E7 FF 00 1C 00 08 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 07 03 01 00 01 07 01 55 03 00 41 07 03 01 FF 00 01 00 08 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 07 03 01 00 02 07 03 01 07 01 7D FF 00 17 00 08 07 00 02 07 01 7C 07 03 08 04 04 04 07 01 7D 07 03 01 00 02 07 03 01 07 01 7C 49 07 01 55 03 49 07 01 55 43 07 03 01 72 07 01 55 03 54 07 01 55 03 54 07 01 55 03 54 07 01 55 03 4C 07 01 55 03 49 07 01 55 03 40 07 00 02 52 07 00 04 FA 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     74     77     81     Ljava/lang/RuntimeException;
        //  66     96     99     103    Ljava/lang/RuntimeException;
        //  113    129    132    136    Ljava/lang/RuntimeException;
        //  139    172    175    179    Ljava/lang/RuntimeException;
        //  150    186    189    193    Ljava/lang/RuntimeException;
        //  179    244    244    248    Ljava/lang/RuntimeException;
        //  193    266    269    273    Ljava/lang/RuntimeException;
        //  248    291    294    298    Ljava/lang/RuntimeException;
        //  273    316    319    323    Ljava/lang/RuntimeException;
        //  298    333    336    340    Ljava/lang/RuntimeException;
        //  323    347    350    354    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketInPong wrappedPacketInPong = (WrappedPacketInPong)array[1];
        final long n = Vulcan_e5.a ^ longValue;
        final long l = n ^ 0x2CC8D75CFD05L;
        final long i = n ^ 0xDEEE9D9A46FL;
        final long j = n ^ 0x1A6C216102E2L;
        final long k = n ^ 0x2327277045FL;
        this.Vulcan_kU(new Object[] { wrappedPacketInPong, j });
        this.Vulcan_k6(new Object[] { wrappedPacketInPong, k });
        this.Vulcan_k3(new Object[] { wrappedPacketInPong, l });
        this.Vulcan_ki(new Object[] { wrappedPacketInPong, i });
    }
    
    public void Vulcan_pV(final Object[] array) {
        final WrappedPacketInTransaction wrappedPacketInTransaction = (WrappedPacketInTransaction)array[0];
        final long n = Vulcan_e5.a ^ (long)array[1];
        final long l = n ^ 0x170890A6DE43L;
        final long i = n ^ 0xD72E8E73A06L;
        final long j = n ^ 0x3604172119C5L;
        final long k = n ^ 0x6F2DA015D229L;
        this.Vulcan_pU(new Object[] { wrappedPacketInTransaction, l });
        this.Vulcan_pX(new Object[] { i, wrappedPacketInTransaction });
        this.Vulcan_x(new Object[] { wrappedPacketInTransaction, k });
        this.Vulcan_pp(new Object[] { wrappedPacketInTransaction, j });
    }
    
    public void Vulcan_C(final Object[] array) {
        this.Vulcan_FX = 0;
        this.Vulcan_PK.Vulcan_p(new Object[0]).Vulcan_P(new Object[] { 0 });
    }
    
    public void Vulcan_DC(final Object[] array) {
        this.Vulcan__ = 0;
    }
    
    public void Vulcan_Sn(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    29: aload_0        
        //    30: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    33: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    36: iconst_0       
        //    37: anewarray       Ljava/lang/Object;
        //    40: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    43: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FC:I
        //    46: aload_0        
        //    47: iconst_0       
        //    48: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p:I
        //    51: astore          5
        //    53: aload           4
        //    55: getstatic       org/bukkit/event/entity/EntityDamageEvent$DamageCause.FALL:Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
        //    58: aload           5
        //    60: ifnull          85
        //    63: if_acmpeq       100
        //    66: goto            73
        //    69: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload           4
        //    75: getstatic       org/bukkit/event/entity/EntityDamageEvent$DamageCause.SUFFOCATION:Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
        //    78: goto            85
        //    81: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: if_acmpeq       100
        //    88: aload_0        
        //    89: iconst_0       
        //    90: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PP:I
        //    93: goto            100
        //    96: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: lload_2        
        //   101: lconst_0       
        //   102: lcmp           
        //   103: ifle            181
        //   106: getstatic       me/frep/vulcan/spigot/Vulcan_sb.Vulcan_E:[I
        //   109: aload           4
        //   111: invokevirtual   org/bukkit/event/entity/EntityDamageEvent$DamageCause.ordinal:()I
        //   114: iaload         
        //   115: tableswitch {
        //                2: 176
        //                3: 193
        //                4: 193
        //                5: 210
        //                6: 227
        //                7: 227
        //                8: 244
        //                9: 261
        //               10: 278
        //               11: 295
        //               12: 312
        //               13: 329
        //          default: 341
        //        }
        //   176: aload_0        
        //   177: iconst_0       
        //   178: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PL:I
        //   181: aload           5
        //   183: ifnonnull       341
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: aload_0        
        //   194: iconst_0       
        //   195: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pl:I
        //   198: aload           5
        //   200: ifnonnull       341
        //   203: goto            210
        //   206: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: aload_0        
        //   211: iconst_0       
        //   212: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_l:I
        //   215: aload           5
        //   217: ifnonnull       341
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: aload_0        
        //   228: iconst_0       
        //   229: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pg:I
        //   232: aload           5
        //   234: ifnonnull       341
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: aload_0        
        //   245: iconst_0       
        //   246: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_s:I
        //   249: aload           5
        //   251: ifnonnull       341
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: aload_0        
        //   262: iconst_0       
        //   263: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_h:I
        //   266: aload           5
        //   268: ifnonnull       341
        //   271: goto            278
        //   274: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   277: athrow         
        //   278: aload_0        
        //   279: iconst_0       
        //   280: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:I
        //   283: aload           5
        //   285: ifnonnull       341
        //   288: goto            295
        //   291: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: aload_0        
        //   296: iconst_0       
        //   297: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pc:I
        //   300: aload           5
        //   302: ifnonnull       341
        //   305: goto            312
        //   308: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   311: athrow         
        //   312: aload_0        
        //   313: iconst_0       
        //   314: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F9:I
        //   317: aload           5
        //   319: ifnonnull       341
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: aload_0        
        //   330: iconst_0       
        //   331: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:I
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: return         
        //    StackMapTable: 00 1C FF 00 45 00 05 07 00 02 07 01 7C 04 07 03 95 07 01 7D 00 01 07 01 55 03 47 07 01 55 FF 00 03 00 05 07 00 02 07 01 7C 04 07 03 95 07 01 7D 00 02 07 03 95 07 03 95 4A 07 01 55 03 FB 00 4B 04 47 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 4C 07 01 55 03 47 07 01 55 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  53     66     69     73     Ljava/lang/RuntimeException;
        //  63     78     81     85     Ljava/lang/RuntimeException;
        //  85     93     96     100    Ljava/lang/RuntimeException;
        //  100    186    189    193    Ljava/lang/RuntimeException;
        //  176    203    206    210    Ljava/lang/RuntimeException;
        //  193    220    223    227    Ljava/lang/RuntimeException;
        //  210    237    240    244    Ljava/lang/RuntimeException;
        //  227    254    257    261    Ljava/lang/RuntimeException;
        //  244    271    274    278    Ljava/lang/RuntimeException;
        //  261    288    291    295    Ljava/lang/RuntimeException;
        //  278    305    308    312    Ljava/lang/RuntimeException;
        //  295    322    325    329    Ljava/lang/RuntimeException;
        //  312    334    337    341    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0176:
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
    
    public void Vulcan_Dp(final Object[] array) {
        this.Vulcan_Pe = 0;
    }
    
    public void Vulcan_DP(final Object[] array) {
        this.Vulcan_PS = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_Dr(final Object[] array) {
        this.Vulcan_P8 = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_Xc(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          58501549702626
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: aload_0        
        //    36: iconst_0       
        //    37: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PD:Z
        //    40: aload_0        
        //    41: iconst_0       
        //    42: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PN:Z
        //    45: aload_0        
        //    46: iconst_0       
        //    47: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F5:Z
        //    50: aload_0        
        //    51: iconst_0       
        //    52: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P0:Z
        //    55: aload_0        
        //    56: dup            
        //    57: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PH:I
        //    60: iconst_1       
        //    61: iadd           
        //    62: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PH:I
        //    65: aload_0        
        //    66: dup            
        //    67: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pg:I
        //    70: iconst_1       
        //    71: iadd           
        //    72: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pg:I
        //    75: aload_0        
        //    76: dup            
        //    77: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_h:I
        //    80: iconst_1       
        //    81: iadd           
        //    82: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_h:I
        //    85: aload_0        
        //    86: dup            
        //    87: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_s:I
        //    90: iconst_1       
        //    91: iadd           
        //    92: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_s:I
        //    95: aload_0        
        //    96: dup            
        //    97: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F0:I
        //   100: iconst_1       
        //   101: iadd           
        //   102: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F0:I
        //   105: aload_0        
        //   106: dup            
        //   107: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_l:I
        //   110: iconst_1       
        //   111: iadd           
        //   112: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_l:I
        //   115: aload_0        
        //   116: dup            
        //   117: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PP:I
        //   120: iconst_1       
        //   121: iadd           
        //   122: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PP:I
        //   125: aload_0        
        //   126: dup            
        //   127: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pc:I
        //   130: iconst_1       
        //   131: iadd           
        //   132: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pc:I
        //   135: aload_0        
        //   136: dup            
        //   137: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fk:I
        //   140: iconst_1       
        //   141: iadd           
        //   142: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fk:I
        //   145: aload_0        
        //   146: dup            
        //   147: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:I
        //   150: iconst_1       
        //   151: iadd           
        //   152: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:I
        //   155: aload_0        
        //   156: dup            
        //   157: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PL:I
        //   160: iconst_1       
        //   161: iadd           
        //   162: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PL:I
        //   165: aload_0        
        //   166: dup            
        //   167: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P2:I
        //   170: iconst_1       
        //   171: iadd           
        //   172: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P2:I
        //   175: aload_0        
        //   176: dup            
        //   177: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F9:I
        //   180: iconst_1       
        //   181: iadd           
        //   182: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F9:I
        //   185: aload_0        
        //   186: dup            
        //   187: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:I
        //   190: iconst_1       
        //   191: iadd           
        //   192: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:I
        //   195: aload_0        
        //   196: dup            
        //   197: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PO:I
        //   200: iconst_1       
        //   201: iadd           
        //   202: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PO:I
        //   205: aload_0        
        //   206: dup            
        //   207: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pn:I
        //   210: iconst_1       
        //   211: iadd           
        //   212: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pn:I
        //   215: aload_0        
        //   216: dup            
        //   217: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_f:I
        //   220: iconst_1       
        //   221: iadd           
        //   222: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_f:I
        //   225: aload_0        
        //   226: dup            
        //   227: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pl:I
        //   230: iconst_1       
        //   231: iadd           
        //   232: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pl:I
        //   235: aload_0        
        //   236: dup            
        //   237: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_W:I
        //   240: iconst_1       
        //   241: iadd           
        //   242: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_W:I
        //   245: aload_0        
        //   246: dup            
        //   247: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PV:I
        //   250: iconst_1       
        //   251: iadd           
        //   252: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PV:I
        //   255: aload_0        
        //   256: dup            
        //   257: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PE:I
        //   260: iconst_1       
        //   261: iadd           
        //   262: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PE:I
        //   265: aload_0        
        //   266: dup            
        //   267: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fn:I
        //   270: iconst_1       
        //   271: iadd           
        //   272: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fn:I
        //   275: aload_0        
        //   276: dup            
        //   277: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fs:I
        //   280: iconst_1       
        //   281: iadd           
        //   282: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fs:I
        //   285: aload_0        
        //   286: dup            
        //   287: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fp:I
        //   290: iconst_1       
        //   291: iadd           
        //   292: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fp:I
        //   295: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //   298: aload_0        
        //   299: dup            
        //   300: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P3:I
        //   303: iconst_1       
        //   304: iadd           
        //   305: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P3:I
        //   308: aload_0        
        //   309: dup            
        //   310: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:I
        //   313: iconst_1       
        //   314: iadd           
        //   315: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:I
        //   318: astore          7
        //   320: aload_0        
        //   321: dup            
        //   322: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:I
        //   325: iconst_1       
        //   326: iadd           
        //   327: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:I
        //   330: aload_0        
        //   331: dup            
        //   332: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FX:I
        //   335: iconst_1       
        //   336: iadd           
        //   337: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FX:I
        //   340: aload_0        
        //   341: dup            
        //   342: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fx:I
        //   345: iconst_1       
        //   346: iadd           
        //   347: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fx:I
        //   350: aload_0        
        //   351: dup            
        //   352: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pj:I
        //   355: iconst_1       
        //   356: iadd           
        //   357: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pj:I
        //   360: aload_0        
        //   361: dup            
        //   362: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan__:I
        //   365: iconst_1       
        //   366: iadd           
        //   367: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan__:I
        //   370: aload_0        
        //   371: dup            
        //   372: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ff:I
        //   375: iconst_1       
        //   376: iadd           
        //   377: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Ff:I
        //   380: aload_0        
        //   381: dup            
        //   382: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FZ:I
        //   385: iconst_1       
        //   386: iadd           
        //   387: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FZ:I
        //   390: aload_0        
        //   391: dup            
        //   392: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FM:I
        //   395: iconst_1       
        //   396: iadd           
        //   397: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FM:I
        //   400: aload_0        
        //   401: dup            
        //   402: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pu:I
        //   405: iconst_1       
        //   406: iadd           
        //   407: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pu:I
        //   410: aload_0        
        //   411: dup            
        //   412: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:I
        //   415: iconst_1       
        //   416: iadd           
        //   417: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:I
        //   420: aload_0        
        //   421: dup            
        //   422: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fm:I
        //   425: iconst_1       
        //   426: iadd           
        //   427: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fm:I
        //   430: aload_0        
        //   431: dup            
        //   432: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D:I
        //   435: iconst_1       
        //   436: iadd           
        //   437: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D:I
        //   440: aload_0        
        //   441: dup            
        //   442: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pe:I
        //   445: iconst_1       
        //   446: iadd           
        //   447: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pe:I
        //   450: aload_0        
        //   451: dup            
        //   452: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_m:I
        //   455: iconst_1       
        //   456: iadd           
        //   457: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_m:I
        //   460: aload_0        
        //   461: dup            
        //   462: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PA:I
        //   465: iconst_1       
        //   466: iadd           
        //   467: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PA:I
        //   470: aload_0        
        //   471: dup            
        //   472: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p:I
        //   475: iconst_1       
        //   476: iadd           
        //   477: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p:I
        //   480: aload_0        
        //   481: dup            
        //   482: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_g:I
        //   485: iconst_1       
        //   486: iadd           
        //   487: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_g:I
        //   490: aload_0        
        //   491: dup            
        //   492: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Q:I
        //   495: iconst_1       
        //   496: iadd           
        //   497: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Q:I
        //   500: aload_0        
        //   501: dup            
        //   502: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FT:I
        //   505: iconst_1       
        //   506: iadd           
        //   507: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FT:I
        //   510: aload_0        
        //   511: dup            
        //   512: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F8:I
        //   515: iconst_1       
        //   516: iadd           
        //   517: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F8:I
        //   520: aload_0        
        //   521: dup            
        //   522: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pd:I
        //   525: iconst_1       
        //   526: iadd           
        //   527: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pd:I
        //   530: aload_0        
        //   531: dup            
        //   532: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:I
        //   535: iconst_1       
        //   536: iadd           
        //   537: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:I
        //   540: aload_0        
        //   541: aload_0        
        //   542: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   545: iconst_0       
        //   546: anewarray       Ljava/lang/Object;
        //   549: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   552: invokeinterface org/bukkit/entity/Player.getHealth:()D
        //   557: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_o:D
        //   560: aload           4
        //   562: iconst_0       
        //   563: anewarray       Ljava/lang/Object;
        //   566: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_m:([Ljava/lang/Object;)Z
        //   569: aload           7
        //   571: ifnull          726
        //   574: ifeq            1807
        //   577: goto            584
        //   580: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   583: athrow         
        //   584: aload_0        
        //   585: dup            
        //   586: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_R:I
        //   589: iconst_1       
        //   590: iadd           
        //   591: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_R:I
        //   594: aload_0        
        //   595: aload_0        
        //   596: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   599: iconst_0       
        //   600: anewarray       Ljava/lang/Object;
        //   603: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   606: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   611: invokeinterface org/bukkit/inventory/PlayerInventory.getHelmet:()Lorg/bukkit/inventory/ItemStack;
        //   616: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P5:Lorg/bukkit/inventory/ItemStack;
        //   619: aload_0        
        //   620: aload_0        
        //   621: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   624: iconst_0       
        //   625: anewarray       Ljava/lang/Object;
        //   628: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   631: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   636: invokeinterface org/bukkit/inventory/PlayerInventory.getChestplate:()Lorg/bukkit/inventory/ItemStack;
        //   641: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PZ:Lorg/bukkit/inventory/ItemStack;
        //   644: aload_0        
        //   645: aload_0        
        //   646: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   649: iconst_0       
        //   650: anewarray       Ljava/lang/Object;
        //   653: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   656: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   661: invokeinterface org/bukkit/inventory/PlayerInventory.getLeggings:()Lorg/bukkit/inventory/ItemStack;
        //   666: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PU:Lorg/bukkit/inventory/ItemStack;
        //   669: aload_0        
        //   670: aload           7
        //   672: lload_2        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: iflt            766
        //   678: ifnull          762
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: aload_0        
        //   689: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   692: iconst_0       
        //   693: anewarray       Ljava/lang/Object;
        //   696: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   699: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   704: invokeinterface org/bukkit/inventory/PlayerInventory.getBoots:()Lorg/bukkit/inventory/ItemStack;
        //   709: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_T:Lorg/bukkit/inventory/ItemStack;
        //   712: iconst_0       
        //   713: anewarray       Ljava/lang/Object;
        //   716: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   725: athrow         
        //   726: ifeq            761
        //   729: aload_0        
        //   730: aload_0        
        //   731: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   734: iconst_0       
        //   735: anewarray       Ljava/lang/Object;
        //   738: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   741: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   746: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   751: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_e:Lorg/bukkit/inventory/ItemStack;
        //   754: goto            761
        //   757: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   760: athrow         
        //   761: aload_0        
        //   762: iconst_0       
        //   763: anewarray       Ljava/lang/Object;
        //   766: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan__:([Ljava/lang/Object;)Z
        //   769: ifeq            840
        //   772: aload_0        
        //   773: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_T:Lorg/bukkit/inventory/ItemStack;
        //   776: lload_2        
        //   777: lconst_0       
        //   778: lcmp           
        //   779: ifle            815
        //   782: aload           7
        //   784: ifnull          815
        //   787: goto            794
        //   790: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   793: athrow         
        //   794: ifnull          840
        //   797: goto            804
        //   800: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   803: athrow         
        //   804: aload_0        
        //   805: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_T:Lorg/bukkit/inventory/ItemStack;
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: getstatic       org/bukkit/enchantments/Enchantment.DEPTH_STRIDER:Lorg/bukkit/enchantments/Enchantment;
        //   818: invokevirtual   org/bukkit/inventory/ItemStack.containsEnchantment:(Lorg/bukkit/enchantments/Enchantment;)Z
        //   821: aload           7
        //   823: ifnull          837
        //   826: ifeq            840
        //   829: goto            836
        //   832: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   835: athrow         
        //   836: iconst_1       
        //   837: goto            841
        //   840: iconst_0       
        //   841: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pm:Z
        //   844: aload_0        
        //   845: iconst_0       
        //   846: anewarray       Ljava/lang/Object;
        //   849: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_K:([Ljava/lang/Object;)Z
        //   852: ifeq            923
        //   855: aload_0        
        //   856: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PU:Lorg/bukkit/inventory/ItemStack;
        //   859: lload_2        
        //   860: lconst_0       
        //   861: lcmp           
        //   862: iflt            898
        //   865: aload           7
        //   867: ifnull          898
        //   870: goto            877
        //   873: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   876: athrow         
        //   877: ifnull          923
        //   880: goto            887
        //   883: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   886: athrow         
        //   887: aload_0        
        //   888: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PU:Lorg/bukkit/inventory/ItemStack;
        //   891: goto            898
        //   894: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   897: athrow         
        //   898: getstatic       org/bukkit/enchantments/Enchantment.SWIFT_SNEAK:Lorg/bukkit/enchantments/Enchantment;
        //   901: invokevirtual   org/bukkit/inventory/ItemStack.containsEnchantment:(Lorg/bukkit/enchantments/Enchantment;)Z
        //   904: aload           7
        //   906: ifnull          920
        //   909: ifeq            923
        //   912: goto            919
        //   915: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   918: athrow         
        //   919: iconst_1       
        //   920: goto            924
        //   923: iconst_0       
        //   924: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:Z
        //   927: aload_0        
        //   928: iconst_0       
        //   929: anewarray       Ljava/lang/Object;
        //   932: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   935: ifeq            1014
        //   938: aload_0        
        //   939: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PZ:Lorg/bukkit/inventory/ItemStack;
        //   942: lload_2        
        //   943: lconst_0       
        //   944: lcmp           
        //   945: ifle            981
        //   948: aload           7
        //   950: ifnull          981
        //   953: goto            960
        //   956: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   959: athrow         
        //   960: ifnull          1014
        //   963: goto            970
        //   966: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   969: athrow         
        //   970: aload_0        
        //   971: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PZ:Lorg/bukkit/inventory/ItemStack;
        //   974: goto            981
        //   977: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   980: athrow         
        //   981: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   984: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   987: getstatic       me/frep/vulcan/spigot/Vulcan_e5.b:[Ljava/lang/String;
        //   990: iconst_4       
        //   991: aaload         
        //   992: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   995: aload           7
        //   997: ifnull          1011
        //  1000: ifeq            1014
        //  1003: goto            1010
        //  1006: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1009: athrow         
        //  1010: iconst_1       
        //  1011: goto            1015
        //  1014: iconst_0       
        //  1015: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_J:Z
        //  1018: aload_0        
        //  1019: aload_0        
        //  1020: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1023: iconst_0       
        //  1024: anewarray       Ljava/lang/Object;
        //  1027: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1030: lload           5
        //  1032: dup2_x1        
        //  1033: pop2           
        //  1034: iconst_2       
        //  1035: anewarray       Ljava/lang/Object;
        //  1038: dup_x1         
        //  1039: swap           
        //  1040: iconst_1       
        //  1041: swap           
        //  1042: aastore        
        //  1043: dup_x2         
        //  1044: dup_x2         
        //  1045: pop            
        //  1046: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1049: iconst_0       
        //  1050: swap           
        //  1051: aastore        
        //  1052: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_U:([Ljava/lang/Object;)Z
        //  1055: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F2:Z
        //  1058: lload_2        
        //  1059: lconst_0       
        //  1060: lcmp           
        //  1061: ifle            1117
        //  1064: aload_0        
        //  1065: aload           7
        //  1067: ifnull          1113
        //  1070: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F2:Z
        //  1073: ifeq            1112
        //  1076: goto            1083
        //  1079: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1082: athrow         
        //  1083: aload_0        
        //  1084: aload_0        
        //  1085: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1088: iconst_0       
        //  1089: anewarray       Ljava/lang/Object;
        //  1092: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1095: iconst_0       
        //  1096: anewarray       Ljava/lang/Object;
        //  1099: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //  1102: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FS:D
        //  1105: goto            1112
        //  1108: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1111: athrow         
        //  1112: aload_0        
        //  1113: iconst_0       
        //  1114: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FI:Z
        //  1117: aload           4
        //  1119: iconst_0       
        //  1120: anewarray       Ljava/lang/Object;
        //  1123: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_J:([Ljava/lang/Object;)D
        //  1126: dstore          9
        //  1128: aload           4
        //  1130: iconst_0       
        //  1131: anewarray       Ljava/lang/Object;
        //  1134: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_X:([Ljava/lang/Object;)D
        //  1137: dstore          11
        //  1139: aload           4
        //  1141: iconst_0       
        //  1142: anewarray       Ljava/lang/Object;
        //  1145: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan__:([Ljava/lang/Object;)D
        //  1148: dstore          13
        //  1150: aload_0        
        //  1151: aload           7
        //  1153: ifnull          1211
        //  1156: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F6:Z
        //  1159: ifeq            1210
        //  1162: goto            1169
        //  1165: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1168: athrow         
        //  1169: aload_0        
        //  1170: dup            
        //  1171: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_q:I
        //  1174: iconst_1       
        //  1175: iadd           
        //  1176: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_q:I
        //  1179: lload_2        
        //  1180: lconst_0       
        //  1181: lcmp           
        //  1182: ifle            1215
        //  1185: aload           7
        //  1187: ifnonnull       1215
        //  1190: goto            1197
        //  1193: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1196: athrow         
        //  1197: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //  1200: istore          8
        //  1202: iinc            8, 1
        //  1205: iload           8
        //  1207: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //  1210: aload_0        
        //  1211: iconst_0       
        //  1212: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_q:I
        //  1215: aload_0        
        //  1216: aload           7
        //  1218: ifnull          1270
        //  1221: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F6:Z
        //  1224: ifne            1262
        //  1227: goto            1234
        //  1230: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1233: athrow         
        //  1234: aload_0        
        //  1235: dup            
        //  1236: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fz:I
        //  1239: iconst_1       
        //  1240: iadd           
        //  1241: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fz:I
        //  1244: lload_2        
        //  1245: lconst_0       
        //  1246: lcmp           
        //  1247: ifle            1274
        //  1250: aload           7
        //  1252: ifnonnull       1274
        //  1255: goto            1262
        //  1258: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1261: athrow         
        //  1262: aload_0        
        //  1263: goto            1270
        //  1266: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1269: athrow         
        //  1270: iconst_0       
        //  1271: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Fz:I
        //  1274: aload_0        
        //  1275: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F3:D
        //  1278: dconst_0       
        //  1279: dcmpl          
        //  1280: aload           7
        //  1282: ifnull          1465
        //  1285: ifeq            1449
        //  1288: goto            1295
        //  1291: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1294: athrow         
        //  1295: aload_0        
        //  1296: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Px:D
        //  1299: dconst_0       
        //  1300: dcmpl          
        //  1301: aload           7
        //  1303: ifnull          1465
        //  1306: goto            1313
        //  1309: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1312: athrow         
        //  1313: ifeq            1449
        //  1316: goto            1323
        //  1319: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1322: athrow         
        //  1323: aload_0        
        //  1324: dload           9
        //  1326: aload_0        
        //  1327: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F3:D
        //  1330: dsub           
        //  1331: invokestatic    java/lang/Math.abs:(D)D
        //  1334: dload           11
        //  1336: aload_0        
        //  1337: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_V:D
        //  1340: dsub           
        //  1341: invokestatic    java/lang/Math.abs:(D)D
        //  1344: dload           13
        //  1346: aload_0        
        //  1347: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Px:D
        //  1350: dsub           
        //  1351: invokestatic    java/lang/Math.abs:(D)D
        //  1354: iconst_3       
        //  1355: anewarray       Ljava/lang/Object;
        //  1358: dup_x2         
        //  1359: dup_x2         
        //  1360: pop            
        //  1361: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1364: iconst_2       
        //  1365: swap           
        //  1366: aastore        
        //  1367: dup_x2         
        //  1368: dup_x2         
        //  1369: pop            
        //  1370: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1373: iconst_1       
        //  1374: swap           
        //  1375: aastore        
        //  1376: dup_x2         
        //  1377: dup_x2         
        //  1378: pop            
        //  1379: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1382: iconst_0       
        //  1383: swap           
        //  1384: aastore        
        //  1385: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan__:([Ljava/lang/Object;)D
        //  1388: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pw:D
        //  1391: aload_0        
        //  1392: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pw:D
        //  1395: ldc2_w          8.0
        //  1398: dcmpl          
        //  1399: lload_2        
        //  1400: lconst_0       
        //  1401: lcmp           
        //  1402: ifle            1465
        //  1405: aload           7
        //  1407: ifnull          1465
        //  1410: goto            1417
        //  1413: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1416: athrow         
        //  1417: ifle            1449
        //  1420: goto            1427
        //  1423: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1426: athrow         
        //  1427: aload_0        
        //  1428: aload_0        
        //  1429: aload_0        
        //  1430: dconst_0       
        //  1431: dup2_x1        
        //  1432: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Pw:D
        //  1435: dup2_x1        
        //  1436: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Px:D
        //  1439: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F3:D
        //  1442: goto            1449
        //  1445: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1448: athrow         
        //  1449: aload_0        
        //  1450: aload           7
        //  1452: ifnull          1644
        //  1455: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_a:I
        //  1458: goto            1465
        //  1461: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1464: athrow         
        //  1465: ifeq            1643
        //  1468: aload_0        
        //  1469: aload           7
        //  1471: ifnull          1644
        //  1474: goto            1481
        //  1477: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1480: athrow         
        //  1481: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:I
        //  1484: ifeq            1643
        //  1487: goto            1494
        //  1490: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1493: athrow         
        //  1494: aload_0        
        //  1495: aload           7
        //  1497: ifnull          1644
        //  1500: goto            1507
        //  1503: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1506: athrow         
        //  1507: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:I
        //  1510: ifeq            1643
        //  1513: goto            1520
        //  1516: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1519: athrow         
        //  1520: aload_0        
        //  1521: dload           9
        //  1523: aload_0        
        //  1524: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_a:I
        //  1527: i2d            
        //  1528: dsub           
        //  1529: invokestatic    java/lang/Math.abs:(D)D
        //  1532: dload           11
        //  1534: aload_0        
        //  1535: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:I
        //  1538: i2d            
        //  1539: dsub           
        //  1540: invokestatic    java/lang/Math.abs:(D)D
        //  1543: dload           13
        //  1545: aload_0        
        //  1546: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:I
        //  1549: i2d            
        //  1550: dsub           
        //  1551: invokestatic    java/lang/Math.abs:(D)D
        //  1554: iconst_3       
        //  1555: anewarray       Ljava/lang/Object;
        //  1558: dup_x2         
        //  1559: dup_x2         
        //  1560: pop            
        //  1561: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1564: iconst_2       
        //  1565: swap           
        //  1566: aastore        
        //  1567: dup_x2         
        //  1568: dup_x2         
        //  1569: pop            
        //  1570: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1573: iconst_1       
        //  1574: swap           
        //  1575: aastore        
        //  1576: dup_x2         
        //  1577: dup_x2         
        //  1578: pop            
        //  1579: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1582: iconst_0       
        //  1583: swap           
        //  1584: aastore        
        //  1585: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan__:([Ljava/lang/Object;)D
        //  1588: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:D
        //  1591: aload_0        
        //  1592: aload           7
        //  1594: ifnull          1644
        //  1597: goto            1604
        //  1600: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1603: athrow         
        //  1604: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:D
        //  1607: ldc2_w          12.0
        //  1610: dcmpl          
        //  1611: ifle            1643
        //  1614: goto            1621
        //  1617: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1620: athrow         
        //  1621: aload_0        
        //  1622: aload_0        
        //  1623: aload_0        
        //  1624: iconst_0       
        //  1625: dup_x1         
        //  1626: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:I
        //  1629: dup_x1         
        //  1630: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:I
        //  1633: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_a:I
        //  1636: goto            1643
        //  1639: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1642: athrow         
        //  1643: aload_0        
        //  1644: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F:Lme/frep/vulcan/spigot/Vulcan_sR;
        //  1647: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.iterator:()Ljava/util/Iterator;
        //  1650: astore          15
        //  1652: aload           15
        //  1654: invokeinterface java/util/Iterator.hasNext:()Z
        //  1659: ifeq            1807
        //  1662: aload           15
        //  1664: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1669: checkcast       Lorg/bukkit/util/Vector;
        //  1672: astore          16
        //  1674: aload           16
        //  1676: invokevirtual   org/bukkit/util/Vector.getX:()D
        //  1679: dload           9
        //  1681: dsub           
        //  1682: invokestatic    java/lang/Math.abs:(D)D
        //  1685: dstore          17
        //  1687: aload           16
        //  1689: invokevirtual   org/bukkit/util/Vector.getY:()D
        //  1692: dload           11
        //  1694: dsub           
        //  1695: invokestatic    java/lang/Math.abs:(D)D
        //  1698: dstore          19
        //  1700: aload           16
        //  1702: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //  1705: dload           13
        //  1707: dsub           
        //  1708: invokestatic    java/lang/Math.abs:(D)D
        //  1711: dstore          21
        //  1713: dload           17
        //  1715: ldc2_w          0.03
        //  1718: dcmpg          
        //  1719: aload           7
        //  1721: lload_2        
        //  1722: lconst_0       
        //  1723: lcmp           
        //  1724: ifle            1761
        //  1727: ifnull          1753
        //  1730: ifgt            1802
        //  1733: goto            1740
        //  1736: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1739: athrow         
        //  1740: dload           19
        //  1742: ldc2_w          0.03
        //  1745: dcmpg          
        //  1746: goto            1753
        //  1749: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1752: athrow         
        //  1753: lload_2        
        //  1754: lconst_0       
        //  1755: lcmp           
        //  1756: iflt            1787
        //  1759: aload           7
        //  1761: ifnull          1787
        //  1764: ifgt            1802
        //  1767: goto            1774
        //  1770: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1773: athrow         
        //  1774: dload           21
        //  1776: ldc2_w          0.03
        //  1779: dcmpg          
        //  1780: goto            1787
        //  1783: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1786: athrow         
        //  1787: ifgt            1802
        //  1790: aload_0        
        //  1791: iconst_1       
        //  1792: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FI:Z
        //  1795: goto            1802
        //  1798: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1801: athrow         
        //  1802: aload           7
        //  1804: ifnonnull       1652
        //  1807: return         
        //    StackMapTable: 00 69 FF 02 44 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 01 07 01 55 03 F7 00 63 07 01 55 43 07 00 02 61 07 01 55 43 01 5E 07 01 55 03 40 07 00 02 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 01 7C 57 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 02 71 45 07 01 55 43 07 00 02 46 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 02 71 50 07 01 55 43 07 00 02 FF 00 00 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 01 5F 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 02 71 45 07 01 55 43 07 00 02 46 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 02 71 50 07 01 55 43 07 00 02 FF 00 00 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 01 5F 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 02 71 45 07 01 55 43 07 00 02 46 07 01 55 FF 00 03 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 07 02 71 58 07 01 55 43 07 00 02 FF 00 00 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 02 07 00 02 01 F7 00 3F 07 01 55 03 58 07 01 55 03 40 07 00 02 03 FF 00 2F 00 0A 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 03 03 03 00 01 07 01 55 03 57 07 01 55 03 0C 40 07 00 02 03 4E 07 01 55 03 57 07 01 55 03 43 07 01 55 43 07 00 02 03 50 07 01 55 03 4D 07 01 55 43 01 45 07 01 55 03 F7 00 59 07 01 55 43 01 45 07 01 55 03 51 07 01 55 03 4B 07 01 55 43 01 4B 07 01 55 43 07 00 02 48 07 01 55 03 48 07 01 55 43 07 00 02 48 07 01 55 03 F7 00 4F 07 01 55 43 07 00 02 4C 07 01 55 03 51 07 01 55 03 40 07 00 02 FC 00 07 07 01 9C FF 00 53 00 0F 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 03 03 03 07 01 9C 07 02 CE 03 03 03 00 01 07 01 55 03 48 07 01 55 43 01 FF 00 07 00 0F 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 03 03 03 07 01 9C 07 02 CE 03 03 03 00 02 01 07 01 7D 48 07 01 55 03 48 07 01 55 43 01 4A 07 01 55 03 FF 00 04 00 06 07 00 02 07 01 7C 04 07 03 B5 04 07 01 7D 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  320    577    580    584    Ljava/lang/RuntimeException;
        //  574    681    684    688    Ljava/lang/RuntimeException;
        //  584    719    722    726    Ljava/lang/RuntimeException;
        //  726    754    757    761    Ljava/lang/RuntimeException;
        //  762    787    790    794    Ljava/lang/RuntimeException;
        //  772    797    800    804    Ljava/lang/RuntimeException;
        //  794    808    811    815    Ljava/lang/RuntimeException;
        //  815    829    832    836    Ljava/lang/RuntimeException;
        //  841    870    873    877    Ljava/lang/RuntimeException;
        //  855    880    883    887    Ljava/lang/RuntimeException;
        //  877    891    894    898    Ljava/lang/RuntimeException;
        //  898    912    915    919    Ljava/lang/RuntimeException;
        //  924    953    956    960    Ljava/lang/RuntimeException;
        //  938    963    966    970    Ljava/lang/RuntimeException;
        //  960    974    977    981    Ljava/lang/RuntimeException;
        //  981    1003   1006   1010   Ljava/lang/RuntimeException;
        //  1015   1076   1079   1083   Ljava/lang/RuntimeException;
        //  1070   1105   1108   1112   Ljava/lang/RuntimeException;
        //  1150   1162   1165   1169   Ljava/lang/RuntimeException;
        //  1156   1190   1193   1197   Ljava/lang/RuntimeException;
        //  1215   1227   1230   1234   Ljava/lang/RuntimeException;
        //  1221   1255   1258   1262   Ljava/lang/RuntimeException;
        //  1234   1263   1266   1270   Ljava/lang/RuntimeException;
        //  1274   1288   1291   1295   Ljava/lang/RuntimeException;
        //  1285   1306   1309   1313   Ljava/lang/RuntimeException;
        //  1295   1316   1319   1323   Ljava/lang/RuntimeException;
        //  1313   1410   1413   1417   Ljava/lang/RuntimeException;
        //  1323   1420   1423   1427   Ljava/lang/RuntimeException;
        //  1417   1442   1445   1449   Ljava/lang/RuntimeException;
        //  1449   1458   1461   1465   Ljava/lang/RuntimeException;
        //  1465   1474   1477   1481   Ljava/lang/RuntimeException;
        //  1468   1487   1490   1494   Ljava/lang/RuntimeException;
        //  1481   1500   1503   1507   Ljava/lang/RuntimeException;
        //  1494   1513   1516   1520   Ljava/lang/RuntimeException;
        //  1507   1597   1600   1604   Ljava/lang/RuntimeException;
        //  1520   1614   1617   1621   Ljava/lang/RuntimeException;
        //  1604   1636   1639   1643   Ljava/lang/RuntimeException;
        //  1713   1733   1736   1740   Ljava/lang/RuntimeException;
        //  1730   1746   1749   1753   Ljava/lang/RuntimeException;
        //  1753   1767   1770   1774   Ljava/lang/RuntimeException;
        //  1764   1780   1783   1787   Ljava/lang/RuntimeException;
        //  1787   1795   1798   1802   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0584:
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
    
    public void Vulcan_D3(final Object[] array) {
        this.Vulcan_y = 0;
    }
    
    public void Vulcan_DF(final Object[] array) {
        this.Vulcan_m = 0;
    }
    
    public void Vulcan_Dt(final Object[] array) {
        this.Vulcan_Q = 0;
    }
    
    public void Vulcan_d(final Object[] array) {
        this.Vulcan_M = 0;
    }
    
    public void Vulcan_DU(final Object[] array) {
        this.Vulcan_Fp = 0;
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_Pu = 0;
    }
    
    public void Vulcan_Dh(final Object[] array) {
        this.Vulcan_r = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_Do(final Object[] array) {
        this.Vulcan_I = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_Cx(final Object[] array) {
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = (WrappedPacketOutAbilities)array[0];
        this.Vulcan_PA = 0;
    }
    
    public void Vulcan_Dd(final Object[] array) {
        this.Vulcan_Fx = 0;
    }
    
    public void Vulcan_fe(final Object[] array) {
        final BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)array[0];
        this.Vulcan_a = blockPlaceEvent.getBlockPlaced().getX();
        this.Vulcan_w = blockPlaceEvent.getBlockPlaced().getY();
        this.Vulcan_v = blockPlaceEvent.getBlockPlaced().getZ();
    }
    
    public void Vulcan_M(final Object[] array) {
        this.Vulcan_FZ = 0;
    }
    
    public void Vulcan_N(final Object[] array) {
        this.Vulcan_Fm = 0;
    }
    
    public void Vulcan__(final Object[] array) {
        final Vector3f vulcan_J = ((WrappedPacketOutExplosion)array[0]).Vulcan_J(new Object[] { Vulcan_e5.a ^ (long)array[1] ^ 0x71B6CEBC0147L });
        this.Vulcan_P1 = vulcan_J.Vulcan_Q(new Object[0]);
        this.Vulcan_PW = vulcan_J.Vulcan_e(new Object[0]);
        this.Vulcan_Fv = vulcan_J.Vulcan_W(new Object[0]);
        this.Vulcan_F0 = 0;
    }
    
    public void Vulcan_g(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_e5.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: aload_0        
        //    19: iconst_0       
        //    20: iconst_1       
        //    21: anewarray       Ljava/lang/Object;
        //    24: dup_x1         
        //    25: swap           
        //    26: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    29: iconst_0       
        //    30: swap           
        //    31: aastore        
        //    32: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Du:([Ljava/lang/Object;)V
        //    35: aload_0        
        //    36: iconst_0       
        //    37: iconst_1       
        //    38: anewarray       Ljava/lang/Object;
        //    41: dup_x1         
        //    42: swap           
        //    43: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    46: iconst_0       
        //    47: swap           
        //    48: aastore        
        //    49: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:([Ljava/lang/Object;)V
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iconst_1       
        //    55: anewarray       Ljava/lang/Object;
        //    58: dup_x1         
        //    59: swap           
        //    60: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    63: iconst_0       
        //    64: swap           
        //    65: aastore        
        //    66: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D1:([Ljava/lang/Object;)V
        //    69: aload_0        
        //    70: iconst_0       
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x1         
        //    76: swap           
        //    77: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    80: iconst_0       
        //    81: swap           
        //    82: aastore        
        //    83: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p2:([Ljava/lang/Object;)V
        //    86: aload_0        
        //    87: iconst_0       
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x1         
        //    93: swap           
        //    94: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DI:([Ljava/lang/Object;)V
        //   103: aload_0        
        //   104: iconst_0       
        //   105: iconst_1       
        //   106: anewarray       Ljava/lang/Object;
        //   109: dup_x1         
        //   110: swap           
        //   111: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   114: iconst_0       
        //   115: swap           
        //   116: aastore        
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dq:([Ljava/lang/Object;)V
        //   120: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //   123: aload_0        
        //   124: iconst_0       
        //   125: iconst_1       
        //   126: anewarray       Ljava/lang/Object;
        //   129: dup_x1         
        //   130: swap           
        //   131: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   134: iconst_0       
        //   135: swap           
        //   136: aastore        
        //   137: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DO:([Ljava/lang/Object;)V
        //   140: aload_0        
        //   141: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   151: invokeinterface org/bukkit/entity/Player.getActivePotionEffects:()Ljava/util/Collection;
        //   156: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   161: astore          5
        //   163: astore          4
        //   165: aload           5
        //   167: invokeinterface java/util/Iterator.hasNext:()Z
        //   172: ifeq            582
        //   175: aload           5
        //   177: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   182: checkcast       Lorg/bukkit/potion/PotionEffect;
        //   185: astore          6
        //   187: aload           6
        //   189: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   192: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //   195: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   198: aload           4
        //   200: lload_2        
        //   201: lconst_0       
        //   202: lcmp           
        //   203: iflt            597
        //   206: ifnull          595
        //   209: aload           4
        //   211: lload_2        
        //   212: lconst_0       
        //   213: lcmp           
        //   214: ifle            297
        //   217: ifnull          295
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: ifeq            284
        //   230: goto            237
        //   233: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   236: athrow         
        //   237: aload_0        
        //   238: iconst_1       
        //   239: iconst_1       
        //   240: anewarray       Ljava/lang/Object;
        //   243: dup_x1         
        //   244: swap           
        //   245: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   248: iconst_0       
        //   249: swap           
        //   250: aastore        
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Du:([Ljava/lang/Object;)V
        //   254: aload_0        
        //   255: aload           6
        //   257: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   260: iconst_1       
        //   261: iadd           
        //   262: iconst_1       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x1         
        //   267: swap           
        //   268: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   271: iconst_0       
        //   272: swap           
        //   273: aastore        
        //   274: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:([Ljava/lang/Object;)V
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: aload           6
        //   286: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   289: getstatic       org/bukkit/potion/PotionEffectType.JUMP:Lorg/bukkit/potion/PotionEffectType;
        //   292: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   295: aload           4
        //   297: lload_2        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: ifle            372
        //   303: ifnull          370
        //   306: ifeq            363
        //   309: goto            316
        //   312: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   315: athrow         
        //   316: aload_0        
        //   317: iconst_1       
        //   318: iconst_1       
        //   319: anewarray       Ljava/lang/Object;
        //   322: dup_x1         
        //   323: swap           
        //   324: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   327: iconst_0       
        //   328: swap           
        //   329: aastore        
        //   330: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_D1:([Ljava/lang/Object;)V
        //   333: aload_0        
        //   334: aload           6
        //   336: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   339: iconst_1       
        //   340: iadd           
        //   341: iconst_1       
        //   342: anewarray       Ljava/lang/Object;
        //   345: dup_x1         
        //   346: swap           
        //   347: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   350: iconst_0       
        //   351: swap           
        //   352: aastore        
        //   353: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_p2:([Ljava/lang/Object;)V
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: iconst_0       
        //   364: anewarray       Ljava/lang/Object;
        //   367: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   370: aload           4
        //   372: ifnull          461
        //   375: ifeq            454
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: aload           6
        //   387: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   390: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //   393: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   396: aload           4
        //   398: lload_2        
        //   399: lconst_0       
        //   400: lcmp           
        //   401: iflt            463
        //   404: ifnull          461
        //   407: goto            414
        //   410: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   413: athrow         
        //   414: lload_2        
        //   415: lconst_0       
        //   416: lcmp           
        //   417: ifle            455
        //   420: ifeq            454
        //   423: goto            430
        //   426: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   429: athrow         
        //   430: aload_0        
        //   431: iconst_1       
        //   432: iconst_1       
        //   433: anewarray       Ljava/lang/Object;
        //   436: dup_x1         
        //   437: swap           
        //   438: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   441: iconst_0       
        //   442: swap           
        //   443: aastore        
        //   444: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DI:([Ljava/lang/Object;)V
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: iconst_0       
        //   455: anewarray       Ljava/lang/Object;
        //   458: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_C:([Ljava/lang/Object;)Z
        //   461: aload           4
        //   463: ifnull          550
        //   466: ifeq            539
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: aload           6
        //   478: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   481: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //   484: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   487: lload_2        
        //   488: lconst_0       
        //   489: lcmp           
        //   490: ifle            550
        //   493: aload           4
        //   495: ifnull          550
        //   498: goto            505
        //   501: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   504: athrow         
        //   505: ifeq            539
        //   508: goto            515
        //   511: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   514: athrow         
        //   515: aload_0        
        //   516: iconst_1       
        //   517: iconst_1       
        //   518: anewarray       Ljava/lang/Object;
        //   521: dup_x1         
        //   522: swap           
        //   523: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   526: iconst_0       
        //   527: swap           
        //   528: aastore        
        //   529: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dq:([Ljava/lang/Object;)V
        //   532: goto            539
        //   535: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   538: athrow         
        //   539: aload           6
        //   541: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   544: getstatic       org/bukkit/potion/PotionEffectType.SLOW:Lorg/bukkit/potion/PotionEffectType;
        //   547: invokevirtual   org/bukkit/potion/PotionEffectType.equals:(Ljava/lang/Object;)Z
        //   550: ifeq            577
        //   553: aload_0        
        //   554: iconst_1       
        //   555: iconst_1       
        //   556: anewarray       Ljava/lang/Object;
        //   559: dup_x1         
        //   560: swap           
        //   561: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   564: iconst_0       
        //   565: swap           
        //   566: aastore        
        //   567: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DO:([Ljava/lang/Object;)V
        //   570: goto            577
        //   573: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   576: athrow         
        //   577: aload           4
        //   579: ifnonnull       165
        //   582: iconst_0       
        //   583: anewarray       Ljava/lang/Object;
        //   586: lload_2        
        //   587: lconst_0       
        //   588: lcmp           
        //   589: iflt            182
        //   592: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   595: aload           4
        //   597: lload_2        
        //   598: lconst_0       
        //   599: lcmp           
        //   600: ifle            652
        //   603: ifnull          650
        //   606: ifeq            799
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   615: athrow         
        //   616: aload_0        
        //   617: aload_0        
        //   618: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   621: iconst_0       
        //   622: anewarray       Ljava/lang/Object;
        //   625: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   628: getstatic       org/bukkit/potion/PotionEffectType.DOLPHINS_GRACE:Lorg/bukkit/potion/PotionEffectType;
        //   631: invokeinterface org/bukkit/entity/Player.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   636: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   639: aload_0        
        //   640: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_FG:Z
        //   643: goto            650
        //   646: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   649: athrow         
        //   650: aload           4
        //   652: ifnull          768
        //   655: ifeq            700
        //   658: goto            665
        //   661: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   664: athrow         
        //   665: aload_0        
        //   666: aload_0        
        //   667: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   670: iconst_0       
        //   671: anewarray       Ljava/lang/Object;
        //   674: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   677: getstatic       org/bukkit/potion/PotionEffectType.DOLPHINS_GRACE:Lorg/bukkit/potion/PotionEffectType;
        //   680: invokeinterface org/bukkit/entity/Player.getPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Lorg/bukkit/potion/PotionEffect;
        //   685: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   688: iconst_1       
        //   689: iadd           
        //   690: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PM:I
        //   693: goto            700
        //   696: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   699: athrow         
        //   700: aload_0        
        //   701: aload_0        
        //   702: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   705: iconst_0       
        //   706: anewarray       Ljava/lang/Object;
        //   709: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   712: getstatic       org/bukkit/potion/PotionEffectType.CONDUIT_POWER:Lorg/bukkit/potion/PotionEffectType;
        //   715: invokeinterface org/bukkit/entity/Player.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   720: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PY:Z
        //   723: aload_0        
        //   724: aload_0        
        //   725: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   728: iconst_0       
        //   729: anewarray       Ljava/lang/Object;
        //   732: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   735: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //   738: invokeinterface org/bukkit/entity/Player.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   743: lload_2        
        //   744: lconst_0       
        //   745: lcmp           
        //   746: iflt            796
        //   749: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   752: aload_0        
        //   753: aload           4
        //   755: ifnull          772
        //   758: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:Z
        //   761: goto            768
        //   764: invokestatic    me/frep/vulcan/spigot/Vulcan_e5.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   767: athrow         
        //   768: ifeq            799
        //   771: aload_0        
        //   772: aload_0        
        //   773: getfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_PK:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   776: iconst_0       
        //   777: anewarray       Ljava/lang/Object;
        //   780: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   783: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //   786: invokeinterface org/bukkit/entity/Player.getPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Lorg/bukkit/potion/PotionEffect;
        //   791: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   794: iconst_1       
        //   795: iadd           
        //   796: putfield        me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:I
        //   799: return         
        //    StackMapTable: 00 37 FE 00 A5 04 07 01 7D 07 01 9C 50 07 00 04 FF 00 28 00 06 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 07 04 79 00 01 07 01 55 43 01 45 07 01 55 03 6A 07 01 55 03 4A 01 FF 00 01 00 06 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 07 04 79 00 02 01 07 01 7D 4E 07 01 55 03 6A 07 01 55 03 46 01 FF 00 01 00 06 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 07 04 79 00 02 01 07 01 7D 48 07 01 55 03 58 07 01 55 43 01 4B 07 01 55 03 53 07 01 55 03 40 01 45 01 FF 00 01 00 06 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 07 04 79 00 02 01 07 01 7D 48 07 01 55 03 58 07 01 55 43 01 45 07 01 55 03 53 07 01 55 03 4A 01 56 07 01 55 03 FA 00 04 4C 01 FF 00 01 00 05 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 00 02 01 07 01 7D 4E 07 01 55 03 5D 07 01 55 43 01 FF 00 01 00 05 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 00 02 01 07 01 7D 48 07 01 55 03 5E 07 01 55 03 F7 00 3F 07 01 55 43 01 43 07 00 02 FF 00 17 00 05 07 00 02 07 01 7C 04 07 01 7D 07 01 9C 00 02 07 00 02 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  187    220    223    227    Ljava/lang/RuntimeException;
        //  209    230    233    237    Ljava/lang/RuntimeException;
        //  227    277    280    284    Ljava/lang/RuntimeException;
        //  295    309    312    316    Ljava/lang/RuntimeException;
        //  306    356    359    363    Ljava/lang/RuntimeException;
        //  370    378    381    385    Ljava/lang/RuntimeException;
        //  375    407    410    414    Ljava/lang/RuntimeException;
        //  385    423    426    430    Ljava/lang/RuntimeException;
        //  414    447    450    454    Ljava/lang/RuntimeException;
        //  461    469    472    476    Ljava/lang/RuntimeException;
        //  466    498    501    505    Ljava/lang/RuntimeException;
        //  476    508    511    515    Ljava/lang/RuntimeException;
        //  505    532    535    539    Ljava/lang/RuntimeException;
        //  550    570    573    577    Ljava/lang/RuntimeException;
        //  595    609    612    616    Ljava/lang/RuntimeException;
        //  606    643    646    650    Ljava/lang/RuntimeException;
        //  650    658    661    665    Ljava/lang/RuntimeException;
        //  655    693    696    700    Ljava/lang/RuntimeException;
        //  700    761    764    768    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0227:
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
    
    public Vulcan_eR Vulcan_N(final Object[] array) {
        return this.Vulcan_PK;
    }
    
    public boolean Vulcan_G(final Object[] array) {
        return this.Vulcan_F6;
    }
    
    public boolean Vulcan_I(final Object[] array) {
        return this.Vulcan_L;
    }
    
    public boolean Vulcan_Y(final Object[] array) {
        return this.Vulcan_F5;
    }
    
    public boolean Vulcan_L(final Object[] array) {
        return this.Vulcan_P0;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        return this.Vulcan_P9;
    }
    
    public boolean Vulcan_Z(final Object[] array) {
        return this.Vulcan_PD;
    }
    
    public boolean Vulcan_O(final Object[] array) {
        return this.Vulcan_Fq;
    }
    
    public boolean Vulcan_o(final Object[] array) {
        return this.Vulcan_PN;
    }
    
    public boolean Vulcan_e(final Object[] array) {
        return this.Vulcan_FI;
    }
    
    public boolean Vulcan_U(final Object[] array) {
        return this.Vulcan_Pz;
    }
    
    public boolean Vulcan_y(final Object[] array) {
        return this.Vulcan_u;
    }
    
    public boolean Vulcan_t(final Object[] array) {
        return this.Vulcan_c;
    }
    
    public boolean Vulcan_N(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public boolean Vulcan_W(final Object[] array) {
        return this.Vulcan_FG;
    }
    
    public boolean Vulcan_r(final Object[] array) {
        return this.Vulcan_j;
    }
    
    public boolean Vulcan_k(final Object[] array) {
        return this.Vulcan_PY;
    }
    
    public boolean Vulcan_E(final Object[] array) {
        return this.Vulcan_Pq;
    }
    
    public boolean Vulcan_A(final Object[] array) {
        return this.Vulcan_Ps;
    }
    
    public boolean Vulcan_f(final Object[] array) {
        return this.Vulcan_Pm;
    }
    
    public boolean Vulcan_d(final Object[] array) {
        return this.Vulcan_J;
    }
    
    public boolean Vulcan_w(final Object[] array) {
        return this.Vulcan_F2;
    }
    
    public boolean Vulcan_p(final Object[] array) {
        return this.Vulcan_Pt;
    }
    
    public boolean Vulcan_g(final Object[] array) {
        return this.Vulcan_Pi;
    }
    
    public boolean Vulcan_i(final Object[] array) {
        return this.Vulcan_PB;
    }
    
    public boolean Vulcan_S(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public boolean Vulcan_b(final Object[] array) {
        return this.Vulcan_Pb;
    }
    
    public boolean Vulcan_C(final Object[] array) {
        return this.Vulcan_P_;
    }
    
    public boolean Vulcan_F(final Object[] array) {
        return this.Vulcan_FO;
    }
    
    public boolean Vulcan_v(final Object[] array) {
        return this.Vulcan_Y;
    }
    
    public boolean Vulcan_c(final Object[] array) {
        return this.Vulcan_Pa;
    }
    
    public boolean Vulcan_X(final Object[] array) {
        return this.Vulcan_Po;
    }
    
    public boolean Vulcan_z(final Object[] array) {
        return this.Vulcan_b;
    }
    
    public double Vulcan_B(final Object[] array) {
        return this.Vulcan_i;
    }
    
    public boolean Vulcan_K(final Object[] array) {
        return this.Vulcan_PI;
    }
    
    public int Vulcan_W(final Object[] array) {
        return this.Vulcan_Ft;
    }
    
    public int Vulcan_tD(final Object[] array) {
        return this.Vulcan_Pp;
    }
    
    public int Vulcan__(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public int Vulcan_d(final Object[] array) {
        return this.Vulcan_Fz;
    }
    
    public int Vulcan_tn(final Object[] array) {
        return this.Vulcan_R;
    }
    
    public int Vulcan_q(final Object[] array) {
        return this.Vulcan_FH;
    }
    
    public int Vulcan_J(final Object[] array) {
        return this.Vulcan_PQ;
    }
    
    public int Vulcan_i(final Object[] array) {
        return this.Vulcan_z;
    }
    
    public int Vulcan_v(final Object[] array) {
        return this.Vulcan_PF;
    }
    
    public int Vulcan_t(final Object[] array) {
        return this.Vulcan_P4;
    }
    
    public int Vulcan_H(final Object[] array) {
        return this.Vulcan_t;
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_F0;
    }
    
    public int Vulcan_t5(final Object[] array) {
        return this.Vulcan_PS;
    }
    
    public int Vulcan_b(final Object[] array) {
        return this.Vulcan_P8;
    }
    
    public int Vulcan_I(final Object[] array) {
        return this.Vulcan_S;
    }
    
    public int Vulcan_tC(final Object[] array) {
        return this.Vulcan_Fi;
    }
    
    public int Vulcan_G(final Object[] array) {
        return this.Vulcan_FV;
    }
    
    public int Vulcan_tI(final Object[] array) {
        return this.Vulcan_FC;
    }
    
    public int Vulcan_td(final Object[] array) {
        return this.Vulcan_PO;
    }
    
    public int Vulcan_x(final Object[] array) {
        return this.Vulcan_q;
    }
    
    public int Vulcan_tG(final Object[] array) {
        return this.Vulcan_Py;
    }
    
    public int Vulcan_f(final Object[] array) {
        return this.Vulcan_P7;
    }
    
    public int Vulcan_S(final Object[] array) {
        return this.Vulcan_r;
    }
    
    public int Vulcan_P(final Object[] array) {
        return this.Vulcan_I;
    }
    
    public int Vulcan_tX(final Object[] array) {
        return this.Vulcan_Pg;
    }
    
    public int Vulcan_R(final Object[] array) {
        return this.Vulcan_l;
    }
    
    public int Vulcan_tU(final Object[] array) {
        return this.Vulcan_s;
    }
    
    public int Vulcan_t6(final Object[] array) {
        return this.Vulcan_h;
    }
    
    public int Vulcan_k(final Object[] array) {
        return this.Vulcan_G;
    }
    
    public int Vulcan_K(final Object[] array) {
        return this.Vulcan_Pc;
    }
    
    public int Vulcan_t4(final Object[] array) {
        return this.Vulcan_F9;
    }
    
    public int Vulcan_tl(final Object[] array) {
        return this.Vulcan_F7;
    }
    
    public int Vulcan_t8(final Object[] array) {
        return this.Vulcan_k;
    }
    
    public int Vulcan_u(final Object[] array) {
        return this.Vulcan_Pl;
    }
    
    public int Vulcan_tZ(final Object[] array) {
        return this.Vulcan_PV;
    }
    
    public int Vulcan_tT(final Object[] array) {
        return this.Vulcan_PE;
    }
    
    public int Vulcan_g(final Object[] array) {
        return this.Vulcan_Fp;
    }
    
    public int Vulcan_s(final Object[] array) {
        return this.Vulcan_y;
    }
    
    public int Vulcan_j(final Object[] array) {
        return this.Vulcan_m;
    }
    
    public int Vulcan_e(final Object[] array) {
        return this.Vulcan_FX;
    }
    
    public int Vulcan_tq(final Object[] array) {
        return this.Vulcan_Fx;
    }
    
    public int Vulcan_U(final Object[] array) {
        return this.Vulcan_Pj;
    }
    
    public int Vulcan_ty(final Object[] array) {
        return this.Vulcan__;
    }
    
    public int Vulcan_c(final Object[] array) {
        return this.Vulcan_PP;
    }
    
    public int Vulcan_Z(final Object[] array) {
        return this.Vulcan_Fn;
    }
    
    public int Vulcan_X(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public int Vulcan_ti(final Object[] array) {
        return this.Vulcan_w;
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.Vulcan_v;
    }
    
    public int Vulcan_tb(final Object[] array) {
        return this.Vulcan_Ff;
    }
    
    public int Vulcan_D(final Object[] array) {
        return this.Vulcan_FZ;
    }
    
    public int Vulcan_tz(final Object[] array) {
        return this.Vulcan_Fs;
    }
    
    public int Vulcan_E(final Object[] array) {
        return this.Vulcan_FM;
    }
    
    public int Vulcan_C(final Object[] array) {
        return this.Vulcan_PC;
    }
    
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan_Pf;
    }
    
    public int Vulcan_tV(final Object[] array) {
        return this.Vulcan_X;
    }
    
    public int Vulcan_Q(final Object[] array) {
        return this.Vulcan_E;
    }
    
    public int Vulcan_a(final Object[] array) {
        return this.Vulcan_PM;
    }
    
    public int Vulcan_L(final Object[] array) {
        return this.Vulcan_Fm;
    }
    
    public int Vulcan_tH(final Object[] array) {
        return this.Vulcan_Pu;
    }
    
    public int Vulcan_tB(final Object[] array) {
        return this.Vulcan_Pe;
    }
    
    public int Vulcan_t0(final Object[] array) {
        return this.Vulcan_M;
    }
    
    public int Vulcan_tR(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public int Vulcan_F(final Object[] array) {
        return this.Vulcan_g;
    }
    
    public int Vulcan_tx(final Object[] array) {
        return this.Vulcan_Q;
    }
    
    public int Vulcan_h(final Object[] array) {
        return this.Vulcan_FT;
    }
    
    public int Vulcan_T(final Object[] array) {
        return this.Vulcan_PH;
    }
    
    public int Vulcan_tM(final Object[] array) {
        return this.Vulcan_Pn;
    }
    
    public int Vulcan_A(final Object[] array) {
        return this.Vulcan_PA;
    }
    
    public int Vulcan_Y(final Object[] array) {
        return this.Vulcan_P2;
    }
    
    public int Vulcan_p(final Object[] array) {
        return this.Vulcan_W;
    }
    
    public int Vulcan_ta(final Object[] array) {
        return this.Vulcan_FQ;
    }
    
    public int Vulcan_t_(final Object[] array) {
        return this.Vulcan_F8;
    }
    
    public int Vulcan_l(final Object[] array) {
        return this.Vulcan_Fk;
    }
    
    public int Vulcan_r(final Object[] array) {
        return this.Vulcan_O;
    }
    
    public int Vulcan_B(final Object[] array) {
        return this.Vulcan_PL;
    }
    
    public int Vulcan_te(final Object[] array) {
        return this.Vulcan_f;
    }
    
    public int Vulcan_n(final Object[] array) {
        return this.Vulcan_Pd;
    }
    
    public int Vulcan_z(final Object[] array) {
        return this.Vulcan_D;
    }
    
    public int Vulcan_V(final Object[] array) {
        return this.Vulcan_P3;
    }
    
    public int Vulcan_y(final Object[] array) {
        return this.Vulcan_PR;
    }
    
    public int Vulcan_M(final Object[] array) {
        return this.Vulcan_Fc;
    }
    
    public double Vulcan_I(final Object[] array) {
        return this.Vulcan_PJ;
    }
    
    public double Vulcan_o(final Object[] array) {
        return this.Vulcan_Fg;
    }
    
    public double Vulcan_q(final Object[] array) {
        return this.Vulcan_Z;
    }
    
    public double Vulcan_z(final Object[] array) {
        return this.Vulcan_F3;
    }
    
    public double Vulcan_E(final Object[] array) {
        return this.Vulcan_V;
    }
    
    public double Vulcan_r(final Object[] array) {
        return this.Vulcan_Px;
    }
    
    public double Vulcan_d(final Object[] array) {
        return this.Vulcan_Pw;
    }
    
    public double Vulcan_P(final Object[] array) {
        return this.Vulcan_o;
    }
    
    public double Vulcan_e(final Object[] array) {
        return this.Vulcan_C;
    }
    
    public double Vulcan_M(final Object[] array) {
        return this.Vulcan_P1;
    }
    
    public double Vulcan_A(final Object[] array) {
        return this.Vulcan_PW;
    }
    
    public double Vulcan_h(final Object[] array) {
        return this.Vulcan_Fv;
    }
    
    public double Vulcan_t(final Object[] array) {
        return this.Vulcan_PG;
    }
    
    public double Vulcan_a(final Object[] array) {
        return this.Vulcan_FN;
    }
    
    public double Vulcan_N(final Object[] array) {
        return this.Vulcan_PX;
    }
    
    public double Vulcan_b(final Object[] array) {
        return this.Vulcan_Pk;
    }
    
    public double Vulcan_i(final Object[] array) {
        return this.Vulcan_FS;
    }
    
    public long Vulcan_b(final Object[] array) {
        return this.Vulcan_FA;
    }
    
    public long Vulcan_U(final Object[] array) {
        return this.Vulcan_Fh;
    }
    
    public long Vulcan_s(final Object[] array) {
        return this.Vulcan_Fu;
    }
    
    public GameMode Vulcan_L(final Object[] array) {
        return this.Vulcan_x;
    }
    
    public short Vulcan_b(final Object[] array) {
        return this.Vulcan_Fr;
    }
    
    public short Vulcan_J(final Object[] array) {
        return this.Vulcan_n;
    }
    
    public short Vulcan_W(final Object[] array) {
        return this.Vulcan_Ph;
    }
    
    public short Vulcan_M(final Object[] array) {
        return this.Vulcan_H;
    }
    
    public short Vulcan_u(final Object[] array) {
        return this.Vulcan_B;
    }
    
    public short Vulcan_w(final Object[] array) {
        return this.Vulcan_Pv;
    }
    
    public short Vulcan_A(final Object[] array) {
        return this.Vulcan_Pr;
    }
    
    public short Vulcan_e(final Object[] array) {
        return this.Vulcan_N;
    }
    
    public Map Vulcan_b(final Object[] array) {
        return this.Vulcan_Fe;
    }
    
    public Map Vulcan_a(final Object[] array) {
        return this.Vulcan_Fj;
    }
    
    public Map Vulcan_E(final Object[] array) {
        return this.Vulcan_FL;
    }
    
    public Map Vulcan_A(final Object[] array) {
        return this.Vulcan_P6;
    }
    
    public ItemStack Vulcan_C(final Object[] array) {
        return this.Vulcan_P5;
    }
    
    public ItemStack Vulcan_e(final Object[] array) {
        return this.Vulcan_PZ;
    }
    
    public ItemStack Vulcan_J(final Object[] array) {
        return this.Vulcan_PU;
    }
    
    public ItemStack Vulcan_y(final Object[] array) {
        return this.Vulcan_T;
    }
    
    public ItemStack Vulcan_I(final Object[] array) {
        return this.Vulcan_K;
    }
    
    public ItemStack Vulcan_K(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public Vulcan_sR Vulcan_G(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public String Vulcan_l(final Object[] array) {
        Objects.requireNonNull(this);
        return Vulcan_e5.b[7];
    }
    
    public String Vulcan_B(final Object[] array) {
        Objects.requireNonNull(this);
        return Vulcan_e5.b[2];
    }
    
    public UUID Vulcan_v(final Object[] array) {
        return this.Vulcan_P;
    }
    
    public void Vulcan_DZ(final Object[] array) {
        this.Vulcan_F6 = (boolean)array[0];
    }
    
    public void Vulcan_De(final Object[] array) {
        this.Vulcan_L = (boolean)array[0];
    }
    
    public void Vulcan_Dk(final Object[] array) {
        this.Vulcan_F5 = (boolean)array[0];
    }
    
    public void Vulcan_DN(final Object[] array) {
        this.Vulcan_P0 = (boolean)array[0];
    }
    
    public void Vulcan_DB(final Object[] array) {
        this.Vulcan_P9 = (boolean)array[0];
    }
    
    public void Vulcan_Dw(final Object[] array) {
        this.Vulcan_PD = (boolean)array[0];
    }
    
    public void Vulcan_DX(final Object[] array) {
        this.Vulcan_Fq = (boolean)array[0];
    }
    
    public void Vulcan_DT(final Object[] array) {
        this.Vulcan_PN = (boolean)array[0];
    }
    
    public void Vulcan_a(final Object[] array) {
        this.Vulcan_FI = (boolean)array[0];
    }
    
    public void Vulcan_Dv(final Object[] array) {
        this.Vulcan_Pz = (boolean)array[0];
    }
    
    public void Vulcan_z(final Object[] array) {
        this.Vulcan_u = (boolean)array[0];
    }
    
    public void Vulcan_Dn(final Object[] array) {
        this.Vulcan_c = (boolean)array[0];
    }
    
    public void Vulcan_D7(final Object[] array) {
        this.Vulcan_A = (boolean)array[0];
    }
    
    public void Vulcan_D4(final Object[] array) {
        this.Vulcan_FG = (boolean)array[0];
    }
    
    public void Vulcan_DV(final Object[] array) {
        this.Vulcan_j = (boolean)array[0];
    }
    
    public void Vulcan_DW(final Object[] array) {
        this.Vulcan_PY = (boolean)array[0];
    }
    
    public void Vulcan_Da(final Object[] array) {
        this.Vulcan_Pq = (boolean)array[0];
    }
    
    public void Vulcan_DO(final Object[] array) {
        this.Vulcan_Ps = (boolean)array[0];
    }
    
    public void Vulcan_D8(final Object[] array) {
        this.Vulcan_Pm = (boolean)array[0];
    }
    
    public void Vulcan_DE(final Object[] array) {
        this.Vulcan_J = (boolean)array[0];
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_F2 = (boolean)array[0];
    }
    
    public void Vulcan_Db(final Object[] array) {
        this.Vulcan_Pt = (boolean)array[0];
    }
    
    public void Vulcan_Dm(final Object[] array) {
        this.Vulcan_Pi = (boolean)array[0];
    }
    
    public void Vulcan_t(final Object[] array) {
        this.Vulcan_PB = (boolean)array[0];
    }
    
    public void Vulcan_D_(final Object[] array) {
        this.Vulcan_d = (boolean)array[0];
    }
    
    public void Vulcan_DK(final Object[] array) {
        this.Vulcan_Pb = (boolean)array[0];
    }
    
    public void Vulcan_Ds(final Object[] array) {
        this.Vulcan_P_ = (boolean)array[0];
    }
    
    public void Vulcan_h(final Object[] array) {
        this.Vulcan_FO = (boolean)array[0];
    }
    
    public void Vulcan_Du(final Object[] array) {
        this.Vulcan_Y = (boolean)array[0];
    }
    
    public void Vulcan_D1(final Object[] array) {
        this.Vulcan_Pa = (boolean)array[0];
    }
    
    public void Vulcan_Dq(final Object[] array) {
        this.Vulcan_Po = (boolean)array[0];
    }
    
    public void Vulcan_DI(final Object[] array) {
        this.Vulcan_b = (boolean)array[0];
    }
    
    public void Vulcan_X(final Object[] array) {
        this.Vulcan_i = (double)array[0];
    }
    
    public void Vulcan_p7(final Object[] array) {
        this.Vulcan_Ft = (int)array[0];
    }
    
    public void Vulcan_m(final Object[] array) {
        this.Vulcan_Pp = (int)array[0];
    }
    
    public void Vulcan_pE(final Object[] array) {
        this.Vulcan_U = (int)array[0];
    }
    
    public void Vulcan_pa(final Object[] array) {
        this.Vulcan_Fz = (int)array[0];
    }
    
    public void Vulcan_pZ(final Object[] array) {
        this.Vulcan_R = (int)array[0];
    }
    
    public void Vulcan_pu(final Object[] array) {
        this.Vulcan_FH = (int)array[0];
    }
    
    public void Vulcan_Q(final Object[] array) {
        this.Vulcan_PQ = (int)array[0];
    }
    
    public void Vulcan_pP(final Object[] array) {
        this.Vulcan_z = (int)array[0];
    }
    
    public void Vulcan_pf(final Object[] array) {
        this.Vulcan_PF = (int)array[0];
    }
    
    public void Vulcan_pq(final Object[] array) {
        this.Vulcan_P4 = (int)array[0];
    }
    
    public void Vulcan_pr(final Object[] array) {
        this.Vulcan_t = (int)array[0];
    }
    
    public void Vulcan_pg(final Object[] array) {
        this.Vulcan_F0 = (int)array[0];
    }
    
    public void Vulcan_pW(final Object[] array) {
        this.Vulcan_PS = (int)array[0];
    }
    
    public void Vulcan_pD(final Object[] array) {
        this.Vulcan_P8 = (int)array[0];
    }
    
    public void Vulcan_p1(final Object[] array) {
        this.Vulcan_S = (int)array[0];
    }
    
    public void Vulcan_R(final Object[] array) {
        this.Vulcan_Fi = (int)array[0];
    }
    
    public void Vulcan_w(final Object[] array) {
        this.Vulcan_FV = (int)array[0];
    }
    
    public void Vulcan_c(final Object[] array) {
        this.Vulcan_FC = (int)array[0];
    }
    
    public void Vulcan_pv(final Object[] array) {
        this.Vulcan_PO = (int)array[0];
    }
    
    public void Vulcan_n(final Object[] array) {
        this.Vulcan_q = (int)array[0];
    }
    
    public void Vulcan_f(final Object[] array) {
        this.Vulcan_Py = (int)array[0];
    }
    
    public void Vulcan_pn(final Object[] array) {
        this.Vulcan_P7 = (int)array[0];
    }
    
    public void Vulcan_pT(final Object[] array) {
        this.Vulcan_r = (int)array[0];
    }
    
    public void Vulcan_pi(final Object[] array) {
        this.Vulcan_I = (int)array[0];
    }
    
    public void Vulcan_ps(final Object[] array) {
        this.Vulcan_Pg = (int)array[0];
    }
    
    public void Vulcan_py(final Object[] array) {
        this.Vulcan_l = (int)array[0];
    }
    
    public void Vulcan_B(final Object[] array) {
        this.Vulcan_s = (int)array[0];
    }
    
    public void Vulcan_Y(final Object[] array) {
        this.Vulcan_h = (int)array[0];
    }
    
    public void Vulcan_kM(final Object[] array) {
        this.Vulcan_G = (int)array[0];
    }
    
    public void Vulcan_pb(final Object[] array) {
        this.Vulcan_Pc = (int)array[0];
    }
    
    public void Vulcan_p4(final Object[] array) {
        this.Vulcan_F9 = (int)array[0];
    }
    
    public void Vulcan_pk(final Object[] array) {
        this.Vulcan_F7 = (int)array[0];
    }
    
    public void Vulcan_pA(final Object[] array) {
        this.Vulcan_k = (int)array[0];
    }
    
    public void Vulcan_pz(final Object[] array) {
        this.Vulcan_Pl = (int)array[0];
    }
    
    public void Vulcan_pJ(final Object[] array) {
        this.Vulcan_PV = (int)array[0];
    }
    
    public void Vulcan_p5(final Object[] array) {
        this.Vulcan_PE = (int)array[0];
    }
    
    public void Vulcan_pN(final Object[] array) {
        this.Vulcan_Fp = (int)array[0];
    }
    
    public void Vulcan_pI(final Object[] array) {
        this.Vulcan_y = (int)array[0];
    }
    
    public void Vulcan_pS(final Object[] array) {
        this.Vulcan_m = (int)array[0];
    }
    
    public void Vulcan_p6(final Object[] array) {
        this.Vulcan_FX = (int)array[0];
    }
    
    public void Vulcan_U(final Object[] array) {
        this.Vulcan_Fx = (int)array[0];
    }
    
    public void Vulcan_pM(final Object[] array) {
        this.Vulcan_Pj = (int)array[0];
    }
    
    public void Vulcan_pL(final Object[] array) {
        this.Vulcan__ = (int)array[0];
    }
    
    public void Vulcan_pQ(final Object[] array) {
        this.Vulcan_PP = (int)array[0];
    }
    
    public void Vulcan_r(final Object[] array) {
        this.Vulcan_Fn = (int)array[0];
    }
    
    public void Vulcan_p3(final Object[] array) {
        this.Vulcan_a = (int)array[0];
    }
    
    public void Vulcan_po(final Object[] array) {
        this.Vulcan_w = (int)array[0];
    }
    
    public void Vulcan_p8(final Object[] array) {
        this.Vulcan_v = (int)array[0];
    }
    
    public void Vulcan_ph(final Object[] array) {
        this.Vulcan_Ff = (int)array[0];
    }
    
    public void Vulcan_pl(final Object[] array) {
        this.Vulcan_FZ = (int)array[0];
    }
    
    public void Vulcan_pB(final Object[] array) {
        this.Vulcan_Fs = (int)array[0];
    }
    
    public void Vulcan_H(final Object[] array) {
        this.Vulcan_FM = (int)array[0];
    }
    
    public void Vulcan_y(final Object[] array) {
        this.Vulcan_PC = (int)array[0];
    }
    
    public void Vulcan_K(final Object[] array) {
        this.Vulcan_Pf = (int)array[0];
    }
    
    public void Vulcan_l(final Object[] array) {
        this.Vulcan_X = (int)array[0];
    }
    
    public void Vulcan_px(final Object[] array) {
        this.Vulcan_E = (int)array[0];
    }
    
    public void Vulcan_v(final Object[] array) {
        this.Vulcan_PM = (int)array[0];
    }
    
    public void Vulcan_pR(final Object[] array) {
        this.Vulcan_Fm = (int)array[0];
    }
    
    public void Vulcan_pw(final Object[] array) {
        this.Vulcan_Pu = (int)array[0];
    }
    
    public void Vulcan_pt(final Object[] array) {
        this.Vulcan_Pe = (int)array[0];
    }
    
    public void Vulcan_p9(final Object[] array) {
        this.Vulcan_M = (int)array[0];
    }
    
    public void Vulcan_pK(final Object[] array) {
        this.Vulcan_p = (int)array[0];
    }
    
    public void Vulcan_pY(final Object[] array) {
        this.Vulcan_g = (int)array[0];
    }
    
    public void Vulcan_p_(final Object[] array) {
        this.Vulcan_Q = (int)array[0];
    }
    
    public void Vulcan_pc(final Object[] array) {
        this.Vulcan_FT = (int)array[0];
    }
    
    public void Vulcan_pH(final Object[] array) {
        this.Vulcan_PH = (int)array[0];
    }
    
    public void Vulcan_pO(final Object[] array) {
        this.Vulcan_Pn = (int)array[0];
    }
    
    public void Vulcan_e(final Object[] array) {
        this.Vulcan_PA = (int)array[0];
    }
    
    public void Vulcan_pm(final Object[] array) {
        this.Vulcan_P2 = (int)array[0];
    }
    
    public void Vulcan_pC(final Object[] array) {
        this.Vulcan_W = (int)array[0];
    }
    
    public void Vulcan_pG(final Object[] array) {
        this.Vulcan_FQ = (int)array[0];
    }
    
    public void Vulcan_A(final Object[] array) {
        this.Vulcan_F8 = (int)array[0];
    }
    
    public void Vulcan_pj(final Object[] array) {
        this.Vulcan_Fk = (int)array[0];
    }
    
    public void Vulcan_q(final Object[] array) {
        this.Vulcan_O = (int)array[0];
    }
    
    public void Vulcan_p(final Object[] array) {
        this.Vulcan_PL = (int)array[0];
    }
    
    public void Vulcan_pe(final Object[] array) {
        this.Vulcan_f = (int)array[0];
    }
    
    public void Vulcan_p0(final Object[] array) {
        this.Vulcan_Pd = (int)array[0];
    }
    
    public void Vulcan_pF(final Object[] array) {
        this.Vulcan_D = (int)array[0];
    }
    
    public void Vulcan_pd(final Object[] array) {
        this.Vulcan_P3 = (int)array[0];
    }
    
    public void Vulcan_k(final Object[] array) {
        this.Vulcan_PR = (int)array[0];
    }
    
    public void Vulcan_p2(final Object[] array) {
        this.Vulcan_Fc = (int)array[0];
    }
    
    public void Vulcan_Lv(final Object[] array) {
        this.Vulcan_PJ = (double)array[0];
    }
    
    public void Vulcan_LL(final Object[] array) {
        this.Vulcan_Fg = (double)array[0];
    }
    
    public void Vulcan_L8(final Object[] array) {
        this.Vulcan_Z = (double)array[0];
    }
    
    public void Vulcan_O(final Object[] array) {
        this.Vulcan_F3 = (double)array[0];
    }
    
    public void Vulcan_Ly(final Object[] array) {
        this.Vulcan_V = (double)array[0];
    }
    
    public void Vulcan_Lk(final Object[] array) {
        this.Vulcan_Px = (double)array[0];
    }
    
    public void Vulcan_s(final Object[] array) {
        this.Vulcan_Pw = (double)array[0];
    }
    
    public void Vulcan_Ld(final Object[] array) {
        this.Vulcan_o = (double)array[0];
    }
    
    public void Vulcan_LW(final Object[] array) {
        this.Vulcan_C = (double)array[0];
    }
    
    public void Vulcan_LH(final Object[] array) {
        this.Vulcan_P1 = (double)array[0];
    }
    
    public void Vulcan_Li(final Object[] array) {
        this.Vulcan_PW = (double)array[0];
    }
    
    public void Vulcan_L(final Object[] array) {
        this.Vulcan_Fv = (double)array[0];
    }
    
    public void Vulcan_J(final Object[] array) {
        this.Vulcan_PG = (double)array[0];
    }
    
    public void Vulcan_W(final Object[] array) {
        this.Vulcan_FN = (double)array[0];
    }
    
    public void Vulcan_S(final Object[] array) {
        this.Vulcan_PX = (double)array[0];
    }
    
    public void Vulcan_Z(final Object[] array) {
        this.Vulcan_Pk = (double)array[0];
    }
    
    public void Vulcan_Lj(final Object[] array) {
        this.Vulcan_FS = (double)array[0];
    }
    
    public void Vulcan_PX(final Object[] array) {
        this.Vulcan_FA = (long)array[0];
    }
    
    public void Vulcan_P(final Object[] array) {
        this.Vulcan_Fh = (long)array[0];
    }
    
    public void Vulcan_PK(final Object[] array) {
        this.Vulcan_Fu = (long)array[0];
    }
    
    public void Vulcan_IB(final Object[] array) {
        this.Vulcan_x = (GameMode)array[0];
    }
    
    public void Vulcan_u(final Object[] array) {
        this.Vulcan_Fr = (short)(int)array[0];
    }
    
    public void Vulcan_is(final Object[] array) {
        this.Vulcan_n = (short)(int)array[0];
    }
    
    public void Vulcan_G(final Object[] array) {
        this.Vulcan_Ph = (short)(int)array[0];
    }
    
    public void Vulcan_ir(final Object[] array) {
        this.Vulcan_H = (short)(int)array[0];
    }
    
    public void Vulcan_i(final Object[] array) {
        this.Vulcan_B = (short)(int)array[0];
    }
    
    public void Vulcan_iF(final Object[] array) {
        this.Vulcan_Pv = (short)(int)array[0];
    }
    
    public void Vulcan_i9(final Object[] array) {
        this.Vulcan_Pr = (short)(int)array[0];
    }
    
    public void Vulcan_iY(final Object[] array) {
        this.Vulcan_N = (short)(int)array[0];
    }
    
    public void Vulcan_G8(final Object[] array) {
        this.Vulcan_P5 = (ItemStack)array[0];
    }
    
    public void Vulcan_Gy(final Object[] array) {
        this.Vulcan_PZ = (ItemStack)array[0];
    }
    
    public void Vulcan_o(final Object[] array) {
        this.Vulcan_PU = (ItemStack)array[0];
    }
    
    public void Vulcan_Gf(final Object[] array) {
        this.Vulcan_T = (ItemStack)array[0];
    }
    
    public void Vulcan_E(final Object[] array) {
        this.Vulcan_K = (ItemStack)array[0];
    }
    
    public void Vulcan_G5(final Object[] array) {
        this.Vulcan_e = (ItemStack)array[0];
    }
    
    public void Vulcan_I(final Object[] array) {
        this.Vulcan_PI = (boolean)array[0];
    }
    
    private boolean lambda$handleUpdateAttributes$0(final AttributeModifierWrapper attributeModifierWrapper) {
        return attributeModifierWrapper.Vulcan_W(new Object[0]).equals(this.Vulcan_P);
    }
    
    public static void Vulcan_a(final int vulcan_FW) {
        Vulcan_e5.Vulcan_FW = vulcan_FW;
    }
    
    public static int Vulcan_o() {
        return Vulcan_e5.Vulcan_FW;
    }
    
    public static int Vulcan_w() {
        final int vulcan_o = Vulcan_o();
        try {
            if (vulcan_o == 0) {
                return 107;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(5482339009560106866L, 4581503261571132863L, MethodHandles.lookup().lookupClass()).a(244192781176231L);
        final int n = 79;
        final long n2 = Vulcan_e5.a ^ 0x56B019E43A71L;
        Vulcan_a(n);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n2 >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n2 << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[8];
        int n3 = 0;
        String s;
        int n4 = (s = "\u0089r<\u00ec\u00f0N\u0019\u009ah\u001b\u00fcuz\u00fd;\u0091S\u0096\u00f9\u00c6¯~`\u009c(Y\u0091\u00c4TC\u0018\u0094T\u00da\u0095\u00fe\u008a¹\u00d5\u00d9\u00cc;\u0087\u000e\u009d\u00c0\u0083t\u008c\"B(\u00d5\u00d1i\u008ew¨\u00e0¿·*2½\u00ee(Y\u0091\u00c4TC\u0018\u0094T\u00da\u0095\u00fe\u008a¹\u00d5\u00d9\u00cc;\u0087\u000e\u009d\u00c0\u0083t\u008c\"B(\u00d5\u00d1i\u008ew¨\u00e0¿·*2½\u00ee(\u0081²¹\u00e5\u0081\u00d0LP\u00dc\u0095\u0005\u0017[\u00df\u00c4\u001c\u00ad\u00f5\u00948\u00e41±us¼\u0000\u0087%\u00cc\u000e£@©\u0014H`A\u00fdN\bo\u0010\u00e6\u0089\u009a©¿Z\u0010´c\u0085\u0013\u00d3~\u00e0¹£!\u0083\u00db¬~)\u00f9").length();
        int n5 = 24;
        int n6 = -1;
    Label_0148:
        while (true) {
            while (true) {
                ++n6;
                final String s2 = s;
                final int beginIndex = n6;
                String s3 = s2.substring(beginIndex, beginIndex + n5);
                int n7 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n7) {
                        default: {
                            b2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                continue Label_0148;
                            }
                            n4 = (s = "´c\u0085\u0013\u00d3~\u00e0¹£!\u0083\u00db¬~)\u00f9\u0018\u0089r<\u00ec\u00f0N\u0019\u009ah\u001b\u00fcuz\u00fd;\u0091S\u0096\u00f9\u00c6¯~`\u009c").length();
                            n5 = 16;
                            n6 = -1;
                            break;
                        }
                        case 0: {
                            b2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                break;
                            }
                            break Label_0148;
                        }
                    }
                    ++n6;
                    final String s4 = s;
                    final int beginIndex2 = n6;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n5);
                    n7 = 0;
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
