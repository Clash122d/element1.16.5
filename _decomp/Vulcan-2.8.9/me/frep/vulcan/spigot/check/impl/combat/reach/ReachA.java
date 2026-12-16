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
import org.bukkit.Location;
import me.frep.vulcan.spigot.Vulcan_se;
import org.bukkit.util.Vector;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Reach", type = 'A', complexType = "History", description = "Hit from too far away.")
public class ReachA extends AbstractCheck
{
    private boolean Vulcan_a;
    private static final long b;
    private static final String[] d;
    
    public ReachA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_a = true;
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
        //   105: ifnull          250
        //   108: ifeq            223
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   129: astore          22
        //   131: aload           22
        //   133: lload_2        
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifle            184
        //   139: aload           21
        //   141: ifnull          184
        //   144: lload           5
        //   146: iconst_1       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x2         
        //   151: dup_x2         
        //   152: pop            
        //   153: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   156: iconst_0       
        //   157: swap           
        //   158: aastore        
        //   159: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   162: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   165: if_acmpne       208
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload           22
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: lload           15
        //   186: iconst_1       
        //   187: anewarray       Ljava/lang/Object;
        //   190: dup_x2         
        //   191: dup_x2         
        //   192: pop            
        //   193: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   196: iconst_0       
        //   197: swap           
        //   198: aastore        
        //   199: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   202: instanceof      Lorg/bukkit/entity/Player;
        //   205: ifne            213
        //   208: return         
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: aload_0        
        //   214: iconst_1       
        //   215: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_a:Z
        //   218: aload           21
        //   220: ifnonnull       1472
        //   223: aload           4
        //   225: lload           7
        //   227: iconst_1       
        //   228: anewarray       Ljava/lang/Object;
        //   231: dup_x2         
        //   232: dup_x2         
        //   233: pop            
        //   234: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   237: iconst_0       
        //   238: swap           
        //   239: aastore        
        //   240: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: aload           21
        //   252: lload_2        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: ifle            284
        //   258: ifnull          282
        //   261: ifeq            1472
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_a:Z
        //   275: goto            282
        //   278: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: aload           21
        //   284: ifnull          317
        //   287: ifeq            1472
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   300: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   303: iconst_0       
        //   304: anewarray       Ljava/lang/Object;
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: istore          22
        //   319: aload_0        
        //   320: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   323: iconst_1       
        //   324: anewarray       Ljava/lang/Object;
        //   327: dup_x1         
        //   328: swap           
        //   329: iconst_0       
        //   330: swap           
        //   331: aastore        
        //   332: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_j:([Ljava/lang/Object;)I
        //   335: istore          23
        //   337: aload_0        
        //   338: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   341: iconst_0       
        //   342: anewarray       Ljava/lang/Object;
        //   345: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   348: iconst_0       
        //   349: anewarray       Ljava/lang/Object;
        //   352: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   355: dstore          24
        //   357: aload_0        
        //   358: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   361: iconst_0       
        //   362: anewarray       Ljava/lang/Object;
        //   365: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   368: iconst_0       
        //   369: anewarray       Ljava/lang/Object;
        //   372: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   375: dstore          26
        //   377: new             Lorg/bukkit/util/Vector;
        //   380: dup            
        //   381: dload           24
        //   383: dconst_0       
        //   384: dload           26
        //   386: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   389: astore          28
        //   391: aload_0        
        //   392: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   395: iconst_0       
        //   396: anewarray       Ljava/lang/Object;
        //   399: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   402: iconst_0       
        //   403: anewarray       Ljava/lang/Object;
        //   406: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_E:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sR;
        //   409: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.stream:()Ljava/util/stream/Stream;
        //   412: iload           22
        //   414: iload           23
        //   416: invokedynamic   BootstrapMethod #0, test:(II)Ljava/util/function/Predicate;
        //   421: invokeinterface java/util/stream/Stream.filter:(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
        //   426: aload           28
        //   428: invokedynamic   BootstrapMethod #1, applyAsDouble:(Lorg/bukkit/util/Vector;)Ljava/util/function/ToDoubleFunction;
        //   433: invokeinterface java/util/stream/Stream.mapToDouble:(Ljava/util/function/ToDoubleFunction;)Ljava/util/stream/DoubleStream;
        //   438: invokeinterface java/util/stream/DoubleStream.min:()Ljava/util/OptionalDouble;
        //   443: ldc2_w          -1.0
        //   446: invokevirtual   java/util/OptionalDouble.orElse:(D)D
        //   449: dstore          29
        //   451: lload_2        
        //   452: lconst_0       
        //   453: lcmp           
        //   454: iflt            506
        //   457: dload           29
        //   459: aload           21
        //   461: ifnull          505
        //   464: ldc2_w          -1.0
        //   467: dcmpl          
        //   468: ifne            511
        //   471: goto            478
        //   474: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   477: athrow         
        //   478: aload_0        
        //   479: ldc2_w          0.025
        //   482: iconst_1       
        //   483: anewarray       Ljava/lang/Object;
        //   486: dup_x2         
        //   487: dup_x2         
        //   488: pop            
        //   489: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   492: iconst_0       
        //   493: swap           
        //   494: aastore        
        //   495: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_d:([Ljava/lang/Object;)D
        //   498: goto            505
        //   501: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   504: athrow         
        //   505: pop2           
        //   506: aload           21
        //   508: ifnonnull       1467
        //   511: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   514: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   517: aload_0        
        //   518: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   521: iconst_0       
        //   522: anewarray       Ljava/lang/Object;
        //   525: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   528: iconst_0       
        //   529: anewarray       Ljava/lang/Object;
        //   532: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   535: iconst_1       
        //   536: anewarray       Ljava/lang/Object;
        //   539: dup_x1         
        //   540: swap           
        //   541: iconst_0       
        //   542: swap           
        //   543: aastore        
        //   544: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   547: astore          31
        //   549: lload_2        
        //   550: lconst_0       
        //   551: lcmp           
        //   552: ifle            565
        //   555: aload           31
        //   557: ifnonnull       565
        //   560: return         
        //   561: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   564: athrow         
        //   565: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qU:Z
        //   568: aload           21
        //   570: ifnull          631
        //   573: ifeq            628
        //   576: goto            583
        //   579: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   582: athrow         
        //   583: aload           31
        //   585: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   588: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   591: getstatic       me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.d:[Ljava/lang/String;
        //   594: iconst_1       
        //   595: aaload         
        //   596: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   599: aload           21
        //   601: lload_2        
        //   602: lconst_0       
        //   603: lcmp           
        //   604: ifle            633
        //   607: ifnull          631
        //   610: goto            617
        //   613: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   616: athrow         
        //   617: ifeq            628
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: return         
        //   628: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qP:Z
        //   631: aload           21
        //   633: ifnull          703
        //   636: ifeq            700
        //   639: goto            646
        //   642: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   645: athrow         
        //   646: aload           31
        //   648: iconst_0       
        //   649: anewarray       Ljava/lang/Object;
        //   652: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   655: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   660: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        //   663: getstatic       me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.d:[Ljava/lang/String;
        //   666: iconst_2       
        //   667: aaload         
        //   668: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   671: aload           21
        //   673: lload_2        
        //   674: lconst_0       
        //   675: lcmp           
        //   676: iflt            705
        //   679: ifnull          703
        //   682: goto            689
        //   685: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   688: athrow         
        //   689: ifeq            700
        //   692: goto            699
        //   695: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   698: athrow         
        //   699: return         
        //   700: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iT:Z
        //   703: aload           21
        //   705: ifnull          770
        //   708: ifeq            767
        //   711: goto            718
        //   714: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   717: athrow         
        //   718: aload           31
        //   720: iconst_0       
        //   721: anewarray       Ljava/lang/Object;
        //   724: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   727: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   732: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y:Ljava/lang/String;
        //   735: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   738: aload           21
        //   740: lload_2        
        //   741: lconst_0       
        //   742: lcmp           
        //   743: ifle            772
        //   746: ifnull          770
        //   749: goto            756
        //   752: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   755: athrow         
        //   756: ifeq            767
        //   759: goto            766
        //   762: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   765: athrow         
        //   766: return         
        //   767: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rd:Z
        //   770: aload           21
        //   772: ifnull          857
        //   775: ifeq            854
        //   778: goto            785
        //   781: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   784: athrow         
        //   785: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   788: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_w:()Z
        //   791: aload           21
        //   793: ifnull          857
        //   796: goto            803
        //   799: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   802: athrow         
        //   803: ifeq            854
        //   806: goto            813
        //   809: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   812: athrow         
        //   813: aload           31
        //   815: iconst_0       
        //   816: anewarray       Ljava/lang/Object;
        //   819: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   822: invokestatic    org/geysermc/floodgate/FloodgateAPI.isBedrockPlayer:(Lorg/bukkit/entity/Player;)Z
        //   825: aload           21
        //   827: lload_2        
        //   828: lconst_0       
        //   829: lcmp           
        //   830: iflt            859
        //   833: ifnull          857
        //   836: goto            843
        //   839: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   842: athrow         
        //   843: ifeq            854
        //   846: goto            853
        //   849: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   852: athrow         
        //   853: return         
        //   854: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rd:Z
        //   857: aload           21
        //   859: ifnull          973
        //   862: ifeq            951
        //   865: goto            872
        //   868: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   871: athrow         
        //   872: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   875: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_N:()Z
        //   878: aload           21
        //   880: ifnull          973
        //   883: goto            890
        //   886: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   889: athrow         
        //   890: ifeq            951
        //   893: goto            900
        //   896: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   899: athrow         
        //   900: invokestatic    org/geysermc/floodgate/api/FloodgateApi.getInstance:()Lorg/geysermc/floodgate/api/FloodgateApi;
        //   903: aload           31
        //   905: iconst_0       
        //   906: anewarray       Ljava/lang/Object;
        //   909: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   912: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   917: invokeinterface org/geysermc/floodgate/api/FloodgateApi.isFloodgatePlayer:(Ljava/util/UUID;)Z
        //   922: aload           21
        //   924: lload_2        
        //   925: lconst_0       
        //   926: lcmp           
        //   927: ifle            975
        //   930: ifnull          973
        //   933: goto            940
        //   936: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   939: athrow         
        //   940: ifeq            951
        //   943: goto            950
        //   946: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   949: athrow         
        //   950: return         
        //   951: aload_0        
        //   952: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   955: iconst_0       
        //   956: anewarray       Ljava/lang/Object;
        //   959: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   962: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   967: getstatic       org/bukkit/enchantments/Enchantment.KNOCKBACK:Lorg/bukkit/enchantments/Enchantment;
        //   970: invokevirtual   org/bukkit/inventory/ItemStack.getEnchantmentLevel:(Lorg/bukkit/enchantments/Enchantment;)I
        //   973: aload           21
        //   975: ifnull          989
        //   978: ifle            992
        //   981: goto            988
        //   984: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   987: athrow         
        //   988: iconst_1       
        //   989: goto            993
        //   992: iconst_0       
        //   993: istore          32
        //   995: aload_0        
        //   996: iconst_3       
        //   997: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1000: dup            
        //  1001: iconst_0       
        //  1002: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1005: aastore        
        //  1006: dup            
        //  1007: iconst_1       
        //  1008: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1011: aastore        
        //  1012: dup            
        //  1013: iconst_2       
        //  1014: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1017: aastore        
        //  1018: lload           17
        //  1020: iconst_2       
        //  1021: anewarray       Ljava/lang/Object;
        //  1024: dup_x2         
        //  1025: dup_x2         
        //  1026: pop            
        //  1027: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1030: iconst_1       
        //  1031: swap           
        //  1032: aastore        
        //  1033: dup_x1         
        //  1034: swap           
        //  1035: iconst_0       
        //  1036: swap           
        //  1037: aastore        
        //  1038: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1041: istore          33
        //  1043: aload           31
        //  1045: iconst_0       
        //  1046: anewarray       Ljava/lang/Object;
        //  1049: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //  1052: iconst_2       
        //  1053: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1056: dup            
        //  1057: iconst_0       
        //  1058: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1061: aastore        
        //  1062: dup            
        //  1063: iconst_1       
        //  1064: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1067: aastore        
        //  1068: lload           9
        //  1070: dup2_x1        
        //  1071: pop2           
        //  1072: iconst_2       
        //  1073: anewarray       Ljava/lang/Object;
        //  1076: dup_x1         
        //  1077: swap           
        //  1078: iconst_1       
        //  1079: swap           
        //  1080: aastore        
        //  1081: dup_x2         
        //  1082: dup_x2         
        //  1083: pop            
        //  1084: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1087: iconst_0       
        //  1088: swap           
        //  1089: aastore        
        //  1090: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //  1093: istore          34
        //  1095: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_l:D
        //  1098: dstore          35
        //  1100: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1103: aload_0        
        //  1104: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1107: iconst_0       
        //  1108: anewarray       Ljava/lang/Object;
        //  1111: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1114: iconst_0       
        //  1115: anewarray       Ljava/lang/Object;
        //  1118: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_W:([Ljava/lang/Object;)J
        //  1121: lsub           
        //  1122: ldc2_w          1500
        //  1125: lcmp           
        //  1126: aload           21
        //  1128: lload_2        
        //  1129: lconst_0       
        //  1130: lcmp           
        //  1131: ifle            1191
        //  1134: ifnull          1189
        //  1137: ifge            1155
        //  1140: goto            1147
        //  1143: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1146: athrow         
        //  1147: dload           35
        //  1149: ldc2_w          1.15
        //  1152: dadd           
        //  1153: dstore          35
        //  1155: aload_0        
        //  1156: iconst_1       
        //  1157: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1160: dup            
        //  1161: iconst_0       
        //  1162: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1165: aastore        
        //  1166: lload           17
        //  1168: iconst_2       
        //  1169: anewarray       Ljava/lang/Object;
        //  1172: dup_x2         
        //  1173: dup_x2         
        //  1174: pop            
        //  1175: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1178: iconst_1       
        //  1179: swap           
        //  1180: aastore        
        //  1181: dup_x1         
        //  1182: swap           
        //  1183: iconst_0       
        //  1184: swap           
        //  1185: aastore        
        //  1186: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1189: aload           21
        //  1191: lload_2        
        //  1192: lconst_0       
        //  1193: lcmp           
        //  1194: ifle            1225
        //  1197: ifnull          1223
        //  1200: ifeq            1218
        //  1203: goto            1210
        //  1206: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1209: athrow         
        //  1210: dload           35
        //  1212: ldc2_w          0.1
        //  1215: dadd           
        //  1216: dstore          35
        //  1218: dload           29
        //  1220: dload           35
        //  1222: dcmpl          
        //  1223: aload           21
        //  1225: lload_2        
        //  1226: lconst_0       
        //  1227: lcmp           
        //  1228: iflt            1259
        //  1231: ifnull          1257
        //  1234: ifle            1452
        //  1237: goto            1244
        //  1240: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1243: athrow         
        //  1244: dload           29
        //  1246: ldc2_w          8.0
        //  1249: dcmpg          
        //  1250: goto            1257
        //  1253: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1256: athrow         
        //  1257: aload           21
        //  1259: lload_2        
        //  1260: lconst_0       
        //  1261: lcmp           
        //  1262: ifle            1282
        //  1265: ifnull          1280
        //  1268: ifge            1452
        //  1271: goto            1278
        //  1274: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1277: athrow         
        //  1278: iload           32
        //  1280: aload           21
        //  1282: lload_2        
        //  1283: lconst_0       
        //  1284: lcmp           
        //  1285: ifle            1305
        //  1288: ifnull          1303
        //  1291: ifne            1452
        //  1294: goto            1301
        //  1297: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1300: athrow         
        //  1301: iload           33
        //  1303: aload           21
        //  1305: lload_2        
        //  1306: lconst_0       
        //  1307: lcmp           
        //  1308: ifle            1334
        //  1311: ifnull          1326
        //  1314: ifne            1452
        //  1317: goto            1324
        //  1320: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1323: athrow         
        //  1324: iload           34
        //  1326: lload_2        
        //  1327: lconst_0       
        //  1328: lcmp           
        //  1329: ifle            1390
        //  1332: aload           21
        //  1334: ifnull          1390
        //  1337: ifne            1452
        //  1340: goto            1347
        //  1343: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1346: athrow         
        //  1347: aload_0        
        //  1348: aload           21
        //  1350: ifnull          1468
        //  1353: goto            1360
        //  1356: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1359: athrow         
        //  1360: lload           19
        //  1362: iconst_1       
        //  1363: anewarray       Ljava/lang/Object;
        //  1366: dup_x2         
        //  1367: dup_x2         
        //  1368: pop            
        //  1369: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1372: iconst_0       
        //  1373: swap           
        //  1374: aastore        
        //  1375: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_p:([Ljava/lang/Object;)D
        //  1378: aload_0        
        //  1379: getfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_A:D
        //  1382: dcmpl          
        //  1383: goto            1390
        //  1386: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1389: athrow         
        //  1390: ifle            1467
        //  1393: aload_0        
        //  1394: new             Ljava/lang/StringBuilder;
        //  1397: dup            
        //  1398: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1401: getstatic       me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.d:[Ljava/lang/String;
        //  1404: iconst_0       
        //  1405: aaload         
        //  1406: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1409: dload           29
        //  1411: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1414: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1417: lload           11
        //  1419: iconst_2       
        //  1420: anewarray       Ljava/lang/Object;
        //  1423: dup_x2         
        //  1424: dup_x2         
        //  1425: pop            
        //  1426: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1429: iconst_1       
        //  1430: swap           
        //  1431: aastore        
        //  1432: dup_x1         
        //  1433: swap           
        //  1434: iconst_0       
        //  1435: swap           
        //  1436: aastore        
        //  1437: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_s:([Ljava/lang/Object;)V
        //  1440: aload           21
        //  1442: ifnonnull       1467
        //  1445: goto            1452
        //  1448: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1451: athrow         
        //  1452: aload_0        
        //  1453: iconst_0       
        //  1454: anewarray       Ljava/lang/Object;
        //  1457: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_f:([Ljava/lang/Object;)V
        //  1460: goto            1467
        //  1463: invokestatic    me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1466: athrow         
        //  1467: aload_0        
        //  1468: iconst_0       
        //  1469: putfield        me/frep/vulcan/spigot/check/impl/combat/reach/ReachA.Vulcan_a:Z
        //  1472: return         
        //    StackMapTable: 00 7E FF 00 72 00 0D 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 00 01 07 00 1E 03 FF 00 34 00 0E 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 07 00 5A 00 01 07 00 1E 03 44 07 00 1E 43 07 00 5A 17 40 07 00 1E 03 FA 00 09 56 07 00 1E 43 01 50 07 00 1E 03 46 07 00 1E 43 01 FF 00 01 00 0D 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 00 02 01 07 00 4A 48 07 00 1E 03 4F 07 00 1E 43 01 FF 00 9C 00 13 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 00 01 07 00 1E 03 56 07 00 1E 43 03 00 04 FF 00 31 00 14 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 00 01 07 00 1E 03 4D 07 00 1E 03 5D 07 00 1E 43 01 45 07 00 1E 03 00 42 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 00 02 01 07 00 4A 48 07 00 1E 03 66 07 00 1E 43 01 45 07 00 1E 03 00 42 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 00 02 01 07 00 4A 48 07 00 1E 03 61 07 00 1E 43 01 45 07 00 1E 03 00 42 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 00 02 01 07 00 4A 48 07 00 1E 03 4D 07 00 1E 43 01 45 07 00 1E 03 59 07 00 1E 43 01 45 07 00 1E 03 00 42 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 00 02 01 07 00 4A 48 07 00 1E 03 4D 07 00 1E 43 01 45 07 00 1E 03 63 07 00 1E 43 01 45 07 00 1E 03 00 55 01 FF 00 01 00 14 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 00 02 01 07 00 4A 48 07 00 1E 03 40 01 02 40 01 FF 00 95 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 01 07 00 1E 03 07 61 01 FF 00 01 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 02 01 07 00 4A 4E 07 00 1E 03 07 44 01 FF 00 01 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 02 01 07 00 4A 4E 07 00 1E 03 48 07 00 1E 43 01 FF 00 01 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 02 01 07 00 4A 4E 07 00 1E 03 41 01 FF 00 01 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 02 01 07 00 4A 4E 07 00 1E 03 41 01 FF 00 01 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 02 01 07 00 4A 4E 07 00 1E 03 41 01 FF 00 07 00 18 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 07 00 54 01 01 01 03 00 02 01 07 00 4A 48 07 00 1E 03 48 07 00 1E 43 07 00 02 59 07 00 1E 43 01 79 07 00 1E 03 4A 07 00 1E FF 00 03 00 13 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 01 01 03 03 07 00 91 03 00 00 40 07 00 02 FF 00 03 00 0D 07 00 02 07 00 48 04 07 00 26 04 04 04 04 04 04 04 04 07 00 4A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  83     111    114    118    Ljava/lang/RuntimeException;
        //  131    168    171    175    Ljava/lang/RuntimeException;
        //  144    177    180    184    Ljava/lang/RuntimeException;
        //  184    209    209    213    Ljava/lang/RuntimeException;
        //  213    243    246    250    Ljava/lang/RuntimeException;
        //  250    264    267    271    Ljava/lang/RuntimeException;
        //  261    275    278    282    Ljava/lang/RuntimeException;
        //  282    290    293    297    Ljava/lang/RuntimeException;
        //  287    310    313    317    Ljava/lang/RuntimeException;
        //  451    471    474    478    Ljava/lang/RuntimeException;
        //  464    498    501    505    Ljava/lang/RuntimeException;
        //  549    561    561    565    Ljava/lang/RuntimeException;
        //  565    576    579    583    Ljava/lang/RuntimeException;
        //  573    610    613    617    Ljava/lang/RuntimeException;
        //  583    620    623    627    Ljava/lang/RuntimeException;
        //  631    639    642    646    Ljava/lang/RuntimeException;
        //  636    682    685    689    Ljava/lang/RuntimeException;
        //  646    692    695    699    Ljava/lang/RuntimeException;
        //  703    711    714    718    Ljava/lang/RuntimeException;
        //  708    749    752    756    Ljava/lang/RuntimeException;
        //  718    759    762    766    Ljava/lang/RuntimeException;
        //  770    778    781    785    Ljava/lang/RuntimeException;
        //  775    796    799    803    Ljava/lang/RuntimeException;
        //  785    806    809    813    Ljava/lang/RuntimeException;
        //  803    836    839    843    Ljava/lang/RuntimeException;
        //  813    846    849    853    Ljava/lang/RuntimeException;
        //  857    865    868    872    Ljava/lang/RuntimeException;
        //  862    883    886    890    Ljava/lang/RuntimeException;
        //  872    893    896    900    Ljava/lang/RuntimeException;
        //  890    933    936    940    Ljava/lang/RuntimeException;
        //  900    943    946    950    Ljava/lang/RuntimeException;
        //  973    981    984    988    Ljava/lang/RuntimeException;
        //  1100   1140   1143   1147   Ljava/lang/RuntimeException;
        //  1189   1203   1206   1210   Ljava/lang/RuntimeException;
        //  1223   1237   1240   1244   Ljava/lang/RuntimeException;
        //  1234   1250   1253   1257   Ljava/lang/RuntimeException;
        //  1257   1271   1274   1278   Ljava/lang/RuntimeException;
        //  1280   1294   1297   1301   Ljava/lang/RuntimeException;
        //  1303   1317   1320   1324   Ljava/lang/RuntimeException;
        //  1326   1340   1343   1347   Ljava/lang/RuntimeException;
        //  1337   1353   1356   1360   Ljava/lang/RuntimeException;
        //  1347   1383   1386   1390   Ljava/lang/RuntimeException;
        //  1390   1445   1448   1452   Ljava/lang/RuntimeException;
        //  1393   1460   1463   1467   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0583:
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
    
