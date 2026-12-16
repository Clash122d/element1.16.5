// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.attribute.AttributeModifier;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.UUID;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'N', experimental = true, complexType = "Ground", description = "Moving too quickly on the ground.")
public class ElytraN extends AbstractCheck
{
    public final UUID Vulcan_I;
    private static String Vulcan_s;
    private static final long b;
    private static final String[] d;
    
    public ElytraN(final Vulcan_eR vulcan_eR) {
        final long n = ElytraN.b ^ 0x59A545F64352L;
        super(vulcan_eR);
        final String vulcan_B = Vulcan_B();
        this.Vulcan_I = UUID.fromString(ElytraN.d[1]);
        if (vulcan_B == null) {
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
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          73208193498323
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          64664985577688
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           7
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    82: aload           15
        //    84: ifnull          112
        //    87: ifeq            6978
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iconst_0       
        //    99: anewarray       Ljava/lang/Object;
        //   102: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_i:([Ljava/lang/Object;)Z
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: aload           15
        //   114: lload_2        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: ifle            156
        //   120: ifnull          148
        //   123: ifne            6978
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_0        
        //   134: iconst_0       
        //   135: anewarray       Ljava/lang/Object;
        //   138: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_n:([Ljava/lang/Object;)Z
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: lload_2        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            194
        //   154: aload           15
        //   156: ifnull          194
        //   159: ifne            6978
        //   162: goto            169
        //   165: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: aload_0        
        //   170: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   173: iconst_0       
        //   174: anewarray       Ljava/lang/Object;
        //   177: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   180: iconst_0       
        //   181: anewarray       Ljava/lang/Object;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: bipush          50
        //   196: aload           15
        //   198: ifnull          256
        //   201: if_icmpgt       259
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: aload_0        
        //   212: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   215: iconst_0       
        //   216: anewarray       Ljava/lang/Object;
        //   219: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   229: aload           15
        //   231: lload_2        
        //   232: lconst_0       
        //   233: lcmp           
        //   234: iflt            280
        //   237: ifnull          278
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: bipush          50
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: if_icmple       260
        //   259: return         
        //   260: aload_0        
        //   261: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   264: iconst_0       
        //   265: anewarray       Ljava/lang/Object;
        //   268: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   271: iconst_0       
        //   272: anewarray       Ljava/lang/Object;
        //   275: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yZ:([Ljava/lang/Object;)Z
        //   278: aload           15
        //   280: ifnull          334
        //   283: ifne            333
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload_0        
        //   294: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   297: iconst_0       
        //   298: anewarray       Ljava/lang/Object;
        //   301: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   304: iconst_0       
        //   305: anewarray       Ljava/lang/Object;
        //   308: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:([Ljava/lang/Object;)Z
        //   311: aload           15
        //   313: ifnull          334
        //   316: goto            323
        //   319: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: ifeq            337
        //   326: goto            333
        //   329: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: iconst_1       
        //   334: goto            338
        //   337: iconst_0       
        //   338: istore          16
        //   340: aload_0        
        //   341: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   344: iconst_0       
        //   345: anewarray       Ljava/lang/Object;
        //   348: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   351: iconst_0       
        //   352: anewarray       Ljava/lang/Object;
        //   355: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   358: dstore          17
        //   360: aload_0        
        //   361: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   364: iconst_0       
        //   365: anewarray       Ljava/lang/Object;
        //   368: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   371: iconst_0       
        //   372: anewarray       Ljava/lang/Object;
        //   375: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   378: dstore          19
        //   380: aload_0        
        //   381: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   384: iconst_0       
        //   385: anewarray       Ljava/lang/Object;
        //   388: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   391: iconst_0       
        //   392: anewarray       Ljava/lang/Object;
        //   395: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HH:([Ljava/lang/Object;)I
        //   398: istore          21
        //   400: aload_0        
        //   401: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   404: iconst_0       
        //   405: anewarray       Ljava/lang/Object;
        //   408: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   411: iconst_0       
        //   412: anewarray       Ljava/lang/Object;
        //   415: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //   418: istore          22
        //   420: aload_0        
        //   421: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   424: iconst_0       
        //   425: anewarray       Ljava/lang/Object;
        //   428: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   431: iconst_0       
        //   432: anewarray       Ljava/lang/Object;
        //   435: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)I
        //   438: istore          23
        //   440: aload_0        
        //   441: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   444: iconst_0       
        //   445: anewarray       Ljava/lang/Object;
        //   448: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   451: iconst_0       
        //   452: anewarray       Ljava/lang/Object;
        //   455: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   458: istore          24
        //   460: aload_0        
        //   461: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   464: iconst_0       
        //   465: anewarray       Ljava/lang/Object;
        //   468: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   471: iconst_0       
        //   472: anewarray       Ljava/lang/Object;
        //   475: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   478: istore          25
        //   480: aload_0        
        //   481: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   484: iconst_0       
        //   485: anewarray       Ljava/lang/Object;
        //   488: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   491: iconst_0       
        //   492: anewarray       Ljava/lang/Object;
        //   495: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HV:([Ljava/lang/Object;)I
        //   498: istore          26
        //   500: aload_0        
        //   501: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   504: iconst_0       
        //   505: anewarray       Ljava/lang/Object;
        //   508: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)I
        //   518: istore          27
        //   520: aload_0        
        //   521: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   524: iconst_0       
        //   525: anewarray       Ljava/lang/Object;
        //   528: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   531: iconst_0       
        //   532: anewarray       Ljava/lang/Object;
        //   535: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   538: istore          28
        //   540: iload           22
        //   542: aload           15
        //   544: ifnull          567
        //   547: bipush          45
        //   549: if_icmpge       570
        //   552: goto            559
        //   555: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: iconst_1       
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: goto            571
        //   570: iconst_0       
        //   571: istore          29
        //   573: iload           23
        //   575: aload           15
        //   577: ifnull          600
        //   580: bipush          60
        //   582: if_icmpge       603
        //   585: goto            592
        //   588: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   591: athrow         
        //   592: iconst_1       
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: goto            604
        //   603: iconst_0       
        //   604: istore          30
        //   606: iload           28
        //   608: aload           15
        //   610: ifnull          633
        //   613: bipush          30
        //   615: if_icmpge       636
        //   618: goto            625
        //   621: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   624: athrow         
        //   625: iconst_1       
        //   626: goto            633
        //   629: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   632: athrow         
        //   633: goto            637
        //   636: iconst_0       
        //   637: istore          31
        //   639: aload_0        
        //   640: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   643: iconst_0       
        //   644: anewarray       Ljava/lang/Object;
        //   647: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   650: iconst_0       
        //   651: anewarray       Ljava/lang/Object;
        //   654: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Z
        //   657: istore          32
        //   659: iload           24
        //   661: aload           15
        //   663: ifnull          686
        //   666: bipush          30
        //   668: if_icmpge       689
        //   671: goto            678
        //   674: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   677: athrow         
        //   678: iconst_1       
        //   679: goto            686
        //   682: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   685: athrow         
        //   686: goto            690
        //   689: iconst_0       
        //   690: istore          33
        //   692: iload           26
        //   694: aload           15
        //   696: ifnull          719
        //   699: bipush          40
        //   701: if_icmpge       722
        //   704: goto            711
        //   707: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   710: athrow         
        //   711: iconst_1       
        //   712: goto            719
        //   715: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   718: athrow         
        //   719: goto            723
        //   722: iconst_0       
        //   723: istore          34
        //   725: aload_0        
        //   726: iconst_1       
        //   727: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   730: dup            
        //   731: iconst_0       
        //   732: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   735: aastore        
        //   736: lload           11
        //   738: iconst_2       
        //   739: anewarray       Ljava/lang/Object;
        //   742: dup_x2         
        //   743: dup_x2         
        //   744: pop            
        //   745: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   748: iconst_1       
        //   749: swap           
        //   750: aastore        
        //   751: dup_x1         
        //   752: swap           
        //   753: iconst_0       
        //   754: swap           
        //   755: aastore        
        //   756: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //   759: istore          35
        //   761: aload_0        
        //   762: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   765: iconst_0       
        //   766: anewarray       Ljava/lang/Object;
        //   769: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   772: iconst_0       
        //   773: anewarray       Ljava/lang/Object;
        //   776: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yy:([Ljava/lang/Object;)Z
        //   779: istore          36
        //   781: iload           27
        //   783: aload           15
        //   785: ifnull          808
        //   788: bipush          20
        //   790: if_icmpge       811
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: iconst_1       
        //   801: goto            808
        //   804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   807: athrow         
        //   808: goto            812
        //   811: iconst_0       
        //   812: istore          37
        //   814: aload_0        
        //   815: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   818: iconst_0       
        //   819: anewarray       Ljava/lang/Object;
        //   822: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   825: iconst_0       
        //   826: anewarray       Ljava/lang/Object;
        //   829: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HF:([Ljava/lang/Object;)I
        //   832: aload           15
        //   834: ifnull          857
        //   837: bipush          30
        //   839: if_icmpge       860
        //   842: goto            849
        //   845: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   848: athrow         
        //   849: iconst_1       
        //   850: goto            857
        //   853: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   856: athrow         
        //   857: goto            861
        //   860: iconst_0       
        //   861: istore          38
        //   863: aload_0        
        //   864: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   867: iconst_0       
        //   868: anewarray       Ljava/lang/Object;
        //   871: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   874: iconst_0       
        //   875: anewarray       Ljava/lang/Object;
        //   878: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   881: aload           15
        //   883: ifnull          906
        //   886: bipush          30
        //   888: if_icmpge       909
        //   891: goto            898
        //   894: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   897: athrow         
        //   898: iconst_1       
        //   899: goto            906
        //   902: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   905: athrow         
        //   906: goto            910
        //   909: iconst_0       
        //   910: istore          39
        //   912: aload_0        
        //   913: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   916: lload           9
        //   918: iconst_2       
        //   919: anewarray       Ljava/lang/Object;
        //   922: dup_x2         
        //   923: dup_x2         
        //   924: pop            
        //   925: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   928: iconst_1       
        //   929: swap           
        //   930: aastore        
        //   931: dup_x1         
        //   932: swap           
        //   933: iconst_0       
        //   934: swap           
        //   935: aastore        
        //   936: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)D
        //   939: dstore          40
        //   941: iload           21
        //   943: aload           15
        //   945: ifnull          3551
        //   948: tableswitch {
        //                0: 1008
        //                1: 1462
        //                2: 1826
        //                3: 2245
        //                4: 2609
        //                5: 2911
        //                6: 3127
        //                7: 3312
        //                8: 3411
        //                9: 3510
        //          default: 3549
        //        }
        //  1004: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1007: athrow         
        //  1008: dload           40
        //  1010: ldc2_w          0.323
        //  1013: dadd           
        //  1014: dstore          40
        //  1016: iload           29
        //  1018: aload           15
        //  1020: ifnull          1073
        //  1023: ifeq            1071
        //  1026: goto            1033
        //  1029: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1032: athrow         
        //  1033: iload           16
        //  1035: aload           15
        //  1037: lload_2        
        //  1038: lconst_0       
        //  1039: lcmp           
        //  1040: ifle            1075
        //  1043: ifnull          1073
        //  1046: goto            1053
        //  1049: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1052: athrow         
        //  1053: ifne            1071
        //  1056: goto            1063
        //  1059: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1062: athrow         
        //  1063: dload           40
        //  1065: ldc2_w          0.076
        //  1068: dadd           
        //  1069: dstore          40
        //  1071: iload           30
        //  1073: aload           15
        //  1075: lload_2        
        //  1076: lconst_0       
        //  1077: lcmp           
        //  1078: iflt            1106
        //  1081: ifnull          1104
        //  1084: ifeq            1102
        //  1087: goto            1094
        //  1090: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1093: athrow         
        //  1094: dload           40
        //  1096: ldc2_w          0.08
        //  1099: dadd           
        //  1100: dstore          40
        //  1102: iload           32
        //  1104: aload           15
        //  1106: lload_2        
        //  1107: lconst_0       
        //  1108: lcmp           
        //  1109: iflt            1137
        //  1112: ifnull          1135
        //  1115: ifeq            1133
        //  1118: goto            1125
        //  1121: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1124: athrow         
        //  1125: dload           40
        //  1127: ldc2_w          0.35
        //  1130: dadd           
        //  1131: dstore          40
        //  1133: iload           29
        //  1135: aload           15
        //  1137: ifnull          1190
        //  1140: ifeq            1188
        //  1143: goto            1150
        //  1146: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1149: athrow         
        //  1150: iload           30
        //  1152: aload           15
        //  1154: lload_2        
        //  1155: lconst_0       
        //  1156: lcmp           
        //  1157: iflt            1192
        //  1160: ifnull          1190
        //  1163: goto            1170
        //  1166: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1169: athrow         
        //  1170: ifeq            1188
        //  1173: goto            1180
        //  1176: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1179: athrow         
        //  1180: dload           40
        //  1182: ldc2_w          0.35
        //  1185: dadd           
        //  1186: dstore          40
        //  1188: iload           33
        //  1190: aload           15
        //  1192: lload_2        
        //  1193: lconst_0       
        //  1194: lcmp           
        //  1195: iflt            1223
        //  1198: ifnull          1221
        //  1201: ifeq            1219
        //  1204: goto            1211
        //  1207: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1210: athrow         
        //  1211: dload           40
        //  1213: ldc2_w          0.05
        //  1216: dadd           
        //  1217: dstore          40
        //  1219: iload           34
        //  1221: aload           15
        //  1223: ifnull          1276
        //  1226: ifeq            1274
        //  1229: goto            1236
        //  1232: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1235: athrow         
        //  1236: iload           30
        //  1238: aload           15
        //  1240: lload_2        
        //  1241: lconst_0       
        //  1242: lcmp           
        //  1243: iflt            1278
        //  1246: ifnull          1276
        //  1249: goto            1256
        //  1252: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1255: athrow         
        //  1256: ifeq            1274
        //  1259: goto            1266
        //  1262: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1265: athrow         
        //  1266: dload           40
        //  1268: ldc2_w          0.6
        //  1271: dadd           
        //  1272: dstore          40
        //  1274: iload           36
        //  1276: aload           15
        //  1278: lload_2        
        //  1279: lconst_0       
        //  1280: lcmp           
        //  1281: iflt            1309
        //  1284: ifnull          1307
        //  1287: ifeq            1305
        //  1290: goto            1297
        //  1293: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1296: athrow         
        //  1297: dload           40
        //  1299: ldc2_w          0.04
        //  1302: dadd           
        //  1303: dstore          40
        //  1305: iload           23
        //  1307: aload           15
        //  1309: ifnull          1362
        //  1312: ifne            1360
        //  1315: goto            1322
        //  1318: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1321: athrow         
        //  1322: iload           36
        //  1324: aload           15
        //  1326: lload_2        
        //  1327: lconst_0       
        //  1328: lcmp           
        //  1329: iflt            1364
        //  1332: ifnull          1362
        //  1335: goto            1342
        //  1338: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1341: athrow         
        //  1342: ifeq            1360
        //  1345: goto            1352
        //  1348: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1351: athrow         
        //  1352: dload           40
        //  1354: ldc2_w          0.1
        //  1357: dadd           
        //  1358: dstore          40
        //  1360: iload           34
        //  1362: aload           15
        //  1364: lload_2        
        //  1365: lconst_0       
        //  1366: lcmp           
        //  1367: iflt            1395
        //  1370: ifnull          1393
        //  1373: ifeq            1391
        //  1376: goto            1383
        //  1379: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1382: athrow         
        //  1383: dload           40
        //  1385: ldc2_w          0.1
        //  1388: dadd           
        //  1389: dstore          40
        //  1391: iload           37
        //  1393: aload           15
        //  1395: lload_2        
        //  1396: lconst_0       
        //  1397: lcmp           
        //  1398: iflt            1430
        //  1401: ifnull          1428
        //  1404: ifeq            1422
        //  1407: goto            1414
        //  1410: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1413: athrow         
        //  1414: dload           40
        //  1416: ldc2_w          0.1
        //  1419: dadd           
        //  1420: dstore          40
        //  1422: dload           19
        //  1424: ldc2_w          0.41999998688697815
        //  1427: dcmpl          
        //  1428: aload           15
        //  1430: ifnull          3551
        //  1433: ifne            3549
        //  1436: goto            1443
        //  1439: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1442: athrow         
        //  1443: dload           40
        //  1445: ldc2_w          0.03
        //  1448: dadd           
        //  1449: dstore          40
        //  1451: lload_2        
        //  1452: lconst_0       
        //  1453: lcmp           
        //  1454: ifle            1470
        //  1457: aload           15
        //  1459: ifnonnull       3549
        //  1462: dload           40
        //  1464: ldc2_w          0.025
        //  1467: dadd           
        //  1468: dstore          40
        //  1470: iload           29
        //  1472: aload           15
        //  1474: ifnull          1527
        //  1477: ifeq            1525
        //  1480: goto            1487
        //  1483: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1486: athrow         
        //  1487: iload           16
        //  1489: aload           15
        //  1491: lload_2        
        //  1492: lconst_0       
        //  1493: lcmp           
        //  1494: iflt            1529
        //  1497: ifnull          1527
        //  1500: goto            1507
        //  1503: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1506: athrow         
        //  1507: ifne            1525
        //  1510: goto            1517
        //  1513: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1516: athrow         
        //  1517: dload           40
        //  1519: ldc2_w          0.0728
        //  1522: dadd           
        //  1523: dstore          40
        //  1525: iload           30
        //  1527: aload           15
        //  1529: lload_2        
        //  1530: lconst_0       
        //  1531: lcmp           
        //  1532: ifle            1560
        //  1535: ifnull          1558
        //  1538: ifeq            1556
        //  1541: goto            1548
        //  1544: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1547: athrow         
        //  1548: dload           40
        //  1550: ldc2_w          0.1
        //  1553: dadd           
        //  1554: dstore          40
        //  1556: iload           32
        //  1558: aload           15
        //  1560: lload_2        
        //  1561: lconst_0       
        //  1562: lcmp           
        //  1563: iflt            1591
        //  1566: ifnull          1589
        //  1569: ifeq            1587
        //  1572: goto            1579
        //  1575: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1578: athrow         
        //  1579: dload           40
        //  1581: ldc2_w          0.35
        //  1584: dadd           
        //  1585: dstore          40
        //  1587: iload           29
        //  1589: aload           15
        //  1591: ifnull          1644
        //  1594: ifeq            1642
        //  1597: goto            1604
        //  1600: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1603: athrow         
        //  1604: iload           30
        //  1606: aload           15
        //  1608: lload_2        
        //  1609: lconst_0       
        //  1610: lcmp           
        //  1611: iflt            1646
        //  1614: ifnull          1644
        //  1617: goto            1624
        //  1620: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1623: athrow         
        //  1624: ifeq            1642
        //  1627: goto            1634
        //  1630: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1633: athrow         
        //  1634: dload           40
        //  1636: ldc2_w          0.45
        //  1639: dadd           
        //  1640: dstore          40
        //  1642: iload           33
        //  1644: aload           15
        //  1646: lload_2        
        //  1647: lconst_0       
        //  1648: lcmp           
        //  1649: ifle            1677
        //  1652: ifnull          1675
        //  1655: ifeq            1673
        //  1658: goto            1665
        //  1661: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1664: athrow         
        //  1665: dload           40
        //  1667: ldc2_w          0.05
        //  1670: dadd           
        //  1671: dstore          40
        //  1673: iload           34
        //  1675: aload           15
        //  1677: ifnull          1730
        //  1680: ifeq            1728
        //  1683: goto            1690
        //  1686: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1689: athrow         
        //  1690: iload           30
        //  1692: aload           15
        //  1694: lload_2        
        //  1695: lconst_0       
        //  1696: lcmp           
        //  1697: iflt            1732
        //  1700: ifnull          1730
        //  1703: goto            1710
        //  1706: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1709: athrow         
        //  1710: ifeq            1728
        //  1713: goto            1720
        //  1716: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1719: athrow         
        //  1720: dload           40
        //  1722: ldc2_w          0.55
        //  1725: dadd           
        //  1726: dstore          40
        //  1728: iload           36
        //  1730: aload           15
        //  1732: lload_2        
        //  1733: lconst_0       
        //  1734: lcmp           
        //  1735: ifle            1763
        //  1738: ifnull          1761
        //  1741: ifeq            1759
        //  1744: goto            1751
        //  1747: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1750: athrow         
        //  1751: dload           40
        //  1753: ldc2_w          0.15
        //  1756: dadd           
        //  1757: dstore          40
        //  1759: iload           34
        //  1761: aload           15
        //  1763: lload_2        
        //  1764: lconst_0       
        //  1765: lcmp           
        //  1766: ifle            1794
        //  1769: ifnull          1792
        //  1772: ifeq            1790
        //  1775: goto            1782
        //  1778: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1781: athrow         
        //  1782: dload           40
        //  1784: ldc2_w          0.1
        //  1787: dadd           
        //  1788: dstore          40
        //  1790: iload           37
        //  1792: aload           15
        //  1794: ifnull          3551
        //  1797: ifeq            3549
        //  1800: goto            1807
        //  1803: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1806: athrow         
        //  1807: dload           40
        //  1809: ldc2_w          0.1
        //  1812: dadd           
        //  1813: dstore          40
        //  1815: lload_2        
        //  1816: lconst_0       
        //  1817: lcmp           
        //  1818: ifle            1834
        //  1821: aload           15
        //  1823: ifnonnull       3549
        //  1826: dload           40
        //  1828: ldc2_w          0.134
        //  1831: dadd           
        //  1832: dstore          40
        //  1834: iload           29
        //  1836: aload           15
        //  1838: ifnull          1891
        //  1841: ifeq            1889
        //  1844: goto            1851
        //  1847: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1850: athrow         
        //  1851: iload           16
        //  1853: aload           15
        //  1855: lload_2        
        //  1856: lconst_0       
        //  1857: lcmp           
        //  1858: ifle            1893
        //  1861: ifnull          1891
        //  1864: goto            1871
        //  1867: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1870: athrow         
        //  1871: ifne            1889
        //  1874: goto            1881
        //  1877: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1880: athrow         
        //  1881: dload           40
        //  1883: ldc2_w          0.06694
        //  1886: dadd           
        //  1887: dstore          40
        //  1889: iload           30
        //  1891: aload           15
        //  1893: lload_2        
        //  1894: lconst_0       
        //  1895: lcmp           
        //  1896: iflt            1924
        //  1899: ifnull          1922
        //  1902: ifeq            1920
        //  1905: goto            1912
        //  1908: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1911: athrow         
        //  1912: dload           40
        //  1914: ldc2_w          0.08
        //  1917: dadd           
        //  1918: dstore          40
        //  1920: iload           31
        //  1922: aload           15
        //  1924: lload_2        
        //  1925: lconst_0       
        //  1926: lcmp           
        //  1927: iflt            1955
        //  1930: ifnull          1953
        //  1933: ifeq            1951
        //  1936: goto            1943
        //  1939: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1942: athrow         
        //  1943: dload           40
        //  1945: ldc2_w          0.04
        //  1948: dadd           
        //  1949: dstore          40
        //  1951: iload           32
        //  1953: aload           15
        //  1955: lload_2        
        //  1956: lconst_0       
        //  1957: lcmp           
        //  1958: ifle            1986
        //  1961: ifnull          1984
        //  1964: ifeq            1982
        //  1967: goto            1974
        //  1970: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1973: athrow         
        //  1974: dload           40
        //  1976: ldc2_w          0.35
        //  1979: dadd           
        //  1980: dstore          40
        //  1982: iload           29
        //  1984: aload           15
        //  1986: ifnull          2039
        //  1989: ifeq            2037
        //  1992: goto            1999
        //  1995: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1998: athrow         
        //  1999: iload           30
        //  2001: aload           15
        //  2003: lload_2        
        //  2004: lconst_0       
        //  2005: lcmp           
        //  2006: iflt            2041
        //  2009: ifnull          2039
        //  2012: goto            2019
        //  2015: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2018: athrow         
        //  2019: ifeq            2037
        //  2022: goto            2029
        //  2025: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2028: athrow         
        //  2029: dload           40
        //  2031: ldc2_w          0.4
        //  2034: dadd           
        //  2035: dstore          40
        //  2037: iload           34
        //  2039: aload           15
        //  2041: ifnull          2094
        //  2044: ifeq            2092
        //  2047: goto            2054
        //  2050: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2053: athrow         
        //  2054: iload           30
        //  2056: aload           15
        //  2058: lload_2        
        //  2059: lconst_0       
        //  2060: lcmp           
        //  2061: ifle            2096
        //  2064: ifnull          2094
        //  2067: goto            2074
        //  2070: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2073: athrow         
        //  2074: ifeq            2092
        //  2077: goto            2084
        //  2080: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2083: athrow         
        //  2084: dload           40
        //  2086: ldc2_w          0.55
        //  2089: dadd           
        //  2090: dstore          40
        //  2092: iload           36
        //  2094: aload           15
        //  2096: lload_2        
        //  2097: lconst_0       
        //  2098: lcmp           
        //  2099: iflt            2127
        //  2102: ifnull          2125
        //  2105: ifeq            2123
        //  2108: goto            2115
        //  2111: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2114: athrow         
        //  2115: dload           40
        //  2117: ldc2_w          0.15
        //  2120: dadd           
        //  2121: dstore          40
        //  2123: iload           34
        //  2125: aload           15
        //  2127: lload_2        
        //  2128: lconst_0       
        //  2129: lcmp           
        //  2130: ifle            2158
        //  2133: ifnull          2156
        //  2136: ifeq            2154
        //  2139: goto            2146
        //  2142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2145: athrow         
        //  2146: dload           40
        //  2148: ldc2_w          0.1
        //  2151: dadd           
        //  2152: dstore          40
        //  2154: iload           23
        //  2156: aload           15
        //  2158: ifnull          2211
        //  2161: ifne            2209
        //  2164: goto            2171
        //  2167: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2170: athrow         
        //  2171: iload           36
        //  2173: aload           15
        //  2175: lload_2        
        //  2176: lconst_0       
        //  2177: lcmp           
        //  2178: ifle            2213
        //  2181: ifnull          2211
        //  2184: goto            2191
        //  2187: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2190: athrow         
        //  2191: ifeq            2209
        //  2194: goto            2201
        //  2197: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2200: athrow         
        //  2201: dload           40
        //  2203: ldc2_w          0.005
        //  2206: dadd           
        //  2207: dstore          40
        //  2209: iload           37
        //  2211: aload           15
        //  2213: ifnull          3551
        //  2216: ifeq            3549
        //  2219: goto            2226
        //  2222: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2225: athrow         
        //  2226: dload           40
        //  2228: ldc2_w          0.1
        //  2231: dadd           
        //  2232: dstore          40
        //  2234: lload_2        
        //  2235: lconst_0       
        //  2236: lcmp           
        //  2237: ifle            2253
        //  2240: aload           15
        //  2242: ifnonnull       3549
        //  2245: dload           40
        //  2247: ldc2_w          0.0693
        //  2250: dadd           
        //  2251: dstore          40
        //  2253: iload           29
        //  2255: aload           15
        //  2257: ifnull          2310
        //  2260: ifeq            2308
        //  2263: goto            2270
        //  2266: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2269: athrow         
        //  2270: iload           16
        //  2272: aload           15
        //  2274: lload_2        
        //  2275: lconst_0       
        //  2276: lcmp           
        //  2277: ifle            2312
        //  2280: ifnull          2310
        //  2283: goto            2290
        //  2286: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2289: athrow         
        //  2290: ifne            2308
        //  2293: goto            2300
        //  2296: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2299: athrow         
        //  2300: dload           40
        //  2302: ldc2_w          0.036
        //  2305: dadd           
        //  2306: dstore          40
        //  2308: iload           30
        //  2310: aload           15
        //  2312: lload_2        
        //  2313: lconst_0       
        //  2314: lcmp           
        //  2315: iflt            2343
        //  2318: ifnull          2341
        //  2321: ifeq            2339
        //  2324: goto            2331
        //  2327: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2330: athrow         
        //  2331: dload           40
        //  2333: ldc2_w          0.045
        //  2336: dadd           
        //  2337: dstore          40
        //  2339: iload           32
        //  2341: aload           15
        //  2343: lload_2        
        //  2344: lconst_0       
        //  2345: lcmp           
        //  2346: iflt            2374
        //  2349: ifnull          2372
        //  2352: ifeq            2370
        //  2355: goto            2362
        //  2358: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2361: athrow         
        //  2362: dload           40
        //  2364: ldc2_w          0.35
        //  2367: dadd           
        //  2368: dstore          40
        //  2370: iload           34
        //  2372: aload           15
        //  2374: ifnull          2427
        //  2377: ifeq            2425
        //  2380: goto            2387
        //  2383: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2386: athrow         
        //  2387: iload           30
        //  2389: aload           15
        //  2391: lload_2        
        //  2392: lconst_0       
        //  2393: lcmp           
        //  2394: iflt            2429
        //  2397: ifnull          2427
        //  2400: goto            2407
        //  2403: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2406: athrow         
        //  2407: ifeq            2425
        //  2410: goto            2417
        //  2413: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2416: athrow         
        //  2417: dload           40
        //  2419: ldc2_w          0.35
        //  2422: dadd           
        //  2423: dstore          40
        //  2425: iload           29
        //  2427: aload           15
        //  2429: ifnull          2482
        //  2432: ifeq            2480
        //  2435: goto            2442
        //  2438: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2441: athrow         
        //  2442: iload           30
        //  2444: aload           15
        //  2446: lload_2        
        //  2447: lconst_0       
        //  2448: lcmp           
        //  2449: ifle            2484
        //  2452: ifnull          2482
        //  2455: goto            2462
        //  2458: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2461: athrow         
        //  2462: ifeq            2480
        //  2465: goto            2472
        //  2468: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2471: athrow         
        //  2472: dload           40
        //  2474: ldc2_w          0.35
        //  2477: dadd           
        //  2478: dstore          40
        //  2480: iload           36
        //  2482: aload           15
        //  2484: lload_2        
        //  2485: lconst_0       
        //  2486: lcmp           
        //  2487: iflt            2515
        //  2490: ifnull          2513
        //  2493: ifeq            2511
        //  2496: goto            2503
        //  2499: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2502: athrow         
        //  2503: dload           40
        //  2505: ldc2_w          0.04
        //  2508: dadd           
        //  2509: dstore          40
        //  2511: iload           31
        //  2513: aload           15
        //  2515: lload_2        
        //  2516: lconst_0       
        //  2517: lcmp           
        //  2518: iflt            2546
        //  2521: ifnull          2544
        //  2524: ifeq            2542
        //  2527: goto            2534
        //  2530: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2533: athrow         
        //  2534: dload           40
        //  2536: ldc2_w          0.04
        //  2539: dadd           
        //  2540: dstore          40
        //  2542: iload           37
        //  2544: aload           15
        //  2546: lload_2        
        //  2547: lconst_0       
        //  2548: lcmp           
        //  2549: ifle            2577
        //  2552: ifnull          2575
        //  2555: ifeq            2573
        //  2558: goto            2565
        //  2561: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2564: athrow         
        //  2565: dload           40
        //  2567: ldc2_w          0.1
        //  2570: dadd           
        //  2571: dstore          40
        //  2573: iload           34
        //  2575: aload           15
        //  2577: ifnull          3551
        //  2580: ifeq            3549
        //  2583: goto            2590
        //  2586: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2589: athrow         
        //  2590: dload           40
        //  2592: ldc2_w          0.1
        //  2595: dadd           
        //  2596: dstore          40
        //  2598: lload_2        
        //  2599: lconst_0       
        //  2600: lcmp           
        //  2601: ifle            2617
        //  2604: aload           15
        //  2606: ifnonnull       3549
        //  2609: dload           40
        //  2611: ldc2_w          0.035
        //  2614: dadd           
        //  2615: dstore          40
        //  2617: iload           29
        //  2619: aload           15
        //  2621: ifnull          2674
        //  2624: ifeq            2672
        //  2627: goto            2634
        //  2630: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2633: athrow         
        //  2634: iload           16
        //  2636: aload           15
        //  2638: lload_2        
        //  2639: lconst_0       
        //  2640: lcmp           
        //  2641: iflt            2676
        //  2644: ifnull          2674
        //  2647: goto            2654
        //  2650: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2653: athrow         
        //  2654: ifne            2672
        //  2657: goto            2664
        //  2660: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2663: athrow         
        //  2664: dload           40
        //  2666: ldc2_w          0.0211
        //  2669: dadd           
        //  2670: dstore          40
        //  2672: iload           30
        //  2674: aload           15
        //  2676: lload_2        
        //  2677: lconst_0       
        //  2678: lcmp           
        //  2679: iflt            2707
        //  2682: ifnull          2705
        //  2685: ifeq            2703
        //  2688: goto            2695
        //  2691: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2694: athrow         
        //  2695: dload           40
        //  2697: ldc2_w          0.03
        //  2700: dadd           
        //  2701: dstore          40
        //  2703: iload           32
        //  2705: aload           15
        //  2707: lload_2        
        //  2708: lconst_0       
        //  2709: lcmp           
        //  2710: ifle            2738
        //  2713: ifnull          2736
        //  2716: ifeq            2734
        //  2719: goto            2726
        //  2722: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2725: athrow         
        //  2726: dload           40
        //  2728: ldc2_w          0.35
        //  2731: dadd           
        //  2732: dstore          40
        //  2734: iload           34
        //  2736: aload           15
        //  2738: lload_2        
        //  2739: lconst_0       
        //  2740: lcmp           
        //  2741: iflt            2769
        //  2744: ifnull          2767
        //  2747: ifeq            2765
        //  2750: goto            2757
        //  2753: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2756: athrow         
        //  2757: dload           40
        //  2759: ldc2_w          0.1
        //  2762: dadd           
        //  2763: dstore          40
        //  2765: iload           34
        //  2767: aload           15
        //  2769: ifnull          2822
        //  2772: ifeq            2820
        //  2775: goto            2782
        //  2778: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2781: athrow         
        //  2782: iload           30
        //  2784: aload           15
        //  2786: lload_2        
        //  2787: lconst_0       
        //  2788: lcmp           
        //  2789: iflt            2824
        //  2792: ifnull          2822
        //  2795: goto            2802
        //  2798: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2801: athrow         
        //  2802: ifeq            2820
        //  2805: goto            2812
        //  2808: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2811: athrow         
        //  2812: dload           40
        //  2814: ldc2_w          0.35
        //  2817: dadd           
        //  2818: dstore          40
        //  2820: iload           29
        //  2822: aload           15
        //  2824: ifnull          2877
        //  2827: ifeq            2875
        //  2830: goto            2837
        //  2833: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2836: athrow         
        //  2837: iload           30
        //  2839: aload           15
        //  2841: lload_2        
        //  2842: lconst_0       
        //  2843: lcmp           
        //  2844: ifle            2879
        //  2847: ifnull          2877
        //  2850: goto            2857
        //  2853: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2856: athrow         
        //  2857: ifeq            2875
        //  2860: goto            2867
        //  2863: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2866: athrow         
        //  2867: dload           40
        //  2869: ldc2_w          0.35
        //  2872: dadd           
        //  2873: dstore          40
        //  2875: iload           36
        //  2877: aload           15
        //  2879: ifnull          3551
        //  2882: ifeq            3549
        //  2885: goto            2892
        //  2888: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2891: athrow         
        //  2892: dload           40
        //  2894: ldc2_w          0.04
        //  2897: dadd           
        //  2898: dstore          40
        //  2900: lload_2        
        //  2901: lconst_0       
        //  2902: lcmp           
        //  2903: iflt            2919
        //  2906: aload           15
        //  2908: ifnonnull       3549
        //  2911: dload           40
        //  2913: ldc2_w          0.0205
        //  2916: dadd           
        //  2917: dstore          40
        //  2919: iload           29
        //  2921: aload           15
        //  2923: ifnull          2976
        //  2926: ifeq            2974
        //  2929: goto            2936
        //  2932: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2935: athrow         
        //  2936: iload           16
        //  2938: aload           15
        //  2940: lload_2        
        //  2941: lconst_0       
        //  2942: lcmp           
        //  2943: iflt            2978
        //  2946: ifnull          2976
        //  2949: goto            2956
        //  2952: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2955: athrow         
        //  2956: ifne            2974
        //  2959: goto            2966
        //  2962: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2965: athrow         
        //  2966: dload           40
        //  2968: ldc2_w          0.0231
        //  2971: dadd           
        //  2972: dstore          40
        //  2974: iload           30
        //  2976: aload           15
        //  2978: lload_2        
        //  2979: lconst_0       
        //  2980: lcmp           
        //  2981: iflt            3009
        //  2984: ifnull          3007
        //  2987: ifeq            3005
        //  2990: goto            2997
        //  2993: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2996: athrow         
        //  2997: dload           40
        //  2999: ldc2_w          0.03
        //  3002: dadd           
        //  3003: dstore          40
        //  3005: iload           32
        //  3007: aload           15
        //  3009: lload_2        
        //  3010: lconst_0       
        //  3011: lcmp           
        //  3012: ifle            3040
        //  3015: ifnull          3038
        //  3018: ifeq            3036
        //  3021: goto            3028
        //  3024: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3027: athrow         
        //  3028: dload           40
        //  3030: ldc2_w          0.35
        //  3033: dadd           
        //  3034: dstore          40
        //  3036: iload           34
        //  3038: aload           15
        //  3040: ifnull          3093
        //  3043: ifeq            3091
        //  3046: goto            3053
        //  3049: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3052: athrow         
        //  3053: iload           30
        //  3055: aload           15
        //  3057: lload_2        
        //  3058: lconst_0       
        //  3059: lcmp           
        //  3060: iflt            3095
        //  3063: ifnull          3093
        //  3066: goto            3073
        //  3069: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3072: athrow         
        //  3073: ifeq            3091
        //  3076: goto            3083
        //  3079: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3082: athrow         
        //  3083: dload           40
        //  3085: ldc2_w          0.35
        //  3088: dadd           
        //  3089: dstore          40
        //  3091: iload           36
        //  3093: aload           15
        //  3095: ifnull          3551
        //  3098: ifeq            3549
        //  3101: goto            3108
        //  3104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3107: athrow         
        //  3108: dload           40
        //  3110: ldc2_w          0.04
        //  3113: dadd           
        //  3114: dstore          40
        //  3116: lload_2        
        //  3117: lconst_0       
        //  3118: lcmp           
        //  3119: ifle            3135
        //  3122: aload           15
        //  3124: ifnonnull       3549
        //  3127: dload           40
        //  3129: ldc2_w          0.009
        //  3132: dadd           
        //  3133: dstore          40
        //  3135: iload           29
        //  3137: aload           15
        //  3139: ifnull          3192
        //  3142: ifeq            3190
        //  3145: goto            3152
        //  3148: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3151: athrow         
        //  3152: iload           16
        //  3154: aload           15
        //  3156: lload_2        
        //  3157: lconst_0       
        //  3158: lcmp           
        //  3159: ifle            3194
        //  3162: ifnull          3192
        //  3165: goto            3172
        //  3168: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3171: athrow         
        //  3172: ifne            3190
        //  3175: goto            3182
        //  3178: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3181: athrow         
        //  3182: dload           40
        //  3184: ldc2_w          0.0027
        //  3187: dadd           
        //  3188: dstore          40
        //  3190: iload           30
        //  3192: aload           15
        //  3194: lload_2        
        //  3195: lconst_0       
        //  3196: lcmp           
        //  3197: iflt            3225
        //  3200: ifnull          3223
        //  3203: ifeq            3221
        //  3206: goto            3213
        //  3209: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3212: athrow         
        //  3213: dload           40
        //  3215: ldc2_w          0.02
        //  3218: dadd           
        //  3219: dstore          40
        //  3221: iload           34
        //  3223: aload           15
        //  3225: ifnull          3278
        //  3228: ifeq            3276
        //  3231: goto            3238
        //  3234: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3237: athrow         
        //  3238: iload           30
        //  3240: aload           15
        //  3242: lload_2        
        //  3243: lconst_0       
        //  3244: lcmp           
        //  3245: ifle            3280
        //  3248: ifnull          3278
        //  3251: goto            3258
        //  3254: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3257: athrow         
        //  3258: ifeq            3276
        //  3261: goto            3268
        //  3264: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3267: athrow         
        //  3268: dload           40
        //  3270: ldc2_w          0.35
        //  3273: dadd           
        //  3274: dstore          40
        //  3276: iload           36
        //  3278: aload           15
        //  3280: ifnull          3551
        //  3283: ifeq            3549
        //  3286: goto            3293
        //  3289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3292: athrow         
        //  3293: dload           40
        //  3295: ldc2_w          0.04
        //  3298: dadd           
        //  3299: dstore          40
        //  3301: lload_2        
        //  3302: lconst_0       
        //  3303: lcmp           
        //  3304: ifle            3320
        //  3307: aload           15
        //  3309: ifnonnull       3549
        //  3312: dload           40
        //  3314: ldc2_w          0.005
        //  3317: dadd           
        //  3318: dstore          40
        //  3320: iload           30
        //  3322: aload           15
        //  3324: lload_2        
        //  3325: lconst_0       
        //  3326: lcmp           
        //  3327: ifle            3355
        //  3330: ifnull          3353
        //  3333: ifeq            3351
        //  3336: goto            3343
        //  3339: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3342: athrow         
        //  3343: dload           40
        //  3345: ldc2_w          0.02
        //  3348: dadd           
        //  3349: dstore          40
        //  3351: iload           34
        //  3353: aload           15
        //  3355: ifnull          3551
        //  3358: ifeq            3549
        //  3361: goto            3368
        //  3364: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3367: athrow         
        //  3368: iload           30
        //  3370: aload           15
        //  3372: ifnull          3551
        //  3375: goto            3382
        //  3378: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3381: athrow         
        //  3382: ifeq            3549
        //  3385: goto            3392
        //  3388: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3391: athrow         
        //  3392: dload           40
        //  3394: ldc2_w          0.1
        //  3397: dadd           
        //  3398: dstore          40
        //  3400: lload_2        
        //  3401: lconst_0       
        //  3402: lcmp           
        //  3403: iflt            3419
        //  3406: aload           15
        //  3408: ifnonnull       3549
        //  3411: dload           40
        //  3413: ldc2_w          0.003
        //  3416: dadd           
        //  3417: dstore          40
        //  3419: iload           30
        //  3421: aload           15
        //  3423: lload_2        
        //  3424: lconst_0       
        //  3425: lcmp           
        //  3426: ifle            3454
        //  3429: ifnull          3452
        //  3432: ifeq            3450
        //  3435: goto            3442
        //  3438: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3441: athrow         
        //  3442: dload           40
        //  3444: ldc2_w          0.02
        //  3447: dadd           
        //  3448: dstore          40
        //  3450: iload           23
        //  3452: aload           15
        //  3454: ifnull          3551
        //  3457: ifne            3549
        //  3460: goto            3467
        //  3463: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3466: athrow         
        //  3467: iload           36
        //  3469: aload           15
        //  3471: ifnull          3551
        //  3474: goto            3481
        //  3477: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3480: athrow         
        //  3481: ifeq            3549
        //  3484: goto            3491
        //  3487: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3490: athrow         
        //  3491: dload           40
        //  3493: ldc2_w          0.02
        //  3496: dadd           
        //  3497: dstore          40
        //  3499: lload_2        
        //  3500: lconst_0       
        //  3501: lcmp           
        //  3502: iflt            3518
        //  3505: aload           15
        //  3507: ifnonnull       3549
        //  3510: dload           40
        //  3512: ldc2_w          0.0025
        //  3515: dadd           
        //  3516: dstore          40
        //  3518: iload           30
        //  3520: aload           15
        //  3522: lload_2        
        //  3523: lconst_0       
        //  3524: lcmp           
        //  3525: ifle            3553
        //  3528: ifnull          3551
        //  3531: ifeq            3549
        //  3534: goto            3541
        //  3537: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3540: athrow         
        //  3541: dload           40
        //  3543: ldc2_w          0.02
        //  3546: dadd           
        //  3547: dstore          40
        //  3549: iload           23
        //  3551: aload           15
        //  3553: ifnull          3787
        //  3556: ifne            3753
        //  3559: goto            3566
        //  3562: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3565: athrow         
        //  3566: iload           21
        //  3568: iconst_2       
        //  3569: aload           15
        //  3571: ifnull          3653
        //  3574: goto            3581
        //  3577: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3580: athrow         
        //  3581: lload_2        
        //  3582: lconst_0       
        //  3583: lcmp           
        //  3584: iflt            3646
        //  3587: if_icmple       3642
        //  3590: goto            3597
        //  3593: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3596: athrow         
        //  3597: iload           21
        //  3599: bipush          9
        //  3601: aload           15
        //  3603: lload_2        
        //  3604: lconst_0       
        //  3605: lcmp           
        //  3606: iflt            3655
        //  3609: ifnull          3653
        //  3612: goto            3619
        //  3615: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3618: athrow         
        //  3619: if_icmpge       3642
        //  3622: goto            3629
        //  3625: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3628: athrow         
        //  3629: dload           40
        //  3631: ldc2_w          0.09
        //  3634: dadd           
        //  3635: dstore          40
        //  3637: aload           15
        //  3639: ifnonnull       3753
        //  3642: iload           21
        //  3644: bipush          9
        //  3646: goto            3653
        //  3649: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3652: athrow         
        //  3653: aload           15
        //  3655: ifnull          3742
        //  3658: if_icmplt       3713
        //  3661: goto            3668
        //  3664: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3667: athrow         
        //  3668: iload           21
        //  3670: bipush          15
        //  3672: aload           15
        //  3674: ifnull          3742
        //  3677: goto            3684
        //  3680: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3683: athrow         
        //  3684: if_icmpge       3713
        //  3687: goto            3694
        //  3690: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3693: athrow         
        //  3694: dload           40
        //  3696: ldc2_w          0.09
        //  3699: dadd           
        //  3700: dstore          40
        //  3702: lload_2        
        //  3703: lconst_0       
        //  3704: lcmp           
        //  3705: iflt            3713
        //  3708: aload           15
        //  3710: ifnonnull       3753
        //  3713: iload           21
        //  3715: aload           15
        //  3717: lload_2        
        //  3718: lconst_0       
        //  3719: lcmp           
        //  3720: iflt            3789
        //  3723: ifnull          3787
        //  3726: goto            3733
        //  3729: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3732: athrow         
        //  3733: bipush          15
        //  3735: goto            3742
        //  3738: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3741: athrow         
        //  3742: if_icmplt       3753
        //  3745: dload           40
        //  3747: ldc2_w          0.09
        //  3750: dadd           
        //  3751: dstore          40
        //  3753: aload_0        
        //  3754: iconst_1       
        //  3755: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  3758: dup            
        //  3759: iconst_0       
        //  3760: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3763: aastore        
        //  3764: lload           11
        //  3766: iconst_2       
        //  3767: anewarray       Ljava/lang/Object;
        //  3770: dup_x2         
        //  3771: dup_x2         
        //  3772: pop            
        //  3773: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3776: iconst_1       
        //  3777: swap           
        //  3778: aastore        
        //  3779: dup_x1         
        //  3780: swap           
        //  3781: iconst_0       
        //  3782: swap           
        //  3783: aastore        
        //  3784: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  3787: aload           15
        //  3789: lload_2        
        //  3790: lconst_0       
        //  3791: lcmp           
        //  3792: iflt            3820
        //  3795: ifnull          3818
        //  3798: ifeq            3816
        //  3801: goto            3808
        //  3804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3807: athrow         
        //  3808: dload           40
        //  3810: ldc2_w          0.05
        //  3813: dadd           
        //  3814: dstore          40
        //  3816: iload           23
        //  3818: aload           15
        //  3820: ifnull          3958
        //  3823: bipush          30
        //  3825: if_icmpge       3924
        //  3828: goto            3835
        //  3831: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3834: athrow         
        //  3835: iload           21
        //  3837: aload           15
        //  3839: ifnull          3958
        //  3842: goto            3849
        //  3845: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3848: athrow         
        //  3849: iconst_5       
        //  3850: if_icmplt       3924
        //  3853: goto            3860
        //  3856: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3859: athrow         
        //  3860: iload           21
        //  3862: aload           15
        //  3864: ifnull          3958
        //  3867: goto            3874
        //  3870: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3873: athrow         
        //  3874: bipush          25
        //  3876: if_icmpgt       3924
        //  3879: goto            3886
        //  3882: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3885: athrow         
        //  3886: iload           29
        //  3888: aload           15
        //  3890: lload_2        
        //  3891: lconst_0       
        //  3892: lcmp           
        //  3893: iflt            3960
        //  3896: ifnull          3958
        //  3899: goto            3906
        //  3902: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3905: athrow         
        //  3906: ifeq            3924
        //  3909: goto            3916
        //  3912: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3915: athrow         
        //  3916: dload           40
        //  3918: ldc2_w          0.15
        //  3921: dadd           
        //  3922: dstore          40
        //  3924: aload_0        
        //  3925: iconst_1       
        //  3926: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  3929: dup            
        //  3930: iconst_0       
        //  3931: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3934: aastore        
        //  3935: lload           11
        //  3937: iconst_2       
        //  3938: anewarray       Ljava/lang/Object;
        //  3941: dup_x2         
        //  3942: dup_x2         
        //  3943: pop            
        //  3944: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3947: iconst_1       
        //  3948: swap           
        //  3949: aastore        
        //  3950: dup_x1         
        //  3951: swap           
        //  3952: iconst_0       
        //  3953: swap           
        //  3954: aastore        
        //  3955: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  3958: aload           15
        //  3960: lload_2        
        //  3961: lconst_0       
        //  3962: lcmp           
        //  3963: ifle            3991
        //  3966: ifnull          3989
        //  3969: ifeq            3987
        //  3972: goto            3979
        //  3975: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3978: athrow         
        //  3979: dload           40
        //  3981: ldc2_w          0.08
        //  3984: dadd           
        //  3985: dstore          40
        //  3987: iload           23
        //  3989: aload           15
        //  3991: ifnull          4048
        //  3994: bipush          30
        //  3996: if_icmpge       4046
        //  3999: goto            4006
        //  4002: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4005: athrow         
        //  4006: iload           21
        //  4008: aload           15
        //  4010: lload_2        
        //  4011: lconst_0       
        //  4012: lcmp           
        //  4013: iflt            4050
        //  4016: ifnull          4048
        //  4019: goto            4026
        //  4022: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4025: athrow         
        //  4026: bipush          8
        //  4028: if_icmple       4046
        //  4031: goto            4038
        //  4034: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4037: athrow         
        //  4038: dload           40
        //  4040: ldc2_w          0.15
        //  4043: dadd           
        //  4044: dstore          40
        //  4046: iload           35
        //  4048: aload           15
        //  4050: lload_2        
        //  4051: lconst_0       
        //  4052: lcmp           
        //  4053: iflt            4086
        //  4056: ifnull          4084
        //  4059: ifeq            4077
        //  4062: goto            4069
        //  4065: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4068: athrow         
        //  4069: dload           40
        //  4071: ldc2_w          0.1
        //  4074: dadd           
        //  4075: dstore          40
        //  4077: iconst_0       
        //  4078: anewarray       Ljava/lang/Object;
        //  4081: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4084: aload           15
        //  4086: ifnull          4191
        //  4089: ifeq            4184
        //  4092: goto            4099
        //  4095: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4098: athrow         
        //  4099: iload           38
        //  4101: aload           15
        //  4103: ifnull          4191
        //  4106: goto            4113
        //  4109: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4112: athrow         
        //  4113: lload_2        
        //  4114: lconst_0       
        //  4115: lcmp           
        //  4116: iflt            4185
        //  4119: ifeq            4184
        //  4122: goto            4129
        //  4125: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4128: athrow         
        //  4129: aload_0        
        //  4130: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4133: iconst_0       
        //  4134: anewarray       Ljava/lang/Object;
        //  4137: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4140: iconst_0       
        //  4141: anewarray       Ljava/lang/Object;
        //  4144: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  4147: aload           15
        //  4149: lload_2        
        //  4150: lconst_0       
        //  4151: lcmp           
        //  4152: iflt            4193
        //  4155: ifnull          4191
        //  4158: goto            4165
        //  4161: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4164: athrow         
        //  4165: iconst_3       
        //  4166: if_icmple       4184
        //  4169: goto            4176
        //  4172: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4175: athrow         
        //  4176: dload           40
        //  4178: ldc2_w          1.25
        //  4181: dadd           
        //  4182: dstore          40
        //  4184: iconst_0       
        //  4185: anewarray       Ljava/lang/Object;
        //  4188: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4191: aload           15
        //  4193: ifnull          4246
        //  4196: ifeq            4244
        //  4199: goto            4206
        //  4202: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4205: athrow         
        //  4206: iload           38
        //  4208: aload           15
        //  4210: lload_2        
        //  4211: lconst_0       
        //  4212: lcmp           
        //  4213: iflt            4248
        //  4216: ifnull          4246
        //  4219: goto            4226
        //  4222: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4225: athrow         
        //  4226: ifeq            4244
        //  4229: goto            4236
        //  4232: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4235: athrow         
        //  4236: dload           40
        //  4238: ldc2_w          0.5
        //  4241: dadd           
        //  4242: dstore          40
        //  4244: iload           30
        //  4246: aload           15
        //  4248: ifnull          4301
        //  4251: ifeq            4299
        //  4254: goto            4261
        //  4257: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4260: athrow         
        //  4261: iload           39
        //  4263: aload           15
        //  4265: lload_2        
        //  4266: lconst_0       
        //  4267: lcmp           
        //  4268: iflt            4303
        //  4271: ifnull          4301
        //  4274: goto            4281
        //  4277: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4280: athrow         
        //  4281: ifeq            4299
        //  4284: goto            4291
        //  4287: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4290: athrow         
        //  4291: dload           40
        //  4293: ldc2_w          0.35
        //  4296: dadd           
        //  4297: dstore          40
        //  4299: iload           39
        //  4301: aload           15
        //  4303: ifnull          4318
        //  4306: ifeq            4329
        //  4309: goto            4316
        //  4312: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4315: athrow         
        //  4316: iload           29
        //  4318: ifeq            4329
        //  4321: dload           40
        //  4323: ldc2_w          0.1
        //  4326: dadd           
        //  4327: dstore          40
        //  4329: aload_0        
        //  4330: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4333: iconst_0       
        //  4334: anewarray       Ljava/lang/Object;
        //  4337: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  4340: iconst_0       
        //  4341: anewarray       Ljava/lang/Object;
        //  4344: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //  4347: astore          42
        //  4349: aload_0        
        //  4350: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4353: iconst_0       
        //  4354: anewarray       Ljava/lang/Object;
        //  4357: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  4360: iconst_0       
        //  4361: anewarray       Ljava/lang/Object;
        //  4364: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)D
        //  4367: dstore          43
        //  4369: aload           42
        //  4371: aload           15
        //  4373: ifnull          4388
        //  4376: ifnull          4445
        //  4379: goto            4386
        //  4382: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4385: athrow         
        //  4386: aload           42
        //  4388: iconst_0       
        //  4389: anewarray       Ljava/lang/Object;
        //  4392: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  4395: invokevirtual   org/bukkit/util/Vector.getX:()D
        //  4398: dstore          45
        //  4400: aload           42
        //  4402: iconst_0       
        //  4403: anewarray       Ljava/lang/Object;
        //  4406: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  4409: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //  4412: dstore          47
        //  4414: dload           45
        //  4416: dload           47
        //  4418: iconst_2       
        //  4419: anewarray       Ljava/lang/Object;
        //  4422: dup_x2         
        //  4423: dup_x2         
        //  4424: pop            
        //  4425: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  4428: iconst_1       
        //  4429: swap           
        //  4430: aastore        
        //  4431: dup_x2         
        //  4432: dup_x2         
        //  4433: pop            
        //  4434: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  4437: iconst_0       
        //  4438: swap           
        //  4439: aastore        
        //  4440: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //  4443: dstore          43
        //  4445: iload           25
        //  4447: aload           15
        //  4449: lload_2        
        //  4450: lconst_0       
        //  4451: lcmp           
        //  4452: iflt            4803
        //  4455: ifnull          4801
        //  4458: tableswitch {
        //                0: 4640
        //                1: 4640
        //                2: 4640
        //                3: 4640
        //                4: 4640
        //                5: 4640
        //                6: 4640
        //                7: 4640
        //                8: 4662
        //                9: 4662
        //               10: 4662
        //               11: 4662
        //               12: 4662
        //               13: 4662
        //               14: 4662
        //               15: 4662
        //               16: 4684
        //               17: 4684
        //               18: 4684
        //               19: 4684
        //               20: 4684
        //               21: 4706
        //               22: 4706
        //               23: 4706
        //               24: 4706
        //               25: 4706
        //               26: 4728
        //               27: 4728
        //               28: 4728
        //               29: 4728
        //               30: 4728
        //               31: 4750
        //               32: 4750
        //               33: 4750
        //               34: 4750
        //               35: 4750
        //               36: 4772
        //               37: 4772
        //               38: 4772
        //               39: 4772
        //               40: 4772
        //          default: 4783
        //        }
        //  4636: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4639: athrow         
        //  4640: dload           40
        //  4642: dload           43
        //  4644: ldc2_w          0.05
        //  4647: dadd           
        //  4648: dadd           
        //  4649: dstore          40
        //  4651: aload           15
        //  4653: lload_2        
        //  4654: lconst_0       
        //  4655: lcmp           
        //  4656: iflt            4675
        //  4659: ifnonnull       4783
        //  4662: dload           40
        //  4664: dload           43
        //  4666: ldc2_w          0.75
        //  4669: dmul           
        //  4670: dadd           
        //  4671: dstore          40
        //  4673: aload           15
        //  4675: lload_2        
        //  4676: lconst_0       
        //  4677: lcmp           
        //  4678: iflt            4697
        //  4681: ifnonnull       4783
        //  4684: dload           40
        //  4686: dload           43
        //  4688: ldc2_w          0.6
        //  4691: dmul           
        //  4692: dadd           
        //  4693: dstore          40
        //  4695: aload           15
        //  4697: lload_2        
        //  4698: lconst_0       
        //  4699: lcmp           
        //  4700: iflt            4719
        //  4703: ifnonnull       4783
        //  4706: dload           40
        //  4708: dload           43
        //  4710: ldc2_w          0.5
        //  4713: dmul           
        //  4714: dadd           
        //  4715: dstore          40
        //  4717: aload           15
        //  4719: lload_2        
        //  4720: lconst_0       
        //  4721: lcmp           
        //  4722: iflt            4741
        //  4725: ifnonnull       4783
        //  4728: dload           40
        //  4730: dload           43
        //  4732: ldc2_w          0.35
        //  4735: dmul           
        //  4736: dadd           
        //  4737: dstore          40
        //  4739: aload           15
        //  4741: lload_2        
        //  4742: lconst_0       
        //  4743: lcmp           
        //  4744: iflt            4769
        //  4747: ifnonnull       4783
        //  4750: dload           40
        //  4752: dload           43
        //  4754: ldc2_w          0.25
        //  4757: dmul           
        //  4758: dadd           
        //  4759: lload_2        
        //  4760: lconst_0       
        //  4761: lcmp           
        //  4762: ifle            4781
        //  4765: dstore          40
        //  4767: aload           15
        //  4769: ifnonnull       4783
        //  4772: dload           40
        //  4774: dload           43
        //  4776: ldc2_w          0.1
        //  4779: dmul           
        //  4780: dadd           
        //  4781: dstore          40
        //  4783: aload_0        
        //  4784: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4787: iconst_0       
        //  4788: anewarray       Ljava/lang/Object;
        //  4791: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  4794: iconst_0       
        //  4795: anewarray       Ljava/lang/Object;
        //  4798: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j:([Ljava/lang/Object;)I
        //  4801: aload           15
        //  4803: lload_2        
        //  4804: lconst_0       
        //  4805: lcmp           
        //  4806: ifle            4841
        //  4809: ifnull          4839
        //  4812: bipush          25
        //  4814: if_icmpge       4832
        //  4817: goto            4824
        //  4820: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4823: athrow         
        //  4824: dload           40
        //  4826: ldc2_w          1.5
        //  4829: dadd           
        //  4830: dstore          40
        //  4832: iconst_0       
        //  4833: anewarray       Ljava/lang/Object;
        //  4836: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  4839: aload           15
        //  4841: ifnull          4953
        //  4844: ifeq            4935
        //  4847: goto            4854
        //  4850: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4853: athrow         
        //  4854: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Z:Z
        //  4857: aload           15
        //  4859: lload_2        
        //  4860: lconst_0       
        //  4861: lcmp           
        //  4862: iflt            4955
        //  4865: ifnull          4953
        //  4868: goto            4875
        //  4871: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4874: athrow         
        //  4875: ifeq            4935
        //  4878: goto            4885
        //  4881: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4884: athrow         
        //  4885: aload_0        
        //  4886: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4889: iconst_0       
        //  4890: anewarray       Ljava/lang/Object;
        //  4893: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  4896: iconst_0       
        //  4897: anewarray       Ljava/lang/Object;
        //  4900: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)I
        //  4903: bipush          20
        //  4905: aload           15
        //  4907: ifnull          4973
        //  4910: goto            4917
        //  4913: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4916: athrow         
        //  4917: if_icmpge       4935
        //  4920: goto            4927
        //  4923: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4926: athrow         
        //  4927: dload           40
        //  4929: ldc2_w          0.1
        //  4932: dadd           
        //  4933: dstore          40
        //  4935: aload_0        
        //  4936: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4939: iconst_0       
        //  4940: anewarray       Ljava/lang/Object;
        //  4943: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4946: iconst_0       
        //  4947: anewarray       Ljava/lang/Object;
        //  4950: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tx:([Ljava/lang/Object;)I
        //  4953: aload           15
        //  4955: lload_2        
        //  4956: lconst_0       
        //  4957: lcmp           
        //  4958: ifle            5020
        //  4961: ifnull          5018
        //  4964: bipush          35
        //  4966: goto            4973
        //  4969: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4972: athrow         
        //  4973: if_icmpge       4984
        //  4976: dload           40
        //  4978: ldc2_w          0.2
        //  4981: dadd           
        //  4982: dstore          40
        //  4984: aload_0        
        //  4985: iconst_1       
        //  4986: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  4989: dup            
        //  4990: iconst_0       
        //  4991: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //  4994: aastore        
        //  4995: lload           11
        //  4997: iconst_2       
        //  4998: anewarray       Ljava/lang/Object;
        //  5001: dup_x2         
        //  5002: dup_x2         
        //  5003: pop            
        //  5004: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5007: iconst_1       
        //  5008: swap           
        //  5009: aastore        
        //  5010: dup_x1         
        //  5011: swap           
        //  5012: iconst_0       
        //  5013: swap           
        //  5014: aastore        
        //  5015: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  5018: aload           15
        //  5020: lload_2        
        //  5021: lconst_0       
        //  5022: lcmp           
        //  5023: iflt            5067
        //  5026: ifnull          5065
        //  5029: ifeq            5047
        //  5032: goto            5039
        //  5035: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5038: athrow         
        //  5039: dload           40
        //  5041: ldc2_w          0.325
        //  5044: dadd           
        //  5045: dstore          40
        //  5047: aload_0        
        //  5048: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5051: iconst_0       
        //  5052: anewarray       Ljava/lang/Object;
        //  5055: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5058: iconst_0       
        //  5059: anewarray       Ljava/lang/Object;
        //  5062: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:([Ljava/lang/Object;)I
        //  5065: aload           15
        //  5067: lload_2        
        //  5068: lconst_0       
        //  5069: lcmp           
        //  5070: iflt            5131
        //  5073: ifnull          5129
        //  5076: iconst_5       
        //  5077: if_icmpge       5095
        //  5080: goto            5087
        //  5083: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5086: athrow         
        //  5087: dload           40
        //  5089: ldc2_w          0.025
        //  5092: dadd           
        //  5093: dstore          40
        //  5095: aload_0        
        //  5096: iconst_1       
        //  5097: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5100: dup            
        //  5101: iconst_0       
        //  5102: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5105: aastore        
        //  5106: lload           11
        //  5108: iconst_2       
        //  5109: anewarray       Ljava/lang/Object;
        //  5112: dup_x2         
        //  5113: dup_x2         
        //  5114: pop            
        //  5115: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5118: iconst_1       
        //  5119: swap           
        //  5120: aastore        
        //  5121: dup_x1         
        //  5122: swap           
        //  5123: iconst_0       
        //  5124: swap           
        //  5125: aastore        
        //  5126: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  5129: aload           15
        //  5131: lload_2        
        //  5132: lconst_0       
        //  5133: lcmp           
        //  5134: ifle            5197
        //  5137: ifnull          5195
        //  5140: ifeq            5161
        //  5143: goto            5150
        //  5146: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5149: athrow         
        //  5150: dload           40
        //  5152: dload           43
        //  5154: ldc2_w          2.0
        //  5157: dmul           
        //  5158: dadd           
        //  5159: dstore          40
        //  5161: aload_0        
        //  5162: iconst_1       
        //  5163: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5166: dup            
        //  5167: iconst_0       
        //  5168: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPEED_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5171: aastore        
        //  5172: lload           11
        //  5174: iconst_2       
        //  5175: anewarray       Ljava/lang/Object;
        //  5178: dup_x2         
        //  5179: dup_x2         
        //  5180: pop            
        //  5181: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5184: iconst_1       
        //  5185: swap           
        //  5186: aastore        
        //  5187: dup_x1         
        //  5188: swap           
        //  5189: iconst_0       
        //  5190: swap           
        //  5191: aastore        
        //  5192: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  5195: aload           15
        //  5197: lload_2        
        //  5198: lconst_0       
        //  5199: lcmp           
        //  5200: ifle            5264
        //  5203: ifnull          5256
        //  5206: ifeq            5222
        //  5209: goto            5216
        //  5212: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5215: athrow         
        //  5216: dload           40
        //  5218: dconst_1       
        //  5219: dadd           
        //  5220: dstore          40
        //  5222: aload_0        
        //  5223: iconst_1       
        //  5224: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5227: dup            
        //  5228: iconst_0       
        //  5229: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5232: aastore        
        //  5233: lload           11
        //  5235: iconst_2       
        //  5236: anewarray       Ljava/lang/Object;
        //  5239: dup_x2         
        //  5240: dup_x2         
        //  5241: pop            
        //  5242: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5245: iconst_1       
        //  5246: swap           
        //  5247: aastore        
        //  5248: dup_x1         
        //  5249: swap           
        //  5250: iconst_0       
        //  5251: swap           
        //  5252: aastore        
        //  5253: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  5256: lload_2        
        //  5257: lconst_0       
        //  5258: lcmp           
        //  5259: ifle            5303
        //  5262: aload           15
        //  5264: ifnull          5303
        //  5267: ifeq            5285
        //  5270: goto            5277
        //  5273: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5276: athrow         
        //  5277: dload           40
        //  5279: ldc2_w          0.05
        //  5282: dadd           
        //  5283: dstore          40
        //  5285: aload_0        
        //  5286: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5289: iconst_0       
        //  5290: anewarray       Ljava/lang/Object;
        //  5293: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5296: iconst_0       
        //  5297: anewarray       Ljava/lang/Object;
        //  5300: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t_:([Ljava/lang/Object;)I
        //  5303: bipush          30
        //  5305: aload           15
        //  5307: lload_2        
        //  5308: lconst_0       
        //  5309: lcmp           
        //  5310: iflt            5361
        //  5313: ifnull          5353
        //  5316: if_icmpge       5334
        //  5319: goto            5326
        //  5322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5325: athrow         
        //  5326: dload           40
        //  5328: ldc2_w          2.0
        //  5331: dadd           
        //  5332: dstore          40
        //  5334: aload_0        
        //  5335: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5338: iconst_0       
        //  5339: anewarray       Ljava/lang/Object;
        //  5342: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5345: iconst_0       
        //  5346: anewarray       Ljava/lang/Object;
        //  5349: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5352: iconst_5       
        //  5353: lload_2        
        //  5354: lconst_0       
        //  5355: lcmp           
        //  5356: iflt            5429
        //  5359: aload           15
        //  5361: ifnull          5429
        //  5364: if_icmpge       5391
        //  5367: goto            5374
        //  5370: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5373: athrow         
        //  5374: dload           40
        //  5376: dconst_1       
        //  5377: dadd           
        //  5378: dstore          40
        //  5380: lload_2        
        //  5381: lconst_0       
        //  5382: lcmp           
        //  5383: ifle            5391
        //  5386: aload           15
        //  5388: ifnonnull       5488
        //  5391: aload_0        
        //  5392: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5395: iconst_0       
        //  5396: anewarray       Ljava/lang/Object;
        //  5399: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5402: iconst_0       
        //  5403: anewarray       Ljava/lang/Object;
        //  5406: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5409: aload           15
        //  5411: ifnull          5506
        //  5414: goto            5421
        //  5417: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5420: athrow         
        //  5421: iconst_5       
        //  5422: goto            5429
        //  5425: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5428: athrow         
        //  5429: if_icmple       5488
        //  5432: aload_0        
        //  5433: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5436: iconst_0       
        //  5437: anewarray       Ljava/lang/Object;
        //  5440: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5443: iconst_0       
        //  5444: anewarray       Ljava/lang/Object;
        //  5447: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5450: aload           15
        //  5452: lload_2        
        //  5453: lconst_0       
        //  5454: lcmp           
        //  5455: iflt            5508
        //  5458: ifnull          5506
        //  5461: goto            5468
        //  5464: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5467: athrow         
        //  5468: bipush          25
        //  5470: if_icmpge       5488
        //  5473: goto            5480
        //  5476: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5479: athrow         
        //  5480: dload           40
        //  5482: ldc2_w          0.75
        //  5485: dadd           
        //  5486: dstore          40
        //  5488: aload_0        
        //  5489: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5492: iconst_0       
        //  5493: anewarray       Ljava/lang/Object;
        //  5496: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5499: iconst_0       
        //  5500: anewarray       Ljava/lang/Object;
        //  5503: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:([Ljava/lang/Object;)Z
        //  5506: aload           15
        //  5508: lload_2        
        //  5509: lconst_0       
        //  5510: lcmp           
        //  5511: iflt            5555
        //  5514: ifnull          5553
        //  5517: ifeq            5535
        //  5520: goto            5527
        //  5523: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5526: athrow         
        //  5527: dload           40
        //  5529: ldc2_w          0.08
        //  5532: dadd           
        //  5533: dstore          40
        //  5535: aload_0        
        //  5536: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5539: iconst_0       
        //  5540: anewarray       Ljava/lang/Object;
        //  5543: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5546: iconst_0       
        //  5547: anewarray       Ljava/lang/Object;
        //  5550: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yA:([Ljava/lang/Object;)Z
        //  5553: aload           15
        //  5555: ifnull          5630
        //  5558: ifeq            5624
        //  5561: goto            5568
        //  5564: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5567: athrow         
        //  5568: aload_0        
        //  5569: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5572: iconst_0       
        //  5573: anewarray       Ljava/lang/Object;
        //  5576: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5579: iconst_0       
        //  5580: anewarray       Ljava/lang/Object;
        //  5583: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //  5586: aload           15
        //  5588: lload_2        
        //  5589: lconst_0       
        //  5590: lcmp           
        //  5591: ifle            5632
        //  5594: ifnull          5630
        //  5597: goto            5604
        //  5600: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5603: athrow         
        //  5604: bipush          10
        //  5606: if_icmpge       5624
        //  5609: goto            5616
        //  5612: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5615: athrow         
        //  5616: dload           40
        //  5618: ldc2_w          0.1
        //  5621: dadd           
        //  5622: dstore          40
        //  5624: dload           40
        //  5626: ldc2_w          0.295
        //  5629: dcmpg          
        //  5630: aload           15
        //  5632: lload_2        
        //  5633: lconst_0       
        //  5634: lcmp           
        //  5635: iflt            5676
        //  5638: ifnull          5674
        //  5641: ifge            5656
        //  5644: goto            5651
        //  5647: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5650: athrow         
        //  5651: ldc2_w          0.295
        //  5654: dstore          40
        //  5656: aload_0        
        //  5657: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5660: iconst_0       
        //  5661: anewarray       Ljava/lang/Object;
        //  5664: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5667: iconst_0       
        //  5668: anewarray       Ljava/lang/Object;
        //  5671: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HT:([Ljava/lang/Object;)I
        //  5674: aload           15
        //  5676: ifnull          5763
        //  5679: bipush          20
        //  5681: if_icmpge       5745
        //  5684: goto            5691
        //  5687: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5690: athrow         
        //  5691: iload           21
        //  5693: aload           15
        //  5695: lload_2        
        //  5696: lconst_0       
        //  5697: lcmp           
        //  5698: iflt            5765
        //  5701: ifnull          5763
        //  5704: goto            5711
        //  5707: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5710: athrow         
        //  5711: iconst_3       
        //  5712: if_icmpge       5745
        //  5715: goto            5722
        //  5718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5721: athrow         
        //  5722: dload           40
        //  5724: aload_0        
        //  5725: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5728: iconst_0       
        //  5729: anewarray       Ljava/lang/Object;
        //  5732: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5735: iconst_0       
        //  5736: anewarray       Ljava/lang/Object;
        //  5739: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_g:([Ljava/lang/Object;)D
        //  5742: dadd           
        //  5743: dstore          40
        //  5745: aload_0        
        //  5746: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5749: iconst_0       
        //  5750: anewarray       Ljava/lang/Object;
        //  5753: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5756: iconst_0       
        //  5757: anewarray       Ljava/lang/Object;
        //  5760: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  5763: aload           15
        //  5765: ifnull          5906
        //  5768: ifne            5899
        //  5771: goto            5778
        //  5774: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5777: athrow         
        //  5778: aload_0        
        //  5779: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5782: iconst_0       
        //  5783: anewarray       Ljava/lang/Object;
        //  5786: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5789: iconst_0       
        //  5790: anewarray       Ljava/lang/Object;
        //  5793: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  5796: aload           15
        //  5798: ifnull          5906
        //  5801: goto            5808
        //  5804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5807: athrow         
        //  5808: lload_2        
        //  5809: lconst_0       
        //  5810: lcmp           
        //  5811: iflt            5900
        //  5814: ifeq            5899
        //  5817: goto            5824
        //  5820: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5823: athrow         
        //  5824: aload_0        
        //  5825: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5828: iconst_0       
        //  5829: anewarray       Ljava/lang/Object;
        //  5832: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5835: iconst_0       
        //  5836: anewarray       Ljava/lang/Object;
        //  5839: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  5842: aload           15
        //  5844: lload_2        
        //  5845: lconst_0       
        //  5846: lcmp           
        //  5847: ifle            5908
        //  5850: ifnull          5906
        //  5853: goto            5860
        //  5856: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5859: athrow         
        //  5860: ifle            5899
        //  5863: goto            5870
        //  5866: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5869: athrow         
        //  5870: dload           40
        //  5872: aload_0        
        //  5873: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5876: iconst_0       
        //  5877: anewarray       Ljava/lang/Object;
        //  5880: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5883: iconst_0       
        //  5884: anewarray       Ljava/lang/Object;
        //  5887: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  5890: i2f            
        //  5891: ldc_w           0.075
        //  5894: fmul           
        //  5895: f2d            
        //  5896: dadd           
        //  5897: dstore          40
        //  5899: iconst_0       
        //  5900: anewarray       Ljava/lang/Object;
        //  5903: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  5906: aload           15
        //  5908: ifnull          5924
        //  5911: ifeq            6331
        //  5914: goto            5921
        //  5917: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5920: athrow         
        //  5921: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qt:Z
        //  5924: ifeq            6331
        //  5927: aload_0        
        //  5928: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5931: iconst_0       
        //  5932: anewarray       Ljava/lang/Object;
        //  5935: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  5938: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  5941: invokeinterface org/bukkit/entity/Player.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  5946: astore          45
        //  5948: aload           45
        //  5950: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  5955: aload           15
        //  5957: ifnull          5984
        //  5960: ifnull          6294
        //  5963: goto            5970
        //  5966: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5969: athrow         
        //  5970: aload           45
        //  5972: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  5977: goto            5984
        //  5980: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5983: athrow         
        //  5984: invokeinterface java/util/Collection.isEmpty:()Z
        //  5989: ifne            6294
        //  5992: new             Ljava/util/ArrayList;
        //  5995: dup            
        //  5996: aload           45
        //  5998: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  6003: invokespecial   java/util/ArrayList.<init>:(Ljava/util/Collection;)V
        //  6006: astore          46
        //  6008: aload           46
        //  6010: aload_0        
        //  6011: invokedynamic   BootstrapMethod #0, test:(Lme/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN;)Ljava/util/function/Predicate;
        //  6016: invokeinterface java/util/List.removeIf:(Ljava/util/function/Predicate;)Z
        //  6021: pop            
        //  6022: aload           46
        //  6024: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  6029: astore          47
        //  6031: aload           47
        //  6033: invokeinterface java/util/Iterator.hasNext:()Z
        //  6038: ifeq            6294
        //  6041: aload           47
        //  6043: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  6048: checkcast       Lorg/bukkit/attribute/AttributeModifier;
        //  6051: astore          48
        //  6053: aload           15
        //  6055: ifnull          6331
        //  6058: aload           48
        //  6060: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6063: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_SCALAR:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6066: aload           15
        //  6068: lload_2        
        //  6069: lconst_0       
        //  6070: lcmp           
        //  6071: ifle            6147
        //  6074: ifnull          6145
        //  6077: goto            6084
        //  6080: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6083: athrow         
        //  6084: if_acmpne       6137
        //  6087: goto            6094
        //  6090: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6093: athrow         
        //  6094: aload           48
        //  6096: aload           15
        //  6098: ifnull          6139
        //  6101: goto            6108
        //  6104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6107: athrow         
        //  6108: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6111: dconst_0       
        //  6112: dcmpl          
        //  6113: ifle            6137
        //  6116: goto            6123
        //  6119: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6122: athrow         
        //  6123: dload           40
        //  6125: aload           48
        //  6127: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6130: ldc2_w          0.4
        //  6133: dmul           
        //  6134: dadd           
        //  6135: dstore          40
        //  6137: aload           48
        //  6139: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6142: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_NUMBER:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6145: aload           15
        //  6147: ifnull          6235
        //  6150: if_acmpne       6209
        //  6153: goto            6160
        //  6156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6159: athrow         
        //  6160: aload           48
        //  6162: aload           15
        //  6164: lload_2        
        //  6165: lconst_0       
        //  6166: lcmp           
        //  6167: iflt            6219
        //  6170: ifnull          6211
        //  6173: goto            6180
        //  6176: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6179: athrow         
        //  6180: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6183: dconst_0       
        //  6184: dcmpl          
        //  6185: ifle            6209
        //  6188: goto            6195
        //  6191: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6194: athrow         
        //  6195: dload           40
        //  6197: aload           48
        //  6199: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6202: ldc2_w          3.5
        //  6205: dmul           
        //  6206: dadd           
        //  6207: dstore          40
        //  6209: aload           48
        //  6211: lload_2        
        //  6212: lconst_0       
        //  6213: lcmp           
        //  6214: ifle            6240
        //  6217: aload           15
        //  6219: ifnull          6240
        //  6222: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6225: getstatic       org/bukkit/attribute/AttributeModifier$Operation.MULTIPLY_SCALAR_1:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6228: goto            6235
        //  6231: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6234: athrow         
        //  6235: if_acmpne       6289
        //  6238: aload           48
        //  6240: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6243: lload_2        
        //  6244: lconst_0       
        //  6245: lcmp           
        //  6246: iflt            6287
        //  6249: dconst_0       
        //  6250: aload           15
        //  6252: ifnull          6286
        //  6255: dcmpl          
        //  6256: ifle            6289
        //  6259: goto            6266
        //  6262: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6265: athrow         
        //  6266: dload           40
        //  6268: dconst_1       
        //  6269: aload           48
        //  6271: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6274: ldc2_w          0.05
        //  6277: dadd           
        //  6278: dadd           
        //  6279: goto            6286
        //  6282: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6285: athrow         
        //  6286: dmul           
        //  6287: dstore          40
        //  6289: aload           15
        //  6291: ifnonnull       6031
        //  6294: ldc2_w          0.10000000149011612
        //  6297: dstore          46
        //  6299: aload           45
        //  6301: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  6306: ldc2_w          0.10000000149011612
        //  6309: ddiv           
        //  6310: dconst_1       
        //  6311: dsub           
        //  6312: dstore          48
        //  6314: dload           40
        //  6316: dload           48
        //  6318: ldc2_w          0.3
        //  6321: dmul           
        //  6322: dadd           
        //  6323: lload_2        
        //  6324: lconst_0       
        //  6325: lcmp           
        //  6326: ifle            6336
        //  6329: dstore          40
        //  6331: dload           17
        //  6333: dload           40
        //  6335: dsub           
        //  6336: dstore          45
        //  6338: aload_0        
        //  6339: bipush          24
        //  6341: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  6344: dup            
        //  6345: iconst_0       
        //  6346: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6349: aastore        
        //  6350: dup            
        //  6351: iconst_1       
        //  6352: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6355: aastore        
        //  6356: dup            
        //  6357: iconst_2       
        //  6358: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6361: aastore        
        //  6362: dup            
        //  6363: iconst_3       
        //  6364: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6367: aastore        
        //  6368: dup            
        //  6369: iconst_4       
        //  6370: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6373: aastore        
        //  6374: dup            
        //  6375: iconst_5       
        //  6376: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6379: aastore        
        //  6380: dup            
        //  6381: bipush          6
        //  6383: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6386: aastore        
        //  6387: dup            
        //  6388: bipush          7
        //  6390: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6393: aastore        
        //  6394: dup            
        //  6395: bipush          8
        //  6397: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6400: aastore        
        //  6401: dup            
        //  6402: bipush          9
        //  6404: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6407: aastore        
        //  6408: dup            
        //  6409: bipush          10
        //  6411: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6414: aastore        
        //  6415: dup            
        //  6416: bipush          11
        //  6418: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6421: aastore        
        //  6422: dup            
        //  6423: bipush          12
        //  6425: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6428: aastore        
        //  6429: dup            
        //  6430: bipush          13
        //  6432: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_CRAM_FIX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6435: aastore        
        //  6436: dup            
        //  6437: bipush          14
        //  6439: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6442: aastore        
        //  6443: dup            
        //  6444: bipush          15
        //  6446: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6449: aastore        
        //  6450: dup            
        //  6451: bipush          16
        //  6453: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6456: aastore        
        //  6457: dup            
        //  6458: bipush          17
        //  6460: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6463: aastore        
        //  6464: dup            
        //  6465: bipush          18
        //  6467: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6470: aastore        
        //  6471: dup            
        //  6472: bipush          19
        //  6474: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6477: aastore        
        //  6478: dup            
        //  6479: bipush          20
        //  6481: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6484: aastore        
        //  6485: dup            
        //  6486: bipush          21
        //  6488: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6491: aastore        
        //  6492: dup            
        //  6493: bipush          22
        //  6495: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6498: aastore        
        //  6499: dup            
        //  6500: bipush          23
        //  6502: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6505: aastore        
        //  6506: lload           11
        //  6508: iconst_2       
        //  6509: anewarray       Ljava/lang/Object;
        //  6512: dup_x2         
        //  6513: dup_x2         
        //  6514: pop            
        //  6515: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6518: iconst_1       
        //  6519: swap           
        //  6520: aastore        
        //  6521: dup_x1         
        //  6522: swap           
        //  6523: iconst_0       
        //  6524: swap           
        //  6525: aastore        
        //  6526: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  6529: istore          47
        //  6531: dload           45
        //  6533: ldc2_w          0.01
        //  6536: dcmpl          
        //  6537: aload           15
        //  6539: lload_2        
        //  6540: lconst_0       
        //  6541: lcmp           
        //  6542: iflt            6562
        //  6545: ifnull          6560
        //  6548: ifle            6579
        //  6551: goto            6558
        //  6554: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6557: athrow         
        //  6558: iload           21
        //  6560: aload           15
        //  6562: ifnull          6576
        //  6565: iflt            6579
        //  6568: goto            6575
        //  6571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6574: athrow         
        //  6575: iconst_1       
        //  6576: goto            6580
        //  6579: iconst_0       
        //  6580: istore          48
        //  6582: aload_0        
        //  6583: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6586: iconst_0       
        //  6587: anewarray       Ljava/lang/Object;
        //  6590: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6593: iconst_0       
        //  6594: anewarray       Ljava/lang/Object;
        //  6597: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)Z
        //  6600: istore          49
        //  6602: iload           48
        //  6604: aload           15
        //  6606: lload_2        
        //  6607: lconst_0       
        //  6608: lcmp           
        //  6609: ifle            6629
        //  6612: ifnull          6627
        //  6615: ifeq            6963
        //  6618: goto            6625
        //  6621: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6624: athrow         
        //  6625: iload           47
        //  6627: aload           15
        //  6629: lload_2        
        //  6630: lconst_0       
        //  6631: lcmp           
        //  6632: iflt            6658
        //  6635: ifnull          6650
        //  6638: ifne            6963
        //  6641: goto            6648
        //  6644: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6647: athrow         
        //  6648: iload           49
        //  6650: lload_2        
        //  6651: lconst_0       
        //  6652: lcmp           
        //  6653: iflt            6714
        //  6656: aload           15
        //  6658: ifnull          6714
        //  6661: ifeq            6963
        //  6664: goto            6671
        //  6667: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6670: athrow         
        //  6671: aload_0        
        //  6672: aload           15
        //  6674: ifnull          6854
        //  6677: goto            6684
        //  6680: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6683: athrow         
        //  6684: lload           13
        //  6686: iconst_1       
        //  6687: anewarray       Ljava/lang/Object;
        //  6690: dup_x2         
        //  6691: dup_x2         
        //  6692: pop            
        //  6693: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6696: iconst_0       
        //  6697: swap           
        //  6698: aastore        
        //  6699: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_p:([Ljava/lang/Object;)D
        //  6702: aload_0        
        //  6703: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_A:D
        //  6706: dcmpl          
        //  6707: goto            6714
        //  6710: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6713: athrow         
        //  6714: lload_2        
        //  6715: lconst_0       
        //  6716: lcmp           
        //  6717: iflt            6729
        //  6720: ifgt            6853
        //  6723: dload           45
        //  6725: ldc2_w          0.5
        //  6728: dcmpl          
        //  6729: aload           15
        //  6731: lload_2        
        //  6732: lconst_0       
        //  6733: lcmp           
        //  6734: ifle            6772
        //  6737: ifnull          6770
        //  6740: goto            6747
        //  6743: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6746: athrow         
        //  6747: ifle            6978
        //  6750: goto            6757
        //  6753: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6756: athrow         
        //  6757: dload           45
        //  6759: ldc2_w          100.0
        //  6762: dcmpg          
        //  6763: goto            6770
        //  6766: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6769: athrow         
        //  6770: aload           15
        //  6772: ifnull          6850
        //  6775: ifge            6978
        //  6778: goto            6785
        //  6781: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6784: athrow         
        //  6785: aload_0        
        //  6786: aload           15
        //  6788: lload_2        
        //  6789: lconst_0       
        //  6790: lcmp           
        //  6791: ifle            6929
        //  6794: ifnull          6854
        //  6797: goto            6804
        //  6800: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6803: athrow         
        //  6804: iconst_2       
        //  6805: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  6808: dup            
        //  6809: iconst_0       
        //  6810: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6813: aastore        
        //  6814: dup            
        //  6815: iconst_1       
        //  6816: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6819: aastore        
        //  6820: lload           11
        //  6822: iconst_2       
        //  6823: anewarray       Ljava/lang/Object;
        //  6826: dup_x2         
        //  6827: dup_x2         
        //  6828: pop            
        //  6829: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6832: iconst_1       
        //  6833: swap           
        //  6834: aastore        
        //  6835: dup_x1         
        //  6836: swap           
        //  6837: iconst_0       
        //  6838: swap           
        //  6839: aastore        
        //  6840: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_H:([Ljava/lang/Object;)Z
        //  6843: goto            6850
        //  6846: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6849: athrow         
        //  6850: ifne            6978
        //  6853: aload_0        
        //  6854: new             Ljava/lang/StringBuilder;
        //  6857: dup            
        //  6858: invokespecial   java/lang/StringBuilder.<init>:()V
        //  6861: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.d:[Ljava/lang/String;
        //  6864: iconst_4       
        //  6865: aaload         
        //  6866: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6869: dload           17
        //  6871: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6874: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.d:[Ljava/lang/String;
        //  6877: iconst_3       
        //  6878: aaload         
        //  6879: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6882: dload           40
        //  6884: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6887: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.d:[Ljava/lang/String;
        //  6890: iconst_2       
        //  6891: aaload         
        //  6892: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6895: dload           45
        //  6897: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6900: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.d:[Ljava/lang/String;
        //  6903: iconst_0       
        //  6904: aaload         
        //  6905: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6908: iload           21
        //  6910: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  6913: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.d:[Ljava/lang/String;
        //  6916: iconst_5       
        //  6917: aaload         
        //  6918: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6921: dload           19
        //  6923: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6926: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  6929: lload           5
        //  6931: iconst_2       
        //  6932: anewarray       Ljava/lang/Object;
        //  6935: dup_x2         
        //  6936: dup_x2         
        //  6937: pop            
        //  6938: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6941: iconst_1       
        //  6942: swap           
        //  6943: aastore        
        //  6944: dup_x1         
        //  6945: swap           
        //  6946: iconst_0       
        //  6947: swap           
        //  6948: aastore        
        //  6949: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_s:([Ljava/lang/Object;)V
        //  6952: lload_2        
        //  6953: lconst_0       
        //  6954: lcmp           
        //  6955: ifle            6971
        //  6958: aload           15
        //  6960: ifnonnull       6978
        //  6963: aload_0        
        //  6964: iconst_0       
        //  6965: anewarray       Ljava/lang/Object;
        //  6968: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_f:([Ljava/lang/Object;)V
        //  6971: goto            6978
        //  6974: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6977: athrow         
        //  6978: return         
        //    StackMapTable: 03 11 FF 00 5D 00 0A 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 00 01 07 00 3E 03 4A 07 00 3E 43 01 50 07 00 3E 03 4A 07 00 3E 43 01 FF 00 07 00 0A 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 00 02 01 07 00 3A 48 07 00 3E 03 54 07 00 3E 43 01 4C 07 00 3E 03 5F 07 00 3E 43 01 44 07 00 3E FF 00 03 00 0A 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 00 02 01 01 02 00 51 01 FF 00 01 00 0A 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 00 02 01 07 00 3A 48 07 00 3E 03 59 07 00 3E 43 01 45 07 00 3E 03 40 01 02 40 01 FF 00 D8 00 15 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 10 00 16 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 10 00 17 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 24 00 19 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 10 00 1A 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 48 00 1D 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 20 00 1E 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 20 00 1F 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 3E 03 43 07 00 3E 43 01 02 40 01 FF 00 5D 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 01 07 00 3E 03 54 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 45 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 4C 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 4C 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 4C 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 4C 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 4C 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 4C 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 12 07 52 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 49 07 00 3E 43 01 45 07 00 3E 03 12 07 52 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 49 07 00 3E 43 01 45 07 00 3E 03 12 07 52 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4A 07 00 3E FF 00 03 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 4B 07 00 3E 03 51 07 00 3E FF 00 03 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 45 07 00 3E 03 0C FF 00 03 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 42 07 00 3E FF 00 03 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 03 01 01 07 00 3A 48 07 00 3E 03 4B 07 00 3E FF 00 03 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 45 07 00 3E 03 12 4F 07 00 3E 43 01 44 07 00 3E FF 00 03 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 0A 61 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4A 07 00 3E 03 49 07 00 3E 43 01 46 07 00 3E 03 49 07 00 3E 43 01 47 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 61 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4A 07 00 3E 03 4F 07 00 3E 43 01 47 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 46 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 49 07 00 3E 43 01 4B 07 00 3E 03 5F 07 00 3E 43 01 46 07 00 3E 03 07 40 01 45 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 01 45 07 00 3E 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 48 07 00 3E 03 41 01 0A FF 00 34 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 01 07 00 3E 03 41 07 01 12 38 F7 00 BE 07 00 3E 03 15 4C 07 00 3A 08 4C 07 00 3A 08 4C 07 00 3A 08 4C 07 00 3A 08 52 07 00 3A 02 48 03 01 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 50 07 00 3E 03 07 46 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 48 07 00 3E 03 50 07 00 3E 43 01 45 07 00 3E 03 5B 07 00 3E FF 00 03 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 01 45 07 00 3E 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4D 07 00 3E FF 00 03 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 01 0A 61 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4F 07 00 3E 03 07 61 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4E 07 00 3E 03 0A 61 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4E 07 00 3E 03 05 61 01 FF 00 07 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 48 07 00 3E 03 07 51 01 52 07 00 3E 03 07 FF 00 12 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 01 FF 00 07 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 03 01 01 07 00 3A 48 07 00 3E 03 10 59 07 00 3E 43 01 43 07 00 3E FF 00 03 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 01 62 07 00 3E 43 01 47 07 00 3E 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4E 07 00 3E 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 48 07 00 3E 03 5F 07 00 3E 43 01 47 07 00 3E 03 07 45 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4E 07 00 3E 03 04 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 4A 07 00 3E 03 4F 07 00 3E 43 01 46 07 00 3E 03 16 51 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 48 07 00 3E 03 59 07 00 3E 43 01 4B 07 00 3E 03 5F 07 00 3E 43 01 45 07 00 3E 03 1C 40 01 45 01 FF 00 01 00 23 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 00 02 01 07 00 3A 48 07 00 3E 03 42 01 FF 00 29 00 24 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 00 01 07 00 3E 03 49 07 00 3E 43 07 01 86 FD 00 2E 07 01 8C 07 01 AE FF 00 30 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 01 07 00 3E FF 00 03 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 02 07 01 BD 07 01 BD 45 07 00 3E 03 49 07 00 3E 43 07 01 B7 4A 07 00 3E 03 0D 41 07 01 B7 FF 00 05 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 02 07 01 BD 07 01 BD FF 00 01 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 03 07 01 BD 07 01 BD 07 00 3A 48 07 00 3E 03 4F 07 00 3E 43 07 01 B7 4A 07 00 3E 03 0D 41 07 01 B7 FF 00 07 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 02 07 01 B7 07 00 3A 4B 07 00 3E FF 00 03 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 02 07 01 BD 07 01 BD 44 07 01 B7 55 07 00 3E 03 4F 07 00 3E FF 00 03 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 07 01 80 07 01 8C 07 01 AE 07 01 B7 00 02 03 03 40 03 01 F8 00 04 FA 00 24 44 03 FF 00 D9 00 25 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 00 01 07 00 3E 03 41 01 FF 00 01 00 25 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 00 02 01 07 00 3A 48 07 00 3E 03 40 01 02 40 01 FF 00 28 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 01 01 00 01 07 00 3E 03 41 01 FF 00 01 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 01 01 00 02 01 07 00 3A 4E 07 00 3E 03 41 01 FF 00 07 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 01 01 00 02 01 07 00 3A 48 07 00 3E 03 48 07 00 3E 43 07 00 02 59 07 00 3E 43 01 4E 01 4D 07 00 3E 43 01 45 07 00 3E 03 48 07 00 3E 43 01 FF 00 01 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 01 01 00 02 01 07 00 3A 48 07 00 3E 03 4E 07 00 3E 43 07 00 02 69 07 00 3E 43 01 02 40 07 00 02 FF 00 4A 00 27 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 12 03 03 01 01 01 00 02 07 00 02 07 00 3A 21 07 42 07 00 3E FF 00 03 00 0A 07 00 02 07 00 5B 04 07 00 46 04 04 04 04 04 07 00 3A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     105    108    112    Ljava/lang/RuntimeException;
        //  112    126    129    133    Ljava/lang/RuntimeException;
        //  123    141    144    148    Ljava/lang/RuntimeException;
        //  148    162    165    169    Ljava/lang/RuntimeException;
        //  159    187    190    194    Ljava/lang/RuntimeException;
        //  194    204    207    211    Ljava/lang/RuntimeException;
        //  201    240    243    247    Ljava/lang/RuntimeException;
        //  211    249    252    256    Ljava/lang/RuntimeException;
        //  278    286    289    293    Ljava/lang/RuntimeException;
        //  283    316    319    323    Ljava/lang/RuntimeException;
        //  293    326    329    333    Ljava/lang/RuntimeException;
        //  540    552    555    559    Ljava/lang/RuntimeException;
        //  547    560    563    567    Ljava/lang/RuntimeException;
        //  573    585    588    592    Ljava/lang/RuntimeException;
        //  580    593    596    600    Ljava/lang/RuntimeException;
        //  606    618    621    625    Ljava/lang/RuntimeException;
        //  613    626    629    633    Ljava/lang/RuntimeException;
        //  659    671    674    678    Ljava/lang/RuntimeException;
        //  666    679    682    686    Ljava/lang/RuntimeException;
        //  692    704    707    711    Ljava/lang/RuntimeException;
        //  699    712    715    719    Ljava/lang/RuntimeException;
        //  781    793    796    800    Ljava/lang/RuntimeException;
        //  788    801    804    808    Ljava/lang/RuntimeException;
        //  814    842    845    849    Ljava/lang/RuntimeException;
        //  837    850    853    857    Ljava/lang/RuntimeException;
        //  863    891    894    898    Ljava/lang/RuntimeException;
        //  886    899    902    906    Ljava/lang/RuntimeException;
        //  941    1004   1004   1008   Ljava/lang/RuntimeException;
        //  1016   1026   1029   1033   Ljava/lang/RuntimeException;
        //  1023   1046   1049   1053   Ljava/lang/RuntimeException;
        //  1033   1056   1059   1063   Ljava/lang/RuntimeException;
        //  1073   1087   1090   1094   Ljava/lang/RuntimeException;
        //  1104   1118   1121   1125   Ljava/lang/RuntimeException;
        //  1135   1143   1146   1150   Ljava/lang/RuntimeException;
        //  1140   1163   1166   1170   Ljava/lang/RuntimeException;
        //  1150   1173   1176   1180   Ljava/lang/RuntimeException;
        //  1190   1204   1207   1211   Ljava/lang/RuntimeException;
        //  1221   1229   1232   1236   Ljava/lang/RuntimeException;
        //  1226   1249   1252   1256   Ljava/lang/RuntimeException;
        //  1236   1259   1262   1266   Ljava/lang/RuntimeException;
        //  1276   1290   1293   1297   Ljava/lang/RuntimeException;
        //  1307   1315   1318   1322   Ljava/lang/RuntimeException;
        //  1312   1335   1338   1342   Ljava/lang/RuntimeException;
        //  1322   1345   1348   1352   Ljava/lang/RuntimeException;
        //  1362   1376   1379   1383   Ljava/lang/RuntimeException;
        //  1393   1407   1410   1414   Ljava/lang/RuntimeException;
        //  1428   1436   1439   1443   Ljava/lang/RuntimeException;
        //  1470   1480   1483   1487   Ljava/lang/RuntimeException;
        //  1477   1500   1503   1507   Ljava/lang/RuntimeException;
        //  1487   1510   1513   1517   Ljava/lang/RuntimeException;
        //  1527   1541   1544   1548   Ljava/lang/RuntimeException;
        //  1558   1572   1575   1579   Ljava/lang/RuntimeException;
        //  1589   1597   1600   1604   Ljava/lang/RuntimeException;
        //  1594   1617   1620   1624   Ljava/lang/RuntimeException;
        //  1604   1627   1630   1634   Ljava/lang/RuntimeException;
        //  1644   1658   1661   1665   Ljava/lang/RuntimeException;
        //  1675   1683   1686   1690   Ljava/lang/RuntimeException;
        //  1680   1703   1706   1710   Ljava/lang/RuntimeException;
        //  1690   1713   1716   1720   Ljava/lang/RuntimeException;
        //  1730   1744   1747   1751   Ljava/lang/RuntimeException;
        //  1761   1775   1778   1782   Ljava/lang/RuntimeException;
        //  1792   1800   1803   1807   Ljava/lang/RuntimeException;
        //  1834   1844   1847   1851   Ljava/lang/RuntimeException;
        //  1841   1864   1867   1871   Ljava/lang/RuntimeException;
        //  1851   1874   1877   1881   Ljava/lang/RuntimeException;
        //  1891   1905   1908   1912   Ljava/lang/RuntimeException;
        //  1922   1936   1939   1943   Ljava/lang/RuntimeException;
        //  1953   1967   1970   1974   Ljava/lang/RuntimeException;
        //  1984   1992   1995   1999   Ljava/lang/RuntimeException;
        //  1989   2012   2015   2019   Ljava/lang/RuntimeException;
        //  1999   2022   2025   2029   Ljava/lang/RuntimeException;
        //  2039   2047   2050   2054   Ljava/lang/RuntimeException;
        //  2044   2067   2070   2074   Ljava/lang/RuntimeException;
        //  2054   2077   2080   2084   Ljava/lang/RuntimeException;
        //  2094   2108   2111   2115   Ljava/lang/RuntimeException;
        //  2125   2139   2142   2146   Ljava/lang/RuntimeException;
        //  2156   2164   2167   2171   Ljava/lang/RuntimeException;
        //  2161   2184   2187   2191   Ljava/lang/RuntimeException;
        //  2171   2194   2197   2201   Ljava/lang/RuntimeException;
        //  2211   2219   2222   2226   Ljava/lang/RuntimeException;
        //  2253   2263   2266   2270   Ljava/lang/RuntimeException;
        //  2260   2283   2286   2290   Ljava/lang/RuntimeException;
        //  2270   2293   2296   2300   Ljava/lang/RuntimeException;
        //  2310   2324   2327   2331   Ljava/lang/RuntimeException;
        //  2341   2355   2358   2362   Ljava/lang/RuntimeException;
        //  2372   2380   2383   2387   Ljava/lang/RuntimeException;
        //  2377   2400   2403   2407   Ljava/lang/RuntimeException;
        //  2387   2410   2413   2417   Ljava/lang/RuntimeException;
        //  2427   2435   2438   2442   Ljava/lang/RuntimeException;
        //  2432   2455   2458   2462   Ljava/lang/RuntimeException;
        //  2442   2465   2468   2472   Ljava/lang/RuntimeException;
        //  2482   2496   2499   2503   Ljava/lang/RuntimeException;
        //  2513   2527   2530   2534   Ljava/lang/RuntimeException;
        //  2544   2558   2561   2565   Ljava/lang/RuntimeException;
        //  2575   2583   2586   2590   Ljava/lang/RuntimeException;
        //  2617   2627   2630   2634   Ljava/lang/RuntimeException;
        //  2624   2647   2650   2654   Ljava/lang/RuntimeException;
        //  2634   2657   2660   2664   Ljava/lang/RuntimeException;
        //  2674   2688   2691   2695   Ljava/lang/RuntimeException;
        //  2705   2719   2722   2726   Ljava/lang/RuntimeException;
        //  2736   2750   2753   2757   Ljava/lang/RuntimeException;
        //  2767   2775   2778   2782   Ljava/lang/RuntimeException;
        //  2772   2795   2798   2802   Ljava/lang/RuntimeException;
        //  2782   2805   2808   2812   Ljava/lang/RuntimeException;
        //  2822   2830   2833   2837   Ljava/lang/RuntimeException;
        //  2827   2850   2853   2857   Ljava/lang/RuntimeException;
        //  2837   2860   2863   2867   Ljava/lang/RuntimeException;
        //  2877   2885   2888   2892   Ljava/lang/RuntimeException;
        //  2919   2929   2932   2936   Ljava/lang/RuntimeException;
        //  2926   2949   2952   2956   Ljava/lang/RuntimeException;
        //  2936   2959   2962   2966   Ljava/lang/RuntimeException;
        //  2976   2990   2993   2997   Ljava/lang/RuntimeException;
        //  3007   3021   3024   3028   Ljava/lang/RuntimeException;
        //  3038   3046   3049   3053   Ljava/lang/RuntimeException;
        //  3043   3066   3069   3073   Ljava/lang/RuntimeException;
        //  3053   3076   3079   3083   Ljava/lang/RuntimeException;
        //  3093   3101   3104   3108   Ljava/lang/RuntimeException;
        //  3135   3145   3148   3152   Ljava/lang/RuntimeException;
        //  3142   3165   3168   3172   Ljava/lang/RuntimeException;
        //  3152   3175   3178   3182   Ljava/lang/RuntimeException;
        //  3192   3206   3209   3213   Ljava/lang/RuntimeException;
        //  3223   3231   3234   3238   Ljava/lang/RuntimeException;
        //  3228   3251   3254   3258   Ljava/lang/RuntimeException;
        //  3238   3261   3264   3268   Ljava/lang/RuntimeException;
        //  3278   3286   3289   3293   Ljava/lang/RuntimeException;
        //  3320   3336   3339   3343   Ljava/lang/RuntimeException;
        //  3353   3361   3364   3368   Ljava/lang/RuntimeException;
        //  3358   3375   3378   3382   Ljava/lang/RuntimeException;
        //  3368   3385   3388   3392   Ljava/lang/RuntimeException;
        //  3419   3435   3438   3442   Ljava/lang/RuntimeException;
        //  3452   3460   3463   3467   Ljava/lang/RuntimeException;
        //  3457   3474   3477   3481   Ljava/lang/RuntimeException;
        //  3467   3484   3487   3491   Ljava/lang/RuntimeException;
        //  3518   3534   3537   3541   Ljava/lang/RuntimeException;
        //  3551   3559   3562   3566   Ljava/lang/RuntimeException;
        //  3556   3574   3577   3581   Ljava/lang/RuntimeException;
        //  3566   3590   3593   3597   Ljava/lang/RuntimeException;
        //  3581   3612   3615   3619   Ljava/lang/RuntimeException;
        //  3597   3622   3625   3629   Ljava/lang/RuntimeException;
        //  3637   3646   3649   3653   Ljava/lang/RuntimeException;
        //  3653   3661   3664   3668   Ljava/lang/RuntimeException;
        //  3658   3677   3680   3684   Ljava/lang/RuntimeException;
        //  3668   3687   3690   3694   Ljava/lang/RuntimeException;
        //  3702   3726   3729   3733   Ljava/lang/RuntimeException;
        //  3713   3735   3738   3742   Ljava/lang/RuntimeException;
        //  3787   3801   3804   3808   Ljava/lang/RuntimeException;
        //  3818   3828   3831   3835   Ljava/lang/RuntimeException;
        //  3823   3842   3845   3849   Ljava/lang/RuntimeException;
        //  3835   3853   3856   3860   Ljava/lang/RuntimeException;
        //  3849   3867   3870   3874   Ljava/lang/RuntimeException;
        //  3860   3879   3882   3886   Ljava/lang/RuntimeException;
        //  3874   3899   3902   3906   Ljava/lang/RuntimeException;
        //  3886   3909   3912   3916   Ljava/lang/RuntimeException;
        //  3958   3972   3975   3979   Ljava/lang/RuntimeException;
        //  3989   3999   4002   4006   Ljava/lang/RuntimeException;
        //  3994   4019   4022   4026   Ljava/lang/RuntimeException;
        //  4006   4031   4034   4038   Ljava/lang/RuntimeException;
        //  4048   4062   4065   4069   Ljava/lang/RuntimeException;
        //  4084   4092   4095   4099   Ljava/lang/RuntimeException;
        //  4089   4106   4109   4113   Ljava/lang/RuntimeException;
        //  4099   4122   4125   4129   Ljava/lang/RuntimeException;
        //  4113   4158   4161   4165   Ljava/lang/RuntimeException;
        //  4129   4169   4172   4176   Ljava/lang/RuntimeException;
        //  4191   4199   4202   4206   Ljava/lang/RuntimeException;
        //  4196   4219   4222   4226   Ljava/lang/RuntimeException;
        //  4206   4229   4232   4236   Ljava/lang/RuntimeException;
        //  4246   4254   4257   4261   Ljava/lang/RuntimeException;
        //  4251   4274   4277   4281   Ljava/lang/RuntimeException;
        //  4261   4284   4287   4291   Ljava/lang/RuntimeException;
        //  4301   4309   4312   4316   Ljava/lang/RuntimeException;
        //  4369   4379   4382   4386   Ljava/lang/RuntimeException;
        //  4445   4636   4636   4640   Ljava/lang/RuntimeException;
        //  4801   4817   4820   4824   Ljava/lang/RuntimeException;
        //  4839   4847   4850   4854   Ljava/lang/RuntimeException;
        //  4844   4868   4871   4875   Ljava/lang/RuntimeException;
        //  4854   4878   4881   4885   Ljava/lang/RuntimeException;
        //  4875   4910   4913   4917   Ljava/lang/RuntimeException;
        //  4885   4920   4923   4927   Ljava/lang/RuntimeException;
        //  4953   4966   4969   4973   Ljava/lang/RuntimeException;
        //  5018   5032   5035   5039   Ljava/lang/RuntimeException;
        //  5065   5080   5083   5087   Ljava/lang/RuntimeException;
        //  5129   5143   5146   5150   Ljava/lang/RuntimeException;
        //  5195   5209   5212   5216   Ljava/lang/RuntimeException;
        //  5256   5270   5273   5277   Ljava/lang/RuntimeException;
        //  5303   5319   5322   5326   Ljava/lang/RuntimeException;
        //  5353   5367   5370   5374   Ljava/lang/RuntimeException;
        //  5380   5414   5417   5421   Ljava/lang/RuntimeException;
        //  5391   5422   5425   5429   Ljava/lang/RuntimeException;
        //  5429   5461   5464   5468   Ljava/lang/RuntimeException;
        //  5432   5473   5476   5480   Ljava/lang/RuntimeException;
        //  5506   5520   5523   5527   Ljava/lang/RuntimeException;
        //  5553   5561   5564   5568   Ljava/lang/RuntimeException;
        //  5558   5597   5600   5604   Ljava/lang/RuntimeException;
        //  5568   5609   5612   5616   Ljava/lang/RuntimeException;
        //  5630   5644   5647   5651   Ljava/lang/RuntimeException;
        //  5674   5684   5687   5691   Ljava/lang/RuntimeException;
        //  5679   5704   5707   5711   Ljava/lang/RuntimeException;
        //  5691   5715   5718   5722   Ljava/lang/RuntimeException;
        //  5763   5771   5774   5778   Ljava/lang/RuntimeException;
        //  5768   5801   5804   5808   Ljava/lang/RuntimeException;
        //  5778   5817   5820   5824   Ljava/lang/RuntimeException;
        //  5808   5853   5856   5860   Ljava/lang/RuntimeException;
        //  5824   5863   5866   5870   Ljava/lang/RuntimeException;
        //  5906   5914   5917   5921   Ljava/lang/RuntimeException;
        //  5948   5963   5966   5970   Ljava/lang/RuntimeException;
        //  5960   5977   5980   5984   Ljava/lang/RuntimeException;
        //  6053   6077   6080   6084   Ljava/lang/RuntimeException;
        //  6058   6087   6090   6094   Ljava/lang/RuntimeException;
        //  6084   6101   6104   6108   Ljava/lang/RuntimeException;
        //  6094   6116   6119   6123   Ljava/lang/RuntimeException;
        //  6145   6153   6156   6160   Ljava/lang/RuntimeException;
        //  6150   6173   6176   6180   Ljava/lang/RuntimeException;
        //  6160   6188   6191   6195   Ljava/lang/RuntimeException;
        //  6211   6228   6231   6235   Ljava/lang/RuntimeException;
        //  6240   6259   6262   6266   Ljava/lang/RuntimeException;
        //  6255   6279   6282   6286   Ljava/lang/RuntimeException;
        //  6531   6551   6554   6558   Ljava/lang/RuntimeException;
        //  6560   6568   6571   6575   Ljava/lang/RuntimeException;
        //  6602   6618   6621   6625   Ljava/lang/RuntimeException;
        //  6627   6641   6644   6648   Ljava/lang/RuntimeException;
        //  6650   6664   6667   6671   Ljava/lang/RuntimeException;
        //  6661   6677   6680   6684   Ljava/lang/RuntimeException;
        //  6671   6707   6710   6714   Ljava/lang/RuntimeException;
        //  6714   6740   6743   6747   Ljava/lang/RuntimeException;
        //  6723   6750   6753   6757   Ljava/lang/RuntimeException;
        //  6747   6763   6766   6770   Ljava/lang/RuntimeException;
        //  6770   6778   6781   6785   Ljava/lang/RuntimeException;
        //  6775   6797   6800   6804   Ljava/lang/RuntimeException;
        //  6785   6843   6846   6850   Ljava/lang/RuntimeException;
        //  6854   6971   6974   6978   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0211:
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
    
    private boolean lambda$handle$0(final AttributeModifier attributeModifier) {
        return attributeModifier.getUniqueId().equals(this.Vulcan_I);
    }
    
    public static void Vulcan_Y(final String vulcan_s) {
        ElytraN.Vulcan_s = vulcan_s;
    }
    
    public static String Vulcan_B() {
        return ElytraN.Vulcan_s;
    }
    
    static {
        b = Vulcan_a.a(-4427904386133125619L, 6955739210451202267L, MethodHandles.lookup().lookupClass()).a(47038829744887L);
        final String s = "HY67G";
        final long n = ElytraN.b ^ 0xE44B66AB9EDL;
        Vulcan_Y(s);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[6];
        int n2 = 0;
        String s2;
        int n3 = (s2 = "²m¼}C;#±(\u00f7\u0099¤[~]!\u000f\u0085·\u0015\u00e4\u00cc·\u0098xd\u0098[\r\u001c!n \u00e7L»¤\u00ed\u008d\u00c5.\u001eat\f\u0096L\u009d\u00ff\b\r\u00f5\u009do\u007fv28\b\u000b\u001e\u008a\u009f7\u0092R\u008a").length();
        int n4 = 8;
        int n5 = -1;
    Label_0149:
        while (true) {
            while (true) {
                ++n5;
                final String s3 = s2;
                final int beginIndex = n5;
                String s4 = s3.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = b(instance.doFinal(s4.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                continue Label_0149;
                            }
                            n3 = (s2 = "G\u008c¼P.\u00d7\r\u00ef\u0010y}µ;zz\u0092\u00f1\u000f\u00fc\"\\}\u00017-").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                break;
                            }
                            break Label_0149;
                        }
                    }
                    ++n5;
                    final String s5 = s2;
                    final int beginIndex2 = n5;
                    s4 = s5.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        d = d2;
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
