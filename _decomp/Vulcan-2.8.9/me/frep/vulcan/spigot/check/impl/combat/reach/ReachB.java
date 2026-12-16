// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.reach;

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
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Reach", type = 'B', complexType = "Simple", description = "Hit from too far away.")
public class ReachB extends AbstractCheck
{
    private boolean Vulcan_R;
    private Player Vulcan_M;
    private static String Vulcan_n;
    private static final long b;
    private static final String d;
    
    public ReachB(final Vulcan_eR vulcan_eR) {
        final long n = ReachB.b ^ 0x7F7E2AFCD9A1L;
        super(vulcan_eR);
        Vulcan_O();
        this.Vulcan_R = false;
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_X("kEaZbb");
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          87751047727932
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          38415638806639
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          96400449165107
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          99927444616179
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          46507136319829
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          55288311003438
        //    60: lxor           
        //    61: lstore          15
        //    63: dup2           
        //    64: ldc2_w          101805075176407
        //    67: lxor           
        //    68: lstore          17
        //    70: dup2           
        //    71: ldc2_w          127598532482992
        //    74: lxor           
        //    75: lstore          19
        //    77: pop2           
        //    78: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_O:()Ljava/lang/String;
        //    81: astore          21
        //    83: aload           4
        //    85: lload           13
        //    87: iconst_1       
        //    88: anewarray       Ljava/lang/Object;
        //    91: dup_x2         
        //    92: dup_x2         
        //    93: pop            
        //    94: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //   103: aload           21
        //   105: ifnull          296
        //   108: ifeq            276
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   129: astore          23
        //   131: aload           21
        //   133: ifnull          225
        //   136: aload           23
        //   138: lload           5
        //   140: iconst_1       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x2         
        //   145: dup_x2         
        //   146: pop            
        //   147: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   156: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   159: if_acmpne       208
        //   162: goto            169
        //   165: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: lload_2        
        //   170: lconst_0       
        //   171: lcmp           
        //   172: iflt            258
        //   175: aload           23
        //   177: lload           15
        //   179: iconst_1       
        //   180: anewarray       Ljava/lang/Object;
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   189: iconst_0       
        //   190: swap           
        //   191: aastore        
        //   192: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   195: instanceof      Lorg/bukkit/entity/Player;
        //   198: ifne            226
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: aload_0        
        //   209: aconst_null    
        //   210: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_M:Lorg/bukkit/entity/Player;
        //   213: aload_0        
        //   214: iconst_0       
        //   215: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_R:Z
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: return         
        //   226: aload_0        
        //   227: iconst_1       
        //   228: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_R:Z
        //   231: aload_0        
        //   232: aload           23
        //   234: lload           15
        //   236: iconst_1       
        //   237: anewarray       Ljava/lang/Object;
        //   240: dup_x2         
        //   241: dup_x2         
        //   242: pop            
        //   243: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   246: iconst_0       
        //   247: swap           
        //   248: aastore        
        //   249: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   252: checkcast       Lorg/bukkit/entity/Player;
        //   255: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_M:Lorg/bukkit/entity/Player;
        //   258: aload           21
        //   260: ifnonnull       1286
        //   263: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   266: istore          22
        //   268: iinc            22, 1
        //   271: iload           22
        //   273: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   276: aload           4
        //   278: lload           7
        //   280: iconst_1       
        //   281: anewarray       Ljava/lang/Object;
        //   284: dup_x2         
        //   285: dup_x2         
        //   286: pop            
        //   287: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   290: iconst_0       
        //   291: swap           
        //   292: aastore        
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   296: aload           21
        //   298: ifnull          334
        //   301: ifeq            1286
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: aload_0        
        //   312: aload           21
        //   314: ifnull          338
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_R:Z
        //   327: goto            334
        //   330: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   333: athrow         
        //   334: ifeq            1286
        //   337: aload_0        
        //   338: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_M:Lorg/bukkit/entity/Player;
        //   341: ifnull          1286
        //   344: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   347: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   350: aload_0        
        //   351: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_M:Lorg/bukkit/entity/Player;
        //   354: iconst_1       
        //   355: anewarray       Ljava/lang/Object;
        //   358: dup_x1         
        //   359: swap           
        //   360: iconst_0       
        //   361: swap           
        //   362: aastore        
        //   363: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   366: astore          23
        //   368: aload           23
        //   370: aload           21
        //   372: ifnull          390
        //   375: ifnonnull       386
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: return         
        //   386: aload_0        
        //   387: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   390: iconst_0       
        //   391: anewarray       Ljava/lang/Object;
        //   394: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   397: iconst_0       
        //   398: anewarray       Ljava/lang/Object;
        //   401: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   404: dstore          24
        //   406: aload_0        
        //   407: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   410: iconst_0       
        //   411: anewarray       Ljava/lang/Object;
        //   414: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   417: iconst_0       
        //   418: anewarray       Ljava/lang/Object;
        //   421: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   424: dstore          26
        //   426: aload_0        
        //   427: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   430: iconst_0       
        //   431: anewarray       Ljava/lang/Object;
        //   434: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   437: iconst_0       
        //   438: anewarray       Ljava/lang/Object;
        //   441: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   444: dstore          28
        //   446: new             Lorg/bukkit/util/Vector;
        //   449: dup            
        //   450: dload           24
        //   452: dconst_0       
        //   453: dload           28
        //   455: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   458: astore          30
        //   460: aload           23
        //   462: iconst_0       
        //   463: anewarray       Ljava/lang/Object;
        //   466: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   469: iconst_0       
        //   470: anewarray       Ljava/lang/Object;
        //   473: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   476: dstore          31
        //   478: aload           23
        //   480: iconst_0       
        //   481: anewarray       Ljava/lang/Object;
        //   484: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   487: iconst_0       
        //   488: anewarray       Ljava/lang/Object;
        //   491: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   494: dstore          33
        //   496: aload           23
        //   498: iconst_0       
        //   499: anewarray       Ljava/lang/Object;
        //   502: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   505: iconst_0       
        //   506: anewarray       Ljava/lang/Object;
        //   509: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   512: dstore          35
        //   514: new             Lorg/bukkit/util/Vector;
        //   517: dup            
        //   518: dload           31
        //   520: dconst_0       
        //   521: dload           35
        //   523: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   526: astore          37
        //   528: dload           26
        //   530: dload           33
        //   532: dsub           
        //   533: invokestatic    java/lang/Math.abs:(D)D
        //   536: dstore          38
        //   538: aload_0        
        //   539: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   542: iconst_0       
        //   543: anewarray       Ljava/lang/Object;
        //   546: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   549: iconst_0       
        //   550: anewarray       Ljava/lang/Object;
        //   553: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   556: dstore          40
        //   558: aload           30
        //   560: aload           37
        //   562: invokevirtual   org/bukkit/util/Vector.distance:(Lorg/bukkit/util/Vector;)D
        //   565: ldc2_w          0.565
        //   568: dsub           
        //   569: dstore          42
        //   571: aload_0        
        //   572: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   575: iconst_0       
        //   576: anewarray       Ljava/lang/Object;
        //   579: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   582: iconst_0       
        //   583: anewarray       Ljava/lang/Object;
        //   586: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HH:([Ljava/lang/Object;)I
        //   589: istore          44
        //   591: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_i_:D
        //   594: ldc2_w          0.05
        //   597: dadd           
        //   598: dstore          45
        //   600: dload           45
        //   602: dload           38
        //   604: ldc2_w          0.9
        //   607: dmul           
        //   608: dadd           
        //   609: dstore          45
        //   611: dload           45
        //   613: dload           40
        //   615: ldc2_w          0.66
        //   618: dmul           
        //   619: dadd           
        //   620: dstore          45
        //   622: aload_0        
        //   623: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   626: iconst_0       
        //   627: anewarray       Ljava/lang/Object;
        //   630: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   633: iconst_0       
        //   634: anewarray       Ljava/lang/Object;
        //   637: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:([Ljava/lang/Object;)Z
        //   640: aload           21
        //   642: lload_2        
        //   643: lconst_0       
        //   644: lcmp           
        //   645: iflt            673
        //   648: ifnull          671
        //   651: ifeq            669
        //   654: goto            661
        //   657: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   660: athrow         
        //   661: dload           45
        //   663: ldc2_w          0.32
        //   666: dadd           
        //   667: dstore          45
        //   669: iload           44
        //   671: aload           21
        //   673: ifnull          725
        //   676: iconst_3       
        //   677: if_icmpge       695
        //   680: goto            687
        //   683: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   686: athrow         
        //   687: dload           45
        //   689: ldc2_w          0.35
        //   692: dadd           
        //   693: dstore          45
        //   695: aload_0        
        //   696: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   699: aload           21
        //   701: ifnull          760
        //   704: iconst_0       
        //   705: anewarray       Ljava/lang/Object;
        //   708: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   711: iconst_0       
        //   712: anewarray       Ljava/lang/Object;
        //   715: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //   718: goto            725
        //   721: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   724: athrow         
        //   725: ifeq            756
        //   728: dload           45
        //   730: aload_0        
        //   731: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   734: iconst_0       
        //   735: anewarray       Ljava/lang/Object;
        //   738: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   741: iconst_0       
        //   742: anewarray       Ljava/lang/Object;
        //   745: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //   748: i2d            
        //   749: ldc2_w          0.125
        //   752: dmul           
        //   753: dadd           
        //   754: dstore          45
        //   756: aload_0        
        //   757: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   760: iconst_0       
        //   761: anewarray       Ljava/lang/Object;
        //   764: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   767: aload           23
        //   769: iconst_0       
        //   770: anewarray       Ljava/lang/Object;
        //   773: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   776: iconst_2       
        //   777: anewarray       Ljava/lang/Object;
        //   780: dup_x1         
        //   781: swap           
        //   782: iconst_1       
        //   783: swap           
        //   784: aastore        
        //   785: dup_x1         
        //   786: swap           
        //   787: iconst_0       
        //   788: swap           
        //   789: aastore        
        //   790: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_V:([Ljava/lang/Object;)D
        //   793: dstore          47
        //   795: dload           47
        //   797: ldc2_w          100.0
        //   800: dcmpl          
        //   801: aload           21
        //   803: ifnull          889
        //   806: ifle            824
        //   809: goto            816
        //   812: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   815: athrow         
        //   816: dload           45
        //   818: ldc2_w          1.25
        //   821: dadd           
        //   822: dstore          45
        //   824: aload_0        
        //   825: bipush          6
        //   827: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   830: dup            
        //   831: iconst_0       
        //   832: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   835: aastore        
        //   836: dup            
        //   837: iconst_1       
        //   838: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   841: aastore        
        //   842: dup            
        //   843: iconst_2       
        //   844: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLUGIN_LOAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   847: aastore        
        //   848: dup            
        //   849: iconst_3       
        //   850: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   853: aastore        
        //   854: dup            
        //   855: iconst_4       
        //   856: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   859: aastore        
        //   860: dup            
        //   861: iconst_5       
        //   862: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   865: aastore        
        //   866: lload           17
        //   868: iconst_2       
        //   869: anewarray       Ljava/lang/Object;
        //   872: dup_x2         
        //   873: dup_x2         
        //   874: pop            
        //   875: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   878: iconst_1       
        //   879: swap           
        //   880: aastore        
        //   881: dup_x1         
        //   882: swap           
        //   883: iconst_0       
        //   884: swap           
        //   885: aastore        
        //   886: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_H:([Ljava/lang/Object;)Z
        //   889: istore          49
        //   891: aload_0        
        //   892: iconst_1       
        //   893: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   896: dup            
        //   897: iconst_0       
        //   898: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   901: aastore        
        //   902: lload           17
        //   904: iconst_2       
        //   905: anewarray       Ljava/lang/Object;
        //   908: dup_x2         
        //   909: dup_x2         
        //   910: pop            
        //   911: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   914: iconst_1       
        //   915: swap           
        //   916: aastore        
        //   917: dup_x1         
        //   918: swap           
        //   919: iconst_0       
        //   920: swap           
        //   921: aastore        
        //   922: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_H:([Ljava/lang/Object;)Z
        //   925: aload           21
        //   927: lload_2        
        //   928: lconst_0       
        //   929: lcmp           
        //   930: iflt            981
        //   933: ifnull          979
        //   936: ifne            994
        //   939: goto            946
        //   942: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   945: athrow         
        //   946: invokestatic    java/lang/System.currentTimeMillis:()J
        //   949: aload_0        
        //   950: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   953: iconst_0       
        //   954: anewarray       Ljava/lang/Object;
        //   957: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   960: iconst_0       
        //   961: anewarray       Ljava/lang/Object;
        //   964: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_W:([Ljava/lang/Object;)J
        //   967: lsub           
        //   968: ldc2_w          1500
        //   971: lcmp           
        //   972: goto            979
        //   975: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   978: athrow         
        //   979: aload           21
        //   981: ifnull          1050
        //   984: ifge            1000
        //   987: goto            994
        //   990: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   993: athrow         
        //   994: dload           45
        //   996: dconst_1       
        //   997: dadd           
        //   998: dstore          45
        //  1000: aload           23
        //  1002: iconst_0       
        //  1003: anewarray       Ljava/lang/Object;
        //  1006: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //  1009: iconst_2       
        //  1010: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1013: dup            
        //  1014: iconst_0       
        //  1015: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1018: aastore        
        //  1019: dup            
        //  1020: iconst_1       
        //  1021: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1024: aastore        
        //  1025: lload           9
        //  1027: dup2_x1        
        //  1028: pop2           
        //  1029: iconst_2       
        //  1030: anewarray       Ljava/lang/Object;
        //  1033: dup_x1         
        //  1034: swap           
        //  1035: iconst_1       
        //  1036: swap           
        //  1037: aastore        
        //  1038: dup_x2         
        //  1039: dup_x2         
        //  1040: pop            
        //  1041: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1044: iconst_0       
        //  1045: swap           
        //  1046: aastore        
        //  1047: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //  1050: istore          50
        //  1052: dload           42
        //  1054: dload           45
        //  1056: dcmpl          
        //  1057: aload           21
        //  1059: lload_2        
        //  1060: lconst_0       
        //  1061: lcmp           
        //  1062: ifle            1093
        //  1065: ifnull          1091
        //  1068: ifle            1266
        //  1071: goto            1078
        //  1074: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1077: athrow         
        //  1078: dload           42
        //  1080: ldc2_w          6.0
        //  1083: dcmpg          
        //  1084: goto            1091
        //  1087: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1090: athrow         
        //  1091: aload           21
        //  1093: lload_2        
        //  1094: lconst_0       
        //  1095: lcmp           
        //  1096: iflt            1116
        //  1099: ifnull          1114
        //  1102: ifge            1266
        //  1105: goto            1112
        //  1108: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1111: athrow         
        //  1112: iload           49
        //  1114: aload           21
        //  1116: lload_2        
        //  1117: lconst_0       
        //  1118: lcmp           
        //  1119: iflt            1145
        //  1122: ifnull          1137
        //  1125: ifne            1266
        //  1128: goto            1135
        //  1131: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1134: athrow         
        //  1135: iload           50
        //  1137: lload_2        
        //  1138: lconst_0       
        //  1139: lcmp           
        //  1140: ifle            1201
        //  1143: aload           21
        //  1145: ifnull          1201
        //  1148: ifne            1266
        //  1151: goto            1158
        //  1154: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1157: athrow         
        //  1158: aload_0        
        //  1159: aload           21
        //  1161: ifnull          1282
        //  1164: goto            1171
        //  1167: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1170: athrow         
        //  1171: lload           19
        //  1173: iconst_1       
        //  1174: anewarray       Ljava/lang/Object;
        //  1177: dup_x2         
        //  1178: dup_x2         
        //  1179: pop            
        //  1180: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1183: iconst_0       
        //  1184: swap           
        //  1185: aastore        
        //  1186: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_p:([Ljava/lang/Object;)D
        //  1189: aload_0        
        //  1190: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_A:D
        //  1193: dcmpl          
        //  1194: goto            1201
        //  1197: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1200: athrow         
        //  1201: ifle            1281
        //  1204: aload_0        
        //  1205: new             Ljava/lang/StringBuilder;
        //  1208: dup            
        //  1209: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1212: dload           42
        //  1214: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1217: getstatic       me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.d:Ljava/lang/String;
        //  1220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1223: dload           45
        //  1225: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1228: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1231: lload           11
        //  1233: iconst_2       
        //  1234: anewarray       Ljava/lang/Object;
        //  1237: dup_x2         
        //  1238: dup_x2         
        //  1239: pop            
        //  1240: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1243: iconst_1       
        //  1244: swap           
        //  1245: aastore        
        //  1246: dup_x1         
        //  1247: swap           
        //  1248: iconst_0       
        //  1249: swap           
        //  1250: aastore        
        //  1251: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_s:([Ljava/lang/Object;)V
        //  1254: aload           21
        //  1256: ifnonnull       1281
        //  1259: goto            1266
        //  1262: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1265: athrow         
        //  1266: aload_0        
        //  1267: iconst_0       
        //  1268: anewarray       Ljava/lang/Object;
        //  1271: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_f:([Ljava/lang/Object;)V
        //  1274: goto            1281
        //  1277: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1280: athrow         
        //  1281: aload_0        
        //  1282: iconst_0       
        //  1283: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachB.Vulcan_R:Z
        //  1286: return         
        //    StackMapTable: 00 49 FF 00 72 00 0D 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 01 07 00 1B 03 FF 00 2E 00 0F 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 68 00 01 07 00 1B 03 62 07 00 1B 03 4C 07 00 1B 03 00 1F F9 00 11 53 01 4A 07 00 1B 03 48 07 00 1B 43 07 00 02 45 07 00 1B 43 01 43 07 00 02 FF 00 2A 00 0F 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 00 01 07 00 1B 03 00 43 07 00 33 FF 01 0A 00 1C 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 00 01 07 00 1B 03 07 41 01 FF 00 01 00 1C 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 00 02 01 07 00 35 49 07 00 1B 03 07 59 07 00 1B 43 01 1E 43 07 00 33 FF 00 33 00 1D 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 00 01 07 00 1B 03 07 F7 00 40 01 FF 00 34 00 1E 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 01 00 01 07 00 1B 03 5C 07 00 1B 43 01 FF 00 01 00 1E 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 01 00 02 01 07 00 35 48 07 00 1B 03 05 71 01 FF 00 17 00 1F 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 01 01 00 01 07 00 1B 03 48 07 00 1B 43 01 FF 00 01 00 1F 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 01 01 00 02 01 07 00 35 4E 07 00 1B 03 41 01 FF 00 01 00 1F 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 01 01 00 02 01 07 00 35 4E 07 00 1B 03 41 01 FF 00 07 00 1F 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 07 00 33 03 03 03 07 00 A3 03 03 03 07 00 A3 03 03 03 01 03 03 01 01 00 02 01 07 00 35 48 07 00 1B 03 48 07 00 1B 43 07 00 02 59 07 00 1B 43 01 7C 07 00 1B 03 4A 07 00 1B 03 40 07 00 02 FF 00 03 00 0D 07 00 02 07 00 5E 04 07 00 43 04 04 04 04 04 04 04 04 07 00 35 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  83     111    114    118    Ljava/lang/RuntimeException;
        //  131    162    165    169    Ljava/lang/RuntimeException;
        //  136    201    204    208    Ljava/lang/RuntimeException;
        //  169    218    221    225    Ljava/lang/RuntimeException;
        //  296    304    307    311    Ljava/lang/RuntimeException;
        //  301    317    320    324    Ljava/lang/RuntimeException;
        //  311    327    330    334    Ljava/lang/RuntimeException;
        //  368    378    381    385    Ljava/lang/RuntimeException;
        //  622    654    657    661    Ljava/lang/RuntimeException;
        //  671    680    683    687    Ljava/lang/RuntimeException;
        //  695    718    721    725    Ljava/lang/RuntimeException;
        //  795    809    812    816    Ljava/lang/RuntimeException;
        //  891    939    942    946    Ljava/lang/RuntimeException;
        //  936    972    975    979    Ljava/lang/RuntimeException;
        //  979    987    990    994    Ljava/lang/RuntimeException;
        //  1052   1071   1074   1078   Ljava/lang/RuntimeException;
        //  1068   1084   1087   1091   Ljava/lang/RuntimeException;
        //  1091   1105   1108   1112   Ljava/lang/RuntimeException;
        //  1114   1128   1131   1135   Ljava/lang/RuntimeException;
        //  1137   1151   1154   1158   Ljava/lang/RuntimeException;
        //  1148   1164   1167   1171   Ljava/lang/RuntimeException;
        //  1158   1194   1197   1201   Ljava/lang/RuntimeException;
        //  1201   1259   1262   1266   Ljava/lang/RuntimeException;
        //  1204   1274   1277   1281   Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_X(final String vulcan_n) {
        ReachB.Vulcan_n = vulcan_n;
    }
    
    public static String Vulcan_O() {
        return ReachB.Vulcan_n;
    }
    
    static {
        b = Vulcan_a.a(591510632947326110L, -6525723224173717055L, MethodHandles.lookup().lookupClass()).a(25583578603471L);
        final String s = "gV0ku";
        final long n = ReachB.b ^ 0x4B427386635DL;
        Vulcan_X(s);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        d = b(instance.doFinal("LD\u009fN\u00ff|w5".getBytes("ISO-8859-1"))).intern();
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
