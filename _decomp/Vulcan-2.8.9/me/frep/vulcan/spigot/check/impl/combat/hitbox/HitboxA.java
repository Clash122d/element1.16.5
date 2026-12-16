// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.hitbox;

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

@CheckInfo(name = "Hitbox", type = 'A', complexType = "History", description = "Attacked while not looking at target.")
public class HitboxA extends AbstractCheck
{
    private boolean Vulcan_z;
    private static final long b;
    private static final String[] d;
    
    public HitboxA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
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
        //    78: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_g:()Ljava/lang/String;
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
        //   105: ifnull          256
        //   108: ifeq            236
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   129: astore          23
        //   131: aload           23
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
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload           23
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: aload_0        
        //   214: iconst_1       
        //   215: putfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_z:Z
        //   218: aload           21
        //   220: ifnonnull       1116
        //   223: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   226: istore          22
        //   228: iinc            22, 1
        //   231: iload           22
        //   233: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   236: aload           4
        //   238: lload           7
        //   240: iconst_1       
        //   241: anewarray       Ljava/lang/Object;
        //   244: dup_x2         
        //   245: dup_x2         
        //   246: pop            
        //   247: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   256: aload           21
        //   258: ifnull          294
        //   261: ifeq            1116
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload_0        
        //   272: aload           21
        //   274: ifnull          1112
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_z:Z
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: ifeq            1111
        //   297: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   300: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   303: iconst_0       
        //   304: anewarray       Ljava/lang/Object;
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   310: istore          23
        //   312: aload_0        
        //   313: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   316: iconst_1       
        //   317: anewarray       Ljava/lang/Object;
        //   320: dup_x1         
        //   321: swap           
        //   322: iconst_0       
        //   323: swap           
        //   324: aastore        
        //   325: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_j:([Ljava/lang/Object;)I
        //   328: istore          24
        //   330: aload_0        
        //   331: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   334: iconst_0       
        //   335: anewarray       Ljava/lang/Object;
        //   338: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   341: iconst_0       
        //   342: anewarray       Ljava/lang/Object;
        //   345: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   348: dstore          25
        //   350: aload_0        
        //   351: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   354: iconst_0       
        //   355: anewarray       Ljava/lang/Object;
        //   358: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   361: iconst_0       
        //   362: anewarray       Ljava/lang/Object;
        //   365: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   368: dstore          27
        //   370: new             Lorg/bukkit/util/Vector;
        //   373: dup            
        //   374: dload           25
        //   376: dconst_0       
        //   377: dload           27
        //   379: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   382: astore          29
        //   384: aload_0        
        //   385: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   388: iconst_0       
        //   389: anewarray       Ljava/lang/Object;
        //   392: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   395: iconst_0       
        //   396: anewarray       Ljava/lang/Object;
        //   399: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_E:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sR;
        //   402: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.stream:()Ljava/util/stream/Stream;
        //   405: iload           23
        //   407: iload           24
        //   409: invokedynamic   BootstrapMethod #0, test:(II)Ljava/util/function/Predicate;
        //   414: invokeinterface java/util/stream/Stream.filter:(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
        //   419: aload_0        
        //   420: aload           29
        //   422: invokedynamic   BootstrapMethod #1, applyAsDouble:(Lme/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA;Lorg/bukkit/util/Vector;)Ljava/util/function/ToDoubleFunction;
        //   427: invokeinterface java/util/stream/Stream.mapToDouble:(Ljava/util/function/ToDoubleFunction;)Ljava/util/stream/DoubleStream;
        //   432: invokeinterface java/util/stream/DoubleStream.min:()Ljava/util/OptionalDouble;
        //   437: ldc2_w          -1.0
        //   440: invokevirtual   java/util/OptionalDouble.orElse:(D)D
        //   443: dstore          30
        //   445: aload_0        
        //   446: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   449: iconst_0       
        //   450: anewarray       Ljava/lang/Object;
        //   453: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   456: iconst_0       
        //   457: anewarray       Ljava/lang/Object;
        //   460: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_u:([Ljava/lang/Object;)D
        //   463: dstore          32
        //   465: lload_2        
        //   466: lconst_0       
        //   467: lcmp           
        //   468: ifle            520
        //   471: dload           30
        //   473: aload           21
        //   475: ifnull          519
        //   478: ldc2_w          -1.0
        //   481: dcmpl          
        //   482: ifne            525
        //   485: goto            492
        //   488: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   491: athrow         
        //   492: aload_0        
        //   493: ldc2_w          0.025
        //   496: iconst_1       
        //   497: anewarray       Ljava/lang/Object;
        //   500: dup_x2         
        //   501: dup_x2         
        //   502: pop            
        //   503: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   506: iconst_0       
        //   507: swap           
        //   508: aastore        
        //   509: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_d:([Ljava/lang/Object;)D
        //   512: goto            519
        //   515: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   518: athrow         
        //   519: pop2           
        //   520: aload           21
        //   522: ifnonnull       1111
        //   525: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   528: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   531: aload_0        
        //   532: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   535: iconst_0       
        //   536: anewarray       Ljava/lang/Object;
        //   539: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   542: iconst_0       
        //   543: anewarray       Ljava/lang/Object;
        //   546: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   549: iconst_1       
        //   550: anewarray       Ljava/lang/Object;
        //   553: dup_x1         
        //   554: swap           
        //   555: iconst_0       
        //   556: swap           
        //   557: aastore        
        //   558: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   561: astore          34
        //   563: aload           34
        //   565: aload           21
        //   567: ifnull          583
        //   570: ifnonnull       581
        //   573: goto            580
        //   576: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   579: athrow         
        //   580: return         
        //   581: aload           34
        //   583: iconst_0       
        //   584: anewarray       Ljava/lang/Object;
        //   587: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //   590: iconst_2       
        //   591: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   594: dup            
        //   595: iconst_0       
        //   596: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   599: aastore        
        //   600: dup            
        //   601: iconst_1       
        //   602: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   605: aastore        
        //   606: lload           9
        //   608: dup2_x1        
        //   609: pop2           
        //   610: iconst_2       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x1         
        //   615: swap           
        //   616: iconst_1       
        //   617: swap           
        //   618: aastore        
        //   619: dup_x2         
        //   620: dup_x2         
        //   621: pop            
        //   622: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   625: iconst_0       
        //   626: swap           
        //   627: aastore        
        //   628: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //   631: istore          35
        //   633: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MN:D
        //   636: dstore          36
        //   638: invokestatic    java/lang/System.currentTimeMillis:()J
        //   641: aload_0        
        //   642: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   645: iconst_0       
        //   646: anewarray       Ljava/lang/Object;
        //   649: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   652: iconst_0       
        //   653: anewarray       Ljava/lang/Object;
        //   656: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_W:([Ljava/lang/Object;)J
        //   659: lsub           
        //   660: ldc2_w          1500
        //   663: lcmp           
        //   664: aload           21
        //   666: ifnull          733
        //   669: ifge            687
        //   672: goto            679
        //   675: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   678: athrow         
        //   679: dload           36
        //   681: ldc2_w          0.25
        //   684: dadd           
        //   685: dstore          36
        //   687: aload_0        
        //   688: iconst_3       
        //   689: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   692: dup            
        //   693: iconst_0       
        //   694: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   697: aastore        
        //   698: dup            
        //   699: iconst_1       
        //   700: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   703: aastore        
        //   704: dup            
        //   705: iconst_2       
        //   706: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   709: aastore        
        //   710: lload           17
        //   712: iconst_2       
        //   713: anewarray       Ljava/lang/Object;
        //   716: dup_x2         
        //   717: dup_x2         
        //   718: pop            
        //   719: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   722: iconst_1       
        //   723: swap           
        //   724: aastore        
        //   725: dup_x1         
        //   726: swap           
        //   727: iconst_0       
        //   728: swap           
        //   729: aastore        
        //   730: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_H:([Ljava/lang/Object;)Z
        //   733: istore          38
        //   735: aload_0        
        //   736: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   739: iconst_0       
        //   740: anewarray       Ljava/lang/Object;
        //   743: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   746: iconst_0       
        //   747: anewarray       Ljava/lang/Object;
        //   750: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   753: dstore          39
        //   755: aload_0        
        //   756: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   759: iconst_0       
        //   760: anewarray       Ljava/lang/Object;
        //   763: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   766: iconst_0       
        //   767: anewarray       Ljava/lang/Object;
        //   770: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   773: fstore          41
        //   775: dload           32
        //   777: iconst_0       
        //   778: anewarray       Ljava/lang/Object;
        //   781: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   784: ifeq            797
        //   787: ldc2_w          0.25
        //   790: goto            800
        //   793: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   796: athrow         
        //   797: ldc2_w          0.75
        //   800: dcmpl          
        //   801: aload           21
        //   803: ifnull          817
        //   806: ifle            820
        //   809: goto            816
        //   812: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   815: athrow         
        //   816: iconst_1       
        //   817: goto            821
        //   820: iconst_0       
        //   821: istore          42
        //   823: dload           30
        //   825: dload           36
        //   827: dcmpl          
        //   828: aload           21
        //   830: lload_2        
        //   831: lconst_0       
        //   832: lcmp           
        //   833: iflt            853
        //   836: ifnull          851
        //   839: ifle            1096
        //   842: goto            849
        //   845: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   848: athrow         
        //   849: iload           42
        //   851: aload           21
        //   853: lload_2        
        //   854: lconst_0       
        //   855: lcmp           
        //   856: ifle            887
        //   859: ifnull          885
        //   862: ifeq            1096
        //   865: goto            872
        //   868: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   871: athrow         
        //   872: dload           32
        //   874: ldc2_w          10.0
        //   877: dcmpg          
        //   878: goto            885
        //   881: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   884: athrow         
        //   885: aload           21
        //   887: lload_2        
        //   888: lconst_0       
        //   889: lcmp           
        //   890: iflt            910
        //   893: ifnull          908
        //   896: ifge            1096
        //   899: goto            906
        //   902: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   905: athrow         
        //   906: iload           38
        //   908: aload           21
        //   910: lload_2        
        //   911: lconst_0       
        //   912: lcmp           
        //   913: iflt            939
        //   916: ifnull          931
        //   919: ifne            1096
        //   922: goto            929
        //   925: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   928: athrow         
        //   929: iload           35
        //   931: lload_2        
        //   932: lconst_0       
        //   933: lcmp           
        //   934: iflt            995
        //   937: aload           21
        //   939: ifnull          995
        //   942: ifne            1096
        //   945: goto            952
        //   948: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   951: athrow         
        //   952: aload_0        
        //   953: aload           21
        //   955: ifnull          1112
        //   958: goto            965
        //   961: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   964: athrow         
        //   965: lload           19
        //   967: iconst_1       
        //   968: anewarray       Ljava/lang/Object;
        //   971: dup_x2         
        //   972: dup_x2         
        //   973: pop            
        //   974: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   977: iconst_0       
        //   978: swap           
        //   979: aastore        
        //   980: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_p:([Ljava/lang/Object;)D
        //   983: aload_0        
        //   984: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_A:D
        //   987: dcmpl          
        //   988: goto            995
        //   991: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   994: athrow         
        //   995: ifle            1111
        //   998: aload_0        
        //   999: new             Ljava/lang/StringBuilder;
        //  1002: dup            
        //  1003: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1006: getstatic       me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.d:[Ljava/lang/String;
        //  1009: iconst_0       
        //  1010: aaload         
        //  1011: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1014: dload           30
        //  1016: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1019: getstatic       me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.d:[Ljava/lang/String;
        //  1022: iconst_1       
        //  1023: aaload         
        //  1024: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1027: dload           32
        //  1029: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1032: getstatic       me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.d:[Ljava/lang/String;
        //  1035: iconst_3       
        //  1036: aaload         
        //  1037: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1040: fload           41
        //  1042: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  1045: getstatic       me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.d:[Ljava/lang/String;
        //  1048: iconst_2       
        //  1049: aaload         
        //  1050: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1053: dload           39
        //  1055: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1058: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1061: lload           11
        //  1063: iconst_2       
        //  1064: anewarray       Ljava/lang/Object;
        //  1067: dup_x2         
        //  1068: dup_x2         
        //  1069: pop            
        //  1070: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1073: iconst_1       
        //  1074: swap           
        //  1075: aastore        
        //  1076: dup_x1         
        //  1077: swap           
        //  1078: iconst_0       
        //  1079: swap           
        //  1080: aastore        
        //  1081: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_s:([Ljava/lang/Object;)V
        //  1084: aload           21
        //  1086: ifnonnull       1111
        //  1089: goto            1096
        //  1092: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1095: athrow         
        //  1096: aload_0        
        //  1097: iconst_0       
        //  1098: anewarray       Ljava/lang/Object;
        //  1101: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_f:([Ljava/lang/Object;)V
        //  1104: goto            1111
        //  1107: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1110: athrow         
        //  1111: aload_0        
        //  1112: iconst_0       
        //  1113: putfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxA.Vulcan_z:Z
        //  1116: return         
        //    StackMapTable: 00 44 FF 00 72 00 0D 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 07 00 1C 03 FF 00 34 00 0F 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 07 00 58 00 01 07 00 1C 03 44 07 00 1C 43 07 00 58 17 40 07 00 1C 03 F9 00 16 53 01 4A 07 00 1C 03 48 07 00 1C 43 07 00 02 45 07 00 1C 43 01 FF 00 C1 00 15 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 00 01 07 00 1C 03 56 07 00 1C 43 03 00 04 FF 00 32 00 16 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 00 01 07 00 1C 03 00 41 07 00 52 FF 00 5B 00 18 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 00 01 07 00 1C 03 07 6D 01 FF 00 3B 00 1B 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 00 01 07 00 1C 43 03 FF 00 02 00 1B 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 00 02 03 03 4B 07 00 1C 03 40 01 02 40 01 FF 00 17 00 1C 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 01 00 01 07 00 1C 03 41 01 FF 00 01 00 1C 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 01 00 02 01 07 00 48 4E 07 00 1C 03 48 07 00 1C 43 01 FF 00 01 00 1C 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 01 00 02 01 07 00 48 4E 07 00 1C 03 41 01 FF 00 01 00 1C 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 01 00 02 01 07 00 48 4E 07 00 1C 03 41 01 FF 00 07 00 1C 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 01 01 03 03 07 00 97 03 03 07 00 52 01 03 01 03 02 01 00 02 01 07 00 48 48 07 00 1C 03 48 07 00 1C 43 07 00 02 59 07 00 1C 43 01 F7 00 60 07 00 1C 03 4A 07 00 1C FF 00 03 00 0D 07 00 02 07 00 46 04 07 00 24 04 04 04 04 04 04 04 04 07 00 48 00 00 40 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  83     111    114    118    Ljava/lang/RuntimeException;
        //  131    168    171    175    Ljava/lang/RuntimeException;
        //  144    177    180    184    Ljava/lang/RuntimeException;
        //  184    209    209    213    Ljava/lang/RuntimeException;
        //  256    264    267    271    Ljava/lang/RuntimeException;
        //  261    277    280    284    Ljava/lang/RuntimeException;
        //  271    287    290    294    Ljava/lang/RuntimeException;
        //  465    485    488    492    Ljava/lang/RuntimeException;
        //  478    512    515    519    Ljava/lang/RuntimeException;
        //  563    573    576    580    Ljava/lang/RuntimeException;
        //  638    672    675    679    Ljava/lang/RuntimeException;
        //  775    793    793    797    Ljava/lang/RuntimeException;
        //  800    809    812    816    Ljava/lang/RuntimeException;
        //  823    842    845    849    Ljava/lang/RuntimeException;
        //  851    865    868    872    Ljava/lang/RuntimeException;
        //  862    878    881    885    Ljava/lang/RuntimeException;
        //  885    899    902    906    Ljava/lang/RuntimeException;
        //  908    922    925    929    Ljava/lang/RuntimeException;
        //  931    945    948    952    Ljava/lang/RuntimeException;
        //  942    958    961    965    Ljava/lang/RuntimeException;
        //  952    988    991    995    Ljava/lang/RuntimeException;
        //  995    1089   1092   1096   Ljava/lang/RuntimeException;
        //  998    1104   1107   1111   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0271:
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
    
