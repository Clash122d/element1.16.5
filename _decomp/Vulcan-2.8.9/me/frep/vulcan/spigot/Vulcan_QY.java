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
import io.github.repooper.packetevents.packetwrappers.play.in.pong.WrappedPacketInPong;
import io.github.repooper.packetevents.packetwrappers.play.in.transaction.WrappedPacketInTransaction;
import java.util.HashMap;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Map;

public class Vulcan_QY
{
    private final Vulcan_eR Vulcan_B;
    private int Vulcan_e;
    private int Vulcan_t;
    private int Vulcan_A;
    private short Vulcan_x;
    private final Map Vulcan_H;
    private final Map Vulcan_I;
    private long Vulcan_w;
    private long Vulcan_M;
    private long Vulcan_v;
    private long Vulcan_d;
    private long Vulcan_y;
    private long Vulcan_a;
    private boolean Vulcan_q;
    private double Vulcan_g;
    private double Vulcan_F;
    private boolean Vulcan_k;
    private boolean Vulcan_N;
    private int Vulcan_f;
    private boolean Vulcan_S;
    private static AbstractCheck[] Vulcan_o;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_QY(final Vulcan_eR vulcan_B) {
        this.Vulcan_t = -23768;
        this.Vulcan_A = 0;
        this.Vulcan_x = -23768;
        this.Vulcan_H = new HashMap();
        this.Vulcan_I = new HashMap();
        this.Vulcan_v = System.currentTimeMillis();
        this.Vulcan_y = System.currentTimeMillis();
        this.Vulcan_a = System.currentTimeMillis();
        this.Vulcan_B = vulcan_B;
    }
    
