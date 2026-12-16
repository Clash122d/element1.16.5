// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.speed;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.UUID;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Speed", type = 'E', complexType = "Prediction", description = "Invalid friction.")
public class SpeedE extends AbstractCheck
{
    public final UUID Vulcan_a;
    private static String[] Vulcan_U;
    private static final long b;
    private static final String d;
    
    public SpeedE(final Vulcan_eR vulcan_eR) {
        final long n = SpeedE.b ^ 0xCABAF97D23EL;
        final String[] vulcan_Y = Vulcan_Y();
        super(vulcan_eR);
        final String[] array = vulcan_Y;
        this.Vulcan_a = UUID.fromString(SpeedE.d);
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          73208193498323
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          101805075176407
        //    32: lxor           
        //    33: lstore          7
        //    35: pop2           
        //    36: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_Y:()[Ljava/lang/String;
        //    39: astore          9
        //    41: aload           4
        //    43: lload           5
        //    45: iconst_1       
        //    46: anewarray       Ljava/lang/Object;
        //    49: dup_x2         
        //    50: dup_x2         
        //    51: pop            
        //    52: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    55: iconst_0       
        //    56: swap           
        //    57: aastore        
        //    58: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    61: aload           9
        //    63: ifnonnull       91
        //    66: ifeq            938
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: aload_0        
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_i:([Ljava/lang/Object;)Z
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload           9
        //    93: ifnonnull       133
        //    96: ifne            938
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_0        
        //   107: aload           9
        //   109: ifnonnull       137
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: iconst_0       
        //   120: anewarray       Ljava/lang/Object;
        //   123: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_n:([Ljava/lang/Object;)Z
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: ifne            938
        //   136: aload_0        
        //   137: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   140: iconst_0       
        //   141: anewarray       Ljava/lang/Object;
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   154: dstore          10
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   167: iconst_0       
        //   168: anewarray       Ljava/lang/Object;
        //   171: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   174: dstore          12
        //   176: dload           12
        //   178: ldc2_w          0.9100000262260437
        //   181: dmul           
        //   182: dstore          14
        //   184: aload_0        
        //   185: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   188: iconst_0       
        //   189: anewarray       Ljava/lang/Object;
        //   192: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   195: iconst_0       
        //   196: anewarray       Ljava/lang/Object;
        //   199: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan__:([Ljava/lang/Object;)I
        //   202: aload           9
        //   204: ifnonnull       362
        //   207: bipush          10
        //   209: if_icmpge       326
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: dload           14
        //   221: ldc2_w          0.05
        //   224: dadd           
        //   225: dstore          14
        //   227: aload_0        
        //   228: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   231: iconst_0       
        //   232: anewarray       Ljava/lang/Object;
        //   235: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   238: iconst_0       
        //   239: anewarray       Ljava/lang/Object;
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)I
        //   245: aload           9
        //   247: ifnonnull       362
        //   250: bipush          10
        //   252: if_icmpge       326
        //   255: goto            262
        //   258: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: aload_0        
        //   263: iconst_1       
        //   264: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   267: dup            
        //   268: iconst_0       
        //   269: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   272: aastore        
        //   273: lload           7
        //   275: iconst_2       
        //   276: anewarray       Ljava/lang/Object;
        //   279: dup_x2         
        //   280: dup_x2         
        //   281: pop            
        //   282: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   285: iconst_1       
        //   286: swap           
        //   287: aastore        
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_0       
        //   291: swap           
        //   292: aastore        
        //   293: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_H:([Ljava/lang/Object;)Z
        //   296: aload           9
        //   298: ifnonnull       362
        //   301: goto            308
        //   304: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   307: athrow         
        //   308: ifeq            326
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: dload           14
        //   320: ldc2_w          0.1
        //   323: dadd           
        //   324: dstore          14
        //   326: aload_0        
        //   327: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   330: aload           9
        //   332: lload_2        
        //   333: lconst_0       
        //   334: lcmp           
        //   335: iflt            381
        //   338: ifnonnull       377
        //   341: iconst_0       
        //   342: anewarray       Ljava/lang/Object;
        //   345: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   348: iconst_0       
        //   349: anewarray       Ljava/lang/Object;
        //   352: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y9:([Ljava/lang/Object;)Z
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: ifeq            373
        //   365: dload           14
        //   367: ldc2_w          0.6000000238418579
        //   370: dmul           
        //   371: dstore          14
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   377: iconst_0       
        //   378: anewarray       Ljava/lang/Object;
        //   381: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   384: iconst_0       
        //   385: anewarray       Ljava/lang/Object;
        //   388: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //   391: astore          16
        //   393: aload           16
        //   395: aload           9
        //   397: lload_2        
        //   398: lconst_0       
        //   399: lcmp           
        //   400: ifle            422
        //   403: ifnonnull       418
        //   406: ifnull          482
        //   409: goto            416
        //   412: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   415: athrow         
        //   416: aload           16
        //   418: iconst_0       
        //   419: anewarray       Ljava/lang/Object;
        //   422: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   425: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   428: dstore          17
        //   430: aload           16
        //   432: iconst_0       
        //   433: anewarray       Ljava/lang/Object;
        //   436: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   439: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   442: dstore          19
        //   444: dload           14
        //   446: ldc2_w          0.05
        //   449: dload           17
        //   451: dload           19
        //   453: iconst_2       
        //   454: anewarray       Ljava/lang/Object;
        //   457: dup_x2         
        //   458: dup_x2         
        //   459: pop            
        //   460: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   463: iconst_1       
        //   464: swap           
        //   465: aastore        
        //   466: dup_x2         
        //   467: dup_x2         
        //   468: pop            
        //   469: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   472: iconst_0       
        //   473: swap           
        //   474: aastore        
        //   475: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   478: dadd           
        //   479: dadd           
        //   480: dstore          14
        //   482: aload_0        
        //   483: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   486: iconst_0       
        //   487: anewarray       Ljava/lang/Object;
        //   490: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   493: iconst_0       
        //   494: anewarray       Ljava/lang/Object;
        //   497: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yu:([Ljava/lang/Object;)Z
        //   500: aload           9
        //   502: lload_2        
        //   503: lconst_0       
        //   504: lcmp           
        //   505: iflt            554
        //   508: ifnonnull       546
        //   511: ifeq            694
        //   514: goto            521
        //   517: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: aload_0        
        //   522: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   525: iconst_0       
        //   526: anewarray       Ljava/lang/Object;
        //   529: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   532: iconst_0       
        //   533: anewarray       Ljava/lang/Object;
        //   536: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   539: goto            546
        //   542: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   545: athrow         
        //   546: lload_2        
        //   547: lconst_0       
        //   548: lcmp           
        //   549: iflt            646
        //   552: aload           9
        //   554: ifnonnull       646
        //   557: ifne            621
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: aload_0        
        //   568: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   571: iconst_0       
        //   572: anewarray       Ljava/lang/Object;
        //   575: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   578: iconst_0       
        //   579: anewarray       Ljava/lang/Object;
        //   582: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   585: lload_2        
        //   586: lconst_0       
        //   587: lcmp           
        //   588: iflt            662
        //   591: dconst_0       
        //   592: aload           9
        //   594: ifnonnull       661
        //   597: goto            604
        //   600: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   603: athrow         
        //   604: lload_2        
        //   605: lconst_0       
        //   606: lcmp           
        //   607: ifle            654
        //   610: dcmpl          
        //   611: ifge            649
        //   614: goto            621
        //   617: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   620: athrow         
        //   621: aload_0        
        //   622: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   625: iconst_0       
        //   626: anewarray       Ljava/lang/Object;
        //   629: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   632: iconst_0       
        //   633: anewarray       Ljava/lang/Object;
        //   636: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   639: goto            646
        //   642: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   645: athrow         
        //   646: ifge            664
        //   649: dload           14
        //   651: ldc2_w          0.20000000298023224
        //   654: goto            661
        //   657: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   660: athrow         
        //   661: dadd           
        //   662: dstore          14
        //   664: dload           14
        //   666: ldc             0.021160277
        //   668: ldc2_w          0.546000063419342
        //   671: ldc2_w          3.0
        //   674: invokestatic    java/lang/Math.pow:(DD)D
        //   677: d2f            
        //   678: fdiv           
        //   679: f2d            
        //   680: dadd           
        //   681: lload_2        
        //   682: lconst_0       
        //   683: lcmp           
        //   684: ifle            707
        //   687: dstore          14
        //   689: aload           9
        //   691: ifnull          702
        //   694: dload           14
        //   696: ldc2_w          0.025999998673796654
        //   699: dadd           
        //   700: dstore          14
        //   702: dload           10
        //   704: dload           14
        //   706: dsub           
        //   707: dstore          17
        //   709: ldc2_w          0.2625
        //   712: ldc2_w          0.10000000149011612
        //   715: aload_0        
        //   716: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   719: iconst_0       
        //   720: anewarray       Ljava/lang/Object;
        //   723: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   726: iconst_0       
        //   727: anewarray       Ljava/lang/Object;
        //   730: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   733: lload_2        
        //   734: lconst_0       
        //   735: lcmp           
        //   736: iflt            779
        //   739: aload           9
        //   741: ifnonnull       779
        //   744: ifeq            792
        //   747: goto            754
        //   750: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   753: athrow         
        //   754: aload_0        
        //   755: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   758: iconst_0       
        //   759: anewarray       Ljava/lang/Object;
        //   762: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   765: iconst_0       
        //   766: anewarray       Ljava/lang/Object;
        //   769: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yu:([Ljava/lang/Object;)Z
        //   772: goto            779
        //   775: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   778: athrow         
        //   779: ifeq            792
        //   782: ldc2_w          2.0
        //   785: goto            795
        //   788: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   791: athrow         
        //   792: ldc2_w          1.125
        //   795: dmul           
        //   796: invokestatic    java/lang/Math.max:(DD)D
        //   799: dstore          19
        //   801: dload           17
        //   803: ldc2_w          1.0E-4
        //   806: dcmpl          
        //   807: aload           9
        //   809: lload_2        
        //   810: lconst_0       
        //   811: lcmp           
        //   812: iflt            842
        //   815: ifnonnull       840
        //   818: ifle            859
        //   821: goto            828
        //   824: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   827: athrow         
        //   828: dload           10
        //   830: dload           19
        //   832: dcmpl          
        //   833: goto            840
        //   836: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   839: athrow         
        //   840: aload           9
        //   842: ifnonnull       856
        //   845: ifle            859
        //   848: goto            855
        //   851: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   854: athrow         
        //   855: iconst_1       
        //   856: goto            860
        //   859: iconst_0       
        //   860: istore          21
        //   862: aload_0        
        //   863: iconst_4       
        //   864: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   867: dup            
        //   868: iconst_0       
        //   869: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   872: aastore        
        //   873: dup            
        //   874: iconst_1       
        //   875: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   878: aastore        
        //   879: dup            
        //   880: iconst_2       
        //   881: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   884: aastore        
        //   885: dup            
        //   886: iconst_3       
        //   887: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   890: aastore        
        //   891: lload           7
        //   893: iconst_2       
        //   894: anewarray       Ljava/lang/Object;
        //   897: dup_x2         
        //   898: dup_x2         
        //   899: pop            
        //   900: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   903: iconst_1       
        //   904: swap           
        //   905: aastore        
        //   906: dup_x1         
        //   907: swap           
        //   908: iconst_0       
        //   909: swap           
        //   910: aastore        
        //   911: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_H:([Ljava/lang/Object;)Z
        //   914: istore          22
        //   916: iload           21
        //   918: aload           9
        //   920: ifnonnull       935
        //   923: ifeq            938
        //   926: goto            933
        //   929: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   932: athrow         
        //   933: iload           22
        //   935: ifne            938
        //   938: return         
        //    StackMapTable: 00 49 FF 00 48 00 07 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 00 01 07 00 3B 03 4A 07 00 3B 43 01 4A 07 00 3B 03 48 07 00 3B 43 07 00 02 49 07 00 3B 43 01 43 07 00 02 FF 00 4D 00 0A 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 00 01 07 00 3B 03 66 07 00 3B 03 69 07 00 3B 43 01 45 07 00 3B 03 07 5F 07 00 3B 43 01 0A 43 07 00 36 FF 00 03 00 0A 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 00 02 07 00 36 07 00 53 FF 00 1E 00 0B 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 00 01 07 00 3B 03 41 07 00 93 FF 00 03 00 0B 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 00 02 07 00 93 07 00 53 3B 62 07 00 3B 03 54 07 00 3B 43 01 FF 00 07 00 0B 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 00 02 01 07 00 37 48 07 00 3B 03 60 07 00 3B FF 00 03 00 0B 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 00 02 03 03 4C 07 00 3B 03 54 07 00 3B 43 01 02 FF 00 04 00 0B 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 00 02 03 03 42 07 00 3B FF 00 03 00 0B 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 00 02 03 03 40 03 01 1D 07 44 03 FF 00 2A 00 0C 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 00 01 07 00 3B FF 00 03 00 0C 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 00 02 03 03 54 07 00 3B FF 00 03 00 0C 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 00 03 03 03 01 48 07 00 3B FF 00 03 00 0C 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 00 02 03 03 FF 00 02 00 0C 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 00 03 03 03 03 FF 00 1C 00 0D 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 03 00 01 07 00 3B 03 47 07 00 3B 43 01 FF 00 01 00 0D 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 03 00 02 01 07 00 37 48 07 00 3B 03 40 01 02 40 01 FF 00 44 00 0F 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 03 03 03 07 00 93 03 03 01 01 00 01 07 00 3B 03 41 01 FF 00 02 00 07 07 00 02 07 00 53 04 07 00 43 04 04 07 00 37 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  41     69     72     76     Ljava/lang/RuntimeException;
        //  66     84     87     91     Ljava/lang/RuntimeException;
        //  91     99     102    106    Ljava/lang/RuntimeException;
        //  96     112    115    119    Ljava/lang/RuntimeException;
        //  106    126    129    133    Ljava/lang/RuntimeException;
        //  184    212    215    219    Ljava/lang/RuntimeException;
        //  227    255    258    262    Ljava/lang/RuntimeException;
        //  250    301    304    308    Ljava/lang/RuntimeException;
        //  262    311    314    318    Ljava/lang/RuntimeException;
        //  326    355    358    362    Ljava/lang/RuntimeException;
        //  393    409    412    416    Ljava/lang/RuntimeException;
        //  482    514    517    521    Ljava/lang/RuntimeException;
        //  511    539    542    546    Ljava/lang/RuntimeException;
        //  546    560    563    567    Ljava/lang/RuntimeException;
        //  557    597    600    604    Ljava/lang/RuntimeException;
        //  567    614    617    621    Ljava/lang/RuntimeException;
        //  604    639    642    646    Ljava/lang/RuntimeException;
        //  646    654    657    661    Ljava/lang/RuntimeException;
        //  709    747    750    754    Ljava/lang/RuntimeException;
        //  744    772    775    779    Ljava/lang/RuntimeException;
        //  779    788    788    792    Ljava/lang/RuntimeException;
        //  801    821    824    828    Ljava/lang/RuntimeException;
        //  818    833    836    840    Ljava/lang/RuntimeException;
        //  840    848    851    855    Ljava/lang/RuntimeException;
        //  916    926    929    933    Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_x(final String[] vulcan_U) {
        SpeedE.Vulcan_U = vulcan_U;
    }
    
    public static String[] Vulcan_Y() {
        return SpeedE.Vulcan_U;
    }
    
    static {
        b = Vulcan_a.a(3702162495670339649L, 8840080581767893362L, MethodHandles.lookup().lookupClass()).a(136974816263006L);
        final String[] array = null;
        final long n = SpeedE.b ^ 0x224BB8946154L;
        Vulcan_x(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        d = b(instance.doFinal("\u000f\u0002\u00973\u0017¯^\u0005,M°,h\u00cd\u00f4\u0006\u0007\u0080\u0016\u0012u@\u009f]«tU\u00f4\u00c4¹\u00ddD\u008fF\u0005\u0016\u001bg\u0019\u009b".getBytes("ISO-8859-1"))).intern();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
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