    private Vector Vulcan_k(final Object[] array) {
        final float floatValue = (float)array[0];
        final float floatValue2 = (float)array[1];
        final Vector vector = new Vector();
        final double n = floatValue;
        final double n2 = floatValue2;
        vector.setY(-Math.sin(Math.toRadians(n2)));
        final double cos = Math.cos(Math.toRadians(n2));
        vector.setX(-cos * Math.sin(Math.toRadians(n)));
        vector.setZ(cos * Math.cos(Math.toRadians(n)));
        return vector;
    }
    
    private double lambda$handle$1(final Vector vector, final Vulcan_se vulcan_se) {
        return ((Location)vulcan_se.Vulcan_v(new Object[0])).toVector().setY(0.0).clone().subtract(vector).angle(this.Vulcan_k(new Object[] { this.Vulcan_B.Vulcan_j(new Object[0]).Vulcan_E(new Object[0]), this.Vulcan_B.Vulcan_j(new Object[0]).Vulcan_o(new Object[0]) }).setY(0.0));
    }
    
    private static boolean lambda$handle$0(final int n, final int n2, final Vulcan_se vulcan_se) {
        final long n3 = HitboxA.b ^ 0x6C81C1EDB8CAL;
        final String vulcan_g = HitboxB.Vulcan_g();
        int abs = 0;
        Label_0050: {
            int n4;
            try {
                n4 = (abs = Math.abs(n - (int)vulcan_se.Vulcan_d(new Object[0]) - n2));
                if (vulcan_g == null) {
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
        b = Vulcan_a.a(6431324067415630137L, 6845477181330213012L, MethodHandles.lookup().lookupClass()).a(123771078642372L);
        final long n = HitboxA.b ^ 0x7FE3C483C6EFL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[4];
        int n2 = 0;
        String s;
        int n3 = (s = "\u009f\u00c5\u00fc\"uaG^\u0010\u0000\u009b\u00c0\u0082\u0093\u00adGH\u000fG\u00e0\u0088\u009d#\u00d5I").length();
        int n4 = 8;
        int n5 = -1;
    Label_0142:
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
                                continue Label_0142;
                            }
                            n3 = (s = "¨\u0084\u00daj(¾rx\b\u00eb\u00f0\u00d5\u0003/\u001eYq").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0142;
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