    private static double lambda$handle$1(final Vector vector, final Vulcan_se vulcan_se) {
        return vector.distance(((Location)vulcan_se.Vulcan_v(new Object[0])).toVector().setY(0)) - 0.52;
    }
    
    private static boolean lambda$handle$0(final int n, final int n2, final Vulcan_se vulcan_se) {
        final long n3 = ReachA.b ^ 0x5F814DCE73FEL;
        final String vulcan_O = ReachB.Vulcan_O();
        int abs = 0;
        Label_0050: {
            int n4;
            try {
                n4 = (abs = Math.abs(n - (int)vulcan_se.Vulcan_d(new Object[0]) - n2));
                if (vulcan_O == null) {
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
    
    static {
        b = Vulcan_a.a(8500497013133757695L, -3731158628114386880L, MethodHandles.lookup().lookupClass()).a(105224837026478L);
        final long n = ReachA.b ^ 0x6F65310A3308L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[3];
        int n2 = 0;
        final String s;
        final int length = (s = "\u00e2\u009c\u00d9±j{\u00da\u0014N\u0089k\u0017²,\u00c8\u0091\b\u00dc\u00ea\u0088!\u000e\u0099\u00da\u009f\b\u00f3\u00c0\u0004´¯\u00f0\n®").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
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
