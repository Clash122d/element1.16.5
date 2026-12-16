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
import org.bukkit.attribute.AttributeModifier;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.UUID;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Speed", type = 'B', complexType = "Ground", description = "Moving too quickly on the ground.")
public class SpeedB extends AbstractCheck
{
    public final UUID Vulcan_f;
    private static final long b;
    private static final String[] d;
    
    public SpeedB(final Vulcan_eR vulcan_eR) {
        final long n = SpeedB.b ^ 0x565DC747E9D6L;
        SpeedE.Vulcan_Y();
        super(vulcan_eR);
        this.Vulcan_f = UUID.fromString(SpeedB.d[5]);
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                SpeedE.Vulcan_x(new String[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          99927444616179
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          73208193498323
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          64664985577688
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_Y:()[Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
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
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       110
        //    85: ifeq            7015
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           15
        //   112: lload_3        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            154
        //   118: ifnonnull       146
        //   121: ifne            7015
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_n:([Ljava/lang/Object;)Z
        //   139: goto            146
        //   142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: lload_3        
        //   147: lconst_0       
        //   148: lcmp           
        //   149: ifle            192
        //   152: aload           15
        //   154: ifnonnull       192
        //   157: ifne            7015
        //   160: goto            167
        //   163: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: bipush          50
        //   194: aload           15
        //   196: ifnonnull       254
        //   199: if_icmpgt       257
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: aload_0        
        //   210: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   213: iconst_0       
        //   214: anewarray       Ljava/lang/Object;
        //   217: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   227: aload           15
        //   229: lload_3        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: ifle            278
        //   235: ifnonnull       276
        //   238: goto            245
        //   241: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   244: athrow         
        //   245: bipush          50
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: if_icmple       258
        //   257: return         
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yZ:([Ljava/lang/Object;)Z
        //   276: aload           15
        //   278: ifnonnull       332
        //   281: ifne            331
        //   284: goto            291
        //   287: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: aload_0        
        //   292: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   295: iconst_0       
        //   296: anewarray       Ljava/lang/Object;
        //   299: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   302: iconst_0       
        //   303: anewarray       Ljava/lang/Object;
        //   306: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:([Ljava/lang/Object;)Z
        //   309: aload           15
        //   311: ifnonnull       332
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: ifeq            335
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: iconst_1       
        //   332: goto            336
        //   335: iconst_0       
        //   336: istore          16
        //   338: aload_0        
        //   339: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   342: iconst_0       
        //   343: anewarray       Ljava/lang/Object;
        //   346: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   349: iconst_0       
        //   350: anewarray       Ljava/lang/Object;
        //   353: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   356: dstore          17
        //   358: aload_0        
        //   359: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   362: iconst_0       
        //   363: anewarray       Ljava/lang/Object;
        //   366: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   369: iconst_0       
        //   370: anewarray       Ljava/lang/Object;
        //   373: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   376: dstore          19
        //   378: aload_0        
        //   379: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   382: iconst_0       
        //   383: anewarray       Ljava/lang/Object;
        //   386: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   389: iconst_0       
        //   390: anewarray       Ljava/lang/Object;
        //   393: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HH:([Ljava/lang/Object;)I
        //   396: istore          21
        //   398: aload_0        
        //   399: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   402: iconst_0       
        //   403: anewarray       Ljava/lang/Object;
        //   406: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   409: iconst_0       
        //   410: anewarray       Ljava/lang/Object;
        //   413: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //   416: istore          22
        //   418: aload_0        
        //   419: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   422: iconst_0       
        //   423: anewarray       Ljava/lang/Object;
        //   426: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   429: iconst_0       
        //   430: anewarray       Ljava/lang/Object;
        //   433: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)I
        //   436: istore          23
        //   438: aload_0        
        //   439: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   442: iconst_0       
        //   443: anewarray       Ljava/lang/Object;
        //   446: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   449: iconst_0       
        //   450: anewarray       Ljava/lang/Object;
        //   453: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   456: istore          24
        //   458: aload_0        
        //   459: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   462: iconst_0       
        //   463: anewarray       Ljava/lang/Object;
        //   466: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   469: iconst_0       
        //   470: anewarray       Ljava/lang/Object;
        //   473: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   476: istore          25
        //   478: aload_0        
        //   479: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   482: iconst_0       
        //   483: anewarray       Ljava/lang/Object;
        //   486: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   489: iconst_0       
        //   490: anewarray       Ljava/lang/Object;
        //   493: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HV:([Ljava/lang/Object;)I
        //   496: istore          26
        //   498: aload_0        
        //   499: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   502: iconst_0       
        //   503: anewarray       Ljava/lang/Object;
        //   506: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   509: iconst_0       
        //   510: anewarray       Ljava/lang/Object;
        //   513: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)I
        //   516: istore          27
        //   518: aload_0        
        //   519: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   522: iconst_0       
        //   523: anewarray       Ljava/lang/Object;
        //   526: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   529: iconst_0       
        //   530: anewarray       Ljava/lang/Object;
        //   533: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   536: istore          28
        //   538: iload           22
        //   540: aload           15
        //   542: ifnonnull       565
        //   545: bipush          45
        //   547: if_icmpge       568
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: iconst_1       
        //   558: goto            565
        //   561: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   564: athrow         
        //   565: goto            569
        //   568: iconst_0       
        //   569: istore          29
        //   571: iload           23
        //   573: aload           15
        //   575: ifnonnull       598
        //   578: bipush          60
        //   580: if_icmpge       601
        //   583: goto            590
        //   586: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   589: athrow         
        //   590: iconst_1       
        //   591: goto            598
        //   594: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   597: athrow         
        //   598: goto            602
        //   601: iconst_0       
        //   602: istore          30
        //   604: iload           28
        //   606: aload           15
        //   608: ifnonnull       631
        //   611: bipush          30
        //   613: if_icmpge       634
        //   616: goto            623
        //   619: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   622: athrow         
        //   623: iconst_1       
        //   624: goto            631
        //   627: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   630: athrow         
        //   631: goto            635
        //   634: iconst_0       
        //   635: istore          31
        //   637: aload_0        
        //   638: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   641: iconst_0       
        //   642: anewarray       Ljava/lang/Object;
        //   645: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   648: iconst_0       
        //   649: anewarray       Ljava/lang/Object;
        //   652: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Z
        //   655: istore          32
        //   657: iload           24
        //   659: aload           15
        //   661: ifnonnull       684
        //   664: bipush          30
        //   666: if_icmpge       687
        //   669: goto            676
        //   672: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: iconst_1       
        //   677: goto            684
        //   680: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   683: athrow         
        //   684: goto            688
        //   687: iconst_0       
        //   688: istore          33
        //   690: iload           26
        //   692: aload           15
        //   694: ifnonnull       717
        //   697: bipush          40
        //   699: if_icmpge       720
        //   702: goto            709
        //   705: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   708: athrow         
        //   709: iconst_1       
        //   710: goto            717
        //   713: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   716: athrow         
        //   717: goto            721
        //   720: iconst_0       
        //   721: istore          34
        //   723: aload_0        
        //   724: iconst_1       
        //   725: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   728: dup            
        //   729: iconst_0       
        //   730: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   733: aastore        
        //   734: lload           11
        //   736: iconst_2       
        //   737: anewarray       Ljava/lang/Object;
        //   740: dup_x2         
        //   741: dup_x2         
        //   742: pop            
        //   743: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   746: iconst_1       
        //   747: swap           
        //   748: aastore        
        //   749: dup_x1         
        //   750: swap           
        //   751: iconst_0       
        //   752: swap           
        //   753: aastore        
        //   754: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //   757: istore          35
        //   759: aload_0        
        //   760: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   763: iconst_0       
        //   764: anewarray       Ljava/lang/Object;
        //   767: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   770: iconst_0       
        //   771: anewarray       Ljava/lang/Object;
        //   774: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yy:([Ljava/lang/Object;)Z
        //   777: istore          36
        //   779: iload           27
        //   781: aload           15
        //   783: ifnonnull       806
        //   786: bipush          20
        //   788: if_icmpge       809
        //   791: goto            798
        //   794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   797: athrow         
        //   798: iconst_1       
        //   799: goto            806
        //   802: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   805: athrow         
        //   806: goto            810
        //   809: iconst_0       
        //   810: istore          37
        //   812: aload_0        
        //   813: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   816: iconst_0       
        //   817: anewarray       Ljava/lang/Object;
        //   820: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   823: iconst_0       
        //   824: anewarray       Ljava/lang/Object;
        //   827: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HF:([Ljava/lang/Object;)I
        //   830: aload           15
        //   832: ifnonnull       855
        //   835: bipush          30
        //   837: if_icmpge       858
        //   840: goto            847
        //   843: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   846: athrow         
        //   847: iconst_1       
        //   848: goto            855
        //   851: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   854: athrow         
        //   855: goto            859
        //   858: iconst_0       
        //   859: istore          38
        //   861: aload_0        
        //   862: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   865: iconst_0       
        //   866: anewarray       Ljava/lang/Object;
        //   869: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   872: iconst_0       
        //   873: anewarray       Ljava/lang/Object;
        //   876: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   879: aload           15
        //   881: ifnonnull       904
        //   884: bipush          30
        //   886: if_icmpge       907
        //   889: goto            896
        //   892: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   895: athrow         
        //   896: iconst_1       
        //   897: goto            904
        //   900: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   903: athrow         
        //   904: goto            908
        //   907: iconst_0       
        //   908: istore          39
        //   910: aload_0        
        //   911: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   914: lload           9
        //   916: iconst_2       
        //   917: anewarray       Ljava/lang/Object;
        //   920: dup_x2         
        //   921: dup_x2         
        //   922: pop            
        //   923: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   926: iconst_1       
        //   927: swap           
        //   928: aastore        
        //   929: dup_x1         
        //   930: swap           
        //   931: iconst_0       
        //   932: swap           
        //   933: aastore        
        //   934: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)D
        //   937: dstore          40
        //   939: iload           21
        //   941: aload           15
        //   943: ifnonnull       3547
        //   946: tableswitch {
        //                0: 1004
        //                1: 1458
        //                2: 1822
        //                3: 2241
        //                4: 2605
        //                5: 2907
        //                6: 3123
        //                7: 3308
        //                8: 3407
        //                9: 3506
        //          default: 3545
        //        }
        //  1000: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1003: athrow         
        //  1004: dload           40
        //  1006: ldc2_w          0.323
        //  1009: dadd           
        //  1010: dstore          40
        //  1012: iload           29
        //  1014: aload           15
        //  1016: ifnonnull       1069
        //  1019: ifeq            1067
        //  1022: goto            1029
        //  1025: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1028: athrow         
        //  1029: iload           16
        //  1031: aload           15
        //  1033: lload_3        
        //  1034: lconst_0       
        //  1035: lcmp           
        //  1036: iflt            1071
        //  1039: ifnonnull       1069
        //  1042: goto            1049
        //  1045: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1048: athrow         
        //  1049: ifne            1067
        //  1052: goto            1059
        //  1055: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1058: athrow         
        //  1059: dload           40
        //  1061: ldc2_w          0.076
        //  1064: dadd           
        //  1065: dstore          40
        //  1067: iload           30
        //  1069: aload           15
        //  1071: lload_3        
        //  1072: lconst_0       
        //  1073: lcmp           
        //  1074: iflt            1102
        //  1077: ifnonnull       1100
        //  1080: ifeq            1098
        //  1083: goto            1090
        //  1086: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1089: athrow         
        //  1090: dload           40
        //  1092: ldc2_w          0.08
        //  1095: dadd           
        //  1096: dstore          40
        //  1098: iload           32
        //  1100: aload           15
        //  1102: lload_3        
        //  1103: lconst_0       
        //  1104: lcmp           
        //  1105: iflt            1133
        //  1108: ifnonnull       1131
        //  1111: ifeq            1129
        //  1114: goto            1121
        //  1117: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1120: athrow         
        //  1121: dload           40
        //  1123: ldc2_w          0.35
        //  1126: dadd           
        //  1127: dstore          40
        //  1129: iload           29
        //  1131: aload           15
        //  1133: ifnonnull       1186
        //  1136: ifeq            1184
        //  1139: goto            1146
        //  1142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1145: athrow         
        //  1146: iload           30
        //  1148: aload           15
        //  1150: lload_3        
        //  1151: lconst_0       
        //  1152: lcmp           
        //  1153: iflt            1188
        //  1156: ifnonnull       1186
        //  1159: goto            1166
        //  1162: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1165: athrow         
        //  1166: ifeq            1184
        //  1169: goto            1176
        //  1172: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1175: athrow         
        //  1176: dload           40
        //  1178: ldc2_w          0.35
        //  1181: dadd           
        //  1182: dstore          40
        //  1184: iload           33
        //  1186: aload           15
        //  1188: lload_3        
        //  1189: lconst_0       
        //  1190: lcmp           
        //  1191: iflt            1219
        //  1194: ifnonnull       1217
        //  1197: ifeq            1215
        //  1200: goto            1207
        //  1203: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1206: athrow         
        //  1207: dload           40
        //  1209: ldc2_w          0.05
        //  1212: dadd           
        //  1213: dstore          40
        //  1215: iload           34
        //  1217: aload           15
        //  1219: ifnonnull       1272
        //  1222: ifeq            1270
        //  1225: goto            1232
        //  1228: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1231: athrow         
        //  1232: iload           30
        //  1234: aload           15
        //  1236: lload_3        
        //  1237: lconst_0       
        //  1238: lcmp           
        //  1239: ifle            1274
        //  1242: ifnonnull       1272
        //  1245: goto            1252
        //  1248: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1251: athrow         
        //  1252: ifeq            1270
        //  1255: goto            1262
        //  1258: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1261: athrow         
        //  1262: dload           40
        //  1264: ldc2_w          0.6
        //  1267: dadd           
        //  1268: dstore          40
        //  1270: iload           36
        //  1272: aload           15
        //  1274: lload_3        
        //  1275: lconst_0       
        //  1276: lcmp           
        //  1277: iflt            1305
        //  1280: ifnonnull       1303
        //  1283: ifeq            1301
        //  1286: goto            1293
        //  1289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1292: athrow         
        //  1293: dload           40
        //  1295: ldc2_w          0.04
        //  1298: dadd           
        //  1299: dstore          40
        //  1301: iload           23
        //  1303: aload           15
        //  1305: ifnonnull       1358
        //  1308: ifne            1356
        //  1311: goto            1318
        //  1314: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1317: athrow         
        //  1318: iload           36
        //  1320: aload           15
        //  1322: lload_3        
        //  1323: lconst_0       
        //  1324: lcmp           
        //  1325: iflt            1360
        //  1328: ifnonnull       1358
        //  1331: goto            1338
        //  1334: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1337: athrow         
        //  1338: ifeq            1356
        //  1341: goto            1348
        //  1344: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1347: athrow         
        //  1348: dload           40
        //  1350: ldc2_w          0.1
        //  1353: dadd           
        //  1354: dstore          40
        //  1356: iload           34
        //  1358: aload           15
        //  1360: lload_3        
        //  1361: lconst_0       
        //  1362: lcmp           
        //  1363: iflt            1391
        //  1366: ifnonnull       1389
        //  1369: ifeq            1387
        //  1372: goto            1379
        //  1375: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1378: athrow         
        //  1379: dload           40
        //  1381: ldc2_w          0.1
        //  1384: dadd           
        //  1385: dstore          40
        //  1387: iload           37
        //  1389: aload           15
        //  1391: lload_3        
        //  1392: lconst_0       
        //  1393: lcmp           
        //  1394: ifle            1426
        //  1397: ifnonnull       1424
        //  1400: ifeq            1418
        //  1403: goto            1410
        //  1406: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1409: athrow         
        //  1410: dload           40
        //  1412: ldc2_w          0.1
        //  1415: dadd           
        //  1416: dstore          40
        //  1418: dload           19
        //  1420: ldc2_w          0.41999998688697815
        //  1423: dcmpl          
        //  1424: aload           15
        //  1426: ifnonnull       3547
        //  1429: ifne            3545
        //  1432: goto            1439
        //  1435: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1438: athrow         
        //  1439: dload           40
        //  1441: ldc2_w          0.03
        //  1444: dadd           
        //  1445: dstore          40
        //  1447: lload_3        
        //  1448: lconst_0       
        //  1449: lcmp           
        //  1450: iflt            1466
        //  1453: aload           15
        //  1455: ifnull          3545
        //  1458: dload           40
        //  1460: ldc2_w          0.025
        //  1463: dadd           
        //  1464: dstore          40
        //  1466: iload           29
        //  1468: aload           15
        //  1470: ifnonnull       1523
        //  1473: ifeq            1521
        //  1476: goto            1483
        //  1479: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1482: athrow         
        //  1483: iload           16
        //  1485: aload           15
        //  1487: lload_3        
        //  1488: lconst_0       
        //  1489: lcmp           
        //  1490: ifle            1525
        //  1493: ifnonnull       1523
        //  1496: goto            1503
        //  1499: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1502: athrow         
        //  1503: ifne            1521
        //  1506: goto            1513
        //  1509: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1512: athrow         
        //  1513: dload           40
        //  1515: ldc2_w          0.0728
        //  1518: dadd           
        //  1519: dstore          40
        //  1521: iload           30
        //  1523: aload           15
        //  1525: lload_3        
        //  1526: lconst_0       
        //  1527: lcmp           
        //  1528: ifle            1556
        //  1531: ifnonnull       1554
        //  1534: ifeq            1552
        //  1537: goto            1544
        //  1540: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1543: athrow         
        //  1544: dload           40
        //  1546: ldc2_w          0.1
        //  1549: dadd           
        //  1550: dstore          40
        //  1552: iload           32
        //  1554: aload           15
        //  1556: lload_3        
        //  1557: lconst_0       
        //  1558: lcmp           
        //  1559: ifle            1587
        //  1562: ifnonnull       1585
        //  1565: ifeq            1583
        //  1568: goto            1575
        //  1571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1574: athrow         
        //  1575: dload           40
        //  1577: ldc2_w          0.35
        //  1580: dadd           
        //  1581: dstore          40
        //  1583: iload           29
        //  1585: aload           15
        //  1587: ifnonnull       1640
        //  1590: ifeq            1638
        //  1593: goto            1600
        //  1596: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1599: athrow         
        //  1600: iload           30
        //  1602: aload           15
        //  1604: lload_3        
        //  1605: lconst_0       
        //  1606: lcmp           
        //  1607: ifle            1642
        //  1610: ifnonnull       1640
        //  1613: goto            1620
        //  1616: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1619: athrow         
        //  1620: ifeq            1638
        //  1623: goto            1630
        //  1626: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1629: athrow         
        //  1630: dload           40
        //  1632: ldc2_w          0.45
        //  1635: dadd           
        //  1636: dstore          40
        //  1638: iload           33
        //  1640: aload           15
        //  1642: lload_3        
        //  1643: lconst_0       
        //  1644: lcmp           
        //  1645: ifle            1673
        //  1648: ifnonnull       1671
        //  1651: ifeq            1669
        //  1654: goto            1661
        //  1657: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1660: athrow         
        //  1661: dload           40
        //  1663: ldc2_w          0.05
        //  1666: dadd           
        //  1667: dstore          40
        //  1669: iload           34
        //  1671: aload           15
        //  1673: ifnonnull       1726
        //  1676: ifeq            1724
        //  1679: goto            1686
        //  1682: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1685: athrow         
        //  1686: iload           30
        //  1688: aload           15
        //  1690: lload_3        
        //  1691: lconst_0       
        //  1692: lcmp           
        //  1693: iflt            1728
        //  1696: ifnonnull       1726
        //  1699: goto            1706
        //  1702: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1705: athrow         
        //  1706: ifeq            1724
        //  1709: goto            1716
        //  1712: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1715: athrow         
        //  1716: dload           40
        //  1718: ldc2_w          0.55
        //  1721: dadd           
        //  1722: dstore          40
        //  1724: iload           36
        //  1726: aload           15
        //  1728: lload_3        
        //  1729: lconst_0       
        //  1730: lcmp           
        //  1731: iflt            1759
        //  1734: ifnonnull       1757
        //  1737: ifeq            1755
        //  1740: goto            1747
        //  1743: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1746: athrow         
        //  1747: dload           40
        //  1749: ldc2_w          0.15
        //  1752: dadd           
        //  1753: dstore          40
        //  1755: iload           34
        //  1757: aload           15
        //  1759: lload_3        
        //  1760: lconst_0       
        //  1761: lcmp           
        //  1762: iflt            1790
        //  1765: ifnonnull       1788
        //  1768: ifeq            1786
        //  1771: goto            1778
        //  1774: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1777: athrow         
        //  1778: dload           40
        //  1780: ldc2_w          0.1
        //  1783: dadd           
        //  1784: dstore          40
        //  1786: iload           37
        //  1788: aload           15
        //  1790: ifnonnull       3547
        //  1793: ifeq            3545
        //  1796: goto            1803
        //  1799: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1802: athrow         
        //  1803: dload           40
        //  1805: ldc2_w          0.1
        //  1808: dadd           
        //  1809: dstore          40
        //  1811: lload_3        
        //  1812: lconst_0       
        //  1813: lcmp           
        //  1814: iflt            1830
        //  1817: aload           15
        //  1819: ifnull          3545
        //  1822: dload           40
        //  1824: ldc2_w          0.134
        //  1827: dadd           
        //  1828: dstore          40
        //  1830: iload           29
        //  1832: aload           15
        //  1834: ifnonnull       1887
        //  1837: ifeq            1885
        //  1840: goto            1847
        //  1843: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1846: athrow         
        //  1847: iload           16
        //  1849: aload           15
        //  1851: lload_3        
        //  1852: lconst_0       
        //  1853: lcmp           
        //  1854: ifle            1889
        //  1857: ifnonnull       1887
        //  1860: goto            1867
        //  1863: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1866: athrow         
        //  1867: ifne            1885
        //  1870: goto            1877
        //  1873: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1876: athrow         
        //  1877: dload           40
        //  1879: ldc2_w          0.06694
        //  1882: dadd           
        //  1883: dstore          40
        //  1885: iload           30
        //  1887: aload           15
        //  1889: lload_3        
        //  1890: lconst_0       
        //  1891: lcmp           
        //  1892: ifle            1920
        //  1895: ifnonnull       1918
        //  1898: ifeq            1916
        //  1901: goto            1908
        //  1904: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1907: athrow         
        //  1908: dload           40
        //  1910: ldc2_w          0.08
        //  1913: dadd           
        //  1914: dstore          40
        //  1916: iload           31
        //  1918: aload           15
        //  1920: lload_3        
        //  1921: lconst_0       
        //  1922: lcmp           
        //  1923: ifle            1951
        //  1926: ifnonnull       1949
        //  1929: ifeq            1947
        //  1932: goto            1939
        //  1935: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1938: athrow         
        //  1939: dload           40
        //  1941: ldc2_w          0.04
        //  1944: dadd           
        //  1945: dstore          40
        //  1947: iload           32
        //  1949: aload           15
        //  1951: lload_3        
        //  1952: lconst_0       
        //  1953: lcmp           
        //  1954: iflt            1982
        //  1957: ifnonnull       1980
        //  1960: ifeq            1978
        //  1963: goto            1970
        //  1966: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1969: athrow         
        //  1970: dload           40
        //  1972: ldc2_w          0.35
        //  1975: dadd           
        //  1976: dstore          40
        //  1978: iload           29
        //  1980: aload           15
        //  1982: ifnonnull       2035
        //  1985: ifeq            2033
        //  1988: goto            1995
        //  1991: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1994: athrow         
        //  1995: iload           30
        //  1997: aload           15
        //  1999: lload_3        
        //  2000: lconst_0       
        //  2001: lcmp           
        //  2002: iflt            2037
        //  2005: ifnonnull       2035
        //  2008: goto            2015
        //  2011: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2014: athrow         
        //  2015: ifeq            2033
        //  2018: goto            2025
        //  2021: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2024: athrow         
        //  2025: dload           40
        //  2027: ldc2_w          0.4
        //  2030: dadd           
        //  2031: dstore          40
        //  2033: iload           34
        //  2035: aload           15
        //  2037: ifnonnull       2090
        //  2040: ifeq            2088
        //  2043: goto            2050
        //  2046: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2049: athrow         
        //  2050: iload           30
        //  2052: aload           15
        //  2054: lload_3        
        //  2055: lconst_0       
        //  2056: lcmp           
        //  2057: iflt            2092
        //  2060: ifnonnull       2090
        //  2063: goto            2070
        //  2066: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2069: athrow         
        //  2070: ifeq            2088
        //  2073: goto            2080
        //  2076: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2079: athrow         
        //  2080: dload           40
        //  2082: ldc2_w          0.55
        //  2085: dadd           
        //  2086: dstore          40
        //  2088: iload           36
        //  2090: aload           15
        //  2092: lload_3        
        //  2093: lconst_0       
        //  2094: lcmp           
        //  2095: ifle            2123
        //  2098: ifnonnull       2121
        //  2101: ifeq            2119
        //  2104: goto            2111
        //  2107: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2110: athrow         
        //  2111: dload           40
        //  2113: ldc2_w          0.15
        //  2116: dadd           
        //  2117: dstore          40
        //  2119: iload           34
        //  2121: aload           15
        //  2123: lload_3        
        //  2124: lconst_0       
        //  2125: lcmp           
        //  2126: iflt            2154
        //  2129: ifnonnull       2152
        //  2132: ifeq            2150
        //  2135: goto            2142
        //  2138: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2141: athrow         
        //  2142: dload           40
        //  2144: ldc2_w          0.1
        //  2147: dadd           
        //  2148: dstore          40
        //  2150: iload           23
        //  2152: aload           15
        //  2154: ifnonnull       2207
        //  2157: ifne            2205
        //  2160: goto            2167
        //  2163: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2166: athrow         
        //  2167: iload           36
        //  2169: aload           15
        //  2171: lload_3        
        //  2172: lconst_0       
        //  2173: lcmp           
        //  2174: iflt            2209
        //  2177: ifnonnull       2207
        //  2180: goto            2187
        //  2183: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2186: athrow         
        //  2187: ifeq            2205
        //  2190: goto            2197
        //  2193: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2196: athrow         
        //  2197: dload           40
        //  2199: ldc2_w          0.005
        //  2202: dadd           
        //  2203: dstore          40
        //  2205: iload           37
        //  2207: aload           15
        //  2209: ifnonnull       3547
        //  2212: ifeq            3545
        //  2215: goto            2222
        //  2218: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2221: athrow         
        //  2222: dload           40
        //  2224: ldc2_w          0.1
        //  2227: dadd           
        //  2228: dstore          40
        //  2230: lload_3        
        //  2231: lconst_0       
        //  2232: lcmp           
        //  2233: ifle            2249
        //  2236: aload           15
        //  2238: ifnull          3545
        //  2241: dload           40
        //  2243: ldc2_w          0.0693
        //  2246: dadd           
        //  2247: dstore          40
        //  2249: iload           29
        //  2251: aload           15
        //  2253: ifnonnull       2306
        //  2256: ifeq            2304
        //  2259: goto            2266
        //  2262: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2265: athrow         
        //  2266: iload           16
        //  2268: aload           15
        //  2270: lload_3        
        //  2271: lconst_0       
        //  2272: lcmp           
        //  2273: ifle            2308
        //  2276: ifnonnull       2306
        //  2279: goto            2286
        //  2282: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2285: athrow         
        //  2286: ifne            2304
        //  2289: goto            2296
        //  2292: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2295: athrow         
        //  2296: dload           40
        //  2298: ldc2_w          0.036
        //  2301: dadd           
        //  2302: dstore          40
        //  2304: iload           30
        //  2306: aload           15
        //  2308: lload_3        
        //  2309: lconst_0       
        //  2310: lcmp           
        //  2311: iflt            2339
        //  2314: ifnonnull       2337
        //  2317: ifeq            2335
        //  2320: goto            2327
        //  2323: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2326: athrow         
        //  2327: dload           40
        //  2329: ldc2_w          0.045
        //  2332: dadd           
        //  2333: dstore          40
        //  2335: iload           32
        //  2337: aload           15
        //  2339: lload_3        
        //  2340: lconst_0       
        //  2341: lcmp           
        //  2342: iflt            2370
        //  2345: ifnonnull       2368
        //  2348: ifeq            2366
        //  2351: goto            2358
        //  2354: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2357: athrow         
        //  2358: dload           40
        //  2360: ldc2_w          0.35
        //  2363: dadd           
        //  2364: dstore          40
        //  2366: iload           34
        //  2368: aload           15
        //  2370: ifnonnull       2423
        //  2373: ifeq            2421
        //  2376: goto            2383
        //  2379: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2382: athrow         
        //  2383: iload           30
        //  2385: aload           15
        //  2387: lload_3        
        //  2388: lconst_0       
        //  2389: lcmp           
        //  2390: iflt            2425
        //  2393: ifnonnull       2423
        //  2396: goto            2403
        //  2399: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2402: athrow         
        //  2403: ifeq            2421
        //  2406: goto            2413
        //  2409: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2412: athrow         
        //  2413: dload           40
        //  2415: ldc2_w          0.35
        //  2418: dadd           
        //  2419: dstore          40
        //  2421: iload           29
        //  2423: aload           15
        //  2425: ifnonnull       2478
        //  2428: ifeq            2476
        //  2431: goto            2438
        //  2434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2437: athrow         
        //  2438: iload           30
        //  2440: aload           15
        //  2442: lload_3        
        //  2443: lconst_0       
        //  2444: lcmp           
        //  2445: iflt            2480
        //  2448: ifnonnull       2478
        //  2451: goto            2458
        //  2454: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2457: athrow         
        //  2458: ifeq            2476
        //  2461: goto            2468
        //  2464: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2467: athrow         
        //  2468: dload           40
        //  2470: ldc2_w          0.35
        //  2473: dadd           
        //  2474: dstore          40
        //  2476: iload           36
        //  2478: aload           15
        //  2480: lload_3        
        //  2481: lconst_0       
        //  2482: lcmp           
        //  2483: ifle            2511
        //  2486: ifnonnull       2509
        //  2489: ifeq            2507
        //  2492: goto            2499
        //  2495: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2498: athrow         
        //  2499: dload           40
        //  2501: ldc2_w          0.04
        //  2504: dadd           
        //  2505: dstore          40
        //  2507: iload           31
        //  2509: aload           15
        //  2511: lload_3        
        //  2512: lconst_0       
        //  2513: lcmp           
        //  2514: iflt            2542
        //  2517: ifnonnull       2540
        //  2520: ifeq            2538
        //  2523: goto            2530
        //  2526: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2529: athrow         
        //  2530: dload           40
        //  2532: ldc2_w          0.04
        //  2535: dadd           
        //  2536: dstore          40
        //  2538: iload           37
        //  2540: aload           15
        //  2542: lload_3        
        //  2543: lconst_0       
        //  2544: lcmp           
        //  2545: iflt            2573
        //  2548: ifnonnull       2571
        //  2551: ifeq            2569
        //  2554: goto            2561
        //  2557: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2560: athrow         
        //  2561: dload           40
        //  2563: ldc2_w          0.1
        //  2566: dadd           
        //  2567: dstore          40
        //  2569: iload           34
        //  2571: aload           15
        //  2573: ifnonnull       3547
        //  2576: ifeq            3545
        //  2579: goto            2586
        //  2582: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2585: athrow         
        //  2586: dload           40
        //  2588: ldc2_w          0.1
        //  2591: dadd           
        //  2592: dstore          40
        //  2594: lload_3        
        //  2595: lconst_0       
        //  2596: lcmp           
        //  2597: ifle            2613
        //  2600: aload           15
        //  2602: ifnull          3545
        //  2605: dload           40
        //  2607: ldc2_w          0.035
        //  2610: dadd           
        //  2611: dstore          40
        //  2613: iload           29
        //  2615: aload           15
        //  2617: ifnonnull       2670
        //  2620: ifeq            2668
        //  2623: goto            2630
        //  2626: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2629: athrow         
        //  2630: iload           16
        //  2632: aload           15
        //  2634: lload_3        
        //  2635: lconst_0       
        //  2636: lcmp           
        //  2637: ifle            2672
        //  2640: ifnonnull       2670
        //  2643: goto            2650
        //  2646: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2649: athrow         
        //  2650: ifne            2668
        //  2653: goto            2660
        //  2656: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2659: athrow         
        //  2660: dload           40
        //  2662: ldc2_w          0.0211
        //  2665: dadd           
        //  2666: dstore          40
        //  2668: iload           30
        //  2670: aload           15
        //  2672: lload_3        
        //  2673: lconst_0       
        //  2674: lcmp           
        //  2675: ifle            2703
        //  2678: ifnonnull       2701
        //  2681: ifeq            2699
        //  2684: goto            2691
        //  2687: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2690: athrow         
        //  2691: dload           40
        //  2693: ldc2_w          0.03
        //  2696: dadd           
        //  2697: dstore          40
        //  2699: iload           32
        //  2701: aload           15
        //  2703: lload_3        
        //  2704: lconst_0       
        //  2705: lcmp           
        //  2706: iflt            2734
        //  2709: ifnonnull       2732
        //  2712: ifeq            2730
        //  2715: goto            2722
        //  2718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2721: athrow         
        //  2722: dload           40
        //  2724: ldc2_w          0.35
        //  2727: dadd           
        //  2728: dstore          40
        //  2730: iload           34
        //  2732: aload           15
        //  2734: lload_3        
        //  2735: lconst_0       
        //  2736: lcmp           
        //  2737: iflt            2765
        //  2740: ifnonnull       2763
        //  2743: ifeq            2761
        //  2746: goto            2753
        //  2749: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2752: athrow         
        //  2753: dload           40
        //  2755: ldc2_w          0.1
        //  2758: dadd           
        //  2759: dstore          40
        //  2761: iload           34
        //  2763: aload           15
        //  2765: ifnonnull       2818
        //  2768: ifeq            2816
        //  2771: goto            2778
        //  2774: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2777: athrow         
        //  2778: iload           30
        //  2780: aload           15
        //  2782: lload_3        
        //  2783: lconst_0       
        //  2784: lcmp           
        //  2785: iflt            2820
        //  2788: ifnonnull       2818
        //  2791: goto            2798
        //  2794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2797: athrow         
        //  2798: ifeq            2816
        //  2801: goto            2808
        //  2804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2807: athrow         
        //  2808: dload           40
        //  2810: ldc2_w          0.35
        //  2813: dadd           
        //  2814: dstore          40
        //  2816: iload           29
        //  2818: aload           15
        //  2820: ifnonnull       2873
        //  2823: ifeq            2871
        //  2826: goto            2833
        //  2829: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2832: athrow         
        //  2833: iload           30
        //  2835: aload           15
        //  2837: lload_3        
        //  2838: lconst_0       
        //  2839: lcmp           
        //  2840: ifle            2875
        //  2843: ifnonnull       2873
        //  2846: goto            2853
        //  2849: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2852: athrow         
        //  2853: ifeq            2871
        //  2856: goto            2863
        //  2859: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2862: athrow         
        //  2863: dload           40
        //  2865: ldc2_w          0.35
        //  2868: dadd           
        //  2869: dstore          40
        //  2871: iload           36
        //  2873: aload           15
        //  2875: ifnonnull       3547
        //  2878: ifeq            3545
        //  2881: goto            2888
        //  2884: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2887: athrow         
        //  2888: dload           40
        //  2890: ldc2_w          0.04
        //  2893: dadd           
        //  2894: dstore          40
        //  2896: lload_3        
        //  2897: lconst_0       
        //  2898: lcmp           
        //  2899: ifle            2915
        //  2902: aload           15
        //  2904: ifnull          3545
        //  2907: dload           40
        //  2909: ldc2_w          0.0205
        //  2912: dadd           
        //  2913: dstore          40
        //  2915: iload           29
        //  2917: aload           15
        //  2919: ifnonnull       2972
        //  2922: ifeq            2970
        //  2925: goto            2932
        //  2928: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2931: athrow         
        //  2932: iload           16
        //  2934: aload           15
        //  2936: lload_3        
        //  2937: lconst_0       
        //  2938: lcmp           
        //  2939: ifle            2974
        //  2942: ifnonnull       2972
        //  2945: goto            2952
        //  2948: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2951: athrow         
        //  2952: ifne            2970
        //  2955: goto            2962
        //  2958: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2961: athrow         
        //  2962: dload           40
        //  2964: ldc2_w          0.0231
        //  2967: dadd           
        //  2968: dstore          40
        //  2970: iload           30
        //  2972: aload           15
        //  2974: lload_3        
        //  2975: lconst_0       
        //  2976: lcmp           
        //  2977: ifle            3005
        //  2980: ifnonnull       3003
        //  2983: ifeq            3001
        //  2986: goto            2993
        //  2989: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2992: athrow         
        //  2993: dload           40
        //  2995: ldc2_w          0.03
        //  2998: dadd           
        //  2999: dstore          40
        //  3001: iload           32
        //  3003: aload           15
        //  3005: lload_3        
        //  3006: lconst_0       
        //  3007: lcmp           
        //  3008: iflt            3036
        //  3011: ifnonnull       3034
        //  3014: ifeq            3032
        //  3017: goto            3024
        //  3020: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3023: athrow         
        //  3024: dload           40
        //  3026: ldc2_w          0.35
        //  3029: dadd           
        //  3030: dstore          40
        //  3032: iload           34
        //  3034: aload           15
        //  3036: ifnonnull       3089
        //  3039: ifeq            3087
        //  3042: goto            3049
        //  3045: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3048: athrow         
        //  3049: iload           30
        //  3051: aload           15
        //  3053: lload_3        
        //  3054: lconst_0       
        //  3055: lcmp           
        //  3056: iflt            3091
        //  3059: ifnonnull       3089
        //  3062: goto            3069
        //  3065: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3068: athrow         
        //  3069: ifeq            3087
        //  3072: goto            3079
        //  3075: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3078: athrow         
        //  3079: dload           40
        //  3081: ldc2_w          0.35
        //  3084: dadd           
        //  3085: dstore          40
        //  3087: iload           36
        //  3089: aload           15
        //  3091: ifnonnull       3547
        //  3094: ifeq            3545
        //  3097: goto            3104
        //  3100: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3103: athrow         
        //  3104: dload           40
        //  3106: ldc2_w          0.04
        //  3109: dadd           
        //  3110: dstore          40
        //  3112: lload_3        
        //  3113: lconst_0       
        //  3114: lcmp           
        //  3115: ifle            3131
        //  3118: aload           15
        //  3120: ifnull          3545
        //  3123: dload           40
        //  3125: ldc2_w          0.009
        //  3128: dadd           
        //  3129: dstore          40
        //  3131: iload           29
        //  3133: aload           15
        //  3135: ifnonnull       3188
        //  3138: ifeq            3186
        //  3141: goto            3148
        //  3144: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3147: athrow         
        //  3148: iload           16
        //  3150: aload           15
        //  3152: lload_3        
        //  3153: lconst_0       
        //  3154: lcmp           
        //  3155: ifle            3190
        //  3158: ifnonnull       3188
        //  3161: goto            3168
        //  3164: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3167: athrow         
        //  3168: ifne            3186
        //  3171: goto            3178
        //  3174: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3177: athrow         
        //  3178: dload           40
        //  3180: ldc2_w          0.0027
        //  3183: dadd           
        //  3184: dstore          40
        //  3186: iload           30
        //  3188: aload           15
        //  3190: lload_3        
        //  3191: lconst_0       
        //  3192: lcmp           
        //  3193: iflt            3221
        //  3196: ifnonnull       3219
        //  3199: ifeq            3217
        //  3202: goto            3209
        //  3205: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3208: athrow         
        //  3209: dload           40
        //  3211: ldc2_w          0.02
        //  3214: dadd           
        //  3215: dstore          40
        //  3217: iload           34
        //  3219: aload           15
        //  3221: ifnonnull       3274
        //  3224: ifeq            3272
        //  3227: goto            3234
        //  3230: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3233: athrow         
        //  3234: iload           30
        //  3236: aload           15
        //  3238: lload_3        
        //  3239: lconst_0       
        //  3240: lcmp           
        //  3241: iflt            3276
        //  3244: ifnonnull       3274
        //  3247: goto            3254
        //  3250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3253: athrow         
        //  3254: ifeq            3272
        //  3257: goto            3264
        //  3260: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3263: athrow         
        //  3264: dload           40
        //  3266: ldc2_w          0.35
        //  3269: dadd           
        //  3270: dstore          40
        //  3272: iload           36
        //  3274: aload           15
        //  3276: ifnonnull       3547
        //  3279: ifeq            3545
        //  3282: goto            3289
        //  3285: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3288: athrow         
        //  3289: dload           40
        //  3291: ldc2_w          0.04
        //  3294: dadd           
        //  3295: dstore          40
        //  3297: lload_3        
        //  3298: lconst_0       
        //  3299: lcmp           
        //  3300: iflt            3316
        //  3303: aload           15
        //  3305: ifnull          3545
        //  3308: dload           40
        //  3310: ldc2_w          0.005
        //  3313: dadd           
        //  3314: dstore          40
        //  3316: iload           30
        //  3318: aload           15
        //  3320: lload_3        
        //  3321: lconst_0       
        //  3322: lcmp           
        //  3323: iflt            3351
        //  3326: ifnonnull       3349
        //  3329: ifeq            3347
        //  3332: goto            3339
        //  3335: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3338: athrow         
        //  3339: dload           40
        //  3341: ldc2_w          0.02
        //  3344: dadd           
        //  3345: dstore          40
        //  3347: iload           34
        //  3349: aload           15
        //  3351: ifnonnull       3547
        //  3354: ifeq            3545
        //  3357: goto            3364
        //  3360: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3363: athrow         
        //  3364: iload           30
        //  3366: aload           15
        //  3368: ifnonnull       3547
        //  3371: goto            3378
        //  3374: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3377: athrow         
        //  3378: ifeq            3545
        //  3381: goto            3388
        //  3384: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3387: athrow         
        //  3388: dload           40
        //  3390: ldc2_w          0.1
        //  3393: dadd           
        //  3394: dstore          40
        //  3396: lload_3        
        //  3397: lconst_0       
        //  3398: lcmp           
        //  3399: iflt            3415
        //  3402: aload           15
        //  3404: ifnull          3545
        //  3407: dload           40
        //  3409: ldc2_w          0.003
        //  3412: dadd           
        //  3413: dstore          40
        //  3415: iload           30
        //  3417: aload           15
        //  3419: lload_3        
        //  3420: lconst_0       
        //  3421: lcmp           
        //  3422: ifle            3450
        //  3425: ifnonnull       3448
        //  3428: ifeq            3446
        //  3431: goto            3438
        //  3434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3437: athrow         
        //  3438: dload           40
        //  3440: ldc2_w          0.02
        //  3443: dadd           
        //  3444: dstore          40
        //  3446: iload           23
        //  3448: aload           15
        //  3450: ifnonnull       3547
        //  3453: ifne            3545
        //  3456: goto            3463
        //  3459: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3462: athrow         
        //  3463: iload           36
        //  3465: aload           15
        //  3467: ifnonnull       3547
        //  3470: goto            3477
        //  3473: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3476: athrow         
        //  3477: ifeq            3545
        //  3480: goto            3487
        //  3483: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3486: athrow         
        //  3487: dload           40
        //  3489: ldc2_w          0.02
        //  3492: dadd           
        //  3493: dstore          40
        //  3495: lload_3        
        //  3496: lconst_0       
        //  3497: lcmp           
        //  3498: iflt            3514
        //  3501: aload           15
        //  3503: ifnull          3545
        //  3506: dload           40
        //  3508: ldc2_w          0.0025
        //  3511: dadd           
        //  3512: dstore          40
        //  3514: iload           30
        //  3516: aload           15
        //  3518: lload_3        
        //  3519: lconst_0       
        //  3520: lcmp           
        //  3521: ifle            3549
        //  3524: ifnonnull       3547
        //  3527: ifeq            3545
        //  3530: goto            3537
        //  3533: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3536: athrow         
        //  3537: dload           40
        //  3539: ldc2_w          0.02
        //  3542: dadd           
        //  3543: dstore          40
        //  3545: iload           23
        //  3547: aload           15
        //  3549: ifnonnull       3783
        //  3552: ifne            3749
        //  3555: goto            3562
        //  3558: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3561: athrow         
        //  3562: iload           21
        //  3564: iconst_2       
        //  3565: aload           15
        //  3567: ifnonnull       3649
        //  3570: goto            3577
        //  3573: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3576: athrow         
        //  3577: lload_3        
        //  3578: lconst_0       
        //  3579: lcmp           
        //  3580: ifle            3642
        //  3583: if_icmple       3638
        //  3586: goto            3593
        //  3589: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3592: athrow         
        //  3593: iload           21
        //  3595: bipush          9
        //  3597: aload           15
        //  3599: lload_3        
        //  3600: lconst_0       
        //  3601: lcmp           
        //  3602: iflt            3651
        //  3605: ifnonnull       3649
        //  3608: goto            3615
        //  3611: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3614: athrow         
        //  3615: if_icmpge       3638
        //  3618: goto            3625
        //  3621: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3624: athrow         
        //  3625: dload           40
        //  3627: ldc2_w          0.09
        //  3630: dadd           
        //  3631: dstore          40
        //  3633: aload           15
        //  3635: ifnull          3749
        //  3638: iload           21
        //  3640: bipush          9
        //  3642: goto            3649
        //  3645: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3648: athrow         
        //  3649: aload           15
        //  3651: ifnonnull       3738
        //  3654: if_icmplt       3709
        //  3657: goto            3664
        //  3660: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3663: athrow         
        //  3664: iload           21
        //  3666: bipush          15
        //  3668: aload           15
        //  3670: ifnonnull       3738
        //  3673: goto            3680
        //  3676: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3679: athrow         
        //  3680: if_icmpge       3709
        //  3683: goto            3690
        //  3686: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3689: athrow         
        //  3690: dload           40
        //  3692: ldc2_w          0.09
        //  3695: dadd           
        //  3696: dstore          40
        //  3698: lload_3        
        //  3699: lconst_0       
        //  3700: lcmp           
        //  3701: iflt            3709
        //  3704: aload           15
        //  3706: ifnull          3749
        //  3709: iload           21
        //  3711: aload           15
        //  3713: lload_3        
        //  3714: lconst_0       
        //  3715: lcmp           
        //  3716: iflt            3785
        //  3719: ifnonnull       3783
        //  3722: goto            3729
        //  3725: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3728: athrow         
        //  3729: bipush          15
        //  3731: goto            3738
        //  3734: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3737: athrow         
        //  3738: if_icmplt       3749
        //  3741: dload           40
        //  3743: ldc2_w          0.09
        //  3746: dadd           
        //  3747: dstore          40
        //  3749: aload_0        
        //  3750: iconst_1       
        //  3751: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  3754: dup            
        //  3755: iconst_0       
        //  3756: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3759: aastore        
        //  3760: lload           11
        //  3762: iconst_2       
        //  3763: anewarray       Ljava/lang/Object;
        //  3766: dup_x2         
        //  3767: dup_x2         
        //  3768: pop            
        //  3769: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3772: iconst_1       
        //  3773: swap           
        //  3774: aastore        
        //  3775: dup_x1         
        //  3776: swap           
        //  3777: iconst_0       
        //  3778: swap           
        //  3779: aastore        
        //  3780: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  3783: aload           15
        //  3785: lload_3        
        //  3786: lconst_0       
        //  3787: lcmp           
        //  3788: iflt            3816
        //  3791: ifnonnull       3814
        //  3794: ifeq            3812
        //  3797: goto            3804
        //  3800: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3803: athrow         
        //  3804: dload           40
        //  3806: ldc2_w          0.05
        //  3809: dadd           
        //  3810: dstore          40
        //  3812: iload           23
        //  3814: aload           15
        //  3816: ifnonnull       3954
        //  3819: bipush          30
        //  3821: if_icmpge       3920
        //  3824: goto            3831
        //  3827: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3830: athrow         
        //  3831: iload           21
        //  3833: aload           15
        //  3835: ifnonnull       3954
        //  3838: goto            3845
        //  3841: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3844: athrow         
        //  3845: iconst_5       
        //  3846: if_icmplt       3920
        //  3849: goto            3856
        //  3852: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3855: athrow         
        //  3856: iload           21
        //  3858: aload           15
        //  3860: ifnonnull       3954
        //  3863: goto            3870
        //  3866: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3869: athrow         
        //  3870: bipush          25
        //  3872: if_icmpgt       3920
        //  3875: goto            3882
        //  3878: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3881: athrow         
        //  3882: iload           29
        //  3884: aload           15
        //  3886: lload_3        
        //  3887: lconst_0       
        //  3888: lcmp           
        //  3889: ifle            3956
        //  3892: ifnonnull       3954
        //  3895: goto            3902
        //  3898: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3901: athrow         
        //  3902: ifeq            3920
        //  3905: goto            3912
        //  3908: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3911: athrow         
        //  3912: dload           40
        //  3914: ldc2_w          0.15
        //  3917: dadd           
        //  3918: dstore          40
        //  3920: aload_0        
        //  3921: iconst_1       
        //  3922: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  3925: dup            
        //  3926: iconst_0       
        //  3927: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3930: aastore        
        //  3931: lload           11
        //  3933: iconst_2       
        //  3934: anewarray       Ljava/lang/Object;
        //  3937: dup_x2         
        //  3938: dup_x2         
        //  3939: pop            
        //  3940: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3943: iconst_1       
        //  3944: swap           
        //  3945: aastore        
        //  3946: dup_x1         
        //  3947: swap           
        //  3948: iconst_0       
        //  3949: swap           
        //  3950: aastore        
        //  3951: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  3954: aload           15
        //  3956: lload_3        
        //  3957: lconst_0       
        //  3958: lcmp           
        //  3959: iflt            3987
        //  3962: ifnonnull       3985
        //  3965: ifeq            3983
        //  3968: goto            3975
        //  3971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3974: athrow         
        //  3975: dload           40
        //  3977: ldc2_w          0.08
        //  3980: dadd           
        //  3981: dstore          40
        //  3983: iload           23
        //  3985: aload           15
        //  3987: ifnonnull       4044
        //  3990: bipush          30
        //  3992: if_icmpge       4042
        //  3995: goto            4002
        //  3998: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4001: athrow         
        //  4002: iload           21
        //  4004: aload           15
        //  4006: lload_3        
        //  4007: lconst_0       
        //  4008: lcmp           
        //  4009: iflt            4046
        //  4012: ifnonnull       4044
        //  4015: goto            4022
        //  4018: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4021: athrow         
        //  4022: bipush          8
        //  4024: if_icmple       4042
        //  4027: goto            4034
        //  4030: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4033: athrow         
        //  4034: dload           40
        //  4036: ldc2_w          0.15
        //  4039: dadd           
        //  4040: dstore          40
        //  4042: iload           35
        //  4044: aload           15
        //  4046: lload_3        
        //  4047: lconst_0       
        //  4048: lcmp           
        //  4049: iflt            4082
        //  4052: ifnonnull       4080
        //  4055: ifeq            4073
        //  4058: goto            4065
        //  4061: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4064: athrow         
        //  4065: dload           40
        //  4067: ldc2_w          0.1
        //  4070: dadd           
        //  4071: dstore          40
        //  4073: iconst_0       
        //  4074: anewarray       Ljava/lang/Object;
        //  4077: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4080: aload           15
        //  4082: ifnonnull       4187
        //  4085: ifeq            4180
        //  4088: goto            4095
        //  4091: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4094: athrow         
        //  4095: iload           38
        //  4097: aload           15
        //  4099: ifnonnull       4187
        //  4102: goto            4109
        //  4105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4108: athrow         
        //  4109: lload_3        
        //  4110: lconst_0       
        //  4111: lcmp           
        //  4112: ifle            4181
        //  4115: ifeq            4180
        //  4118: goto            4125
        //  4121: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4124: athrow         
        //  4125: aload_0        
        //  4126: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4129: iconst_0       
        //  4130: anewarray       Ljava/lang/Object;
        //  4133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4136: iconst_0       
        //  4137: anewarray       Ljava/lang/Object;
        //  4140: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  4143: aload           15
        //  4145: lload_3        
        //  4146: lconst_0       
        //  4147: lcmp           
        //  4148: iflt            4189
        //  4151: ifnonnull       4187
        //  4154: goto            4161
        //  4157: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4160: athrow         
        //  4161: iconst_3       
        //  4162: if_icmple       4180
        //  4165: goto            4172
        //  4168: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4171: athrow         
        //  4172: dload           40
        //  4174: ldc2_w          1.25
        //  4177: dadd           
        //  4178: dstore          40
        //  4180: iconst_0       
        //  4181: anewarray       Ljava/lang/Object;
        //  4184: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4187: aload           15
        //  4189: ifnonnull       4242
        //  4192: ifeq            4240
        //  4195: goto            4202
        //  4198: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4201: athrow         
        //  4202: iload           38
        //  4204: aload           15
        //  4206: lload_3        
        //  4207: lconst_0       
        //  4208: lcmp           
        //  4209: iflt            4244
        //  4212: ifnonnull       4242
        //  4215: goto            4222
        //  4218: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4221: athrow         
        //  4222: ifeq            4240
        //  4225: goto            4232
        //  4228: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4231: athrow         
        //  4232: dload           40
        //  4234: ldc2_w          0.5
        //  4237: dadd           
        //  4238: dstore          40
        //  4240: iload           30
        //  4242: aload           15
        //  4244: ifnonnull       4297
        //  4247: ifeq            4295
        //  4250: goto            4257
        //  4253: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4256: athrow         
        //  4257: iload           39
        //  4259: aload           15
        //  4261: lload_3        
        //  4262: lconst_0       
        //  4263: lcmp           
        //  4264: iflt            4299
        //  4267: ifnonnull       4297
        //  4270: goto            4277
        //  4273: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4276: athrow         
        //  4277: ifeq            4295
        //  4280: goto            4287
        //  4283: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4286: athrow         
        //  4287: dload           40
        //  4289: ldc2_w          0.35
        //  4292: dadd           
        //  4293: dstore          40
        //  4295: iload           39
        //  4297: aload           15
        //  4299: ifnonnull       4314
        //  4302: ifeq            4325
        //  4305: goto            4312
        //  4308: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4311: athrow         
        //  4312: iload           29
        //  4314: ifeq            4325
        //  4317: dload           40
        //  4319: ldc2_w          0.1
        //  4322: dadd           
        //  4323: dstore          40
        //  4325: aload_0        
        //  4326: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4329: iconst_0       
        //  4330: anewarray       Ljava/lang/Object;
        //  4333: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  4336: iconst_0       
        //  4337: anewarray       Ljava/lang/Object;
        //  4340: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //  4343: astore          42
        //  4345: aload_0        
        //  4346: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4349: iconst_0       
        //  4350: anewarray       Ljava/lang/Object;
        //  4353: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  4356: iconst_0       
        //  4357: anewarray       Ljava/lang/Object;
        //  4360: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)D
        //  4363: dstore          43
        //  4365: aload           42
        //  4367: aload           15
        //  4369: lload_3        
        //  4370: lconst_0       
        //  4371: lcmp           
        //  4372: iflt            4394
        //  4375: ifnonnull       4390
        //  4378: ifnull          4447
        //  4381: goto            4388
        //  4384: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4387: athrow         
        //  4388: aload           42
        //  4390: iconst_0       
        //  4391: anewarray       Ljava/lang/Object;
        //  4394: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  4397: invokevirtual   org/bukkit/util/Vector.getX:()D
        //  4400: dstore          45
        //  4402: aload           42
        //  4404: iconst_0       
        //  4405: anewarray       Ljava/lang/Object;
        //  4408: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  4411: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //  4414: dstore          47
        //  4416: dload           45
        //  4418: dload           47
        //  4420: iconst_2       
        //  4421: anewarray       Ljava/lang/Object;
        //  4424: dup_x2         
        //  4425: dup_x2         
        //  4426: pop            
        //  4427: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  4430: iconst_1       
        //  4431: swap           
        //  4432: aastore        
        //  4433: dup_x2         
        //  4434: dup_x2         
        //  4435: pop            
        //  4436: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  4439: iconst_0       
        //  4440: swap           
        //  4441: aastore        
        //  4442: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //  4445: dstore          43
        //  4447: iload           25
        //  4449: aload           15
        //  4451: lload_3        
        //  4452: lconst_0       
        //  4453: lcmp           
        //  4454: ifle            4807
        //  4457: ifnonnull       4805
        //  4460: tableswitch {
        //                0: 4644
        //                1: 4644
        //                2: 4644
        //                3: 4644
        //                4: 4644
        //                5: 4644
        //                6: 4644
        //                7: 4644
        //                8: 4666
        //                9: 4666
        //               10: 4666
        //               11: 4666
        //               12: 4666
        //               13: 4666
        //               14: 4666
        //               15: 4666
        //               16: 4688
        //               17: 4688
        //               18: 4688
        //               19: 4688
        //               20: 4688
        //               21: 4710
        //               22: 4710
        //               23: 4710
        //               24: 4710
        //               25: 4710
        //               26: 4732
        //               27: 4732
        //               28: 4732
        //               29: 4732
        //               30: 4732
        //               31: 4754
        //               32: 4754
        //               33: 4754
        //               34: 4754
        //               35: 4754
        //               36: 4776
        //               37: 4776
        //               38: 4776
        //               39: 4776
        //               40: 4776
        //          default: 4787
        //        }
        //  4640: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4643: athrow         
        //  4644: dload           40
        //  4646: dload           43
        //  4648: ldc2_w          0.05
        //  4651: dadd           
        //  4652: dadd           
        //  4653: dstore          40
        //  4655: aload           15
        //  4657: lload_3        
        //  4658: lconst_0       
        //  4659: lcmp           
        //  4660: ifle            4679
        //  4663: ifnull          4787
        //  4666: dload           40
        //  4668: dload           43
        //  4670: ldc2_w          0.75
        //  4673: dmul           
        //  4674: dadd           
        //  4675: dstore          40
        //  4677: aload           15
        //  4679: lload_3        
        //  4680: lconst_0       
        //  4681: lcmp           
        //  4682: iflt            4701
        //  4685: ifnull          4787
        //  4688: dload           40
        //  4690: dload           43
        //  4692: ldc2_w          0.6
        //  4695: dmul           
        //  4696: dadd           
        //  4697: dstore          40
        //  4699: aload           15
        //  4701: lload_3        
        //  4702: lconst_0       
        //  4703: lcmp           
        //  4704: ifle            4723
        //  4707: ifnull          4787
        //  4710: dload           40
        //  4712: dload           43
        //  4714: ldc2_w          0.5
        //  4717: dmul           
        //  4718: dadd           
        //  4719: dstore          40
        //  4721: aload           15
        //  4723: lload_3        
        //  4724: lconst_0       
        //  4725: lcmp           
        //  4726: iflt            4745
        //  4729: ifnull          4787
        //  4732: dload           40
        //  4734: dload           43
        //  4736: ldc2_w          0.35
        //  4739: dmul           
        //  4740: dadd           
        //  4741: dstore          40
        //  4743: aload           15
        //  4745: lload_3        
        //  4746: lconst_0       
        //  4747: lcmp           
        //  4748: iflt            4773
        //  4751: ifnull          4787
        //  4754: dload           40
        //  4756: dload           43
        //  4758: ldc2_w          0.25
        //  4761: dmul           
        //  4762: dadd           
        //  4763: lload_3        
        //  4764: lconst_0       
        //  4765: lcmp           
        //  4766: iflt            4785
        //  4769: dstore          40
        //  4771: aload           15
        //  4773: ifnull          4787
        //  4776: dload           40
        //  4778: dload           43
        //  4780: ldc2_w          0.1
        //  4783: dmul           
        //  4784: dadd           
        //  4785: dstore          40
        //  4787: aload_0        
        //  4788: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4791: iconst_0       
        //  4792: anewarray       Ljava/lang/Object;
        //  4795: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  4798: iconst_0       
        //  4799: anewarray       Ljava/lang/Object;
        //  4802: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j:([Ljava/lang/Object;)I
        //  4805: aload           15
        //  4807: lload_3        
        //  4808: lconst_0       
        //  4809: lcmp           
        //  4810: iflt            4845
        //  4813: ifnonnull       4843
        //  4816: bipush          25
        //  4818: if_icmpge       4836
        //  4821: goto            4828
        //  4824: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4827: athrow         
        //  4828: dload           40
        //  4830: ldc2_w          1.5
        //  4833: dadd           
        //  4834: dstore          40
        //  4836: iconst_0       
        //  4837: anewarray       Ljava/lang/Object;
        //  4840: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  4843: aload           15
        //  4845: ifnonnull       4957
        //  4848: ifeq            4939
        //  4851: goto            4858
        //  4854: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4857: athrow         
        //  4858: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Z:Z
        //  4861: aload           15
        //  4863: lload_3        
        //  4864: lconst_0       
        //  4865: lcmp           
        //  4866: ifle            4959
        //  4869: ifnonnull       4957
        //  4872: goto            4879
        //  4875: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4878: athrow         
        //  4879: ifeq            4939
        //  4882: goto            4889
        //  4885: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4888: athrow         
        //  4889: aload_0        
        //  4890: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4893: iconst_0       
        //  4894: anewarray       Ljava/lang/Object;
        //  4897: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  4900: iconst_0       
        //  4901: anewarray       Ljava/lang/Object;
        //  4904: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)I
        //  4907: bipush          20
        //  4909: aload           15
        //  4911: ifnonnull       4977
        //  4914: goto            4921
        //  4917: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4920: athrow         
        //  4921: if_icmpge       4939
        //  4924: goto            4931
        //  4927: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4930: athrow         
        //  4931: dload           40
        //  4933: ldc2_w          0.1
        //  4936: dadd           
        //  4937: dstore          40
        //  4939: aload_0        
        //  4940: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4943: iconst_0       
        //  4944: anewarray       Ljava/lang/Object;
        //  4947: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4950: iconst_0       
        //  4951: anewarray       Ljava/lang/Object;
        //  4954: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tx:([Ljava/lang/Object;)I
        //  4957: aload           15
        //  4959: lload_3        
        //  4960: lconst_0       
        //  4961: lcmp           
        //  4962: ifle            5024
        //  4965: ifnonnull       5022
        //  4968: bipush          35
        //  4970: goto            4977
        //  4973: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4976: athrow         
        //  4977: if_icmpge       4988
        //  4980: dload           40
        //  4982: ldc2_w          0.2
        //  4985: dadd           
        //  4986: dstore          40
        //  4988: aload_0        
        //  4989: iconst_1       
        //  4990: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  4993: dup            
        //  4994: iconst_0       
        //  4995: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //  4998: aastore        
        //  4999: lload           11
        //  5001: iconst_2       
        //  5002: anewarray       Ljava/lang/Object;
        //  5005: dup_x2         
        //  5006: dup_x2         
        //  5007: pop            
        //  5008: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5011: iconst_1       
        //  5012: swap           
        //  5013: aastore        
        //  5014: dup_x1         
        //  5015: swap           
        //  5016: iconst_0       
        //  5017: swap           
        //  5018: aastore        
        //  5019: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  5022: aload           15
        //  5024: lload_3        
        //  5025: lconst_0       
        //  5026: lcmp           
        //  5027: iflt            5071
        //  5030: ifnonnull       5069
        //  5033: ifeq            5051
        //  5036: goto            5043
        //  5039: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5042: athrow         
        //  5043: dload           40
        //  5045: ldc2_w          0.325
        //  5048: dadd           
        //  5049: dstore          40
        //  5051: aload_0        
        //  5052: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5055: iconst_0       
        //  5056: anewarray       Ljava/lang/Object;
        //  5059: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5062: iconst_0       
        //  5063: anewarray       Ljava/lang/Object;
        //  5066: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:([Ljava/lang/Object;)I
        //  5069: aload           15
        //  5071: lload_3        
        //  5072: lconst_0       
        //  5073: lcmp           
        //  5074: iflt            5135
        //  5077: ifnonnull       5133
        //  5080: iconst_5       
        //  5081: if_icmpge       5099
        //  5084: goto            5091
        //  5087: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5090: athrow         
        //  5091: dload           40
        //  5093: ldc2_w          0.025
        //  5096: dadd           
        //  5097: dstore          40
        //  5099: aload_0        
        //  5100: iconst_1       
        //  5101: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5104: dup            
        //  5105: iconst_0       
        //  5106: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5109: aastore        
        //  5110: lload           11
        //  5112: iconst_2       
        //  5113: anewarray       Ljava/lang/Object;
        //  5116: dup_x2         
        //  5117: dup_x2         
        //  5118: pop            
        //  5119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5122: iconst_1       
        //  5123: swap           
        //  5124: aastore        
        //  5125: dup_x1         
        //  5126: swap           
        //  5127: iconst_0       
        //  5128: swap           
        //  5129: aastore        
        //  5130: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  5133: aload           15
        //  5135: lload_3        
        //  5136: lconst_0       
        //  5137: lcmp           
        //  5138: ifle            5201
        //  5141: ifnonnull       5199
        //  5144: ifeq            5165
        //  5147: goto            5154
        //  5150: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5153: athrow         
        //  5154: dload           40
        //  5156: dload           43
        //  5158: ldc2_w          2.0
        //  5161: dmul           
        //  5162: dadd           
        //  5163: dstore          40
        //  5165: aload_0        
        //  5166: iconst_1       
        //  5167: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5170: dup            
        //  5171: iconst_0       
        //  5172: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPEED_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5175: aastore        
        //  5176: lload           11
        //  5178: iconst_2       
        //  5179: anewarray       Ljava/lang/Object;
        //  5182: dup_x2         
        //  5183: dup_x2         
        //  5184: pop            
        //  5185: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5188: iconst_1       
        //  5189: swap           
        //  5190: aastore        
        //  5191: dup_x1         
        //  5192: swap           
        //  5193: iconst_0       
        //  5194: swap           
        //  5195: aastore        
        //  5196: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  5199: aload           15
        //  5201: lload_3        
        //  5202: lconst_0       
        //  5203: lcmp           
        //  5204: iflt            5268
        //  5207: ifnonnull       5260
        //  5210: ifeq            5226
        //  5213: goto            5220
        //  5216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5219: athrow         
        //  5220: dload           40
        //  5222: dconst_1       
        //  5223: dadd           
        //  5224: dstore          40
        //  5226: aload_0        
        //  5227: iconst_1       
        //  5228: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5231: dup            
        //  5232: iconst_0       
        //  5233: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5236: aastore        
        //  5237: lload           11
        //  5239: iconst_2       
        //  5240: anewarray       Ljava/lang/Object;
        //  5243: dup_x2         
        //  5244: dup_x2         
        //  5245: pop            
        //  5246: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5249: iconst_1       
        //  5250: swap           
        //  5251: aastore        
        //  5252: dup_x1         
        //  5253: swap           
        //  5254: iconst_0       
        //  5255: swap           
        //  5256: aastore        
        //  5257: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  5260: lload_3        
        //  5261: lconst_0       
        //  5262: lcmp           
        //  5263: iflt            5307
        //  5266: aload           15
        //  5268: ifnonnull       5307
        //  5271: ifeq            5289
        //  5274: goto            5281
        //  5277: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5280: athrow         
        //  5281: dload           40
        //  5283: ldc2_w          0.05
        //  5286: dadd           
        //  5287: dstore          40
        //  5289: aload_0        
        //  5290: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5293: iconst_0       
        //  5294: anewarray       Ljava/lang/Object;
        //  5297: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5300: iconst_0       
        //  5301: anewarray       Ljava/lang/Object;
        //  5304: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t_:([Ljava/lang/Object;)I
        //  5307: bipush          30
        //  5309: aload           15
        //  5311: lload_3        
        //  5312: lconst_0       
        //  5313: lcmp           
        //  5314: ifle            5365
        //  5317: ifnonnull       5357
        //  5320: if_icmpge       5338
        //  5323: goto            5330
        //  5326: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5329: athrow         
        //  5330: dload           40
        //  5332: ldc2_w          2.0
        //  5335: dadd           
        //  5336: dstore          40
        //  5338: aload_0        
        //  5339: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5342: iconst_0       
        //  5343: anewarray       Ljava/lang/Object;
        //  5346: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5349: iconst_0       
        //  5350: anewarray       Ljava/lang/Object;
        //  5353: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5356: iconst_5       
        //  5357: lload_3        
        //  5358: lconst_0       
        //  5359: lcmp           
        //  5360: iflt            5433
        //  5363: aload           15
        //  5365: ifnonnull       5433
        //  5368: if_icmpge       5395
        //  5371: goto            5378
        //  5374: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5377: athrow         
        //  5378: dload           40
        //  5380: dconst_1       
        //  5381: dadd           
        //  5382: dstore          40
        //  5384: lload_3        
        //  5385: lconst_0       
        //  5386: lcmp           
        //  5387: iflt            5395
        //  5390: aload           15
        //  5392: ifnull          5492
        //  5395: aload_0        
        //  5396: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5399: iconst_0       
        //  5400: anewarray       Ljava/lang/Object;
        //  5403: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5406: iconst_0       
        //  5407: anewarray       Ljava/lang/Object;
        //  5410: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5413: aload           15
        //  5415: ifnonnull       5510
        //  5418: goto            5425
        //  5421: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5424: athrow         
        //  5425: iconst_5       
        //  5426: goto            5433
        //  5429: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5432: athrow         
        //  5433: if_icmple       5492
        //  5436: aload_0        
        //  5437: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5440: iconst_0       
        //  5441: anewarray       Ljava/lang/Object;
        //  5444: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5447: iconst_0       
        //  5448: anewarray       Ljava/lang/Object;
        //  5451: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5454: aload           15
        //  5456: lload_3        
        //  5457: lconst_0       
        //  5458: lcmp           
        //  5459: ifle            5512
        //  5462: ifnonnull       5510
        //  5465: goto            5472
        //  5468: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5471: athrow         
        //  5472: bipush          25
        //  5474: if_icmpge       5492
        //  5477: goto            5484
        //  5480: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5483: athrow         
        //  5484: dload           40
        //  5486: ldc2_w          0.75
        //  5489: dadd           
        //  5490: dstore          40
        //  5492: aload_0        
        //  5493: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5496: iconst_0       
        //  5497: anewarray       Ljava/lang/Object;
        //  5500: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5503: iconst_0       
        //  5504: anewarray       Ljava/lang/Object;
        //  5507: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:([Ljava/lang/Object;)Z
        //  5510: aload           15
        //  5512: lload_3        
        //  5513: lconst_0       
        //  5514: lcmp           
        //  5515: iflt            5559
        //  5518: ifnonnull       5557
        //  5521: ifeq            5539
        //  5524: goto            5531
        //  5527: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5530: athrow         
        //  5531: dload           40
        //  5533: ldc2_w          0.08
        //  5536: dadd           
        //  5537: dstore          40
        //  5539: aload_0        
        //  5540: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5543: iconst_0       
        //  5544: anewarray       Ljava/lang/Object;
        //  5547: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5550: iconst_0       
        //  5551: anewarray       Ljava/lang/Object;
        //  5554: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yA:([Ljava/lang/Object;)Z
        //  5557: aload           15
        //  5559: ifnonnull       5635
        //  5562: ifeq            5628
        //  5565: goto            5572
        //  5568: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5571: athrow         
        //  5572: aload_0        
        //  5573: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5576: iconst_0       
        //  5577: anewarray       Ljava/lang/Object;
        //  5580: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5583: iconst_0       
        //  5584: anewarray       Ljava/lang/Object;
        //  5587: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //  5590: aload           15
        //  5592: lload_3        
        //  5593: lconst_0       
        //  5594: lcmp           
        //  5595: iflt            5637
        //  5598: ifnonnull       5635
        //  5601: goto            5608
        //  5604: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5607: athrow         
        //  5608: bipush          10
        //  5610: if_icmpge       5628
        //  5613: goto            5620
        //  5616: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5619: athrow         
        //  5620: dload           40
        //  5622: ldc2_w          0.1
        //  5625: dadd           
        //  5626: dstore          40
        //  5628: iconst_0       
        //  5629: anewarray       Ljava/lang/Object;
        //  5632: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  5635: aload           15
        //  5637: ifnonnull       6189
        //  5640: ifeq            6171
        //  5643: goto            5650
        //  5646: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5649: athrow         
        //  5650: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qt:Z
        //  5653: aload           15
        //  5655: lload_3        
        //  5656: lconst_0       
        //  5657: lcmp           
        //  5658: iflt            6191
        //  5661: ifnonnull       6189
        //  5664: goto            5671
        //  5667: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5670: athrow         
        //  5671: ifeq            6171
        //  5674: goto            5681
        //  5677: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5680: athrow         
        //  5681: aload_0        
        //  5682: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5685: iconst_0       
        //  5686: anewarray       Ljava/lang/Object;
        //  5689: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  5692: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  5695: invokeinterface org/bukkit/entity/Player.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  5700: astore          45
        //  5702: aload           45
        //  5704: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  5709: aload           15
        //  5711: ifnonnull       5738
        //  5714: ifnull          6140
        //  5717: goto            5724
        //  5720: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5723: athrow         
        //  5724: aload           45
        //  5726: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  5731: goto            5738
        //  5734: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5737: athrow         
        //  5738: invokeinterface java/util/Collection.isEmpty:()Z
        //  5743: ifne            6140
        //  5746: new             Ljava/util/ArrayList;
        //  5749: dup            
        //  5750: aload           45
        //  5752: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  5757: invokespecial   java/util/ArrayList.<init>:(Ljava/util/Collection;)V
        //  5760: astore          46
        //  5762: iconst_0       
        //  5763: anewarray       Ljava/lang/Object;
        //  5766: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_a:([Ljava/lang/Object;)Z
        //  5769: aload           15
        //  5771: ifnonnull       5804
        //  5774: ifeq            5805
        //  5777: goto            5784
        //  5780: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5783: athrow         
        //  5784: aload           46
        //  5786: aload_0        
        //  5787: invokedynamic   BootstrapMethod #0, test:(Lme/frep/vulcan/spigot/check/impl/movement/speed/SpeedB;)Ljava/util/function/Predicate;
        //  5792: invokeinterface java/util/List.removeIf:(Ljava/util/function/Predicate;)Z
        //  5797: goto            5804
        //  5800: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5803: athrow         
        //  5804: pop            
        //  5805: aload           46
        //  5807: aload           15
        //  5809: ifnonnull       5824
        //  5812: ifnull          6140
        //  5815: goto            5822
        //  5818: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5821: athrow         
        //  5822: aload           46
        //  5824: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  5829: astore          47
        //  5831: aload           47
        //  5833: invokeinterface java/util/Iterator.hasNext:()Z
        //  5838: ifeq            6140
        //  5841: aload           47
        //  5843: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  5848: checkcast       Lorg/bukkit/attribute/AttributeModifier;
        //  5851: astore          48
        //  5853: lload_3        
        //  5854: lconst_0       
        //  5855: lcmp           
        //  5856: ifle            6171
        //  5859: aload           48
        //  5861: lload_3        
        //  5862: lconst_0       
        //  5863: lcmp           
        //  5864: ifle            5913
        //  5867: aload           15
        //  5869: ifnonnull       5913
        //  5872: invokevirtual   org/bukkit/attribute/AttributeModifier.getName:()Ljava/lang/String;
        //  5875: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.d:[Ljava/lang/String;
        //  5878: iconst_1       
        //  5879: aaload         
        //  5880: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  5883: aload           15
        //  5885: ifnonnull       6189
        //  5888: goto            5895
        //  5891: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5894: athrow         
        //  5895: ifeq            5911
        //  5898: goto            5905
        //  5901: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5904: athrow         
        //  5905: lload_3        
        //  5906: lconst_0       
        //  5907: lcmp           
        //  5908: ifge            5831
        //  5911: aload           48
        //  5913: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  5916: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_SCALAR:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  5919: aload           15
        //  5921: lload_3        
        //  5922: lconst_0       
        //  5923: lcmp           
        //  5924: ifle            5993
        //  5927: ifnonnull       5991
        //  5930: if_acmpne       5983
        //  5933: goto            5940
        //  5936: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5939: athrow         
        //  5940: aload           48
        //  5942: aload           15
        //  5944: ifnonnull       5985
        //  5947: goto            5954
        //  5950: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5953: athrow         
        //  5954: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  5957: dconst_0       
        //  5958: dcmpl          
        //  5959: ifle            5983
        //  5962: goto            5969
        //  5965: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5968: athrow         
        //  5969: dload           40
        //  5971: aload           48
        //  5973: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  5976: ldc2_w          0.4
        //  5979: dmul           
        //  5980: dadd           
        //  5981: dstore          40
        //  5983: aload           48
        //  5985: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  5988: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_NUMBER:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  5991: aload           15
        //  5993: ifnonnull       6081
        //  5996: if_acmpne       6055
        //  5999: goto            6006
        //  6002: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6005: athrow         
        //  6006: aload           48
        //  6008: aload           15
        //  6010: lload_3        
        //  6011: lconst_0       
        //  6012: lcmp           
        //  6013: ifle            6065
        //  6016: ifnonnull       6057
        //  6019: goto            6026
        //  6022: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6025: athrow         
        //  6026: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6029: dconst_0       
        //  6030: dcmpl          
        //  6031: ifle            6055
        //  6034: goto            6041
        //  6037: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6040: athrow         
        //  6041: dload           40
        //  6043: aload           48
        //  6045: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6048: ldc2_w          3.5
        //  6051: dmul           
        //  6052: dadd           
        //  6053: dstore          40
        //  6055: aload           48
        //  6057: lload_3        
        //  6058: lconst_0       
        //  6059: lcmp           
        //  6060: iflt            6086
        //  6063: aload           15
        //  6065: ifnonnull       6086
        //  6068: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6071: getstatic       org/bukkit/attribute/AttributeModifier$Operation.MULTIPLY_SCALAR_1:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6074: goto            6081
        //  6077: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6080: athrow         
        //  6081: if_acmpne       6135
        //  6084: aload           48
        //  6086: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6089: lload_3        
        //  6090: lconst_0       
        //  6091: lcmp           
        //  6092: iflt            6133
        //  6095: dconst_0       
        //  6096: aload           15
        //  6098: ifnonnull       6132
        //  6101: dcmpl          
        //  6102: ifle            6135
        //  6105: goto            6112
        //  6108: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6111: athrow         
        //  6112: dload           40
        //  6114: dconst_1       
        //  6115: aload           48
        //  6117: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6120: ldc2_w          0.05
        //  6123: dadd           
        //  6124: dadd           
        //  6125: goto            6132
        //  6128: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6131: athrow         
        //  6132: dmul           
        //  6133: dstore          40
        //  6135: aload           15
        //  6137: ifnull          5831
        //  6140: ldc2_w          0.10000000149011612
        //  6143: dstore          46
        //  6145: aload           45
        //  6147: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  6152: ldc2_w          0.10000000149011612
        //  6155: ddiv           
        //  6156: dconst_1       
        //  6157: dsub           
        //  6158: dstore          48
        //  6160: dload           40
        //  6162: dload           48
        //  6164: ldc2_w          0.3
        //  6167: dmul           
        //  6168: dadd           
        //  6169: dstore          40
        //  6171: aload_0        
        //  6172: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6175: iconst_0       
        //  6176: anewarray       Ljava/lang/Object;
        //  6179: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6182: iconst_0       
        //  6183: anewarray       Ljava/lang/Object;
        //  6186: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  6189: aload           15
        //  6191: ifnonnull       6297
        //  6194: ifeq            6279
        //  6197: goto            6204
        //  6200: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6203: athrow         
        //  6204: aload_0        
        //  6205: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6208: iconst_0       
        //  6209: anewarray       Ljava/lang/Object;
        //  6212: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6215: iconst_0       
        //  6216: anewarray       Ljava/lang/Object;
        //  6219: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6222: aload           15
        //  6224: lload_3        
        //  6225: lconst_0       
        //  6226: lcmp           
        //  6227: iflt            6299
        //  6230: ifnonnull       6297
        //  6233: goto            6240
        //  6236: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6239: athrow         
        //  6240: ifle            6279
        //  6243: goto            6250
        //  6246: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6249: athrow         
        //  6250: dload           40
        //  6252: aload_0        
        //  6253: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6256: iconst_0       
        //  6257: anewarray       Ljava/lang/Object;
        //  6260: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6263: iconst_0       
        //  6264: anewarray       Ljava/lang/Object;
        //  6267: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6270: i2f            
        //  6271: ldc_w           0.075
        //  6274: fmul           
        //  6275: f2d            
        //  6276: dadd           
        //  6277: dstore          40
        //  6279: aload_0        
        //  6280: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6283: iconst_0       
        //  6284: anewarray       Ljava/lang/Object;
        //  6287: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6290: iconst_0       
        //  6291: anewarray       Ljava/lang/Object;
        //  6294: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //  6297: aload           15
        //  6299: ifnonnull       6388
        //  6302: bipush          10
        //  6304: if_icmpge       6364
        //  6307: goto            6314
        //  6310: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6313: athrow         
        //  6314: aload_0        
        //  6315: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6318: iconst_0       
        //  6319: anewarray       Ljava/lang/Object;
        //  6322: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6325: iconst_0       
        //  6326: anewarray       Ljava/lang/Object;
        //  6329: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)I
        //  6332: aload           15
        //  6334: ifnonnull       6388
        //  6337: goto            6344
        //  6340: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6343: athrow         
        //  6344: bipush          10
        //  6346: if_icmpge       6364
        //  6349: goto            6356
        //  6352: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6355: athrow         
        //  6356: dload           40
        //  6358: ldc2_w          0.55
        //  6361: dadd           
        //  6362: dstore          40
        //  6364: dload           40
        //  6366: lload_3        
        //  6367: lconst_0       
        //  6368: lcmp           
        //  6369: ifle            6401
        //  6372: ldc2_w          0.295
        //  6375: aload           15
        //  6377: ifnonnull       6400
        //  6380: dcmpg          
        //  6381: goto            6388
        //  6384: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6387: athrow         
        //  6388: ifge            6396
        //  6391: ldc2_w          0.295
        //  6394: dstore          40
        //  6396: dload           17
        //  6398: dload           40
        //  6400: dsub           
        //  6401: dstore          45
        //  6403: aload_0        
        //  6404: bipush          26
        //  6406: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  6409: dup            
        //  6410: iconst_0       
        //  6411: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6414: aastore        
        //  6415: dup            
        //  6416: iconst_1       
        //  6417: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6420: aastore        
        //  6421: dup            
        //  6422: iconst_2       
        //  6423: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6426: aastore        
        //  6427: dup            
        //  6428: iconst_3       
        //  6429: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6432: aastore        
        //  6433: dup            
        //  6434: iconst_4       
        //  6435: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6438: aastore        
        //  6439: dup            
        //  6440: iconst_5       
        //  6441: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6444: aastore        
        //  6445: dup            
        //  6446: bipush          6
        //  6448: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6451: aastore        
        //  6452: dup            
        //  6453: bipush          7
        //  6455: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6458: aastore        
        //  6459: dup            
        //  6460: bipush          8
        //  6462: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6465: aastore        
        //  6466: dup            
        //  6467: bipush          9
        //  6469: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6472: aastore        
        //  6473: dup            
        //  6474: bipush          10
        //  6476: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6479: aastore        
        //  6480: dup            
        //  6481: bipush          11
        //  6483: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6486: aastore        
        //  6487: dup            
        //  6488: bipush          12
        //  6490: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6493: aastore        
        //  6494: dup            
        //  6495: bipush          13
        //  6497: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6500: aastore        
        //  6501: dup            
        //  6502: bipush          14
        //  6504: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6507: aastore        
        //  6508: dup            
        //  6509: bipush          15
        //  6511: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_CRAM_FIX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6514: aastore        
        //  6515: dup            
        //  6516: bipush          16
        //  6518: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6521: aastore        
        //  6522: dup            
        //  6523: bipush          17
        //  6525: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6528: aastore        
        //  6529: dup            
        //  6530: bipush          18
        //  6532: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6535: aastore        
        //  6536: dup            
        //  6537: bipush          19
        //  6539: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6542: aastore        
        //  6543: dup            
        //  6544: bipush          20
        //  6546: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6549: aastore        
        //  6550: dup            
        //  6551: bipush          21
        //  6553: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6556: aastore        
        //  6557: dup            
        //  6558: bipush          22
        //  6560: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6563: aastore        
        //  6564: dup            
        //  6565: bipush          23
        //  6567: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6570: aastore        
        //  6571: dup            
        //  6572: bipush          24
        //  6574: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6577: aastore        
        //  6578: dup            
        //  6579: bipush          25
        //  6581: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6584: aastore        
        //  6585: lload           11
        //  6587: iconst_2       
        //  6588: anewarray       Ljava/lang/Object;
        //  6591: dup_x2         
        //  6592: dup_x2         
        //  6593: pop            
        //  6594: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6597: iconst_1       
        //  6598: swap           
        //  6599: aastore        
        //  6600: dup_x1         
        //  6601: swap           
        //  6602: iconst_0       
        //  6603: swap           
        //  6604: aastore        
        //  6605: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  6608: istore          47
        //  6610: dload           45
        //  6612: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M9:D
        //  6615: dcmpl          
        //  6616: aload           15
        //  6618: lload_3        
        //  6619: lconst_0       
        //  6620: lcmp           
        //  6621: iflt            6641
        //  6624: ifnonnull       6639
        //  6627: ifle            6658
        //  6630: goto            6637
        //  6633: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6636: athrow         
        //  6637: iload           21
        //  6639: aload           15
        //  6641: ifnonnull       6655
        //  6644: iflt            6658
        //  6647: goto            6654
        //  6650: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6653: athrow         
        //  6654: iconst_1       
        //  6655: goto            6659
        //  6658: iconst_0       
        //  6659: istore          48
        //  6661: iload           48
        //  6663: aload           15
        //  6665: lload_3        
        //  6666: lconst_0       
        //  6667: lcmp           
        //  6668: ifle            6694
        //  6671: ifnonnull       6686
        //  6674: ifeq            7000
        //  6677: goto            6684
        //  6680: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6683: athrow         
        //  6684: iload           47
        //  6686: lload_3        
        //  6687: lconst_0       
        //  6688: lcmp           
        //  6689: ifle            6750
        //  6692: aload           15
        //  6694: ifnonnull       6750
        //  6697: ifne            7000
        //  6700: goto            6707
        //  6703: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6706: athrow         
        //  6707: aload_0        
        //  6708: aload           15
        //  6710: ifnonnull       6890
        //  6713: goto            6720
        //  6716: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6719: athrow         
        //  6720: lload           13
        //  6722: iconst_1       
        //  6723: anewarray       Ljava/lang/Object;
        //  6726: dup_x2         
        //  6727: dup_x2         
        //  6728: pop            
        //  6729: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6732: iconst_0       
        //  6733: swap           
        //  6734: aastore        
        //  6735: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_p:([Ljava/lang/Object;)D
        //  6738: aload_0        
        //  6739: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_A:D
        //  6742: dcmpl          
        //  6743: goto            6750
        //  6746: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6749: athrow         
        //  6750: lload_3        
        //  6751: lconst_0       
        //  6752: lcmp           
        //  6753: iflt            6765
        //  6756: ifgt            6889
        //  6759: dload           45
        //  6761: ldc2_w          0.5
        //  6764: dcmpl          
        //  6765: aload           15
        //  6767: lload_3        
        //  6768: lconst_0       
        //  6769: lcmp           
        //  6770: iflt            6808
        //  6773: ifnonnull       6806
        //  6776: goto            6783
        //  6779: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6782: athrow         
        //  6783: ifle            7015
        //  6786: goto            6793
        //  6789: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6792: athrow         
        //  6793: dload           45
        //  6795: ldc2_w          100.0
        //  6798: dcmpg          
        //  6799: goto            6806
        //  6802: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6805: athrow         
        //  6806: aload           15
        //  6808: ifnonnull       6886
        //  6811: ifge            7015
        //  6814: goto            6821
        //  6817: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6820: athrow         
        //  6821: aload_0        
        //  6822: aload           15
        //  6824: lload_3        
        //  6825: lconst_0       
        //  6826: lcmp           
        //  6827: iflt            6986
        //  6830: ifnonnull       6890
        //  6833: goto            6840
        //  6836: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6839: athrow         
        //  6840: iconst_2       
        //  6841: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  6844: dup            
        //  6845: iconst_0       
        //  6846: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6849: aastore        
        //  6850: dup            
        //  6851: iconst_1       
        //  6852: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6855: aastore        
        //  6856: lload           11
        //  6858: iconst_2       
        //  6859: anewarray       Ljava/lang/Object;
        //  6862: dup_x2         
        //  6863: dup_x2         
        //  6864: pop            
        //  6865: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6868: iconst_1       
        //  6869: swap           
        //  6870: aastore        
        //  6871: dup_x1         
        //  6872: swap           
        //  6873: iconst_0       
        //  6874: swap           
        //  6875: aastore        
        //  6876: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_H:([Ljava/lang/Object;)Z
        //  6879: goto            6886
        //  6882: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6885: athrow         
        //  6886: ifne            7015
        //  6889: aload_0        
        //  6890: new             Ljava/lang/StringBuilder;
        //  6893: dup            
        //  6894: invokespecial   java/lang/StringBuilder.<init>:()V
        //  6897: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.d:[Ljava/lang/String;
        //  6900: bipush          6
        //  6902: aaload         
        //  6903: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6906: dload           17
        //  6908: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6911: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.d:[Ljava/lang/String;
        //  6914: iconst_3       
        //  6915: aaload         
        //  6916: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6919: dload           40
        //  6921: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6924: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.d:[Ljava/lang/String;
        //  6927: iconst_0       
        //  6928: aaload         
        //  6929: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6932: dload           45
        //  6934: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6937: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.d:[Ljava/lang/String;
        //  6940: iconst_2       
        //  6941: aaload         
        //  6942: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6945: iload           21
        //  6947: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  6950: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.d:[Ljava/lang/String;
        //  6953: iconst_4       
        //  6954: aaload         
        //  6955: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6958: dload           19
        //  6960: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6963: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  6966: lload           5
        //  6968: iconst_2       
        //  6969: anewarray       Ljava/lang/Object;
        //  6972: dup_x2         
        //  6973: dup_x2         
        //  6974: pop            
        //  6975: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6978: iconst_1       
        //  6979: swap           
        //  6980: aastore        
        //  6981: dup_x1         
        //  6982: swap           
        //  6983: iconst_0       
        //  6984: swap           
        //  6985: aastore        
        //  6986: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_s:([Ljava/lang/Object;)V
        //  6989: lload_3        
        //  6990: lconst_0       
        //  6991: lcmp           
        //  6992: ifle            7008
        //  6995: aload           15
        //  6997: ifnull          7015
        //  7000: aload_0        
        //  7001: iconst_0       
        //  7002: anewarray       Ljava/lang/Object;
        //  7005: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.Vulcan_f:([Ljava/lang/Object;)V
        //  7008: goto            7015
        //  7011: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7014: athrow         
        //  7015: return         
        //    StackMapTable: 03 17 FF 00 5B 00 0A 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 07 00 0A 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 54 07 00 18 43 01 4C 07 00 18 03 5F 07 00 18 43 01 44 07 00 18 FF 00 03 00 0A 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 00 02 01 01 02 00 51 01 FF 00 01 00 0A 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 D8 00 15 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 10 00 16 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 10 00 17 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 24 00 19 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 10 00 1A 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 48 00 1D 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 1E 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 1F 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 5B 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 01 07 00 18 03 54 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 45 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 4C 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 4C 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 4C 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 4C 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 4C 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 4C 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 12 07 52 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 49 07 00 18 43 01 45 07 00 18 03 12 07 52 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 49 07 00 18 43 01 45 07 00 18 03 12 07 52 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4A 07 00 18 FF 00 03 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 4B 07 00 18 03 51 07 00 18 FF 00 03 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 45 07 00 18 03 0C FF 00 03 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 42 07 00 18 FF 00 03 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 03 01 01 07 00 3B 48 07 00 18 03 4B 07 00 18 FF 00 03 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 45 07 00 18 03 12 4F 07 00 18 43 01 44 07 00 18 FF 00 03 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 0A 61 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4A 07 00 18 03 49 07 00 18 43 01 46 07 00 18 03 49 07 00 18 43 01 47 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 61 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4A 07 00 18 03 4F 07 00 18 43 01 47 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 4E 07 00 18 03 07 46 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 49 07 00 18 43 01 4B 07 00 18 03 5F 07 00 18 43 01 46 07 00 18 03 07 40 01 45 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 41 01 0A FF 00 3A 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 01 07 00 18 03 41 07 01 13 FF 00 03 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 07 01 13 07 00 5F 34 F7 00 C0 07 00 18 03 15 4C 07 00 3B 08 4C 07 00 3B 08 4C 07 00 3B 08 4C 07 00 3B 08 52 07 00 3B 02 48 03 01 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 50 07 00 18 03 07 46 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 48 07 00 18 03 50 07 00 18 43 01 45 07 00 18 03 5B 07 00 18 FF 00 03 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 01 45 07 00 18 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4D 07 00 18 FF 00 03 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 01 0A 61 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4E 07 00 18 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4F 07 00 18 03 07 61 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4E 07 00 18 03 0A 61 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4E 07 00 18 03 05 61 01 FF 00 07 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 48 07 00 18 03 07 51 01 52 07 00 18 03 07 FF 00 12 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 01 FF 00 07 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 03 01 01 07 00 3B 48 07 00 18 03 10 59 07 00 18 43 01 43 07 00 18 FF 00 03 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 01 62 07 00 18 43 01 47 07 00 18 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4E 07 00 18 03 07 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 48 07 00 18 03 5F 07 00 18 43 01 47 07 00 18 03 07 46 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 48 07 00 18 03 50 07 00 18 43 01 45 07 00 18 03 FF 00 26 00 24 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 00 01 07 00 18 03 49 07 00 18 43 07 01 78 FF 00 29 00 25 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 00 01 07 00 18 03 4F 07 00 18 43 01 00 4C 07 00 18 03 41 07 01 7E FC 00 06 07 01 A3 FF 00 3B 00 27 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 07 01 A3 07 01 AC 00 01 07 00 18 43 01 45 07 00 18 03 05 41 07 01 AC 56 07 00 18 03 49 07 00 18 43 07 01 AC 4A 07 00 18 03 0D 41 07 01 AC FF 00 05 00 27 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 07 01 A3 07 01 AC 00 02 07 01 B9 07 01 B9 FF 00 01 00 27 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 07 01 A3 07 01 AC 00 03 07 01 B9 07 01 B9 07 00 3B 48 07 00 18 03 4F 07 00 18 43 07 01 AC 4A 07 00 18 03 0D 41 07 01 AC FF 00 07 00 27 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 07 01 A3 07 01 AC 00 02 07 01 AC 07 00 3B 4B 07 00 18 FF 00 03 00 27 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 07 01 A3 07 01 AC 00 02 07 01 B9 07 01 B9 44 07 01 AC 55 07 00 18 03 4F 07 00 18 FF 00 03 00 27 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 07 01 72 07 01 7E 07 01 A3 07 01 AC 00 02 03 03 40 03 01 F8 00 04 FA 00 1E 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 48 07 00 18 03 5F 07 00 18 43 01 45 07 00 18 03 1C 51 01 FF 00 01 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 01 07 00 3B 4A 07 00 18 03 59 07 00 18 43 01 47 07 00 18 03 07 53 07 00 18 43 01 07 FF 00 03 00 23 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 00 02 03 03 40 03 FF 00 E7 00 25 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 25 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 03 01 00 02 01 07 00 3B 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 26 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 03 01 01 00 01 07 00 18 03 41 01 FF 00 07 00 26 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 03 01 01 00 02 01 07 00 3B 48 07 00 18 03 48 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 4D 07 00 18 43 01 45 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 26 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 03 01 01 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 69 07 00 18 43 01 02 40 07 00 02 FF 00 5F 00 26 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 01 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 07 01 13 03 03 01 01 00 02 07 00 02 07 00 5F 0D 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 5F 07 00 49 04 04 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     103    106    110    Ljava/lang/RuntimeException;
        //  110    124    127    131    Ljava/lang/RuntimeException;
        //  121    139    142    146    Ljava/lang/RuntimeException;
        //  146    160    163    167    Ljava/lang/RuntimeException;
        //  157    185    188    192    Ljava/lang/RuntimeException;
        //  192    202    205    209    Ljava/lang/RuntimeException;
        //  199    238    241    245    Ljava/lang/RuntimeException;
        //  209    247    250    254    Ljava/lang/RuntimeException;
        //  276    284    287    291    Ljava/lang/RuntimeException;
        //  281    314    317    321    Ljava/lang/RuntimeException;
        //  291    324    327    331    Ljava/lang/RuntimeException;
        //  538    550    553    557    Ljava/lang/RuntimeException;
        //  545    558    561    565    Ljava/lang/RuntimeException;
        //  571    583    586    590    Ljava/lang/RuntimeException;
        //  578    591    594    598    Ljava/lang/RuntimeException;
        //  604    616    619    623    Ljava/lang/RuntimeException;
        //  611    624    627    631    Ljava/lang/RuntimeException;
        //  657    669    672    676    Ljava/lang/RuntimeException;
        //  664    677    680    684    Ljava/lang/RuntimeException;
        //  690    702    705    709    Ljava/lang/RuntimeException;
        //  697    710    713    717    Ljava/lang/RuntimeException;
        //  779    791    794    798    Ljava/lang/RuntimeException;
        //  786    799    802    806    Ljava/lang/RuntimeException;
        //  812    840    843    847    Ljava/lang/RuntimeException;
        //  835    848    851    855    Ljava/lang/RuntimeException;
        //  861    889    892    896    Ljava/lang/RuntimeException;
        //  884    897    900    904    Ljava/lang/RuntimeException;
        //  939    1000   1000   1004   Ljava/lang/RuntimeException;
        //  1012   1022   1025   1029   Ljava/lang/RuntimeException;
        //  1019   1042   1045   1049   Ljava/lang/RuntimeException;
        //  1029   1052   1055   1059   Ljava/lang/RuntimeException;
        //  1069   1083   1086   1090   Ljava/lang/RuntimeException;
        //  1100   1114   1117   1121   Ljava/lang/RuntimeException;
        //  1131   1139   1142   1146   Ljava/lang/RuntimeException;
        //  1136   1159   1162   1166   Ljava/lang/RuntimeException;
        //  1146   1169   1172   1176   Ljava/lang/RuntimeException;
        //  1186   1200   1203   1207   Ljava/lang/RuntimeException;
        //  1217   1225   1228   1232   Ljava/lang/RuntimeException;
        //  1222   1245   1248   1252   Ljava/lang/RuntimeException;
        //  1232   1255   1258   1262   Ljava/lang/RuntimeException;
        //  1272   1286   1289   1293   Ljava/lang/RuntimeException;
        //  1303   1311   1314   1318   Ljava/lang/RuntimeException;
        //  1308   1331   1334   1338   Ljava/lang/RuntimeException;
        //  1318   1341   1344   1348   Ljava/lang/RuntimeException;
        //  1358   1372   1375   1379   Ljava/lang/RuntimeException;
        //  1389   1403   1406   1410   Ljava/lang/RuntimeException;
        //  1424   1432   1435   1439   Ljava/lang/RuntimeException;
        //  1466   1476   1479   1483   Ljava/lang/RuntimeException;
        //  1473   1496   1499   1503   Ljava/lang/RuntimeException;
        //  1483   1506   1509   1513   Ljava/lang/RuntimeException;
        //  1523   1537   1540   1544   Ljava/lang/RuntimeException;
        //  1554   1568   1571   1575   Ljava/lang/RuntimeException;
        //  1585   1593   1596   1600   Ljava/lang/RuntimeException;
        //  1590   1613   1616   1620   Ljava/lang/RuntimeException;
        //  1600   1623   1626   1630   Ljava/lang/RuntimeException;
        //  1640   1654   1657   1661   Ljava/lang/RuntimeException;
        //  1671   1679   1682   1686   Ljava/lang/RuntimeException;
        //  1676   1699   1702   1706   Ljava/lang/RuntimeException;
        //  1686   1709   1712   1716   Ljava/lang/RuntimeException;
        //  1726   1740   1743   1747   Ljava/lang/RuntimeException;
        //  1757   1771   1774   1778   Ljava/lang/RuntimeException;
        //  1788   1796   1799   1803   Ljava/lang/RuntimeException;
        //  1830   1840   1843   1847   Ljava/lang/RuntimeException;
        //  1837   1860   1863   1867   Ljava/lang/RuntimeException;
        //  1847   1870   1873   1877   Ljava/lang/RuntimeException;
        //  1887   1901   1904   1908   Ljava/lang/RuntimeException;
        //  1918   1932   1935   1939   Ljava/lang/RuntimeException;
        //  1949   1963   1966   1970   Ljava/lang/RuntimeException;
        //  1980   1988   1991   1995   Ljava/lang/RuntimeException;
        //  1985   2008   2011   2015   Ljava/lang/RuntimeException;
        //  1995   2018   2021   2025   Ljava/lang/RuntimeException;
        //  2035   2043   2046   2050   Ljava/lang/RuntimeException;
        //  2040   2063   2066   2070   Ljava/lang/RuntimeException;
        //  2050   2073   2076   2080   Ljava/lang/RuntimeException;
        //  2090   2104   2107   2111   Ljava/lang/RuntimeException;
        //  2121   2135   2138   2142   Ljava/lang/RuntimeException;
        //  2152   2160   2163   2167   Ljava/lang/RuntimeException;
        //  2157   2180   2183   2187   Ljava/lang/RuntimeException;
        //  2167   2190   2193   2197   Ljava/lang/RuntimeException;
        //  2207   2215   2218   2222   Ljava/lang/RuntimeException;
        //  2249   2259   2262   2266   Ljava/lang/RuntimeException;
        //  2256   2279   2282   2286   Ljava/lang/RuntimeException;
        //  2266   2289   2292   2296   Ljava/lang/RuntimeException;
        //  2306   2320   2323   2327   Ljava/lang/RuntimeException;
        //  2337   2351   2354   2358   Ljava/lang/RuntimeException;
        //  2368   2376   2379   2383   Ljava/lang/RuntimeException;
        //  2373   2396   2399   2403   Ljava/lang/RuntimeException;
        //  2383   2406   2409   2413   Ljava/lang/RuntimeException;
        //  2423   2431   2434   2438   Ljava/lang/RuntimeException;
        //  2428   2451   2454   2458   Ljava/lang/RuntimeException;
        //  2438   2461   2464   2468   Ljava/lang/RuntimeException;
        //  2478   2492   2495   2499   Ljava/lang/RuntimeException;
        //  2509   2523   2526   2530   Ljava/lang/RuntimeException;
        //  2540   2554   2557   2561   Ljava/lang/RuntimeException;
        //  2571   2579   2582   2586   Ljava/lang/RuntimeException;
        //  2613   2623   2626   2630   Ljava/lang/RuntimeException;
        //  2620   2643   2646   2650   Ljava/lang/RuntimeException;
        //  2630   2653   2656   2660   Ljava/lang/RuntimeException;
        //  2670   2684   2687   2691   Ljava/lang/RuntimeException;
        //  2701   2715   2718   2722   Ljava/lang/RuntimeException;
        //  2732   2746   2749   2753   Ljava/lang/RuntimeException;
        //  2763   2771   2774   2778   Ljava/lang/RuntimeException;
        //  2768   2791   2794   2798   Ljava/lang/RuntimeException;
        //  2778   2801   2804   2808   Ljava/lang/RuntimeException;
        //  2818   2826   2829   2833   Ljava/lang/RuntimeException;
        //  2823   2846   2849   2853   Ljava/lang/RuntimeException;
        //  2833   2856   2859   2863   Ljava/lang/RuntimeException;
        //  2873   2881   2884   2888   Ljava/lang/RuntimeException;
        //  2915   2925   2928   2932   Ljava/lang/RuntimeException;
        //  2922   2945   2948   2952   Ljava/lang/RuntimeException;
        //  2932   2955   2958   2962   Ljava/lang/RuntimeException;
        //  2972   2986   2989   2993   Ljava/lang/RuntimeException;
        //  3003   3017   3020   3024   Ljava/lang/RuntimeException;
        //  3034   3042   3045   3049   Ljava/lang/RuntimeException;
        //  3039   3062   3065   3069   Ljava/lang/RuntimeException;
        //  3049   3072   3075   3079   Ljava/lang/RuntimeException;
        //  3089   3097   3100   3104   Ljava/lang/RuntimeException;
        //  3131   3141   3144   3148   Ljava/lang/RuntimeException;
        //  3138   3161   3164   3168   Ljava/lang/RuntimeException;
        //  3148   3171   3174   3178   Ljava/lang/RuntimeException;
        //  3188   3202   3205   3209   Ljava/lang/RuntimeException;
        //  3219   3227   3230   3234   Ljava/lang/RuntimeException;
        //  3224   3247   3250   3254   Ljava/lang/RuntimeException;
        //  3234   3257   3260   3264   Ljava/lang/RuntimeException;
        //  3274   3282   3285   3289   Ljava/lang/RuntimeException;
        //  3316   3332   3335   3339   Ljava/lang/RuntimeException;
        //  3349   3357   3360   3364   Ljava/lang/RuntimeException;
        //  3354   3371   3374   3378   Ljava/lang/RuntimeException;
        //  3364   3381   3384   3388   Ljava/lang/RuntimeException;
        //  3415   3431   3434   3438   Ljava/lang/RuntimeException;
        //  3448   3456   3459   3463   Ljava/lang/RuntimeException;
        //  3453   3470   3473   3477   Ljava/lang/RuntimeException;
        //  3463   3480   3483   3487   Ljava/lang/RuntimeException;
        //  3514   3530   3533   3537   Ljava/lang/RuntimeException;
        //  3547   3555   3558   3562   Ljava/lang/RuntimeException;
        //  3552   3570   3573   3577   Ljava/lang/RuntimeException;
        //  3562   3586   3589   3593   Ljava/lang/RuntimeException;
        //  3577   3608   3611   3615   Ljava/lang/RuntimeException;
        //  3593   3618   3621   3625   Ljava/lang/RuntimeException;
        //  3633   3642   3645   3649   Ljava/lang/RuntimeException;
        //  3649   3657   3660   3664   Ljava/lang/RuntimeException;
        //  3654   3673   3676   3680   Ljava/lang/RuntimeException;
        //  3664   3683   3686   3690   Ljava/lang/RuntimeException;
        //  3698   3722   3725   3729   Ljava/lang/RuntimeException;
        //  3709   3731   3734   3738   Ljava/lang/RuntimeException;
        //  3783   3797   3800   3804   Ljava/lang/RuntimeException;
        //  3814   3824   3827   3831   Ljava/lang/RuntimeException;
        //  3819   3838   3841   3845   Ljava/lang/RuntimeException;
        //  3831   3849   3852   3856   Ljava/lang/RuntimeException;
        //  3845   3863   3866   3870   Ljava/lang/RuntimeException;
        //  3856   3875   3878   3882   Ljava/lang/RuntimeException;
        //  3870   3895   3898   3902   Ljava/lang/RuntimeException;
        //  3882   3905   3908   3912   Ljava/lang/RuntimeException;
        //  3954   3968   3971   3975   Ljava/lang/RuntimeException;
        //  3985   3995   3998   4002   Ljava/lang/RuntimeException;
        //  3990   4015   4018   4022   Ljava/lang/RuntimeException;
        //  4002   4027   4030   4034   Ljava/lang/RuntimeException;
        //  4044   4058   4061   4065   Ljava/lang/RuntimeException;
        //  4080   4088   4091   4095   Ljava/lang/RuntimeException;
        //  4085   4102   4105   4109   Ljava/lang/RuntimeException;
        //  4095   4118   4121   4125   Ljava/lang/RuntimeException;
        //  4109   4154   4157   4161   Ljava/lang/RuntimeException;
        //  4125   4165   4168   4172   Ljava/lang/RuntimeException;
        //  4187   4195   4198   4202   Ljava/lang/RuntimeException;
        //  4192   4215   4218   4222   Ljava/lang/RuntimeException;
        //  4202   4225   4228   4232   Ljava/lang/RuntimeException;
        //  4242   4250   4253   4257   Ljava/lang/RuntimeException;
        //  4247   4270   4273   4277   Ljava/lang/RuntimeException;
        //  4257   4280   4283   4287   Ljava/lang/RuntimeException;
        //  4297   4305   4308   4312   Ljava/lang/RuntimeException;
        //  4365   4381   4384   4388   Ljava/lang/RuntimeException;
        //  4447   4640   4640   4644   Ljava/lang/RuntimeException;
        //  4805   4821   4824   4828   Ljava/lang/RuntimeException;
        //  4843   4851   4854   4858   Ljava/lang/RuntimeException;
        //  4848   4872   4875   4879   Ljava/lang/RuntimeException;
        //  4858   4882   4885   4889   Ljava/lang/RuntimeException;
        //  4879   4914   4917   4921   Ljava/lang/RuntimeException;
        //  4889   4924   4927   4931   Ljava/lang/RuntimeException;
        //  4957   4970   4973   4977   Ljava/lang/RuntimeException;
        //  5022   5036   5039   5043   Ljava/lang/RuntimeException;
        //  5069   5084   5087   5091   Ljava/lang/RuntimeException;
        //  5133   5147   5150   5154   Ljava/lang/RuntimeException;
        //  5199   5213   5216   5220   Ljava/lang/RuntimeException;
        //  5260   5274   5277   5281   Ljava/lang/RuntimeException;
        //  5307   5323   5326   5330   Ljava/lang/RuntimeException;
        //  5357   5371   5374   5378   Ljava/lang/RuntimeException;
        //  5384   5418   5421   5425   Ljava/lang/RuntimeException;
        //  5395   5426   5429   5433   Ljava/lang/RuntimeException;
        //  5433   5465   5468   5472   Ljava/lang/RuntimeException;
        //  5436   5477   5480   5484   Ljava/lang/RuntimeException;
        //  5510   5524   5527   5531   Ljava/lang/RuntimeException;
        //  5557   5565   5568   5572   Ljava/lang/RuntimeException;
        //  5562   5601   5604   5608   Ljava/lang/RuntimeException;
        //  5572   5613   5616   5620   Ljava/lang/RuntimeException;
        //  5635   5643   5646   5650   Ljava/lang/RuntimeException;
        //  5640   5664   5667   5671   Ljava/lang/RuntimeException;
        //  5650   5674   5677   5681   Ljava/lang/RuntimeException;
        //  5702   5717   5720   5724   Ljava/lang/RuntimeException;
        //  5714   5731   5734   5738   Ljava/lang/RuntimeException;
        //  5762   5777   5780   5784   Ljava/lang/RuntimeException;
        //  5774   5797   5800   5804   Ljava/lang/RuntimeException;
        //  5805   5815   5818   5822   Ljava/lang/RuntimeException;
        //  5853   5888   5891   5895   Ljava/lang/RuntimeException;
        //  5872   5898   5901   5905   Ljava/lang/RuntimeException;
        //  5913   5933   5936   5940   Ljava/lang/RuntimeException;
        //  5930   5947   5950   5954   Ljava/lang/RuntimeException;
        //  5940   5962   5965   5969   Ljava/lang/RuntimeException;
        //  5991   5999   6002   6006   Ljava/lang/RuntimeException;
        //  5996   6019   6022   6026   Ljava/lang/RuntimeException;
        //  6006   6034   6037   6041   Ljava/lang/RuntimeException;
        //  6057   6074   6077   6081   Ljava/lang/RuntimeException;
        //  6086   6105   6108   6112   Ljava/lang/RuntimeException;
        //  6101   6125   6128   6132   Ljava/lang/RuntimeException;
        //  6189   6197   6200   6204   Ljava/lang/RuntimeException;
        //  6194   6233   6236   6240   Ljava/lang/RuntimeException;
        //  6204   6243   6246   6250   Ljava/lang/RuntimeException;
        //  6297   6307   6310   6314   Ljava/lang/RuntimeException;
        //  6302   6337   6340   6344   Ljava/lang/RuntimeException;
        //  6314   6349   6352   6356   Ljava/lang/RuntimeException;
        //  6364   6381   6384   6388   Ljava/lang/RuntimeException;
        //  6610   6630   6633   6637   Ljava/lang/RuntimeException;
        //  6639   6647   6650   6654   Ljava/lang/RuntimeException;
        //  6661   6677   6680   6684   Ljava/lang/RuntimeException;
        //  6686   6700   6703   6707   Ljava/lang/RuntimeException;
        //  6697   6713   6716   6720   Ljava/lang/RuntimeException;
        //  6707   6743   6746   6750   Ljava/lang/RuntimeException;
        //  6750   6776   6779   6783   Ljava/lang/RuntimeException;
        //  6759   6786   6789   6793   Ljava/lang/RuntimeException;
        //  6783   6799   6802   6806   Ljava/lang/RuntimeException;
        //  6806   6814   6817   6821   Ljava/lang/RuntimeException;
        //  6811   6833   6836   6840   Ljava/lang/RuntimeException;
        //  6821   6879   6882   6886   Ljava/lang/RuntimeException;
        //  6890   7008   7011   7015   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0209:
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
        return attributeModifier.getUniqueId().equals(this.Vulcan_f);
    }
    
    static {
        b = Vulcan_a.a(2023872559444492172L, -1919474470537686640L, MethodHandles.lookup().lookupClass()).a(255200346225550L);
        final long n = SpeedB.b ^ 0x3FED6ABCC763L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[7];
        int n2 = 0;
        String s;
        int n3 = (s = "\u00f5\u00f4C\u0010\u00c6¢\u0090\u0092\u0010K\u00e72\u00fep\u00ed_M\u0006 \u00d2N\u00e2\u00e8\u0098@\b\u00fa\u00ed\u0087c*<´\u0015\b\u007fC\u00d1\u008bjZwr\u0010N\u0097p\u00c9\u00adN\u00cfb\u00ef\u00c6\u00cc«\"\u0010¡\u00e6").length();
        int n4 = 8;
        int n5 = -1;
    Label_0143:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = b(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0143;
                            }
                            n3 = (s = "³£C\u00c7__h\u0085\u00f8\u008d\u00d2£7 h\u00ce£d1¨\u00c6¯\u00f5\u00e1\u0087(T\u00dd\n\u0012\u00cc1\u0086[\u008e{\u00e2J\u001f\u00d6\b¿*Z\u0004tPf\u000e").length();
                            n4 = 40;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0143;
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