    public void Vulcan_s(final Object[] array) {
        final long n2;
        final long n = n2 = (Vulcan_QY.a ^ (long)array[0]);
        final long l = n2 ^ 0x631DAB1D1BF5L;
        final long i = n2 ^ 0x20A92BB97ED2L;
        final long n3 = n2 ^ 0x27FB692E679EL;
        final int j = (int)(n3 >>> 32);
        final int n4 = (int)(n3 << 32 >>> 56);
        final int k = (int)(n3 << 40 >>> 40);
        final long m = n2 ^ 0x1BEEFBBC89F8L;
        final long l2 = n2 ^ 0x5364B3511853L;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        final long currentTimeMillis = System.currentTimeMillis();
        final String[] array2 = vulcan_D;
        Vulcan_QY vulcan_QY = null;
        Object[] array4 = null;
        Label_0313: {
            Label_0298: {
                Label_0159: {
                    Label_0131: {
                        long vulcan_q = 0L;
                        Label_0130: {
                            Label_0127: {
                                try {
                                    this.Vulcan_M = currentTimeMillis - this.Vulcan_w;
                                    vulcan_q = lcmp(this.Vulcan_M, 3L);
                                    if (array2 == null) {
                                        break Label_0127;
                                    }
                                    if (vulcan_q > 0) {
                                        break Label_0130;
                                    }
                                }
                                catch (final RuntimeException ex) {
                                    throw a(ex);
                                }
                            }
                            break Label_0131;
                        }
                        try {
                            this.Vulcan_q = (vulcan_q != 0L);
                            vulcan_QY = this;
                            final String[] array3 = (String[])(array4 = array2);
                            if (n <= 0L) {
                                break Label_0313;
                            }
                            if (array3 == null) {
                                break Label_0298;
                            }
                            final boolean b = this.Vulcan_q;
                            if (b) {
                                break Label_0159;
                            }
                            break Label_0159;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        final boolean b = this.Vulcan_q;
                        if (b) {
                            this.Vulcan_a = System.currentTimeMillis();
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                this.Vulcan_e = Vulcan_eS.Vulcan_L(new Object[] { j, (int)(byte)n4, k, this.Vulcan_B.Vulcan_h(new Object[0]) });
                this.Vulcan_w = currentTimeMillis;
                this.Vulcan_i(new Object[] { l });
                this.Vulcan_e(new Object[] { i });
                this.Vulcan_Y(new Object[] { m });
                vulcan_QY = this;
            }
            array4 = new Object[] { l2 };
        }
        vulcan_QY.Vulcan_Q(array4);
    }
    
    public void Vulcan_H(final Object[] array) {
        this.Vulcan_y = System.currentTimeMillis();
    }
    
    public void Vulcan_h(final Object[] array) {
        final long l = Vulcan_QY.a ^ (long)array[0] ^ 0x1DDA569F834FL;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        ++this.Vulcan_t;
        final String[] array2 = vulcan_D;
        Label_0064: {
            try {
                if (array2 == null) {
                    return;
                }
                final int n = this.Vulcan_t;
                final int n2 = -22769;
                if (n > n2) {
                    break Label_0064;
                }
                break Label_0064;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n = this.Vulcan_t;
                final int n2 = -22769;
                if (n > n2) {
                    this.Vulcan_t = -23768;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_B.Vulcan_s(new Object[] { this.Vulcan_B.Vulcan__(new Object[0]) + 1 });
        this.Vulcan_B.Vulcan_d(new Object[] { this.Vulcan_t, l });
        this.Vulcan_I.put(this.Vulcan_t, System.currentTimeMillis());
    }
    
    public void Vulcan_d(final Object[] array) {
        final long l = Vulcan_QY.a ^ (long)array[0] ^ 0x4E50D7910249L;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        ++this.Vulcan_x;
        final String[] array2 = vulcan_D;
        Label_0065: {
            try {
                if (array2 == null) {
                    return;
                }
                final short n = this.Vulcan_x;
                final short n2 = -22769;
                if (n > n2) {
                    break Label_0065;
                }
                break Label_0065;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final short n = this.Vulcan_x;
                final short n2 = -22769;
                if (n > n2) {
                    this.Vulcan_x = -23768;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_B.Vulcan_s(new Object[] { this.Vulcan_B.Vulcan__(new Object[0]) + 1 });
        this.Vulcan_B.Vulcan_R(new Object[] { this.Vulcan_x, l });
        this.Vulcan_H.put(this.Vulcan_x, System.currentTimeMillis());
    }
    
    public void Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketInTransaction wrappedPacketInTransaction = (WrappedPacketInTransaction)array[1];
        final long n = Vulcan_QY.a ^ longValue;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        Map map2 = null;
        Short n3 = null;
        Label_0065: {
            Map map;
            Short n2;
            try {
                map = (map2 = this.Vulcan_H);
                n2 = (n3 = wrappedPacketInTransaction.Vulcan_g(new Object[0]));
                if (vulcan_D == null) {
                    break Label_0065;
                }
                final boolean b = map.containsKey(n2);
                if (b) {
                    break Label_0065;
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
                map2 = this.Vulcan_H;
                n3 = wrappedPacketInTransaction.Vulcan_g(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final long longValue2 = map2.get(n3);
        this.Vulcan_v = System.currentTimeMillis();
        this.Vulcan_d = System.currentTimeMillis() - longValue2;
        this.Vulcan_B.Vulcan_s(new Object[] { this.Vulcan_B.Vulcan__(new Object[0]) - 1 });
        this.Vulcan_H.remove(wrappedPacketInTransaction.Vulcan_g(new Object[0]));
    }
    
    public void Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketInPong wrappedPacketInPong = (WrappedPacketInPong)array[1];
        final long l = Vulcan_QY.a ^ longValue ^ 0x644AB6D65CDAL;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        Map map2 = null;
        Integer n2 = null;
        Label_0087: {
            Map map;
            Integer n;
            try {
                map = (map2 = this.Vulcan_I);
                n = (n2 = wrappedPacketInPong.Vulcan__(new Object[] { l }));
                if (vulcan_D == null) {
                    break Label_0087;
                }
                final boolean b = map.containsKey(n);
                if (b) {
                    break Label_0087;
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
                map2 = this.Vulcan_I;
                n2 = wrappedPacketInPong.Vulcan__(new Object[] { l });
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final long longValue2 = map2.get(n2);
        this.Vulcan_v = System.currentTimeMillis();
        this.Vulcan_d = System.currentTimeMillis() - longValue2;
        this.Vulcan_B.Vulcan_s(new Object[] { this.Vulcan_B.Vulcan__(new Object[0]) - 1 });
        this.Vulcan_I.remove(wrappedPacketInPong.Vulcan__(new Object[] { l }));
    }
    
    public void Vulcan_Y(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QY.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          9319049686211
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          38101110049602
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          4212735966066
        //    37: lxor           
        //    38: lstore          8
        //    40: pop2           
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    44: astore          10
        //    46: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iN:Z
        //    49: aload           10
        //    51: ifnull          83
        //    54: ifne            65
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: return         
        //    65: aload_0        
        //    66: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    69: iconst_0       
        //    70: anewarray       Ljava/lang/Object;
        //    73: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    76: iconst_0       
        //    77: anewarray       Ljava/lang/Object;
        //    80: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yI:([Ljava/lang/Object;)Z
        //    83: istore          11
        //    85: aload_0        
        //    86: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    96: invokeinterface org/bukkit/entity/Player.getAllowFlight:()Z
        //   101: istore          12
        //   103: aload_0        
        //   104: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //   114: lload           6
        //   116: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   119: iconst_2       
        //   120: anewarray       Ljava/lang/Object;
        //   123: dup_x1         
        //   124: swap           
        //   125: iconst_1       
        //   126: swap           
        //   127: aastore        
        //   128: dup_x2         
        //   129: dup_x2         
        //   130: pop            
        //   131: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   134: iconst_0       
        //   135: swap           
        //   136: aastore        
        //   137: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_w:([Ljava/lang/Object;)Z
        //   140: istore          13
        //   142: iload           11
        //   144: aload           10
        //   146: ifnull          536
        //   149: ifeq            513
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: iload           12
        //   161: aload           10
        //   163: ifnull          536
        //   166: goto            173
        //   169: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: ifne            513
        //   176: goto            183
        //   179: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: iload           13
        //   185: aload           10
        //   187: ifnull          536
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: ifne            513
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: aload_0        
        //   208: dup            
        //   209: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   212: iconst_1       
        //   213: iadd           
        //   214: dup_x1         
        //   215: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   218: aload           10
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: ifle            294
        //   226: ifnull          286
        //   229: goto            236
        //   232: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_il:I
        //   239: if_icmple       553
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   252: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   255: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   258: aload_0        
        //   259: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/Vulcan_QY;)Ljava/lang/Runnable;
        //   264: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   269: pop            
        //   270: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_i:Ljava/lang/String;
        //   273: ldc_w           ""
        //   276: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   279: goto            286
        //   282: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   285: athrow         
        //   286: lload_2        
        //   287: lconst_0       
        //   288: lcmp           
        //   289: iflt            401
        //   292: aload           10
        //   294: ifnull          401
        //   297: ifne            374
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   310: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   313: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_i:Ljava/lang/String;
        //   316: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   319: iconst_5       
        //   320: aaload         
        //   321: aload_0        
        //   322: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   325: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   328: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   331: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   334: iconst_4       
        //   335: aaload         
        //   336: aload_0        
        //   337: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   340: iconst_0       
        //   341: anewarray       Ljava/lang/Object;
        //   344: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   347: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   352: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   355: iconst_1       
        //   356: anewarray       Ljava/lang/Object;
        //   359: dup_x1         
        //   360: swap           
        //   361: iconst_0       
        //   362: swap           
        //   363: aastore        
        //   364: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //   367: goto            374
        //   370: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   373: athrow         
        //   374: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mk:Ljava/lang/String;
        //   377: ldc_w           ""
        //   380: lload_2        
        //   381: lconst_0       
        //   382: lcmp           
        //   383: ifle            444
        //   386: aload           10
        //   388: ifnull          444
        //   391: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   394: goto            401
        //   397: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   400: athrow         
        //   401: ifne            553
        //   404: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mk:Ljava/lang/String;
        //   407: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   410: bipush          7
        //   412: aaload         
        //   413: aload_0        
        //   414: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   417: iconst_0       
        //   418: anewarray       Ljava/lang/Object;
        //   421: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   424: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   429: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   432: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   435: iconst_1       
        //   436: aaload         
        //   437: goto            444
        //   440: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   443: athrow         
        //   444: aload_0        
        //   445: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   448: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   451: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   454: lload           8
        //   456: dup2_x1        
        //   457: pop2           
        //   458: iconst_2       
        //   459: anewarray       Ljava/lang/Object;
        //   462: dup_x1         
        //   463: swap           
        //   464: iconst_1       
        //   465: swap           
        //   466: aastore        
        //   467: dup_x2         
        //   468: dup_x2         
        //   469: pop            
        //   470: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   473: iconst_0       
        //   474: swap           
        //   475: aastore        
        //   476: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   479: lload           4
        //   481: iconst_2       
        //   482: anewarray       Ljava/lang/Object;
        //   485: dup_x2         
        //   486: dup_x2         
        //   487: pop            
        //   488: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   491: iconst_1       
        //   492: swap           
        //   493: aastore        
        //   494: dup_x1         
        //   495: swap           
        //   496: iconst_0       
        //   497: swap           
        //   498: aastore        
        //   499: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_R:([Ljava/lang/Object;)V
        //   502: lload_2        
        //   503: lconst_0       
        //   504: lcmp           
        //   505: ifle            513
        //   508: aload           10
        //   510: ifnonnull       553
        //   513: aload_0        
        //   514: aload           10
        //   516: ifnull          540
        //   519: goto            526
        //   522: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   525: athrow         
        //   526: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   529: goto            536
        //   532: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   535: athrow         
        //   536: ifle            553
        //   539: aload_0        
        //   540: dup            
        //   541: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   544: i2d            
        //   545: ldc2_w          0.05
        //   548: dsub           
        //   549: d2i            
        //   550: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:I
        //   553: return         
        //    StackMapTable: 00 24 FF 00 3C 00 07 07 00 02 07 00 68 04 04 04 04 07 00 69 00 01 07 00 49 03 00 51 01 FF 00 47 00 0A 07 00 02 07 00 68 04 04 04 04 07 00 69 01 01 01 00 01 07 00 49 03 49 07 00 49 43 01 45 07 00 49 03 49 07 00 49 43 01 45 07 00 49 03 58 07 00 49 43 01 48 07 00 49 03 60 07 00 49 43 01 FF 00 07 00 0A 07 00 02 07 00 68 04 04 04 04 07 00 69 01 01 01 00 02 01 07 00 69 48 07 00 49 03 7E 07 00 49 03 56 07 00 49 43 01 66 07 00 49 FF 00 03 00 0A 07 00 02 07 00 68 04 04 04 04 07 00 69 01 01 01 00 02 07 01 16 07 01 16 FB 00 44 48 07 00 49 43 07 00 02 45 07 00 49 43 01 43 07 00 02 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     57     60     64     Ljava/lang/RuntimeException;
        //  142    152    155    159    Ljava/lang/RuntimeException;
        //  149    166    169    173    Ljava/lang/RuntimeException;
        //  159    176    179    183    Ljava/lang/RuntimeException;
        //  173    190    193    197    Ljava/lang/RuntimeException;
        //  183    200    203    207    Ljava/lang/RuntimeException;
        //  197    229    232    236    Ljava/lang/RuntimeException;
        //  207    242    245    249    Ljava/lang/RuntimeException;
        //  236    279    282    286    Ljava/lang/RuntimeException;
        //  286    300    303    307    Ljava/lang/RuntimeException;
        //  297    367    370    374    Ljava/lang/RuntimeException;
        //  374    394    397    401    Ljava/lang/RuntimeException;
        //  401    437    440    444    Ljava/lang/RuntimeException;
        //  444    519    522    526    Ljava/lang/RuntimeException;
        //  513    529    532    536    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0159:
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
    
    private void Vulcan_i(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QY.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          123740457598670
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          135409749256575
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    37: astore          8
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iY:Z
        //    42: aload           8
        //    44: ifnull          86
        //    47: ifeq            89
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aload_0        
        //    58: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    68: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //    71: bipush          8
        //    73: aaload         
        //    74: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //    79: goto            86
        //    82: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: ifeq            90
        //    89: return         
        //    90: invokestatic    java/lang/System.currentTimeMillis:()J
        //    93: aload_0        
        //    94: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_v:J
        //    97: lsub           
        //    98: lstore          9
        //   100: lload           9
        //   102: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mx:J
        //   105: lcmp           
        //   106: aload           8
        //   108: lload_2        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: ifle            140
        //   114: ifnull          138
        //   117: ifle            502
        //   120: goto            127
        //   123: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: aload_0        
        //   128: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_k:Z
        //   131: goto            138
        //   134: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload           8
        //   140: lload_2        
        //   141: lconst_0       
        //   142: lcmp           
        //   143: iflt            183
        //   146: ifnull          181
        //   149: ifne            502
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: aload_0        
        //   160: dup            
        //   161: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_g:D
        //   164: dconst_1       
        //   165: dadd           
        //   166: dup2_x1        
        //   167: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_g:D
        //   170: ldc2_w          5.0
        //   173: dcmpl          
        //   174: goto            181
        //   177: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload           8
        //   183: ifnull          487
        //   186: ifle            462
        //   189: goto            196
        //   192: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   195: athrow         
        //   196: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   199: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   202: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   205: aload_0        
        //   206: invokedynamic   BootstrapMethod #1, run:(Lme/frep/vulcan/spigot/Vulcan_QY;)Ljava/lang/Runnable;
        //   211: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   216: pop            
        //   217: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mn:Ljava/lang/String;
        //   220: ldc_w           ""
        //   223: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   226: lload_2        
        //   227: lconst_0       
        //   228: lcmp           
        //   229: ifle            347
        //   232: aload           8
        //   234: ifnull          347
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: ifne            320
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   257: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   260: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mn:Ljava/lang/String;
        //   263: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   266: iconst_2       
        //   267: aaload         
        //   268: lload           9
        //   270: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        //   273: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   276: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   279: bipush          7
        //   281: aaload         
        //   282: aload_0        
        //   283: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   286: iconst_0       
        //   287: anewarray       Ljava/lang/Object;
        //   290: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   293: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   298: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   301: iconst_1       
        //   302: anewarray       Ljava/lang/Object;
        //   305: dup_x1         
        //   306: swap           
        //   307: iconst_0       
        //   308: swap           
        //   309: aastore        
        //   310: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rX:Ljava/lang/String;
        //   323: lload_2        
        //   324: lconst_0       
        //   325: lcmp           
        //   326: iflt            423
        //   329: ldc_w           ""
        //   332: aload           8
        //   334: ifnull          390
        //   337: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: ifne            446
        //   350: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rX:Ljava/lang/String;
        //   353: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   356: bipush          7
        //   358: aaload         
        //   359: aload_0        
        //   360: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   363: iconst_0       
        //   364: anewarray       Ljava/lang/Object;
        //   367: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   370: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   375: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   378: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   381: iconst_3       
        //   382: aaload         
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: lload           9
        //   392: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        //   395: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   398: lload           6
        //   400: dup2_x1        
        //   401: pop2           
        //   402: iconst_2       
        //   403: anewarray       Ljava/lang/Object;
        //   406: dup_x1         
        //   407: swap           
        //   408: iconst_1       
        //   409: swap           
        //   410: aastore        
        //   411: dup_x2         
        //   412: dup_x2         
        //   413: pop            
        //   414: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   417: iconst_0       
        //   418: swap           
        //   419: aastore        
        //   420: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   423: lload           4
        //   425: iconst_2       
        //   426: anewarray       Ljava/lang/Object;
        //   429: dup_x2         
        //   430: dup_x2         
        //   431: pop            
        //   432: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   435: iconst_1       
        //   436: swap           
        //   437: aastore        
        //   438: dup_x1         
        //   439: swap           
        //   440: iconst_0       
        //   441: swap           
        //   442: aastore        
        //   443: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_R:([Ljava/lang/Object;)V
        //   446: aload_0        
        //   447: iconst_1       
        //   448: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_k:Z
        //   451: lload_2        
        //   452: lconst_0       
        //   453: lcmp           
        //   454: iflt            462
        //   457: aload           8
        //   459: ifnonnull       502
        //   462: aload_0        
        //   463: aload           8
        //   465: ifnull          491
        //   468: goto            475
        //   471: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   474: athrow         
        //   475: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_g:D
        //   478: dconst_0       
        //   479: dcmpl          
        //   480: goto            487
        //   483: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: ifle            502
        //   490: aload_0        
        //   491: dup            
        //   492: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_g:D
        //   495: ldc2_w          0.1
        //   498: dsub           
        //   499: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_g:D
        //   502: return         
        //    StackMapTable: 00 25 FF 00 35 00 06 07 00 02 07 00 68 04 04 04 07 00 69 00 01 07 00 49 03 58 07 00 49 43 01 02 00 FF 00 20 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 01 07 00 49 03 46 07 00 49 43 01 FF 00 01 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 02 01 07 00 69 4E 07 00 49 03 51 07 00 49 43 01 FF 00 01 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 02 01 07 00 69 48 07 00 49 03 6B 07 00 49 43 01 45 07 00 49 03 7D 07 00 49 03 56 07 00 49 43 01 66 07 00 49 FF 00 03 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 02 07 01 16 07 01 16 60 07 01 16 16 0F 48 07 00 49 43 07 00 02 47 07 00 49 43 01 43 07 00 02 0A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     50     53     57     Ljava/lang/RuntimeException;
        //  47     79     82     86     Ljava/lang/RuntimeException;
        //  100    120    123    127    Ljava/lang/RuntimeException;
        //  117    131    134    138    Ljava/lang/RuntimeException;
        //  138    152    155    159    Ljava/lang/RuntimeException;
        //  149    174    177    181    Ljava/lang/RuntimeException;
        //  181    189    192    196    Ljava/lang/RuntimeException;
        //  186    237    240    244    Ljava/lang/RuntimeException;
        //  196    247    250    254    Ljava/lang/RuntimeException;
        //  244    313    316    320    Ljava/lang/RuntimeException;
        //  320    340    343    347    Ljava/lang/RuntimeException;
        //  347    383    386    390    Ljava/lang/RuntimeException;
        //  446    468    471    475    Ljava/lang/RuntimeException;
        //  462    480    483    487    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0196:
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
    
    private void Vulcan_e(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QY.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          56341693504489
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          62204189903960
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    37: astore          8
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ry:Z
        //    42: aload           8
        //    44: ifnull          85
        //    47: ifeq            88
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aload_0        
        //    58: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    68: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //    71: iconst_0       
        //    72: aaload         
        //    73: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //    78: goto            85
        //    81: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: ifeq            89
        //    88: return         
        //    89: invokestatic    java/lang/System.currentTimeMillis:()J
        //    92: aload_0        
        //    93: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_y:J
        //    96: lsub           
        //    97: lstore          9
        //    99: lload           9
        //   101: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yA:J
        //   104: lcmp           
        //   105: aload           8
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            139
        //   113: ifnull          137
        //   116: ifle            501
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_0        
        //   127: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_N:Z
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload           8
        //   139: lload_2        
        //   140: lconst_0       
        //   141: lcmp           
        //   142: ifle            182
        //   145: ifnull          180
        //   148: ifne            501
        //   151: goto            158
        //   154: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload_0        
        //   159: dup            
        //   160: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_F:D
        //   163: dconst_1       
        //   164: dadd           
        //   165: dup2_x1        
        //   166: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_F:D
        //   169: ldc2_w          5.0
        //   172: dcmpl          
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: aload           8
        //   182: ifnull          486
        //   185: ifle            461
        //   188: goto            195
        //   191: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   198: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   204: aload_0        
        //   205: invokedynamic   BootstrapMethod #2, run:(Lme/frep/vulcan/spigot/Vulcan_QY;)Ljava/lang/Runnable;
        //   210: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   215: pop            
        //   216: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qi:Ljava/lang/String;
        //   219: ldc_w           ""
        //   222: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   225: lload_2        
        //   226: lconst_0       
        //   227: lcmp           
        //   228: iflt            346
        //   231: aload           8
        //   233: ifnull          346
        //   236: goto            243
        //   239: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: ifne            319
        //   246: goto            253
        //   249: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   259: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qi:Ljava/lang/String;
        //   262: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   265: iconst_3       
        //   266: aaload         
        //   267: lload           9
        //   269: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        //   272: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   275: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   278: bipush          7
        //   280: aaload         
        //   281: aload_0        
        //   282: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   285: iconst_0       
        //   286: anewarray       Ljava/lang/Object;
        //   289: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   292: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   297: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   300: iconst_1       
        //   301: anewarray       Ljava/lang/Object;
        //   304: dup_x1         
        //   305: swap           
        //   306: iconst_0       
        //   307: swap           
        //   308: aastore        
        //   309: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //   312: goto            319
        //   315: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   318: athrow         
        //   319: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qF:Ljava/lang/String;
        //   322: lload_2        
        //   323: lconst_0       
        //   324: lcmp           
        //   325: iflt            422
        //   328: ldc_w           ""
        //   331: aload           8
        //   333: ifnull          389
        //   336: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   339: goto            346
        //   342: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: ifne            445
        //   349: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qF:Ljava/lang/String;
        //   352: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   355: bipush          7
        //   357: aaload         
        //   358: aload_0        
        //   359: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   362: iconst_0       
        //   363: anewarray       Ljava/lang/Object;
        //   366: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   369: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   374: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   377: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   380: iconst_3       
        //   381: aaload         
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: lload           9
        //   391: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        //   394: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   397: lload           6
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
        //   419: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   422: lload           4
        //   424: iconst_2       
        //   425: anewarray       Ljava/lang/Object;
        //   428: dup_x2         
        //   429: dup_x2         
        //   430: pop            
        //   431: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   434: iconst_1       
        //   435: swap           
        //   436: aastore        
        //   437: dup_x1         
        //   438: swap           
        //   439: iconst_0       
        //   440: swap           
        //   441: aastore        
        //   442: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_R:([Ljava/lang/Object;)V
        //   445: aload_0        
        //   446: iconst_1       
        //   447: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_N:Z
        //   450: lload_2        
        //   451: lconst_0       
        //   452: lcmp           
        //   453: iflt            461
        //   456: aload           8
        //   458: ifnonnull       501
        //   461: aload_0        
        //   462: aload           8
        //   464: ifnull          490
        //   467: goto            474
        //   470: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   473: athrow         
        //   474: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_F:D
        //   477: dconst_0       
        //   478: dcmpl          
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: ifle            501
        //   489: aload_0        
        //   490: dup            
        //   491: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_F:D
        //   494: ldc2_w          0.1
        //   497: dsub           
        //   498: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_F:D
        //   501: return         
        //    StackMapTable: 00 25 FF 00 35 00 06 07 00 02 07 00 68 04 04 04 07 00 69 00 01 07 00 49 03 57 07 00 49 43 01 02 00 FF 00 20 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 01 07 00 49 03 46 07 00 49 43 01 FF 00 01 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 02 01 07 00 69 4E 07 00 49 03 51 07 00 49 43 01 FF 00 01 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 02 01 07 00 69 48 07 00 49 03 6B 07 00 49 43 01 45 07 00 49 03 7D 07 00 49 03 56 07 00 49 43 01 66 07 00 49 FF 00 03 00 07 07 00 02 07 00 68 04 04 04 07 00 69 04 00 02 07 01 16 07 01 16 60 07 01 16 16 0F 48 07 00 49 43 07 00 02 47 07 00 49 43 01 43 07 00 02 0A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     50     53     57     Ljava/lang/RuntimeException;
        //  47     78     81     85     Ljava/lang/RuntimeException;
        //  99     119    122    126    Ljava/lang/RuntimeException;
        //  116    130    133    137    Ljava/lang/RuntimeException;
        //  137    151    154    158    Ljava/lang/RuntimeException;
        //  148    173    176    180    Ljava/lang/RuntimeException;
        //  180    188    191    195    Ljava/lang/RuntimeException;
        //  185    236    239    243    Ljava/lang/RuntimeException;
        //  195    246    249    253    Ljava/lang/RuntimeException;
        //  243    312    315    319    Ljava/lang/RuntimeException;
        //  319    339    342    346    Ljava/lang/RuntimeException;
        //  346    382    385    389    Ljava/lang/RuntimeException;
        //  445    467    470    474    Ljava/lang/RuntimeException;
        //  461    479    482    486    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0195:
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
    
    private void Vulcan_Q(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_QY.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          71414741269864
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          82869553523417
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    37: astore          8
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yx:Z
        //    42: aload           8
        //    44: ifnull          86
        //    47: ifeq            107
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aload_0        
        //    58: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    68: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //    71: bipush          6
        //    73: aaload         
        //    74: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //    79: goto            86
        //    82: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload           8
        //    88: lload_2        
        //    89: lconst_0       
        //    90: lcmp           
        //    91: ifle            114
        //    94: ifnull          112
        //    97: ifeq            108
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: return         
        //   108: aload_0        
        //   109: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_e:I
        //   112: aload           8
        //   114: ifnull          495
        //   117: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rk:I
        //   120: if_icmple       472
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: aload_0        
        //   131: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_S:Z
        //   134: aload           8
        //   136: ifnull          495
        //   139: goto            146
        //   142: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: ifne            472
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: aload_0        
        //   157: dup            
        //   158: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_f:I
        //   161: iconst_1       
        //   162: iadd           
        //   163: dup_x1         
        //   164: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_f:I
        //   167: aload           8
        //   169: lload_2        
        //   170: lconst_0       
        //   171: lcmp           
        //   172: ifle            243
        //   175: ifnull          235
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qR:I
        //   188: if_icmple       508
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   201: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   204: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   207: aload_0        
        //   208: invokedynamic   BootstrapMethod #3, run:(Lme/frep/vulcan/spigot/Vulcan_QY;)Ljava/lang/Runnable;
        //   213: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   218: pop            
        //   219: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_G:Ljava/lang/String;
        //   222: ldc_w           ""
        //   225: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   228: goto            235
        //   231: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   234: athrow         
        //   235: lload_2        
        //   236: lconst_0       
        //   237: lcmp           
        //   238: iflt            353
        //   241: aload           8
        //   243: ifnull          353
        //   246: ifne            326
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   259: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   262: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_G:Ljava/lang/String;
        //   265: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   268: bipush          9
        //   270: aaload         
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_e:I
        //   275: i2l            
        //   276: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        //   279: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   282: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   285: bipush          7
        //   287: aaload         
        //   288: aload_0        
        //   289: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   292: iconst_0       
        //   293: anewarray       Ljava/lang/Object;
        //   296: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   299: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   304: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   307: iconst_1       
        //   308: anewarray       Ljava/lang/Object;
        //   311: dup_x1         
        //   312: swap           
        //   313: iconst_0       
        //   314: swap           
        //   315: aastore        
        //   316: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //   319: goto            326
        //   322: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   325: athrow         
        //   326: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yr:Ljava/lang/String;
        //   329: lload_2        
        //   330: lconst_0       
        //   331: lcmp           
        //   332: ifle            433
        //   335: ldc_w           ""
        //   338: aload           8
        //   340: ifnull          397
        //   343: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: ifne            456
        //   356: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yr:Ljava/lang/String;
        //   359: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   362: bipush          7
        //   364: aaload         
        //   365: aload_0        
        //   366: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   369: iconst_0       
        //   370: anewarray       Ljava/lang/Object;
        //   373: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   376: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   381: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   384: getstatic       me/frep/vulcan/spigot/Vulcan_QY.b:[Ljava/lang/String;
        //   387: bipush          10
        //   389: aaload         
        //   390: goto            397
        //   393: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   396: athrow         
        //   397: aload_0        
        //   398: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_e:I
        //   401: i2l            
        //   402: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        //   405: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   408: lload           6
        //   410: dup2_x1        
        //   411: pop2           
        //   412: iconst_2       
        //   413: anewarray       Ljava/lang/Object;
        //   416: dup_x1         
        //   417: swap           
        //   418: iconst_1       
        //   419: swap           
        //   420: aastore        
        //   421: dup_x2         
        //   422: dup_x2         
        //   423: pop            
        //   424: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   427: iconst_0       
        //   428: swap           
        //   429: aastore        
        //   430: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   433: lload           4
        //   435: iconst_2       
        //   436: anewarray       Ljava/lang/Object;
        //   439: dup_x2         
        //   440: dup_x2         
        //   441: pop            
        //   442: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   445: iconst_1       
        //   446: swap           
        //   447: aastore        
        //   448: dup_x1         
        //   449: swap           
        //   450: iconst_0       
        //   451: swap           
        //   452: aastore        
        //   453: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_R:([Ljava/lang/Object;)V
        //   456: aload_0        
        //   457: iconst_1       
        //   458: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_S:Z
        //   461: lload_2        
        //   462: lconst_0       
        //   463: lcmp           
        //   464: iflt            472
        //   467: aload           8
        //   469: ifnonnull       508
        //   472: aload_0        
        //   473: aload           8
        //   475: ifnull          499
        //   478: goto            485
        //   481: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   484: athrow         
        //   485: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_f:I
        //   488: goto            495
        //   491: invokestatic    me/frep/vulcan/spigot/Vulcan_QY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   494: athrow         
        //   495: ifle            508
        //   498: aload_0        
        //   499: dup            
        //   500: getfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_f:I
        //   503: iconst_1       
        //   504: isub           
        //   505: putfield        me/frep/vulcan/spigot/Vulcan_QY.Vulcan_f:I
        //   508: return         
        //    StackMapTable: 00 27 FF 00 35 00 06 07 00 02 07 00 68 04 04 04 07 00 69 00 01 07 00 49 03 58 07 00 49 43 01 50 07 00 49 03 00 43 01 FF 00 01 00 06 07 00 02 07 00 68 04 04 04 07 00 69 00 02 01 07 00 69 4B 07 00 49 03 4B 07 00 49 43 01 45 07 00 49 03 58 07 00 49 43 01 48 07 00 49 03 60 07 00 49 43 01 FF 00 07 00 06 07 00 02 07 00 68 04 04 04 07 00 69 00 02 01 07 00 69 48 07 00 49 03 F7 00 41 07 00 49 03 56 07 00 49 43 01 67 07 00 49 FF 00 03 00 06 07 00 02 07 00 68 04 04 04 07 00 69 00 02 07 01 16 07 01 16 63 07 01 16 16 0F 48 07 00 49 43 07 00 02 45 07 00 49 43 01 43 07 00 02 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     50     53     57     Ljava/lang/RuntimeException;
        //  47     79     82     86     Ljava/lang/RuntimeException;
        //  86     100    103    107    Ljava/lang/RuntimeException;
        //  112    123    126    130    Ljava/lang/RuntimeException;
        //  117    139    142    146    Ljava/lang/RuntimeException;
        //  130    149    152    156    Ljava/lang/RuntimeException;
        //  146    178    181    185    Ljava/lang/RuntimeException;
        //  156    191    194    198    Ljava/lang/RuntimeException;
        //  185    228    231    235    Ljava/lang/RuntimeException;
        //  235    249    252    256    Ljava/lang/RuntimeException;
        //  246    319    322    326    Ljava/lang/RuntimeException;
        //  326    346    349    353    Ljava/lang/RuntimeException;
        //  353    390    393    397    Ljava/lang/RuntimeException;
        //  456    478    481    485    Ljava/lang/RuntimeException;
        //  472    488    491    495    Ljava/lang/RuntimeException;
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
    
    public Vulcan_eR Vulcan_W(final Object[] array) {
        return this.Vulcan_B;
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public int Vulcan_b(final Object[] array) {
        return this.Vulcan_t;
    }
    
    public int Vulcan_f(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public short Vulcan_t(final Object[] array) {
        return this.Vulcan_x;
    }
    
    public Map Vulcan_V(final Object[] array) {
        return this.Vulcan_H;
    }
    
    public Map Vulcan_P(final Object[] array) {
        return this.Vulcan_I;
    }
    
    public long Vulcan_N(final Object[] array) {
        return this.Vulcan_w;
    }
    
    public long Vulcan_b(final Object[] array) {
        return this.Vulcan_M;
    }
    
    public long Vulcan_n(final Object[] array) {
        return this.Vulcan_v;
    }
    
    public long Vulcan_H(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public long Vulcan_s(final Object[] array) {
        return this.Vulcan_y;
    }
    
    public long Vulcan_W(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public boolean Vulcan_y(final Object[] array) {
        return this.Vulcan_q;
    }
    
    public double Vulcan_K(final Object[] array) {
        return this.Vulcan_g;
    }
    
    public double Vulcan_E(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public boolean Vulcan_Q(final Object[] array) {
        return this.Vulcan_k;
    }
    
    public boolean Vulcan_R(final Object[] array) {
        return this.Vulcan_N;
    }
    
    public int Vulcan_p(final Object[] array) {
        return this.Vulcan_f;
    }
    
    public boolean Vulcan_W(final Object[] array) {
        return this.Vulcan_S;
    }
    
    private void lambda$handleMaxPingKick$3() {
        this.Vulcan_B.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_QY.a ^ 0x1434F93B1F90L ^ 0x2F5FE09269A6L, Vulcan__j.Vulcan_M3 }));
    }
    
    private void lambda$confirmKeepAliveConnection$2() {
        this.Vulcan_B.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_QY.a ^ 0x5FAC94447859L ^ 0x64C78DED0E6FL, Vulcan__j.Vulcan_rW }));
    }
    
    private void lambda$confirmTransactionConnection$1() {
        this.Vulcan_B.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_QY.a ^ 0x2B424A7D2FB5L ^ 0x102953D45983L, Vulcan__j.Vulcan_rW }));
    }
    
    private void lambda$handleFlightDesync$0() {
        this.Vulcan_B.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_QY.a ^ 0x26C480A4C36FL ^ 0x1DAF990DB559L, Vulcan__j.Vulcan_M6 }));
    }
    
    public static void Vulcan_F(final AbstractCheck[] vulcan_o) {
        Vulcan_QY.Vulcan_o = vulcan_o;
    }
    
    public static AbstractCheck[] Vulcan_v() {
        return Vulcan_QY.Vulcan_o;
    }
    
    static {
        a = Vulcan_a.a(-5574061226870028733L, -2927030485817584526L, MethodHandles.lookup().lookupClass()).a(66764158515392L);
        final AbstractCheck[] array = null;
        final long n = Vulcan_QY.a ^ 0x6B7274C61B50L;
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
        final String[] b2 = new String[11];
        int n2 = 0;
        String s;
        int n3 = (s = "\u008b\u008c\u0015e¨\u00e9\u00cc\f\u00f02\u00c7-j\u00e2\u001d\u00d7¢\u007f\u00e0n¯h\u00f8n\u008e\u009do\u00db\u00d8\u00e8\u00fc`\u00e6,\u00d5ny#\u00c9\u0083\bj\u0093d\u00d7w,\"?\b\u0007\u0016\u0002\u00ad\u00cc\u00f2\u0002D\b\u0007\u0016\u0002\u00ad\u00cc\u00f2\u0002D\u0010©r\u007f\u0091\u0014¿\u00f4\u008fN\u001d\u00f4²w\u0005\u00e3\u00d3\bj\u0093d\u00d7w,\"?(\u008b\u008c\u0015e¨\u00e9\u00cc\f\u00f02\u00c7-j\u00e2\u001d\u00d7¢\u007f\u00e0n¯h\u00f8n%\\\u0018¿0\u00f0\u00de\u00efXi\u008e\u00dd\u00914i¥\u0010©r\u007f\u0091\u0014¿\u00f4\u008fN\u001d\u00f4²w\u0005\u00e3\u00d3(\u008b\u008c\u0015e¨\u00e9\u00cc\f\u00f02\u00c7-j\u00e2\u001d\u00d7¢\u007f\u00e0n¯h\u00f8n\u0099\t}\u00f9\u00f1\u00dfe¸\u00c7q\u0017´\f\u0007\u00e3\f").length();
        int n4 = 40;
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
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0147;
                            }
                            n3 = (s = "\u0006\u00fd#\u00f2+\u0095K\u00dd\b\u0006\u00fd#\u00f2+\u0095K\u00dd").length();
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
