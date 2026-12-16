// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import io.github.repooper.packetevents.packetwrappers.play.out.entity.WrappedPacketOutEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;

public class Vulcan_QG
{
    private final Vulcan_eR Vulcan_T;
    private int Vulcan_R;
    private int Vulcan_V;
    private int Vulcan_K;
    private int Vulcan_d;
    private Entity Vulcan_F;
    private Player Vulcan_f;
    private Player Vulcan_P;
    private double Vulcan_X;
    private double Vulcan_a;
    private final Vulcan_sR Vulcan_I;
    private static int Vulcan_Q;
    private static final long a;
    
    public Vulcan_QG(final Vulcan_eR vulcan_T) {
        this.Vulcan_R = 100;
        this.Vulcan_I = new Vulcan_sR(20);
        this.Vulcan_T = vulcan_T;
    }
    
    public void Vulcan_U(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan_QG.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          75125896178891
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          63584549641945
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:()[Ljava/lang/String;
        //    45: astore          9
        //    47: aload           4
        //    49: aload           9
        //    51: ifnull          111
        //    54: lload           7
        //    56: iconst_1       
        //    57: anewarray       Ljava/lang/Object;
        //    60: dup_x2         
        //    61: dup_x2         
        //    62: pop            
        //    63: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    66: iconst_0       
        //    67: swap           
        //    68: aastore        
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //    72: instanceof      Lorg/bukkit/entity/ItemFrame;
        //    75: ifeq            109
        //    78: goto            85
        //    81: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: aload_0        
        //    86: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    89: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    99: putfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:I
        //   102: goto            109
        //   105: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           4
        //   111: lload           5
        //   113: iconst_1       
        //   114: anewarray       Ljava/lang/Object;
        //   117: dup_x2         
        //   118: dup_x2         
        //   119: pop            
        //   120: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   123: iconst_0       
        //   124: swap           
        //   125: aastore        
        //   126: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   129: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   132: if_acmpeq       140
        //   135: return         
        //   136: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload_0        
        //   141: aload           4
        //   143: lload           7
        //   145: iconst_1       
        //   146: anewarray       Ljava/lang/Object;
        //   149: dup_x2         
        //   150: dup_x2         
        //   151: pop            
        //   152: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   155: iconst_0       
        //   156: swap           
        //   157: aastore        
        //   158: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   161: putfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_F:Lorg/bukkit/entity/Entity;
        //   164: aload_0        
        //   165: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_F:Lorg/bukkit/entity/Entity;
        //   168: lload_2        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: iflt            266
        //   174: aload           9
        //   176: ifnull          266
        //   179: ifnull          246
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload_0        
        //   190: aload_0        
        //   191: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_T:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   201: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   206: invokevirtual   org/bukkit/Location.toVector:()Lorg/bukkit/util/Vector;
        //   209: iconst_0       
        //   210: invokevirtual   org/bukkit/util/Vector.setY:(I)Lorg/bukkit/util/Vector;
        //   213: aload_0        
        //   214: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_F:Lorg/bukkit/entity/Entity;
        //   217: invokeinterface org/bukkit/entity/Entity.getLocation:()Lorg/bukkit/Location;
        //   222: invokevirtual   org/bukkit/Location.toVector:()Lorg/bukkit/util/Vector;
        //   225: iconst_0       
        //   226: invokevirtual   org/bukkit/util/Vector.setY:(I)Lorg/bukkit/util/Vector;
        //   229: invokevirtual   org/bukkit/util/Vector.distance:(Lorg/bukkit/util/Vector;)D
        //   232: ldc2_w          0.42
        //   235: dsub           
        //   236: putfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_X:D
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: aload           4
        //   248: lload           7
        //   250: iconst_1       
        //   251: anewarray       Ljava/lang/Object;
        //   254: dup_x2         
        //   255: dup_x2         
        //   256: pop            
        //   257: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   260: iconst_0       
        //   261: swap           
        //   262: aastore        
        //   263: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   266: instanceof      Lorg/bukkit/entity/Player;
        //   269: ifeq            406
        //   272: aload_0        
        //   273: aload_0        
        //   274: aload           9
        //   276: ifnull          330
        //   279: goto            286
        //   282: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   285: athrow         
        //   286: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_f:Lorg/bukkit/entity/Player;
        //   289: ifnonnull       329
        //   292: goto            299
        //   295: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: aload           4
        //   301: lload           7
        //   303: iconst_1       
        //   304: anewarray       Ljava/lang/Object;
        //   307: dup_x2         
        //   308: dup_x2         
        //   309: pop            
        //   310: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   313: iconst_0       
        //   314: swap           
        //   315: aastore        
        //   316: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   319: checkcast       Lorg/bukkit/entity/Player;
        //   322: goto            333
        //   325: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: aload_0        
        //   330: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_f:Lorg/bukkit/entity/Player;
        //   333: putfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_P:Lorg/bukkit/entity/Player;
        //   336: aload_0        
        //   337: aload           4
        //   339: lload           7
        //   341: iconst_1       
        //   342: anewarray       Ljava/lang/Object;
        //   345: dup_x2         
        //   346: dup_x2         
        //   347: pop            
        //   348: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   351: iconst_0       
        //   352: swap           
        //   353: aastore        
        //   354: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   357: checkcast       Lorg/bukkit/entity/Player;
        //   360: putfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_f:Lorg/bukkit/entity/Player;
        //   363: lload_2        
        //   364: lconst_0       
        //   365: lcmp           
        //   366: ifle            411
        //   369: aload_0        
        //   370: aload           9
        //   372: ifnull          407
        //   375: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_f:Lorg/bukkit/entity/Player;
        //   378: aload_0        
        //   379: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_P:Lorg/bukkit/entity/Player;
        //   382: if_acmpeq       406
        //   385: goto            392
        //   388: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   391: athrow         
        //   392: aload_0        
        //   393: getfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_I:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   396: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.clear:()V
        //   399: goto            406
        //   402: invokestatic    me/frep/vulcan/spigot/Vulcan_QG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   405: athrow         
        //   406: aload_0        
        //   407: iconst_0       
        //   408: putfield        me/frep/vulcan/spigot/Vulcan_QG.Vulcan_R:I
        //   411: return         
        //    StackMapTable: 00 1A FF 00 51 00 07 07 00 02 07 00 4C 04 07 00 2F 04 04 07 00 4E 00 01 07 00 2D 03 53 07 00 2D 03 41 07 00 2F 58 07 00 2D 03 6C 07 00 2D 03 74 07 00 2D 03 53 07 00 89 4F 07 00 2D FF 00 03 00 07 07 00 02 07 00 4C 04 07 00 2F 04 04 07 00 4E 00 02 07 00 02 07 00 02 48 07 00 2D 43 07 00 02 59 07 00 2D 43 07 00 02 FF 00 00 00 07 07 00 02 07 00 4C 04 07 00 2F 04 04 07 00 4E 00 02 07 00 02 07 00 02 FF 00 02 00 07 07 00 02 07 00 4C 04 07 00 2F 04 04 07 00 4E 00 02 07 00 02 07 00 77 76 07 00 2D 03 49 07 00 2D 03 40 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     78     81     85     Ljava/lang/RuntimeException;
        //  54     102    105    109    Ljava/lang/RuntimeException;
        //  111    136    136    140    Ljava/lang/RuntimeException;
        //  140    182    185    189    Ljava/lang/RuntimeException;
        //  179    239    242    246    Ljava/lang/RuntimeException;
        //  266    279    282    286    Ljava/lang/RuntimeException;
        //  272    292    295    299    Ljava/lang/RuntimeException;
        //  286    325    325    329    Ljava/lang/RuntimeException;
        //  333    385    388    392    Ljava/lang/RuntimeException;
        //  375    399    402    406    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0286:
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
    
    public void Vulcan_F(final Object[] array) {
        final WrappedPacketOutEntity wrappedPacketOutEntity = (WrappedPacketOutEntity)array[0];
        final long n = Vulcan_QG.a ^ (long)array[1];
        final long l = n ^ 0xAB911DF565AL;
        final long i = n ^ 0x65659148EEC7L;
        final long j = n ^ 0x481B62737D55L;
        final long k = n ^ 0x4261BF530C58L;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        Player player2 = null;
        Label_0079: {
            Player player;
            try {
                player = (player2 = this.Vulcan_f);
                if (vulcan_D == null) {
                    break Label_0079;
                }
                if (player != null) {
                    break Label_0079;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (player == null) {
                    return;
                }
                player2 = this.Vulcan_f;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (player2.getEntityId() == wrappedPacketOutEntity.Vulcan_M(new Object[] { l })) {
            final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { this.Vulcan_f });
            try {
                if (vulcan_x == null) {
                    return;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
            this.Vulcan_I.add(new Vulcan_se(new Location(vulcan_x.Vulcan_h(new Object[0]).getWorld(), vulcan_x.Vulcan_p(new Object[0]).Vulcan_u(new Object[0]) - wrappedPacketOutEntity.Vulcan_t(new Object[] { i }), vulcan_x.Vulcan_p(new Object[0]).Vulcan_l(new Object[0]) - wrappedPacketOutEntity.Vulcan_n(new Object[] { j }), vulcan_x.Vulcan_p(new Object[0]).Vulcan_K(new Object[0]) - wrappedPacketOutEntity.Vulcan_N(new Object[] { k })), Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0])));
        }
    }
    
    public void Vulcan__(final Object[] array) {
        this.Vulcan_I.clear();
    }
    
    public void Vulcan_a(final Object[] array) {
        this.Vulcan_V = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_m(final Object[] array) {
        this.Vulcan_K = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public int Vulcan_Z(final Object[] array) {
        return Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - this.Vulcan_V;
    }
    
    public int Vulcan_l(final Object[] array) {
        return Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - this.Vulcan_K;
    }
    
    public void Vulcan_x(final Object[] array) {
        final long n = Vulcan_QG.a ^ (long)array[0];
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        ++this.Vulcan_R;
        final String[] array2 = vulcan_D;
        Vulcan_QG vulcan_QG = null;
        Label_0055: {
            try {
                vulcan_QG = this;
                if (array2 == null) {
                    break Label_0055;
                }
                final Vulcan_sR vulcan_sR = this.Vulcan_I;
                final boolean b = vulcan_sR.isEmpty();
                if (!b) {
                    break Label_0055;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_sR vulcan_sR = this.Vulcan_I;
                final boolean b = vulcan_sR.isEmpty();
                if (b) {
                    return;
                }
                vulcan_QG = this;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (vulcan_QG.Vulcan_f != null) {
            this.Vulcan_a = this.Vulcan_T.Vulcan_R(new Object[0]).Vulcan_E(new Object[0]).stream().filter(Vulcan_QG::lambda$handleFlying$0).mapToDouble(Vulcan_QG::lambda$handleFlying$1).min().orElse(-1.0);
        }
    }
    
    public Vulcan_eR Vulcan_G(final Object[] array) {
        return this.Vulcan_T;
    }
    
    public int Vulcan_S(final Object[] array) {
        return this.Vulcan_R;
    }
    
    public int Vulcan_G(final Object[] array) {
        return this.Vulcan_V;
    }
    
    public int Vulcan_R(final Object[] array) {
        return this.Vulcan_K;
    }
    
    public int Vulcan_L(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public Entity Vulcan_d(final Object[] array) {
        return this.Vulcan_F;
    }
    
    public Player Vulcan_N(final Object[] array) {
        return this.Vulcan_f;
    }
    
    public Player Vulcan_O(final Object[] array) {
        return this.Vulcan_P;
    }
    
    public double Vulcan_k(final Object[] array) {
        return this.Vulcan_X;
    }
    
    public double Vulcan_u(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public Vulcan_sR Vulcan_E(final Object[] array) {
        return this.Vulcan_I;
    }
    
    private static double lambda$handleFlying$1(final Vector vector, final Vulcan_se vulcan_se) {
        return vector.distance(((Location)vulcan_se.Vulcan_v(new Object[0])).toVector().setY(0)) - 0.52;
    }
    
    private static boolean lambda$handleFlying$0(final int n, final int n2, final Vulcan_se vulcan_se) {
        final long n3 = Vulcan_QG.a ^ 0x1F3E48FC55ECL;
        final String[] vulcan_D = Vulcan_QO.Vulcan_D();
        int abs = 0;
        Label_0050: {
            int n4;
            try {
                n4 = (abs = Math.abs(n - (int)vulcan_se.Vulcan_d(new Object[0]) - n2));
                if (vulcan_D == null) {
                    return abs != 0;
                }
                final int n5 = 3;
                if (n4 < n5) {
                    break Label_0050;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n5 = 3;
                if (n4 >= n5) {
                    return false;
                }
                abs = 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return abs != 0;
        abs = 0;
        return abs != 0;
    }
    
    public static void Vulcan_O(final int vulcan_Q) {
        Vulcan_QG.Vulcan_Q = vulcan_Q;
    }
    
    public static int Vulcan_y() {
        return Vulcan_QG.Vulcan_Q;
    }
    
    public static int Vulcan_j() {
        final int vulcan_y = Vulcan_y();
        try {
            if (vulcan_y == 0) {
                return 42;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-1063410138382755219L, -6286840446192315436L, MethodHandles.lookup().lookupClass()).a(48649643739066L);
        if (Vulcan_y() != 0) {
            Vulcan_O(36);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
