// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.step;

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
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Step", type = 'C', complexType = "Motion", description = "Reverse step.")
public class StepC extends AbstractCheck
{
    int Vulcan_z;
    private static boolean Vulcan_j;
    private static final long b;
    private static final String[] d;
    
    public StepC(final Vulcan_eR vulcan_eR) {
        final long n = StepC.b ^ 0x3AFA7C2E1DD0L;
        final boolean vulcan_C = Vulcan_C();
        super(vulcan_eR);
        final boolean b = vulcan_C;
        this.Vulcan_z = 0;
        if (!b) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          78848167488982
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73208193498323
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_d:()Z
        //    59: istore          15
        //    61: aload_2        
        //    62: lload           9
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
        //    80: iload           15
        //    82: ifne            110
        //    85: ifeq            6207
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iload           15
        //   112: lload_3        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: iflt            148
        //   118: ifne            146
        //   121: ifne            6207
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_n:([Ljava/lang/Object;)Z
        //   139: goto            146
        //   142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: iload           15
        //   148: lload_3        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            194
        //   154: ifne            192
        //   157: ifne            6207
        //   160: goto            167
        //   163: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tn:([Ljava/lang/Object;)I
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: iload           15
        //   194: lload_3        
        //   195: lconst_0       
        //   196: lcmp           
        //   197: ifle            205
        //   200: ifne            238
        //   203: bipush          30
        //   205: if_icmpge       220
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: return         
        //   216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: aload_0        
        //   221: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   224: iconst_0       
        //   225: anewarray       Ljava/lang/Object;
        //   228: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   231: iconst_0       
        //   232: anewarray       Ljava/lang/Object;
        //   235: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   238: istore          16
        //   240: aload_0        
        //   241: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   244: iconst_0       
        //   245: anewarray       Ljava/lang/Object;
        //   248: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   251: iconst_0       
        //   252: anewarray       Ljava/lang/Object;
        //   255: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   258: dstore          17
        //   260: aload_0        
        //   261: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   264: iload           15
        //   266: lload_3        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            276
        //   272: ifne            360
        //   275: iconst_0       
        //   276: anewarray       Ljava/lang/Object;
        //   279: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   282: iconst_0       
        //   283: anewarray       Ljava/lang/Object;
        //   286: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)D
        //   289: ldc2_w          1.25
        //   292: dcmpg          
        //   293: ifge            356
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: aload_0        
        //   304: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   307: iload           15
        //   309: lload_3        
        //   310: lconst_0       
        //   311: lcmp           
        //   312: iflt            361
        //   315: ifne            360
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: iconst_0       
        //   326: anewarray       Ljava/lang/Object;
        //   329: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   332: iconst_0       
        //   333: anewarray       Ljava/lang/Object;
        //   336: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)D
        //   339: dconst_0       
        //   340: dcmpl          
        //   341: ifle            356
        //   344: goto            351
        //   347: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   350: athrow         
        //   351: return         
        //   352: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: aload_0        
        //   357: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   360: iconst_0       
        //   361: anewarray       Ljava/lang/Object;
        //   364: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   367: invokeinterface org/bukkit/entity/Player.getFallDistance:()F
        //   372: fstore          19
        //   374: aload_0        
        //   375: bipush          35
        //   377: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   380: dup            
        //   381: iconst_0       
        //   382: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   385: aastore        
        //   386: dup            
        //   387: iconst_1       
        //   388: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   391: aastore        
        //   392: dup            
        //   393: iconst_2       
        //   394: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   397: aastore        
        //   398: dup            
        //   399: iconst_3       
        //   400: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   403: aastore        
        //   404: dup            
        //   405: iconst_4       
        //   406: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   409: aastore        
        //   410: dup            
        //   411: iconst_5       
        //   412: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   415: aastore        
        //   416: dup            
        //   417: bipush          6
        //   419: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   422: aastore        
        //   423: dup            
        //   424: bipush          7
        //   426: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   429: aastore        
        //   430: dup            
        //   431: bipush          8
        //   433: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   436: aastore        
        //   437: dup            
        //   438: bipush          9
        //   440: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   443: aastore        
        //   444: dup            
        //   445: bipush          10
        //   447: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   450: aastore        
        //   451: dup            
        //   452: bipush          11
        //   454: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   457: aastore        
        //   458: dup            
        //   459: bipush          12
        //   461: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   464: aastore        
        //   465: dup            
        //   466: bipush          13
        //   468: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   471: aastore        
        //   472: dup            
        //   473: bipush          14
        //   475: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   478: aastore        
        //   479: dup            
        //   480: bipush          15
        //   482: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   485: aastore        
        //   486: dup            
        //   487: bipush          16
        //   489: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   492: aastore        
        //   493: dup            
        //   494: bipush          17
        //   496: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   499: aastore        
        //   500: dup            
        //   501: bipush          18
        //   503: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   506: aastore        
        //   507: dup            
        //   508: bipush          19
        //   510: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   513: aastore        
        //   514: dup            
        //   515: bipush          20
        //   517: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   520: aastore        
        //   521: dup            
        //   522: bipush          21
        //   524: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   527: aastore        
        //   528: dup            
        //   529: bipush          22
        //   531: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   534: aastore        
        //   535: dup            
        //   536: bipush          23
        //   538: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   541: aastore        
        //   542: dup            
        //   543: bipush          24
        //   545: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   548: aastore        
        //   549: dup            
        //   550: bipush          25
        //   552: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   555: aastore        
        //   556: dup            
        //   557: bipush          26
        //   559: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   562: aastore        
        //   563: dup            
        //   564: bipush          27
        //   566: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRIPSTONE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   569: aastore        
        //   570: dup            
        //   571: bipush          28
        //   573: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   576: aastore        
        //   577: dup            
        //   578: bipush          29
        //   580: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   583: aastore        
        //   584: dup            
        //   585: bipush          30
        //   587: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   590: aastore        
        //   591: dup            
        //   592: bipush          31
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   597: aastore        
        //   598: dup            
        //   599: bipush          32
        //   601: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   604: aastore        
        //   605: dup            
        //   606: bipush          33
        //   608: getstatic       me/frep/vulcan/spigot/Vulcan_D.POWDER_SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   611: aastore        
        //   612: dup            
        //   613: bipush          34
        //   615: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   618: aastore        
        //   619: lload           11
        //   621: iconst_2       
        //   622: anewarray       Ljava/lang/Object;
        //   625: dup_x2         
        //   626: dup_x2         
        //   627: pop            
        //   628: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   631: iconst_1       
        //   632: swap           
        //   633: aastore        
        //   634: dup_x1         
        //   635: swap           
        //   636: iconst_0       
        //   637: swap           
        //   638: aastore        
        //   639: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_H:([Ljava/lang/Object;)Z
        //   642: iload           15
        //   644: ifne            799
        //   647: ifne            791
        //   650: goto            657
        //   653: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   656: athrow         
        //   657: aload_0        
        //   658: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   661: iconst_0       
        //   662: anewarray       Ljava/lang/Object;
        //   665: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   668: iconst_0       
        //   669: anewarray       Ljava/lang/Object;
        //   672: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)Z
        //   675: iload           15
        //   677: ifne            799
        //   680: goto            687
        //   683: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   686: athrow         
        //   687: lload_3        
        //   688: lconst_0       
        //   689: lcmp           
        //   690: ifle            792
        //   693: ifne            791
        //   696: goto            703
        //   699: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   702: athrow         
        //   703: aload_0        
        //   704: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   707: iconst_0       
        //   708: anewarray       Ljava/lang/Object;
        //   711: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   714: iconst_0       
        //   715: anewarray       Ljava/lang/Object;
        //   718: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yt:([Ljava/lang/Object;)Z
        //   721: iload           15
        //   723: ifne            799
        //   726: goto            733
        //   729: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   732: athrow         
        //   733: lload_3        
        //   734: lconst_0       
        //   735: lcmp           
        //   736: ifle            792
        //   739: ifne            791
        //   742: goto            749
        //   745: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   748: athrow         
        //   749: aload_0        
        //   750: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   753: iconst_0       
        //   754: anewarray       Ljava/lang/Object;
        //   757: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   760: iconst_0       
        //   761: anewarray       Ljava/lang/Object;
        //   764: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //   767: iload           15
        //   769: ifne            799
        //   772: goto            779
        //   775: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   778: athrow         
        //   779: bipush          20
        //   781: if_icmpge       802
        //   784: goto            791
        //   787: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   790: athrow         
        //   791: iconst_1       
        //   792: goto            799
        //   795: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   798: athrow         
        //   799: goto            803
        //   802: iconst_0       
        //   803: istore          20
        //   805: aload_0        
        //   806: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   809: iconst_0       
        //   810: anewarray       Ljava/lang/Object;
        //   813: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   816: lload           5
        //   818: iconst_1       
        //   819: anewarray       Ljava/lang/Object;
        //   822: dup_x2         
        //   823: dup_x2         
        //   824: pop            
        //   825: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   828: iconst_0       
        //   829: swap           
        //   830: aastore        
        //   831: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Z
        //   834: istore          21
        //   836: iload           15
        //   838: lload_3        
        //   839: lconst_0       
        //   840: lcmp           
        //   841: iflt            878
        //   844: ifne            876
        //   847: iload           21
        //   849: ifeq            887
        //   852: goto            859
        //   855: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   858: athrow         
        //   859: aload_0        
        //   860: dup            
        //   861: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_z:I
        //   864: iconst_1       
        //   865: iadd           
        //   866: putfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_z:I
        //   869: goto            876
        //   872: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   875: athrow         
        //   876: iload           15
        //   878: lload_3        
        //   879: lconst_0       
        //   880: lcmp           
        //   881: iflt            901
        //   884: ifeq            899
        //   887: aload_0        
        //   888: iconst_0       
        //   889: putfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_z:I
        //   892: goto            899
        //   895: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   898: athrow         
        //   899: iload           20
        //   901: iload           15
        //   903: lload_3        
        //   904: lconst_0       
        //   905: lcmp           
        //   906: iflt            926
        //   909: ifne            924
        //   912: ifne            6207
        //   915: goto            922
        //   918: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: iload           16
        //   924: iload           15
        //   926: lload_3        
        //   927: lconst_0       
        //   928: lcmp           
        //   929: iflt            1071
        //   932: ifne            1069
        //   935: tableswitch {
        //                0: 1056
        //                1: 1308
        //                2: 1498
        //                3: 1688
        //                4: 1891
        //                5: 2088
        //                6: 2285
        //                7: 2482
        //                8: 2679
        //                9: 2876
        //               10: 3073
        //               11: 3270
        //               12: 3467
        //               13: 3664
        //               14: 3861
        //               15: 4058
        //               16: 4255
        //               17: 4452
        //               18: 4649
        //               19: 4846
        //               20: 5043
        //               21: 5240
        //               22: 5437
        //               23: 5634
        //               24: 5831
        //               25: 6028
        //          default: 6207
        //        }
        //  1052: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1055: athrow         
        //  1056: dload           17
        //  1058: ldc2_w          -0.5
        //  1061: dcmpg          
        //  1062: goto            1069
        //  1065: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1068: athrow         
        //  1069: iload           15
        //  1071: lload_3        
        //  1072: lconst_0       
        //  1073: lcmp           
        //  1074: ifle            1120
        //  1077: ifne            1119
        //  1080: ifge            1282
        //  1083: goto            1090
        //  1086: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1089: athrow         
        //  1090: aload_0        
        //  1091: iload           15
        //  1093: lload_3        
        //  1094: lconst_0       
        //  1095: lcmp           
        //  1096: ifle            1291
        //  1099: ifne            1290
        //  1102: goto            1109
        //  1105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1108: athrow         
        //  1109: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_z:I
        //  1112: goto            1119
        //  1115: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1118: athrow         
        //  1119: iconst_5       
        //  1120: if_icmple       1282
        //  1123: aload_0        
        //  1124: lload_3        
        //  1125: lconst_0       
        //  1126: lcmp           
        //  1127: ifle            1183
        //  1130: iload           15
        //  1132: ifne            1183
        //  1135: goto            1142
        //  1138: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1141: athrow         
        //  1142: lload           13
        //  1144: iconst_1       
        //  1145: anewarray       Ljava/lang/Object;
        //  1148: dup_x2         
        //  1149: dup_x2         
        //  1150: pop            
        //  1151: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1154: iconst_0       
        //  1155: swap           
        //  1156: aastore        
        //  1157: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  1160: aload_0        
        //  1161: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  1164: dcmpl          
        //  1165: ifle            6207
        //  1168: goto            1175
        //  1171: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1174: athrow         
        //  1175: aload_0        
        //  1176: goto            1183
        //  1179: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1182: athrow         
        //  1183: lload_3        
        //  1184: lconst_0       
        //  1185: lcmp           
        //  1186: ifle            1283
        //  1189: new             Ljava/lang/StringBuilder;
        //  1192: dup            
        //  1193: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1196: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1199: iconst_5       
        //  1200: aaload         
        //  1201: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1204: iload           16
        //  1206: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1209: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1212: iconst_0       
        //  1213: aaload         
        //  1214: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1217: dload           17
        //  1219: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1222: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1225: iconst_3       
        //  1226: aaload         
        //  1227: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1230: fload           19
        //  1232: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  1235: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1238: bipush          6
        //  1240: aaload         
        //  1241: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1244: aload_0        
        //  1245: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_z:I
        //  1248: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1251: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1254: lload           7
        //  1256: iconst_2       
        //  1257: anewarray       Ljava/lang/Object;
        //  1260: dup_x2         
        //  1261: dup_x2         
        //  1262: pop            
        //  1263: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1266: iconst_1       
        //  1267: swap           
        //  1268: aastore        
        //  1269: dup_x1         
        //  1270: swap           
        //  1271: iconst_0       
        //  1272: swap           
        //  1273: aastore        
        //  1274: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  1277: iload           15
        //  1279: ifeq            6207
        //  1282: aload_0        
        //  1283: goto            1290
        //  1286: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1289: athrow         
        //  1290: iconst_0       
        //  1291: anewarray       Ljava/lang/Object;
        //  1294: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  1297: iload           15
        //  1299: lload_3        
        //  1300: lconst_0       
        //  1301: lcmp           
        //  1302: ifle            1314
        //  1305: ifeq            6207
        //  1308: dload           17
        //  1310: ldc2_w          -0.07850000262260437
        //  1313: dcmpg          
        //  1314: iload           15
        //  1316: ifne            1391
        //  1319: goto            1326
        //  1322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1325: athrow         
        //  1326: lload_3        
        //  1327: lconst_0       
        //  1328: lcmp           
        //  1329: ifle            1488
        //  1332: ifge            1478
        //  1335: goto            1342
        //  1338: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1341: athrow         
        //  1342: aload_0        
        //  1343: lload_3        
        //  1344: lconst_0       
        //  1345: lcmp           
        //  1346: ifle            1395
        //  1349: iload           15
        //  1351: ifne            1395
        //  1354: goto            1361
        //  1357: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1360: athrow         
        //  1361: lload           13
        //  1363: iconst_1       
        //  1364: anewarray       Ljava/lang/Object;
        //  1367: dup_x2         
        //  1368: dup_x2         
        //  1369: pop            
        //  1370: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1373: iconst_0       
        //  1374: swap           
        //  1375: aastore        
        //  1376: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  1379: aload_0        
        //  1380: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  1383: dcmpl          
        //  1384: goto            1391
        //  1387: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1390: athrow         
        //  1391: ifle            6207
        //  1394: aload_0        
        //  1395: new             Ljava/lang/StringBuilder;
        //  1398: dup            
        //  1399: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1402: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1405: iconst_2       
        //  1406: aaload         
        //  1407: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1410: iload           16
        //  1412: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1415: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1418: iconst_1       
        //  1419: aaload         
        //  1420: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1423: dload           17
        //  1425: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1428: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1431: iconst_4       
        //  1432: aaload         
        //  1433: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1436: fload           19
        //  1438: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  1441: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1444: lload           7
        //  1446: iconst_2       
        //  1447: anewarray       Ljava/lang/Object;
        //  1450: dup_x2         
        //  1451: dup_x2         
        //  1452: pop            
        //  1453: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1456: iconst_1       
        //  1457: swap           
        //  1458: aastore        
        //  1459: dup_x1         
        //  1460: swap           
        //  1461: iconst_0       
        //  1462: swap           
        //  1463: aastore        
        //  1464: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  1467: iload           15
        //  1469: lload_3        
        //  1470: lconst_0       
        //  1471: lcmp           
        //  1472: iflt            1488
        //  1475: ifeq            6207
        //  1478: aload_0        
        //  1479: iconst_0       
        //  1480: anewarray       Ljava/lang/Object;
        //  1483: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  1486: iload           15
        //  1488: ifeq            6207
        //  1491: goto            1498
        //  1494: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1497: athrow         
        //  1498: dload           17
        //  1500: ldc2_w          -0.15530000627040863
        //  1503: dcmpg          
        //  1504: iload           15
        //  1506: ifne            1581
        //  1509: goto            1516
        //  1512: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1515: athrow         
        //  1516: lload_3        
        //  1517: lconst_0       
        //  1518: lcmp           
        //  1519: iflt            1678
        //  1522: ifge            1668
        //  1525: goto            1532
        //  1528: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1531: athrow         
        //  1532: aload_0        
        //  1533: lload_3        
        //  1534: lconst_0       
        //  1535: lcmp           
        //  1536: iflt            1585
        //  1539: iload           15
        //  1541: ifne            1585
        //  1544: goto            1551
        //  1547: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1550: athrow         
        //  1551: lload           13
        //  1553: iconst_1       
        //  1554: anewarray       Ljava/lang/Object;
        //  1557: dup_x2         
        //  1558: dup_x2         
        //  1559: pop            
        //  1560: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1563: iconst_0       
        //  1564: swap           
        //  1565: aastore        
        //  1566: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  1569: aload_0        
        //  1570: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  1573: dcmpl          
        //  1574: goto            1581
        //  1577: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1580: athrow         
        //  1581: ifle            6207
        //  1584: aload_0        
        //  1585: new             Ljava/lang/StringBuilder;
        //  1588: dup            
        //  1589: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1592: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1595: iconst_2       
        //  1596: aaload         
        //  1597: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1600: iload           16
        //  1602: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1605: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1608: iconst_1       
        //  1609: aaload         
        //  1610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1613: dload           17
        //  1615: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1618: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1621: iconst_4       
        //  1622: aaload         
        //  1623: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1626: fload           19
        //  1628: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  1631: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1634: lload           7
        //  1636: iconst_2       
        //  1637: anewarray       Ljava/lang/Object;
        //  1640: dup_x2         
        //  1641: dup_x2         
        //  1642: pop            
        //  1643: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1646: iconst_1       
        //  1647: swap           
        //  1648: aastore        
        //  1649: dup_x1         
        //  1650: swap           
        //  1651: iconst_0       
        //  1652: swap           
        //  1653: aastore        
        //  1654: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  1657: iload           15
        //  1659: lload_3        
        //  1660: lconst_0       
        //  1661: lcmp           
        //  1662: iflt            1678
        //  1665: ifeq            6207
        //  1668: aload_0        
        //  1669: iconst_0       
        //  1670: anewarray       Ljava/lang/Object;
        //  1673: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  1676: iload           15
        //  1678: ifeq            6207
        //  1681: goto            1688
        //  1684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1687: athrow         
        //  1688: dload           17
        //  1690: ldc2_w          -0.2305999994277954
        //  1693: dcmpg          
        //  1694: iload           15
        //  1696: lload_3        
        //  1697: lconst_0       
        //  1698: lcmp           
        //  1699: iflt            1761
        //  1702: ifne            1759
        //  1705: goto            1712
        //  1708: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1711: athrow         
        //  1712: lload_3        
        //  1713: lconst_0       
        //  1714: lcmp           
        //  1715: iflt            1881
        //  1718: ifge            1871
        //  1721: goto            1728
        //  1724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1727: athrow         
        //  1728: aload_0        
        //  1729: lload           13
        //  1731: iconst_1       
        //  1732: anewarray       Ljava/lang/Object;
        //  1735: dup_x2         
        //  1736: dup_x2         
        //  1737: pop            
        //  1738: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1741: iconst_0       
        //  1742: swap           
        //  1743: aastore        
        //  1744: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  1747: aload_0        
        //  1748: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  1751: dcmpl          
        //  1752: goto            1759
        //  1755: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1758: athrow         
        //  1759: iload           15
        //  1761: lload_3        
        //  1762: lconst_0       
        //  1763: lcmp           
        //  1764: ifle            1906
        //  1767: ifne            1904
        //  1770: ifle            1891
        //  1773: goto            1780
        //  1776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1779: athrow         
        //  1780: aload_0        
        //  1781: new             Ljava/lang/StringBuilder;
        //  1784: dup            
        //  1785: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1788: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1791: iconst_2       
        //  1792: aaload         
        //  1793: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1796: iload           16
        //  1798: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1801: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1804: iconst_1       
        //  1805: aaload         
        //  1806: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1809: dload           17
        //  1811: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1814: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1817: iconst_4       
        //  1818: aaload         
        //  1819: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1822: fload           19
        //  1824: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  1827: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1830: lload           7
        //  1832: iconst_2       
        //  1833: anewarray       Ljava/lang/Object;
        //  1836: dup_x2         
        //  1837: dup_x2         
        //  1838: pop            
        //  1839: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1842: iconst_1       
        //  1843: swap           
        //  1844: aastore        
        //  1845: dup_x1         
        //  1846: swap           
        //  1847: iconst_0       
        //  1848: swap           
        //  1849: aastore        
        //  1850: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  1853: iload           15
        //  1855: lload_3        
        //  1856: lconst_0       
        //  1857: lcmp           
        //  1858: iflt            1897
        //  1861: ifeq            1891
        //  1864: goto            1871
        //  1867: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1870: athrow         
        //  1871: aload_0        
        //  1872: iconst_0       
        //  1873: anewarray       Ljava/lang/Object;
        //  1876: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  1879: iload           15
        //  1881: ifeq            6207
        //  1884: goto            1891
        //  1887: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1890: athrow         
        //  1891: dload           17
        //  1893: ldc2_w          -0.3043999969959259
        //  1896: dcmpg          
        //  1897: goto            1904
        //  1900: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1903: athrow         
        //  1904: iload           15
        //  1906: lload_3        
        //  1907: lconst_0       
        //  1908: lcmp           
        //  1909: ifle            1958
        //  1912: ifne            1956
        //  1915: ifge            2068
        //  1918: goto            1925
        //  1921: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1924: athrow         
        //  1925: aload_0        
        //  1926: lload           13
        //  1928: iconst_1       
        //  1929: anewarray       Ljava/lang/Object;
        //  1932: dup_x2         
        //  1933: dup_x2         
        //  1934: pop            
        //  1935: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1938: iconst_0       
        //  1939: swap           
        //  1940: aastore        
        //  1941: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  1944: aload_0        
        //  1945: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  1948: dcmpl          
        //  1949: goto            1956
        //  1952: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1955: athrow         
        //  1956: iload           15
        //  1958: lload_3        
        //  1959: lconst_0       
        //  1960: lcmp           
        //  1961: ifle            2103
        //  1964: ifne            2101
        //  1967: ifle            2088
        //  1970: goto            1977
        //  1973: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1976: athrow         
        //  1977: aload_0        
        //  1978: new             Ljava/lang/StringBuilder;
        //  1981: dup            
        //  1982: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1985: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  1988: iconst_2       
        //  1989: aaload         
        //  1990: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1993: iload           16
        //  1995: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1998: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2001: iconst_1       
        //  2002: aaload         
        //  2003: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2006: dload           17
        //  2008: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2011: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2014: iconst_4       
        //  2015: aaload         
        //  2016: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2019: fload           19
        //  2021: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  2024: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2027: lload           7
        //  2029: iconst_2       
        //  2030: anewarray       Ljava/lang/Object;
        //  2033: dup_x2         
        //  2034: dup_x2         
        //  2035: pop            
        //  2036: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2039: iconst_1       
        //  2040: swap           
        //  2041: aastore        
        //  2042: dup_x1         
        //  2043: swap           
        //  2044: iconst_0       
        //  2045: swap           
        //  2046: aastore        
        //  2047: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  2050: iload           15
        //  2052: lload_3        
        //  2053: lconst_0       
        //  2054: lcmp           
        //  2055: iflt            2094
        //  2058: ifeq            2088
        //  2061: goto            2068
        //  2064: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2067: athrow         
        //  2068: aload_0        
        //  2069: iconst_0       
        //  2070: anewarray       Ljava/lang/Object;
        //  2073: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  2076: iload           15
        //  2078: ifeq            6207
        //  2081: goto            2088
        //  2084: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2087: athrow         
        //  2088: dload           17
        //  2090: ldc2_w          -0.376800000667572
        //  2093: dcmpg          
        //  2094: goto            2101
        //  2097: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2100: athrow         
        //  2101: iload           15
        //  2103: lload_3        
        //  2104: lconst_0       
        //  2105: lcmp           
        //  2106: ifle            2155
        //  2109: ifne            2153
        //  2112: ifge            2265
        //  2115: goto            2122
        //  2118: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2121: athrow         
        //  2122: aload_0        
        //  2123: lload           13
        //  2125: iconst_1       
        //  2126: anewarray       Ljava/lang/Object;
        //  2129: dup_x2         
        //  2130: dup_x2         
        //  2131: pop            
        //  2132: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2135: iconst_0       
        //  2136: swap           
        //  2137: aastore        
        //  2138: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  2141: aload_0        
        //  2142: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  2145: dcmpl          
        //  2146: goto            2153
        //  2149: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2152: athrow         
        //  2153: iload           15
        //  2155: lload_3        
        //  2156: lconst_0       
        //  2157: lcmp           
        //  2158: ifle            2300
        //  2161: ifne            2298
        //  2164: ifle            2285
        //  2167: goto            2174
        //  2170: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2173: athrow         
        //  2174: aload_0        
        //  2175: new             Ljava/lang/StringBuilder;
        //  2178: dup            
        //  2179: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2182: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2185: iconst_2       
        //  2186: aaload         
        //  2187: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2190: iload           16
        //  2192: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2195: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2198: iconst_1       
        //  2199: aaload         
        //  2200: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2203: dload           17
        //  2205: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2208: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2211: iconst_4       
        //  2212: aaload         
        //  2213: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2216: fload           19
        //  2218: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  2221: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2224: lload           7
        //  2226: iconst_2       
        //  2227: anewarray       Ljava/lang/Object;
        //  2230: dup_x2         
        //  2231: dup_x2         
        //  2232: pop            
        //  2233: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2236: iconst_1       
        //  2237: swap           
        //  2238: aastore        
        //  2239: dup_x1         
        //  2240: swap           
        //  2241: iconst_0       
        //  2242: swap           
        //  2243: aastore        
        //  2244: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  2247: iload           15
        //  2249: lload_3        
        //  2250: lconst_0       
        //  2251: lcmp           
        //  2252: iflt            2291
        //  2255: ifeq            2285
        //  2258: goto            2265
        //  2261: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2264: athrow         
        //  2265: aload_0        
        //  2266: iconst_0       
        //  2267: anewarray       Ljava/lang/Object;
        //  2270: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  2273: iload           15
        //  2275: ifeq            6207
        //  2278: goto            2285
        //  2281: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2284: athrow         
        //  2285: dload           17
        //  2287: ldc2_w          -0.44749999046325684
        //  2290: dcmpg          
        //  2291: goto            2298
        //  2294: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2297: athrow         
        //  2298: iload           15
        //  2300: lload_3        
        //  2301: lconst_0       
        //  2302: lcmp           
        //  2303: iflt            2352
        //  2306: ifne            2350
        //  2309: ifge            2462
        //  2312: goto            2319
        //  2315: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2318: athrow         
        //  2319: aload_0        
        //  2320: lload           13
        //  2322: iconst_1       
        //  2323: anewarray       Ljava/lang/Object;
        //  2326: dup_x2         
        //  2327: dup_x2         
        //  2328: pop            
        //  2329: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2332: iconst_0       
        //  2333: swap           
        //  2334: aastore        
        //  2335: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  2338: aload_0        
        //  2339: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  2342: dcmpl          
        //  2343: goto            2350
        //  2346: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2349: athrow         
        //  2350: iload           15
        //  2352: lload_3        
        //  2353: lconst_0       
        //  2354: lcmp           
        //  2355: ifle            2497
        //  2358: ifne            2495
        //  2361: ifle            2482
        //  2364: goto            2371
        //  2367: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2370: athrow         
        //  2371: aload_0        
        //  2372: new             Ljava/lang/StringBuilder;
        //  2375: dup            
        //  2376: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2379: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2382: iconst_2       
        //  2383: aaload         
        //  2384: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2387: iload           16
        //  2389: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2392: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2395: iconst_1       
        //  2396: aaload         
        //  2397: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2400: dload           17
        //  2402: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2405: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2408: iconst_4       
        //  2409: aaload         
        //  2410: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2413: fload           19
        //  2415: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  2418: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2421: lload           7
        //  2423: iconst_2       
        //  2424: anewarray       Ljava/lang/Object;
        //  2427: dup_x2         
        //  2428: dup_x2         
        //  2429: pop            
        //  2430: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2433: iconst_1       
        //  2434: swap           
        //  2435: aastore        
        //  2436: dup_x1         
        //  2437: swap           
        //  2438: iconst_0       
        //  2439: swap           
        //  2440: aastore        
        //  2441: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  2444: iload           15
        //  2446: lload_3        
        //  2447: lconst_0       
        //  2448: lcmp           
        //  2449: iflt            2488
        //  2452: ifeq            2482
        //  2455: goto            2462
        //  2458: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2461: athrow         
        //  2462: aload_0        
        //  2463: iconst_0       
        //  2464: anewarray       Ljava/lang/Object;
        //  2467: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  2470: iload           15
        //  2472: ifeq            6207
        //  2475: goto            2482
        //  2478: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2481: athrow         
        //  2482: dload           17
        //  2484: ldc2_w          -0.5170999765396118
        //  2487: dcmpg          
        //  2488: goto            2495
        //  2491: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2494: athrow         
        //  2495: iload           15
        //  2497: lload_3        
        //  2498: lconst_0       
        //  2499: lcmp           
        //  2500: ifle            2549
        //  2503: ifne            2547
        //  2506: ifge            2659
        //  2509: goto            2516
        //  2512: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2515: athrow         
        //  2516: aload_0        
        //  2517: lload           13
        //  2519: iconst_1       
        //  2520: anewarray       Ljava/lang/Object;
        //  2523: dup_x2         
        //  2524: dup_x2         
        //  2525: pop            
        //  2526: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2529: iconst_0       
        //  2530: swap           
        //  2531: aastore        
        //  2532: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  2535: aload_0        
        //  2536: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  2539: dcmpl          
        //  2540: goto            2547
        //  2543: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2546: athrow         
        //  2547: iload           15
        //  2549: lload_3        
        //  2550: lconst_0       
        //  2551: lcmp           
        //  2552: iflt            2694
        //  2555: ifne            2692
        //  2558: ifle            2679
        //  2561: goto            2568
        //  2564: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2567: athrow         
        //  2568: aload_0        
        //  2569: new             Ljava/lang/StringBuilder;
        //  2572: dup            
        //  2573: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2576: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2579: iconst_2       
        //  2580: aaload         
        //  2581: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2584: iload           16
        //  2586: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2589: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2592: iconst_1       
        //  2593: aaload         
        //  2594: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2597: dload           17
        //  2599: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2602: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2605: iconst_4       
        //  2606: aaload         
        //  2607: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2610: fload           19
        //  2612: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  2615: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2618: lload           7
        //  2620: iconst_2       
        //  2621: anewarray       Ljava/lang/Object;
        //  2624: dup_x2         
        //  2625: dup_x2         
        //  2626: pop            
        //  2627: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2630: iconst_1       
        //  2631: swap           
        //  2632: aastore        
        //  2633: dup_x1         
        //  2634: swap           
        //  2635: iconst_0       
        //  2636: swap           
        //  2637: aastore        
        //  2638: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  2641: iload           15
        //  2643: lload_3        
        //  2644: lconst_0       
        //  2645: lcmp           
        //  2646: iflt            2685
        //  2649: ifeq            2679
        //  2652: goto            2659
        //  2655: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2658: athrow         
        //  2659: aload_0        
        //  2660: iconst_0       
        //  2661: anewarray       Ljava/lang/Object;
        //  2664: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  2667: iload           15
        //  2669: ifeq            6207
        //  2672: goto            2679
        //  2675: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2678: athrow         
        //  2679: dload           17
        //  2681: ldc2_w          -0.5860000252723694
        //  2684: dcmpg          
        //  2685: goto            2692
        //  2688: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2691: athrow         
        //  2692: iload           15
        //  2694: lload_3        
        //  2695: lconst_0       
        //  2696: lcmp           
        //  2697: ifle            2746
        //  2700: ifne            2744
        //  2703: ifge            2856
        //  2706: goto            2713
        //  2709: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2712: athrow         
        //  2713: aload_0        
        //  2714: lload           13
        //  2716: iconst_1       
        //  2717: anewarray       Ljava/lang/Object;
        //  2720: dup_x2         
        //  2721: dup_x2         
        //  2722: pop            
        //  2723: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2726: iconst_0       
        //  2727: swap           
        //  2728: aastore        
        //  2729: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  2732: aload_0        
        //  2733: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  2736: dcmpl          
        //  2737: goto            2744
        //  2740: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2743: athrow         
        //  2744: iload           15
        //  2746: lload_3        
        //  2747: lconst_0       
        //  2748: lcmp           
        //  2749: iflt            2891
        //  2752: ifne            2889
        //  2755: ifle            2876
        //  2758: goto            2765
        //  2761: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2764: athrow         
        //  2765: aload_0        
        //  2766: new             Ljava/lang/StringBuilder;
        //  2769: dup            
        //  2770: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2773: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2776: iconst_2       
        //  2777: aaload         
        //  2778: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2781: iload           16
        //  2783: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2786: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2789: iconst_1       
        //  2790: aaload         
        //  2791: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2794: dload           17
        //  2796: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2799: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2802: iconst_4       
        //  2803: aaload         
        //  2804: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2807: fload           19
        //  2809: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  2812: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2815: lload           7
        //  2817: iconst_2       
        //  2818: anewarray       Ljava/lang/Object;
        //  2821: dup_x2         
        //  2822: dup_x2         
        //  2823: pop            
        //  2824: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2827: iconst_1       
        //  2828: swap           
        //  2829: aastore        
        //  2830: dup_x1         
        //  2831: swap           
        //  2832: iconst_0       
        //  2833: swap           
        //  2834: aastore        
        //  2835: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  2838: iload           15
        //  2840: lload_3        
        //  2841: lconst_0       
        //  2842: lcmp           
        //  2843: iflt            2882
        //  2846: ifeq            2876
        //  2849: goto            2856
        //  2852: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2855: athrow         
        //  2856: aload_0        
        //  2857: iconst_0       
        //  2858: anewarray       Ljava/lang/Object;
        //  2861: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  2864: iload           15
        //  2866: ifeq            6207
        //  2869: goto            2876
        //  2872: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2875: athrow         
        //  2876: dload           17
        //  2878: ldc2_w          -0.6520000100135803
        //  2881: dcmpg          
        //  2882: goto            2889
        //  2885: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2888: athrow         
        //  2889: iload           15
        //  2891: lload_3        
        //  2892: lconst_0       
        //  2893: lcmp           
        //  2894: ifle            2943
        //  2897: ifne            2941
        //  2900: ifge            3053
        //  2903: goto            2910
        //  2906: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2909: athrow         
        //  2910: aload_0        
        //  2911: lload           13
        //  2913: iconst_1       
        //  2914: anewarray       Ljava/lang/Object;
        //  2917: dup_x2         
        //  2918: dup_x2         
        //  2919: pop            
        //  2920: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2923: iconst_0       
        //  2924: swap           
        //  2925: aastore        
        //  2926: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  2929: aload_0        
        //  2930: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  2933: dcmpl          
        //  2934: goto            2941
        //  2937: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2940: athrow         
        //  2941: iload           15
        //  2943: lload_3        
        //  2944: lconst_0       
        //  2945: lcmp           
        //  2946: ifle            3088
        //  2949: ifne            3086
        //  2952: ifle            3073
        //  2955: goto            2962
        //  2958: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2961: athrow         
        //  2962: aload_0        
        //  2963: new             Ljava/lang/StringBuilder;
        //  2966: dup            
        //  2967: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2970: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2973: iconst_2       
        //  2974: aaload         
        //  2975: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2978: iload           16
        //  2980: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2983: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2986: iconst_1       
        //  2987: aaload         
        //  2988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2991: dload           17
        //  2993: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2996: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  2999: iconst_4       
        //  3000: aaload         
        //  3001: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3004: fload           19
        //  3006: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  3009: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3012: lload           7
        //  3014: iconst_2       
        //  3015: anewarray       Ljava/lang/Object;
        //  3018: dup_x2         
        //  3019: dup_x2         
        //  3020: pop            
        //  3021: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3024: iconst_1       
        //  3025: swap           
        //  3026: aastore        
        //  3027: dup_x1         
        //  3028: swap           
        //  3029: iconst_0       
        //  3030: swap           
        //  3031: aastore        
        //  3032: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  3035: iload           15
        //  3037: lload_3        
        //  3038: lconst_0       
        //  3039: lcmp           
        //  3040: iflt            3079
        //  3043: ifeq            3073
        //  3046: goto            3053
        //  3049: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3052: athrow         
        //  3053: aload_0        
        //  3054: iconst_0       
        //  3055: anewarray       Ljava/lang/Object;
        //  3058: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  3061: iload           15
        //  3063: ifeq            6207
        //  3066: goto            3073
        //  3069: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3072: athrow         
        //  3073: dload           17
        //  3075: ldc2_w          -0.7171000242233276
        //  3078: dcmpg          
        //  3079: goto            3086
        //  3082: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3085: athrow         
        //  3086: iload           15
        //  3088: lload_3        
        //  3089: lconst_0       
        //  3090: lcmp           
        //  3091: ifle            3140
        //  3094: ifne            3138
        //  3097: ifge            3250
        //  3100: goto            3107
        //  3103: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3106: athrow         
        //  3107: aload_0        
        //  3108: lload           13
        //  3110: iconst_1       
        //  3111: anewarray       Ljava/lang/Object;
        //  3114: dup_x2         
        //  3115: dup_x2         
        //  3116: pop            
        //  3117: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3120: iconst_0       
        //  3121: swap           
        //  3122: aastore        
        //  3123: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  3126: aload_0        
        //  3127: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  3130: dcmpl          
        //  3131: goto            3138
        //  3134: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3137: athrow         
        //  3138: iload           15
        //  3140: lload_3        
        //  3141: lconst_0       
        //  3142: lcmp           
        //  3143: ifle            3285
        //  3146: ifne            3283
        //  3149: ifle            3270
        //  3152: goto            3159
        //  3155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3158: athrow         
        //  3159: aload_0        
        //  3160: new             Ljava/lang/StringBuilder;
        //  3163: dup            
        //  3164: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3167: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3170: iconst_2       
        //  3171: aaload         
        //  3172: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3175: iload           16
        //  3177: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3180: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3183: iconst_1       
        //  3184: aaload         
        //  3185: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3188: dload           17
        //  3190: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3193: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3196: iconst_4       
        //  3197: aaload         
        //  3198: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3201: fload           19
        //  3203: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  3206: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3209: lload           7
        //  3211: iconst_2       
        //  3212: anewarray       Ljava/lang/Object;
        //  3215: dup_x2         
        //  3216: dup_x2         
        //  3217: pop            
        //  3218: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3221: iconst_1       
        //  3222: swap           
        //  3223: aastore        
        //  3224: dup_x1         
        //  3225: swap           
        //  3226: iconst_0       
        //  3227: swap           
        //  3228: aastore        
        //  3229: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  3232: iload           15
        //  3234: lload_3        
        //  3235: lconst_0       
        //  3236: lcmp           
        //  3237: ifle            3276
        //  3240: ifeq            3270
        //  3243: goto            3250
        //  3246: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3249: athrow         
        //  3250: aload_0        
        //  3251: iconst_0       
        //  3252: anewarray       Ljava/lang/Object;
        //  3255: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  3258: iload           15
        //  3260: ifeq            6207
        //  3263: goto            3270
        //  3266: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3269: athrow         
        //  3270: dload           17
        //  3272: ldc2_w          -0.7811999917030334
        //  3275: dcmpg          
        //  3276: goto            3283
        //  3279: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3282: athrow         
        //  3283: iload           15
        //  3285: lload_3        
        //  3286: lconst_0       
        //  3287: lcmp           
        //  3288: ifle            3337
        //  3291: ifne            3335
        //  3294: ifge            3447
        //  3297: goto            3304
        //  3300: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3303: athrow         
        //  3304: aload_0        
        //  3305: lload           13
        //  3307: iconst_1       
        //  3308: anewarray       Ljava/lang/Object;
        //  3311: dup_x2         
        //  3312: dup_x2         
        //  3313: pop            
        //  3314: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3317: iconst_0       
        //  3318: swap           
        //  3319: aastore        
        //  3320: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  3323: aload_0        
        //  3324: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  3327: dcmpl          
        //  3328: goto            3335
        //  3331: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3334: athrow         
        //  3335: iload           15
        //  3337: lload_3        
        //  3338: lconst_0       
        //  3339: lcmp           
        //  3340: iflt            3482
        //  3343: ifne            3480
        //  3346: ifle            3467
        //  3349: goto            3356
        //  3352: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3355: athrow         
        //  3356: aload_0        
        //  3357: new             Ljava/lang/StringBuilder;
        //  3360: dup            
        //  3361: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3364: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3367: iconst_2       
        //  3368: aaload         
        //  3369: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3372: iload           16
        //  3374: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3377: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3380: iconst_1       
        //  3381: aaload         
        //  3382: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3385: dload           17
        //  3387: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3390: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3393: iconst_4       
        //  3394: aaload         
        //  3395: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3398: fload           19
        //  3400: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  3403: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3406: lload           7
        //  3408: iconst_2       
        //  3409: anewarray       Ljava/lang/Object;
        //  3412: dup_x2         
        //  3413: dup_x2         
        //  3414: pop            
        //  3415: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3418: iconst_1       
        //  3419: swap           
        //  3420: aastore        
        //  3421: dup_x1         
        //  3422: swap           
        //  3423: iconst_0       
        //  3424: swap           
        //  3425: aastore        
        //  3426: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  3429: iload           15
        //  3431: lload_3        
        //  3432: lconst_0       
        //  3433: lcmp           
        //  3434: iflt            3473
        //  3437: ifeq            3467
        //  3440: goto            3447
        //  3443: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3446: athrow         
        //  3447: aload_0        
        //  3448: iconst_0       
        //  3449: anewarray       Ljava/lang/Object;
        //  3452: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  3455: iload           15
        //  3457: ifeq            6207
        //  3460: goto            3467
        //  3463: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3466: athrow         
        //  3467: dload           17
        //  3469: ldc2_w          -0.843999981880188
        //  3472: dcmpg          
        //  3473: goto            3480
        //  3476: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3479: athrow         
        //  3480: iload           15
        //  3482: lload_3        
        //  3483: lconst_0       
        //  3484: lcmp           
        //  3485: ifle            3534
        //  3488: ifne            3532
        //  3491: ifge            3644
        //  3494: goto            3501
        //  3497: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3500: athrow         
        //  3501: aload_0        
        //  3502: lload           13
        //  3504: iconst_1       
        //  3505: anewarray       Ljava/lang/Object;
        //  3508: dup_x2         
        //  3509: dup_x2         
        //  3510: pop            
        //  3511: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3514: iconst_0       
        //  3515: swap           
        //  3516: aastore        
        //  3517: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  3520: aload_0        
        //  3521: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  3524: dcmpl          
        //  3525: goto            3532
        //  3528: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3531: athrow         
        //  3532: iload           15
        //  3534: lload_3        
        //  3535: lconst_0       
        //  3536: lcmp           
        //  3537: ifle            3679
        //  3540: ifne            3677
        //  3543: ifle            3664
        //  3546: goto            3553
        //  3549: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3552: athrow         
        //  3553: aload_0        
        //  3554: new             Ljava/lang/StringBuilder;
        //  3557: dup            
        //  3558: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3561: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3564: iconst_2       
        //  3565: aaload         
        //  3566: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3569: iload           16
        //  3571: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3574: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3577: iconst_1       
        //  3578: aaload         
        //  3579: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3582: dload           17
        //  3584: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3587: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3590: iconst_4       
        //  3591: aaload         
        //  3592: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3595: fload           19
        //  3597: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  3600: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3603: lload           7
        //  3605: iconst_2       
        //  3606: anewarray       Ljava/lang/Object;
        //  3609: dup_x2         
        //  3610: dup_x2         
        //  3611: pop            
        //  3612: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3615: iconst_1       
        //  3616: swap           
        //  3617: aastore        
        //  3618: dup_x1         
        //  3619: swap           
        //  3620: iconst_0       
        //  3621: swap           
        //  3622: aastore        
        //  3623: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  3626: iload           15
        //  3628: lload_3        
        //  3629: lconst_0       
        //  3630: lcmp           
        //  3631: ifle            3670
        //  3634: ifeq            3664
        //  3637: goto            3644
        //  3640: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3643: athrow         
        //  3644: aload_0        
        //  3645: iconst_0       
        //  3646: anewarray       Ljava/lang/Object;
        //  3649: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  3652: iload           15
        //  3654: ifeq            6207
        //  3657: goto            3664
        //  3660: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3663: athrow         
        //  3664: dload           17
        //  3666: ldc2_w          -0.9054999947547913
        //  3669: dcmpg          
        //  3670: goto            3677
        //  3673: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3676: athrow         
        //  3677: iload           15
        //  3679: lload_3        
        //  3680: lconst_0       
        //  3681: lcmp           
        //  3682: ifle            3731
        //  3685: ifne            3729
        //  3688: ifge            3841
        //  3691: goto            3698
        //  3694: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3697: athrow         
        //  3698: aload_0        
        //  3699: lload           13
        //  3701: iconst_1       
        //  3702: anewarray       Ljava/lang/Object;
        //  3705: dup_x2         
        //  3706: dup_x2         
        //  3707: pop            
        //  3708: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3711: iconst_0       
        //  3712: swap           
        //  3713: aastore        
        //  3714: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  3717: aload_0        
        //  3718: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  3721: dcmpl          
        //  3722: goto            3729
        //  3725: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3728: athrow         
        //  3729: iload           15
        //  3731: lload_3        
        //  3732: lconst_0       
        //  3733: lcmp           
        //  3734: ifle            3876
        //  3737: ifne            3874
        //  3740: ifle            3861
        //  3743: goto            3750
        //  3746: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3749: athrow         
        //  3750: aload_0        
        //  3751: new             Ljava/lang/StringBuilder;
        //  3754: dup            
        //  3755: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3758: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3761: iconst_2       
        //  3762: aaload         
        //  3763: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3766: iload           16
        //  3768: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3771: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3774: iconst_1       
        //  3775: aaload         
        //  3776: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3779: dload           17
        //  3781: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3784: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3787: iconst_4       
        //  3788: aaload         
        //  3789: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3792: fload           19
        //  3794: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  3797: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3800: lload           7
        //  3802: iconst_2       
        //  3803: anewarray       Ljava/lang/Object;
        //  3806: dup_x2         
        //  3807: dup_x2         
        //  3808: pop            
        //  3809: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3812: iconst_1       
        //  3813: swap           
        //  3814: aastore        
        //  3815: dup_x1         
        //  3816: swap           
        //  3817: iconst_0       
        //  3818: swap           
        //  3819: aastore        
        //  3820: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  3823: iload           15
        //  3825: lload_3        
        //  3826: lconst_0       
        //  3827: lcmp           
        //  3828: iflt            3867
        //  3831: ifeq            3861
        //  3834: goto            3841
        //  3837: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3840: athrow         
        //  3841: aload_0        
        //  3842: iconst_0       
        //  3843: anewarray       Ljava/lang/Object;
        //  3846: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  3849: iload           15
        //  3851: ifeq            6207
        //  3854: goto            3861
        //  3857: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3860: athrow         
        //  3861: dload           17
        //  3863: ldc2_w          -0.9657999873161316
        //  3866: dcmpg          
        //  3867: goto            3874
        //  3870: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3873: athrow         
        //  3874: iload           15
        //  3876: lload_3        
        //  3877: lconst_0       
        //  3878: lcmp           
        //  3879: iflt            3928
        //  3882: ifne            3926
        //  3885: ifge            4038
        //  3888: goto            3895
        //  3891: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3894: athrow         
        //  3895: aload_0        
        //  3896: lload           13
        //  3898: iconst_1       
        //  3899: anewarray       Ljava/lang/Object;
        //  3902: dup_x2         
        //  3903: dup_x2         
        //  3904: pop            
        //  3905: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3908: iconst_0       
        //  3909: swap           
        //  3910: aastore        
        //  3911: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  3914: aload_0        
        //  3915: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  3918: dcmpl          
        //  3919: goto            3926
        //  3922: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3925: athrow         
        //  3926: iload           15
        //  3928: lload_3        
        //  3929: lconst_0       
        //  3930: lcmp           
        //  3931: ifle            4073
        //  3934: ifne            4071
        //  3937: ifle            4058
        //  3940: goto            3947
        //  3943: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3946: athrow         
        //  3947: aload_0        
        //  3948: new             Ljava/lang/StringBuilder;
        //  3951: dup            
        //  3952: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3955: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3958: iconst_2       
        //  3959: aaload         
        //  3960: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3963: iload           16
        //  3965: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3968: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3971: iconst_1       
        //  3972: aaload         
        //  3973: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3976: dload           17
        //  3978: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3981: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  3984: iconst_4       
        //  3985: aaload         
        //  3986: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3989: fload           19
        //  3991: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  3994: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3997: lload           7
        //  3999: iconst_2       
        //  4000: anewarray       Ljava/lang/Object;
        //  4003: dup_x2         
        //  4004: dup_x2         
        //  4005: pop            
        //  4006: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4009: iconst_1       
        //  4010: swap           
        //  4011: aastore        
        //  4012: dup_x1         
        //  4013: swap           
        //  4014: iconst_0       
        //  4015: swap           
        //  4016: aastore        
        //  4017: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  4020: iload           15
        //  4022: lload_3        
        //  4023: lconst_0       
        //  4024: lcmp           
        //  4025: ifle            4064
        //  4028: ifeq            4058
        //  4031: goto            4038
        //  4034: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4037: athrow         
        //  4038: aload_0        
        //  4039: iconst_0       
        //  4040: anewarray       Ljava/lang/Object;
        //  4043: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  4046: iload           15
        //  4048: ifeq            6207
        //  4051: goto            4058
        //  4054: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4057: athrow         
        //  4058: dload           17
        //  4060: ldc2_w          -1.024899959564209
        //  4063: dcmpg          
        //  4064: goto            4071
        //  4067: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4070: athrow         
        //  4071: iload           15
        //  4073: lload_3        
        //  4074: lconst_0       
        //  4075: lcmp           
        //  4076: ifle            4125
        //  4079: ifne            4123
        //  4082: ifge            4235
        //  4085: goto            4092
        //  4088: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4091: athrow         
        //  4092: aload_0        
        //  4093: lload           13
        //  4095: iconst_1       
        //  4096: anewarray       Ljava/lang/Object;
        //  4099: dup_x2         
        //  4100: dup_x2         
        //  4101: pop            
        //  4102: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4105: iconst_0       
        //  4106: swap           
        //  4107: aastore        
        //  4108: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  4111: aload_0        
        //  4112: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  4115: dcmpl          
        //  4116: goto            4123
        //  4119: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4122: athrow         
        //  4123: iload           15
        //  4125: lload_3        
        //  4126: lconst_0       
        //  4127: lcmp           
        //  4128: iflt            4270
        //  4131: ifne            4268
        //  4134: ifle            4255
        //  4137: goto            4144
        //  4140: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4143: athrow         
        //  4144: aload_0        
        //  4145: new             Ljava/lang/StringBuilder;
        //  4148: dup            
        //  4149: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4152: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4155: iconst_2       
        //  4156: aaload         
        //  4157: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4160: iload           16
        //  4162: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  4165: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4168: iconst_1       
        //  4169: aaload         
        //  4170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4173: dload           17
        //  4175: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4178: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4181: iconst_4       
        //  4182: aaload         
        //  4183: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4186: fload           19
        //  4188: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  4191: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4194: lload           7
        //  4196: iconst_2       
        //  4197: anewarray       Ljava/lang/Object;
        //  4200: dup_x2         
        //  4201: dup_x2         
        //  4202: pop            
        //  4203: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4206: iconst_1       
        //  4207: swap           
        //  4208: aastore        
        //  4209: dup_x1         
        //  4210: swap           
        //  4211: iconst_0       
        //  4212: swap           
        //  4213: aastore        
        //  4214: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  4217: iload           15
        //  4219: lload_3        
        //  4220: lconst_0       
        //  4221: lcmp           
        //  4222: iflt            4261
        //  4225: ifeq            4255
        //  4228: goto            4235
        //  4231: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4234: athrow         
        //  4235: aload_0        
        //  4236: iconst_0       
        //  4237: anewarray       Ljava/lang/Object;
        //  4240: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  4243: iload           15
        //  4245: ifeq            6207
        //  4248: goto            4255
        //  4251: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4254: athrow         
        //  4255: dload           17
        //  4257: ldc2_w          -1.082800030708313
        //  4260: dcmpg          
        //  4261: goto            4268
        //  4264: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4267: athrow         
        //  4268: iload           15
        //  4270: lload_3        
        //  4271: lconst_0       
        //  4272: lcmp           
        //  4273: ifle            4322
        //  4276: ifne            4320
        //  4279: ifge            4432
        //  4282: goto            4289
        //  4285: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4288: athrow         
        //  4289: aload_0        
        //  4290: lload           13
        //  4292: iconst_1       
        //  4293: anewarray       Ljava/lang/Object;
        //  4296: dup_x2         
        //  4297: dup_x2         
        //  4298: pop            
        //  4299: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4302: iconst_0       
        //  4303: swap           
        //  4304: aastore        
        //  4305: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  4308: aload_0        
        //  4309: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  4312: dcmpl          
        //  4313: goto            4320
        //  4316: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4319: athrow         
        //  4320: iload           15
        //  4322: lload_3        
        //  4323: lconst_0       
        //  4324: lcmp           
        //  4325: iflt            4467
        //  4328: ifne            4465
        //  4331: ifle            4452
        //  4334: goto            4341
        //  4337: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4340: athrow         
        //  4341: aload_0        
        //  4342: new             Ljava/lang/StringBuilder;
        //  4345: dup            
        //  4346: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4349: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4352: iconst_2       
        //  4353: aaload         
        //  4354: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4357: iload           16
        //  4359: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  4362: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4365: iconst_1       
        //  4366: aaload         
        //  4367: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4370: dload           17
        //  4372: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4375: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4378: iconst_4       
        //  4379: aaload         
        //  4380: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4383: fload           19
        //  4385: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  4388: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4391: lload           7
        //  4393: iconst_2       
        //  4394: anewarray       Ljava/lang/Object;
        //  4397: dup_x2         
        //  4398: dup_x2         
        //  4399: pop            
        //  4400: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4403: iconst_1       
        //  4404: swap           
        //  4405: aastore        
        //  4406: dup_x1         
        //  4407: swap           
        //  4408: iconst_0       
        //  4409: swap           
        //  4410: aastore        
        //  4411: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  4414: iload           15
        //  4416: lload_3        
        //  4417: lconst_0       
        //  4418: lcmp           
        //  4419: ifle            4458
        //  4422: ifeq            4452
        //  4425: goto            4432
        //  4428: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4431: athrow         
        //  4432: aload_0        
        //  4433: iconst_0       
        //  4434: anewarray       Ljava/lang/Object;
        //  4437: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  4440: iload           15
        //  4442: ifeq            6207
        //  4445: goto            4452
        //  4448: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4451: athrow         
        //  4452: dload           17
        //  4454: ldc2_w          -1.1395000219345093
        //  4457: dcmpg          
        //  4458: goto            4465
        //  4461: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4464: athrow         
        //  4465: iload           15
        //  4467: lload_3        
        //  4468: lconst_0       
        //  4469: lcmp           
        //  4470: iflt            4519
        //  4473: ifne            4517
        //  4476: ifge            4629
        //  4479: goto            4486
        //  4482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4485: athrow         
        //  4486: aload_0        
        //  4487: lload           13
        //  4489: iconst_1       
        //  4490: anewarray       Ljava/lang/Object;
        //  4493: dup_x2         
        //  4494: dup_x2         
        //  4495: pop            
        //  4496: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4499: iconst_0       
        //  4500: swap           
        //  4501: aastore        
        //  4502: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  4505: aload_0        
        //  4506: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  4509: dcmpl          
        //  4510: goto            4517
        //  4513: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4516: athrow         
        //  4517: iload           15
        //  4519: lload_3        
        //  4520: lconst_0       
        //  4521: lcmp           
        //  4522: iflt            4664
        //  4525: ifne            4662
        //  4528: ifle            4649
        //  4531: goto            4538
        //  4534: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4537: athrow         
        //  4538: aload_0        
        //  4539: new             Ljava/lang/StringBuilder;
        //  4542: dup            
        //  4543: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4546: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4549: iconst_2       
        //  4550: aaload         
        //  4551: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4554: iload           16
        //  4556: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  4559: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4562: iconst_1       
        //  4563: aaload         
        //  4564: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4567: dload           17
        //  4569: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4572: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4575: iconst_4       
        //  4576: aaload         
        //  4577: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4580: fload           19
        //  4582: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  4585: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4588: lload           7
        //  4590: iconst_2       
        //  4591: anewarray       Ljava/lang/Object;
        //  4594: dup_x2         
        //  4595: dup_x2         
        //  4596: pop            
        //  4597: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4600: iconst_1       
        //  4601: swap           
        //  4602: aastore        
        //  4603: dup_x1         
        //  4604: swap           
        //  4605: iconst_0       
        //  4606: swap           
        //  4607: aastore        
        //  4608: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  4611: iload           15
        //  4613: lload_3        
        //  4614: lconst_0       
        //  4615: lcmp           
        //  4616: iflt            4655
        //  4619: ifeq            4649
        //  4622: goto            4629
        //  4625: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4628: athrow         
        //  4629: aload_0        
        //  4630: iconst_0       
        //  4631: anewarray       Ljava/lang/Object;
        //  4634: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  4637: iload           15
        //  4639: ifeq            6207
        //  4642: goto            4649
        //  4645: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4648: athrow         
        //  4649: dload           17
        //  4651: ldc2_w          -1.195099949836731
        //  4654: dcmpg          
        //  4655: goto            4662
        //  4658: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4661: athrow         
        //  4662: iload           15
        //  4664: lload_3        
        //  4665: lconst_0       
        //  4666: lcmp           
        //  4667: ifle            4716
        //  4670: ifne            4714
        //  4673: ifge            4826
        //  4676: goto            4683
        //  4679: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4682: athrow         
        //  4683: aload_0        
        //  4684: lload           13
        //  4686: iconst_1       
        //  4687: anewarray       Ljava/lang/Object;
        //  4690: dup_x2         
        //  4691: dup_x2         
        //  4692: pop            
        //  4693: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4696: iconst_0       
        //  4697: swap           
        //  4698: aastore        
        //  4699: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  4702: aload_0        
        //  4703: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  4706: dcmpl          
        //  4707: goto            4714
        //  4710: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4713: athrow         
        //  4714: iload           15
        //  4716: lload_3        
        //  4717: lconst_0       
        //  4718: lcmp           
        //  4719: ifle            4861
        //  4722: ifne            4859
        //  4725: ifle            4846
        //  4728: goto            4735
        //  4731: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4734: athrow         
        //  4735: aload_0        
        //  4736: new             Ljava/lang/StringBuilder;
        //  4739: dup            
        //  4740: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4743: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4746: iconst_2       
        //  4747: aaload         
        //  4748: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4751: iload           16
        //  4753: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  4756: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4759: iconst_1       
        //  4760: aaload         
        //  4761: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4764: dload           17
        //  4766: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4769: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4772: iconst_4       
        //  4773: aaload         
        //  4774: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4777: fload           19
        //  4779: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  4782: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4785: lload           7
        //  4787: iconst_2       
        //  4788: anewarray       Ljava/lang/Object;
        //  4791: dup_x2         
        //  4792: dup_x2         
        //  4793: pop            
        //  4794: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4797: iconst_1       
        //  4798: swap           
        //  4799: aastore        
        //  4800: dup_x1         
        //  4801: swap           
        //  4802: iconst_0       
        //  4803: swap           
        //  4804: aastore        
        //  4805: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  4808: iload           15
        //  4810: lload_3        
        //  4811: lconst_0       
        //  4812: lcmp           
        //  4813: iflt            4852
        //  4816: ifeq            4846
        //  4819: goto            4826
        //  4822: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4825: athrow         
        //  4826: aload_0        
        //  4827: iconst_0       
        //  4828: anewarray       Ljava/lang/Object;
        //  4831: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  4834: iload           15
        //  4836: ifeq            6207
        //  4839: goto            4846
        //  4842: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4845: athrow         
        //  4846: dload           17
        //  4848: ldc2_w          -1.2496000528335571
        //  4851: dcmpg          
        //  4852: goto            4859
        //  4855: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4858: athrow         
        //  4859: iload           15
        //  4861: lload_3        
        //  4862: lconst_0       
        //  4863: lcmp           
        //  4864: iflt            4913
        //  4867: ifne            4911
        //  4870: ifge            5023
        //  4873: goto            4880
        //  4876: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4879: athrow         
        //  4880: aload_0        
        //  4881: lload           13
        //  4883: iconst_1       
        //  4884: anewarray       Ljava/lang/Object;
        //  4887: dup_x2         
        //  4888: dup_x2         
        //  4889: pop            
        //  4890: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4893: iconst_0       
        //  4894: swap           
        //  4895: aastore        
        //  4896: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  4899: aload_0        
        //  4900: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  4903: dcmpl          
        //  4904: goto            4911
        //  4907: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4910: athrow         
        //  4911: iload           15
        //  4913: lload_3        
        //  4914: lconst_0       
        //  4915: lcmp           
        //  4916: ifle            5058
        //  4919: ifne            5056
        //  4922: ifle            5043
        //  4925: goto            4932
        //  4928: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4931: athrow         
        //  4932: aload_0        
        //  4933: new             Ljava/lang/StringBuilder;
        //  4936: dup            
        //  4937: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4940: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4943: iconst_2       
        //  4944: aaload         
        //  4945: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4948: iload           16
        //  4950: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  4953: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4956: iconst_1       
        //  4957: aaload         
        //  4958: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4961: dload           17
        //  4963: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4966: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  4969: iconst_4       
        //  4970: aaload         
        //  4971: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4974: fload           19
        //  4976: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  4979: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4982: lload           7
        //  4984: iconst_2       
        //  4985: anewarray       Ljava/lang/Object;
        //  4988: dup_x2         
        //  4989: dup_x2         
        //  4990: pop            
        //  4991: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4994: iconst_1       
        //  4995: swap           
        //  4996: aastore        
        //  4997: dup_x1         
        //  4998: swap           
        //  4999: iconst_0       
        //  5000: swap           
        //  5001: aastore        
        //  5002: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  5005: iload           15
        //  5007: lload_3        
        //  5008: lconst_0       
        //  5009: lcmp           
        //  5010: iflt            5049
        //  5013: ifeq            5043
        //  5016: goto            5023
        //  5019: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5022: athrow         
        //  5023: aload_0        
        //  5024: iconst_0       
        //  5025: anewarray       Ljava/lang/Object;
        //  5028: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  5031: iload           15
        //  5033: ifeq            6207
        //  5036: goto            5043
        //  5039: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5042: athrow         
        //  5043: dload           17
        //  5045: ldc2_w          -1.3029999732971191
        //  5048: dcmpg          
        //  5049: goto            5056
        //  5052: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5055: athrow         
        //  5056: iload           15
        //  5058: lload_3        
        //  5059: lconst_0       
        //  5060: lcmp           
        //  5061: ifle            5110
        //  5064: ifne            5108
        //  5067: ifge            5220
        //  5070: goto            5077
        //  5073: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5076: athrow         
        //  5077: aload_0        
        //  5078: lload           13
        //  5080: iconst_1       
        //  5081: anewarray       Ljava/lang/Object;
        //  5084: dup_x2         
        //  5085: dup_x2         
        //  5086: pop            
        //  5087: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5090: iconst_0       
        //  5091: swap           
        //  5092: aastore        
        //  5093: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  5096: aload_0        
        //  5097: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  5100: dcmpl          
        //  5101: goto            5108
        //  5104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5107: athrow         
        //  5108: iload           15
        //  5110: lload_3        
        //  5111: lconst_0       
        //  5112: lcmp           
        //  5113: iflt            5255
        //  5116: ifne            5253
        //  5119: ifle            5240
        //  5122: goto            5129
        //  5125: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5128: athrow         
        //  5129: aload_0        
        //  5130: new             Ljava/lang/StringBuilder;
        //  5133: dup            
        //  5134: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5137: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5140: iconst_2       
        //  5141: aaload         
        //  5142: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5145: iload           16
        //  5147: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  5150: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5153: iconst_1       
        //  5154: aaload         
        //  5155: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5158: dload           17
        //  5160: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5163: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5166: iconst_4       
        //  5167: aaload         
        //  5168: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5171: fload           19
        //  5173: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  5176: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5179: lload           7
        //  5181: iconst_2       
        //  5182: anewarray       Ljava/lang/Object;
        //  5185: dup_x2         
        //  5186: dup_x2         
        //  5187: pop            
        //  5188: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5191: iconst_1       
        //  5192: swap           
        //  5193: aastore        
        //  5194: dup_x1         
        //  5195: swap           
        //  5196: iconst_0       
        //  5197: swap           
        //  5198: aastore        
        //  5199: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  5202: iload           15
        //  5204: lload_3        
        //  5205: lconst_0       
        //  5206: lcmp           
        //  5207: iflt            5246
        //  5210: ifeq            5240
        //  5213: goto            5220
        //  5216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5219: athrow         
        //  5220: aload_0        
        //  5221: iconst_0       
        //  5222: anewarray       Ljava/lang/Object;
        //  5225: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  5228: iload           15
        //  5230: ifeq            6207
        //  5233: goto            5240
        //  5236: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5239: athrow         
        //  5240: dload           17
        //  5242: ldc2_w          -1.3559999465942383
        //  5245: dcmpg          
        //  5246: goto            5253
        //  5249: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5252: athrow         
        //  5253: iload           15
        //  5255: lload_3        
        //  5256: lconst_0       
        //  5257: lcmp           
        //  5258: ifle            5307
        //  5261: ifne            5305
        //  5264: ifge            5417
        //  5267: goto            5274
        //  5270: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5273: athrow         
        //  5274: aload_0        
        //  5275: lload           13
        //  5277: iconst_1       
        //  5278: anewarray       Ljava/lang/Object;
        //  5281: dup_x2         
        //  5282: dup_x2         
        //  5283: pop            
        //  5284: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5287: iconst_0       
        //  5288: swap           
        //  5289: aastore        
        //  5290: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  5293: aload_0        
        //  5294: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  5297: dcmpl          
        //  5298: goto            5305
        //  5301: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5304: athrow         
        //  5305: iload           15
        //  5307: lload_3        
        //  5308: lconst_0       
        //  5309: lcmp           
        //  5310: ifle            5452
        //  5313: ifne            5450
        //  5316: ifle            5437
        //  5319: goto            5326
        //  5322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5325: athrow         
        //  5326: aload_0        
        //  5327: new             Ljava/lang/StringBuilder;
        //  5330: dup            
        //  5331: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5334: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5337: iconst_2       
        //  5338: aaload         
        //  5339: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5342: iload           16
        //  5344: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  5347: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5350: iconst_1       
        //  5351: aaload         
        //  5352: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5355: dload           17
        //  5357: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5360: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5363: iconst_4       
        //  5364: aaload         
        //  5365: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5368: fload           19
        //  5370: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  5373: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5376: lload           7
        //  5378: iconst_2       
        //  5379: anewarray       Ljava/lang/Object;
        //  5382: dup_x2         
        //  5383: dup_x2         
        //  5384: pop            
        //  5385: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5388: iconst_1       
        //  5389: swap           
        //  5390: aastore        
        //  5391: dup_x1         
        //  5392: swap           
        //  5393: iconst_0       
        //  5394: swap           
        //  5395: aastore        
        //  5396: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  5399: iload           15
        //  5401: lload_3        
        //  5402: lconst_0       
        //  5403: lcmp           
        //  5404: ifle            5443
        //  5407: ifeq            5437
        //  5410: goto            5417
        //  5413: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5416: athrow         
        //  5417: aload_0        
        //  5418: iconst_0       
        //  5419: anewarray       Ljava/lang/Object;
        //  5422: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  5425: iload           15
        //  5427: ifeq            6207
        //  5430: goto            5437
        //  5433: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5436: athrow         
        //  5437: dload           17
        //  5439: ldc2_w          -1.406999945640564
        //  5442: dcmpg          
        //  5443: goto            5450
        //  5446: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5449: athrow         
        //  5450: iload           15
        //  5452: lload_3        
        //  5453: lconst_0       
        //  5454: lcmp           
        //  5455: iflt            5504
        //  5458: ifne            5502
        //  5461: ifge            5614
        //  5464: goto            5471
        //  5467: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5470: athrow         
        //  5471: aload_0        
        //  5472: lload           13
        //  5474: iconst_1       
        //  5475: anewarray       Ljava/lang/Object;
        //  5478: dup_x2         
        //  5479: dup_x2         
        //  5480: pop            
        //  5481: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5484: iconst_0       
        //  5485: swap           
        //  5486: aastore        
        //  5487: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  5490: aload_0        
        //  5491: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  5494: dcmpl          
        //  5495: goto            5502
        //  5498: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5501: athrow         
        //  5502: iload           15
        //  5504: lload_3        
        //  5505: lconst_0       
        //  5506: lcmp           
        //  5507: iflt            5649
        //  5510: ifne            5647
        //  5513: ifle            5634
        //  5516: goto            5523
        //  5519: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5522: athrow         
        //  5523: aload_0        
        //  5524: new             Ljava/lang/StringBuilder;
        //  5527: dup            
        //  5528: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5531: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5534: iconst_2       
        //  5535: aaload         
        //  5536: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5539: iload           16
        //  5541: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  5544: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5547: iconst_1       
        //  5548: aaload         
        //  5549: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5552: dload           17
        //  5554: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5557: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5560: iconst_4       
        //  5561: aaload         
        //  5562: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5565: fload           19
        //  5567: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  5570: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5573: lload           7
        //  5575: iconst_2       
        //  5576: anewarray       Ljava/lang/Object;
        //  5579: dup_x2         
        //  5580: dup_x2         
        //  5581: pop            
        //  5582: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5585: iconst_1       
        //  5586: swap           
        //  5587: aastore        
        //  5588: dup_x1         
        //  5589: swap           
        //  5590: iconst_0       
        //  5591: swap           
        //  5592: aastore        
        //  5593: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  5596: iload           15
        //  5598: lload_3        
        //  5599: lconst_0       
        //  5600: lcmp           
        //  5601: ifle            5640
        //  5604: ifeq            5634
        //  5607: goto            5614
        //  5610: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5613: athrow         
        //  5614: aload_0        
        //  5615: iconst_0       
        //  5616: anewarray       Ljava/lang/Object;
        //  5619: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  5622: iload           15
        //  5624: ifeq            6207
        //  5627: goto            5634
        //  5630: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5633: athrow         
        //  5634: dload           17
        //  5636: ldc2_w          -1.4570000171661377
        //  5639: dcmpg          
        //  5640: goto            5647
        //  5643: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5646: athrow         
        //  5647: iload           15
        //  5649: lload_3        
        //  5650: lconst_0       
        //  5651: lcmp           
        //  5652: iflt            5701
        //  5655: ifne            5699
        //  5658: ifge            5811
        //  5661: goto            5668
        //  5664: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5667: athrow         
        //  5668: aload_0        
        //  5669: lload           13
        //  5671: iconst_1       
        //  5672: anewarray       Ljava/lang/Object;
        //  5675: dup_x2         
        //  5676: dup_x2         
        //  5677: pop            
        //  5678: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5681: iconst_0       
        //  5682: swap           
        //  5683: aastore        
        //  5684: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  5687: aload_0        
        //  5688: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  5691: dcmpl          
        //  5692: goto            5699
        //  5695: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5698: athrow         
        //  5699: iload           15
        //  5701: lload_3        
        //  5702: lconst_0       
        //  5703: lcmp           
        //  5704: ifle            5846
        //  5707: ifne            5844
        //  5710: ifle            5831
        //  5713: goto            5720
        //  5716: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5719: athrow         
        //  5720: aload_0        
        //  5721: new             Ljava/lang/StringBuilder;
        //  5724: dup            
        //  5725: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5728: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5731: iconst_2       
        //  5732: aaload         
        //  5733: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5736: iload           16
        //  5738: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  5741: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5744: iconst_1       
        //  5745: aaload         
        //  5746: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5749: dload           17
        //  5751: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5754: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5757: iconst_4       
        //  5758: aaload         
        //  5759: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5762: fload           19
        //  5764: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  5767: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5770: lload           7
        //  5772: iconst_2       
        //  5773: anewarray       Ljava/lang/Object;
        //  5776: dup_x2         
        //  5777: dup_x2         
        //  5778: pop            
        //  5779: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5782: iconst_1       
        //  5783: swap           
        //  5784: aastore        
        //  5785: dup_x1         
        //  5786: swap           
        //  5787: iconst_0       
        //  5788: swap           
        //  5789: aastore        
        //  5790: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  5793: iload           15
        //  5795: lload_3        
        //  5796: lconst_0       
        //  5797: lcmp           
        //  5798: iflt            5837
        //  5801: ifeq            5831
        //  5804: goto            5811
        //  5807: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5810: athrow         
        //  5811: aload_0        
        //  5812: iconst_0       
        //  5813: anewarray       Ljava/lang/Object;
        //  5816: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  5819: iload           15
        //  5821: ifeq            6207
        //  5824: goto            5831
        //  5827: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5830: athrow         
        //  5831: dload           17
        //  5833: ldc2_w          -1.5069999694824219
        //  5836: dcmpg          
        //  5837: goto            5844
        //  5840: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5843: athrow         
        //  5844: iload           15
        //  5846: lload_3        
        //  5847: lconst_0       
        //  5848: lcmp           
        //  5849: iflt            5898
        //  5852: ifne            5896
        //  5855: ifge            6008
        //  5858: goto            5865
        //  5861: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5864: athrow         
        //  5865: aload_0        
        //  5866: lload           13
        //  5868: iconst_1       
        //  5869: anewarray       Ljava/lang/Object;
        //  5872: dup_x2         
        //  5873: dup_x2         
        //  5874: pop            
        //  5875: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5878: iconst_0       
        //  5879: swap           
        //  5880: aastore        
        //  5881: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  5884: aload_0        
        //  5885: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  5888: dcmpl          
        //  5889: goto            5896
        //  5892: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5895: athrow         
        //  5896: iload           15
        //  5898: lload_3        
        //  5899: lconst_0       
        //  5900: lcmp           
        //  5901: ifle            6043
        //  5904: ifne            6041
        //  5907: ifle            6028
        //  5910: goto            5917
        //  5913: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5916: athrow         
        //  5917: aload_0        
        //  5918: new             Ljava/lang/StringBuilder;
        //  5921: dup            
        //  5922: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5925: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5928: iconst_2       
        //  5929: aaload         
        //  5930: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5933: iload           16
        //  5935: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  5938: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5941: iconst_1       
        //  5942: aaload         
        //  5943: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5946: dload           17
        //  5948: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5951: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  5954: iconst_4       
        //  5955: aaload         
        //  5956: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5959: fload           19
        //  5961: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  5964: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5967: lload           7
        //  5969: iconst_2       
        //  5970: anewarray       Ljava/lang/Object;
        //  5973: dup_x2         
        //  5974: dup_x2         
        //  5975: pop            
        //  5976: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5979: iconst_1       
        //  5980: swap           
        //  5981: aastore        
        //  5982: dup_x1         
        //  5983: swap           
        //  5984: iconst_0       
        //  5985: swap           
        //  5986: aastore        
        //  5987: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  5990: iload           15
        //  5992: lload_3        
        //  5993: lconst_0       
        //  5994: lcmp           
        //  5995: iflt            6034
        //  5998: ifeq            6028
        //  6001: goto            6008
        //  6004: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6007: athrow         
        //  6008: aload_0        
        //  6009: iconst_0       
        //  6010: anewarray       Ljava/lang/Object;
        //  6013: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  6016: iload           15
        //  6018: ifeq            6207
        //  6021: goto            6028
        //  6024: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6027: athrow         
        //  6028: dload           17
        //  6030: ldc2_w          -1.5549999475479126
        //  6033: dcmpg          
        //  6034: goto            6041
        //  6037: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6040: athrow         
        //  6041: iload           15
        //  6043: ifne            6105
        //  6046: ifge            6192
        //  6049: goto            6056
        //  6052: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6055: athrow         
        //  6056: aload_0        
        //  6057: lload_3        
        //  6058: lconst_0       
        //  6059: lcmp           
        //  6060: ifle            6109
        //  6063: iload           15
        //  6065: ifne            6109
        //  6068: goto            6075
        //  6071: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6074: athrow         
        //  6075: lload           13
        //  6077: iconst_1       
        //  6078: anewarray       Ljava/lang/Object;
        //  6081: dup_x2         
        //  6082: dup_x2         
        //  6083: pop            
        //  6084: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6087: iconst_0       
        //  6088: swap           
        //  6089: aastore        
        //  6090: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_p:([Ljava/lang/Object;)D
        //  6093: aload_0        
        //  6094: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_A:D
        //  6097: dcmpl          
        //  6098: goto            6105
        //  6101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6104: athrow         
        //  6105: ifle            6207
        //  6108: aload_0        
        //  6109: new             Ljava/lang/StringBuilder;
        //  6112: dup            
        //  6113: invokespecial   java/lang/StringBuilder.<init>:()V
        //  6116: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  6119: iconst_2       
        //  6120: aaload         
        //  6121: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6124: iload           16
        //  6126: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  6129: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  6132: iconst_1       
        //  6133: aaload         
        //  6134: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6137: dload           17
        //  6139: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6142: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepC.d:[Ljava/lang/String;
        //  6145: iconst_4       
        //  6146: aaload         
        //  6147: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6150: fload           19
        //  6152: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //  6155: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  6158: lload           7
        //  6160: iconst_2       
        //  6161: anewarray       Ljava/lang/Object;
        //  6164: dup_x2         
        //  6165: dup_x2         
        //  6166: pop            
        //  6167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6170: iconst_1       
        //  6171: swap           
        //  6172: aastore        
        //  6173: dup_x1         
        //  6174: swap           
        //  6175: iconst_0       
        //  6176: swap           
        //  6177: aastore        
        //  6178: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_s:([Ljava/lang/Object;)V
        //  6181: lload_3        
        //  6182: lconst_0       
        //  6183: lcmp           
        //  6184: iflt            6200
        //  6187: iload           15
        //  6189: ifeq            6207
        //  6192: aload_0        
        //  6193: iconst_0       
        //  6194: anewarray       Ljava/lang/Object;
        //  6197: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_f:([Ljava/lang/Object;)V
        //  6200: goto            6207
        //  6203: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6206: athrow         
        //  6207: return         
        //    StackMapTable: 01 CA FF 00 5B 00 0A 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 00 01 07 00 32 03 4A 07 00 32 43 01 50 07 00 32 03 4A 07 00 32 43 01 FF 00 01 00 0A 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 00 02 01 01 4E 07 00 32 03 54 07 00 32 43 01 FF 00 01 00 0A 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 00 02 01 01 FF 00 0A 00 0A 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 00 02 01 01 45 07 00 32 03 40 07 00 32 03 51 01 FF 00 25 00 0C 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 00 02 07 00 2E 01 56 07 00 32 03 51 07 00 32 43 07 00 2E 55 07 00 32 03 40 07 00 32 03 43 07 00 2E FF 00 00 00 0C 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 00 02 07 00 2E 01 FF 01 23 00 0D 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 00 01 07 00 32 03 59 07 00 32 43 01 4B 07 00 32 03 59 07 00 32 43 01 4B 07 00 32 03 59 07 00 32 43 01 47 07 00 32 03 40 01 42 07 00 32 43 01 02 40 01 FF 00 33 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 01 07 00 32 03 4C 07 00 32 03 41 01 08 47 07 00 32 03 41 01 50 07 00 32 03 41 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 F7 00 7D 07 00 32 03 48 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 4E 07 00 32 43 07 00 02 45 07 00 32 43 01 FF 00 00 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 51 07 00 32 43 07 00 02 5C 07 00 32 03 43 07 00 32 43 07 00 02 FB 00 62 40 07 00 02 42 07 00 32 43 07 00 02 FF 00 00 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 07 00 02 01 10 45 01 47 07 00 32 43 01 4B 07 00 32 03 4E 07 00 32 43 07 00 02 59 07 00 32 43 01 43 07 00 02 FB 00 52 49 01 45 07 00 32 03 4D 07 00 32 43 01 4B 07 00 32 03 4E 07 00 32 43 07 00 02 59 07 00 32 43 01 43 07 00 02 FB 00 52 49 01 45 07 00 32 03 53 07 00 32 43 01 4B 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 49 01 45 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 5A 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 4E 07 00 32 03 F7 00 56 07 00 32 03 4F 07 00 32 03 45 01 42 07 00 32 43 01 FF 00 01 00 0F 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 01 03 02 01 01 00 02 01 01 48 07 00 32 03 4E 07 00 32 43 07 00 02 59 07 00 32 43 01 43 07 00 02 FB 00 52 07 42 07 00 32 FF 00 03 00 0A 07 00 02 07 00 53 07 00 3A 04 04 04 04 04 04 01 00 00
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
        //  192    208    211    215    Ljava/lang/RuntimeException;
        //  203    216    216    220    Ljava/lang/RuntimeException;
        //  260    296    299    303    Ljava/lang/RuntimeException;
        //  275    318    321    325    Ljava/lang/RuntimeException;
        //  303    344    347    351    Ljava/lang/RuntimeException;
        //  325    352    352    356    Ljava/lang/RuntimeException;
        //  374    650    653    657    Ljava/lang/RuntimeException;
        //  647    680    683    687    Ljava/lang/RuntimeException;
        //  657    696    699    703    Ljava/lang/RuntimeException;
        //  687    726    729    733    Ljava/lang/RuntimeException;
        //  703    742    745    749    Ljava/lang/RuntimeException;
        //  733    772    775    779    Ljava/lang/RuntimeException;
        //  749    784    787    791    Ljava/lang/RuntimeException;
        //  779    792    795    799    Ljava/lang/RuntimeException;
        //  836    852    855    859    Ljava/lang/RuntimeException;
        //  847    869    872    876    Ljava/lang/RuntimeException;
        //  876    892    895    899    Ljava/lang/RuntimeException;
        //  899    915    918    922    Ljava/lang/RuntimeException;
        //  924    1052   1052   1056   Ljava/lang/RuntimeException;
        //  935    1062   1065   1069   Ljava/lang/RuntimeException;
        //  1069   1083   1086   1090   Ljava/lang/RuntimeException;
        //  1080   1102   1105   1109   Ljava/lang/RuntimeException;
        //  1090   1112   1115   1119   Ljava/lang/RuntimeException;
        //  1119   1135   1138   1142   Ljava/lang/RuntimeException;
        //  1123   1168   1171   1175   Ljava/lang/RuntimeException;
        //  1142   1176   1179   1183   Ljava/lang/RuntimeException;
        //  1183   1283   1286   1290   Ljava/lang/RuntimeException;
        //  1290   1319   1322   1326   Ljava/lang/RuntimeException;
        //  1308   1335   1338   1342   Ljava/lang/RuntimeException;
        //  1326   1354   1357   1361   Ljava/lang/RuntimeException;
        //  1342   1384   1387   1391   Ljava/lang/RuntimeException;
        //  1395   1491   1494   1498   Ljava/lang/RuntimeException;
        //  1478   1509   1512   1516   Ljava/lang/RuntimeException;
        //  1498   1525   1528   1532   Ljava/lang/RuntimeException;
        //  1516   1544   1547   1551   Ljava/lang/RuntimeException;
        //  1532   1574   1577   1581   Ljava/lang/RuntimeException;
        //  1585   1681   1684   1688   Ljava/lang/RuntimeException;
        //  1668   1705   1708   1712   Ljava/lang/RuntimeException;
        //  1688   1721   1724   1728   Ljava/lang/RuntimeException;
        //  1712   1752   1755   1759   Ljava/lang/RuntimeException;
        //  1759   1773   1776   1780   Ljava/lang/RuntimeException;
        //  1770   1864   1867   1871   Ljava/lang/RuntimeException;
        //  1780   1884   1887   1891   Ljava/lang/RuntimeException;
        //  1871   1897   1900   1904   Ljava/lang/RuntimeException;
        //  1904   1918   1921   1925   Ljava/lang/RuntimeException;
        //  1915   1949   1952   1956   Ljava/lang/RuntimeException;
        //  1956   1970   1973   1977   Ljava/lang/RuntimeException;
        //  1967   2061   2064   2068   Ljava/lang/RuntimeException;
        //  1977   2081   2084   2088   Ljava/lang/RuntimeException;
        //  2068   2094   2097   2101   Ljava/lang/RuntimeException;
        //  2101   2115   2118   2122   Ljava/lang/RuntimeException;
        //  2112   2146   2149   2153   Ljava/lang/RuntimeException;
        //  2153   2167   2170   2174   Ljava/lang/RuntimeException;
        //  2164   2258   2261   2265   Ljava/lang/RuntimeException;
        //  2174   2278   2281   2285   Ljava/lang/RuntimeException;
        //  2265   2291   2294   2298   Ljava/lang/RuntimeException;
        //  2298   2312   2315   2319   Ljava/lang/RuntimeException;
        //  2309   2343   2346   2350   Ljava/lang/RuntimeException;
        //  2350   2364   2367   2371   Ljava/lang/RuntimeException;
        //  2361   2455   2458   2462   Ljava/lang/RuntimeException;
        //  2371   2475   2478   2482   Ljava/lang/RuntimeException;
        //  2462   2488   2491   2495   Ljava/lang/RuntimeException;
        //  2495   2509   2512   2516   Ljava/lang/RuntimeException;
        //  2506   2540   2543   2547   Ljava/lang/RuntimeException;
        //  2547   2561   2564   2568   Ljava/lang/RuntimeException;
        //  2558   2652   2655   2659   Ljava/lang/RuntimeException;
        //  2568   2672   2675   2679   Ljava/lang/RuntimeException;
        //  2659   2685   2688   2692   Ljava/lang/RuntimeException;
        //  2692   2706   2709   2713   Ljava/lang/RuntimeException;
        //  2703   2737   2740   2744   Ljava/lang/RuntimeException;
        //  2744   2758   2761   2765   Ljava/lang/RuntimeException;
        //  2755   2849   2852   2856   Ljava/lang/RuntimeException;
        //  2765   2869   2872   2876   Ljava/lang/RuntimeException;
        //  2856   2882   2885   2889   Ljava/lang/RuntimeException;
        //  2889   2903   2906   2910   Ljava/lang/RuntimeException;
        //  2900   2934   2937   2941   Ljava/lang/RuntimeException;
        //  2941   2955   2958   2962   Ljava/lang/RuntimeException;
        //  2952   3046   3049   3053   Ljava/lang/RuntimeException;
        //  2962   3066   3069   3073   Ljava/lang/RuntimeException;
        //  3053   3079   3082   3086   Ljava/lang/RuntimeException;
        //  3086   3100   3103   3107   Ljava/lang/RuntimeException;
        //  3097   3131   3134   3138   Ljava/lang/RuntimeException;
        //  3138   3152   3155   3159   Ljava/lang/RuntimeException;
        //  3149   3243   3246   3250   Ljava/lang/RuntimeException;
        //  3159   3263   3266   3270   Ljava/lang/RuntimeException;
        //  3250   3276   3279   3283   Ljava/lang/RuntimeException;
        //  3283   3297   3300   3304   Ljava/lang/RuntimeException;
        //  3294   3328   3331   3335   Ljava/lang/RuntimeException;
        //  3335   3349   3352   3356   Ljava/lang/RuntimeException;
        //  3346   3440   3443   3447   Ljava/lang/RuntimeException;
        //  3356   3460   3463   3467   Ljava/lang/RuntimeException;
        //  3447   3473   3476   3480   Ljava/lang/RuntimeException;
        //  3480   3494   3497   3501   Ljava/lang/RuntimeException;
        //  3491   3525   3528   3532   Ljava/lang/RuntimeException;
        //  3532   3546   3549   3553   Ljava/lang/RuntimeException;
        //  3543   3637   3640   3644   Ljava/lang/RuntimeException;
        //  3553   3657   3660   3664   Ljava/lang/RuntimeException;
        //  3644   3670   3673   3677   Ljava/lang/RuntimeException;
        //  3677   3691   3694   3698   Ljava/lang/RuntimeException;
        //  3688   3722   3725   3729   Ljava/lang/RuntimeException;
        //  3729   3743   3746   3750   Ljava/lang/RuntimeException;
        //  3740   3834   3837   3841   Ljava/lang/RuntimeException;
        //  3750   3854   3857   3861   Ljava/lang/RuntimeException;
        //  3841   3867   3870   3874   Ljava/lang/RuntimeException;
        //  3874   3888   3891   3895   Ljava/lang/RuntimeException;
        //  3885   3919   3922   3926   Ljava/lang/RuntimeException;
        //  3926   3940   3943   3947   Ljava/lang/RuntimeException;
        //  3937   4031   4034   4038   Ljava/lang/RuntimeException;
        //  3947   4051   4054   4058   Ljava/lang/RuntimeException;
        //  4038   4064   4067   4071   Ljava/lang/RuntimeException;
        //  4071   4085   4088   4092   Ljava/lang/RuntimeException;
        //  4082   4116   4119   4123   Ljava/lang/RuntimeException;
        //  4123   4137   4140   4144   Ljava/lang/RuntimeException;
        //  4134   4228   4231   4235   Ljava/lang/RuntimeException;
        //  4144   4248   4251   4255   Ljava/lang/RuntimeException;
        //  4235   4261   4264   4268   Ljava/lang/RuntimeException;
        //  4268   4282   4285   4289   Ljava/lang/RuntimeException;
        //  4279   4313   4316   4320   Ljava/lang/RuntimeException;
        //  4320   4334   4337   4341   Ljava/lang/RuntimeException;
        //  4331   4425   4428   4432   Ljava/lang/RuntimeException;
        //  4341   4445   4448   4452   Ljava/lang/RuntimeException;
        //  4432   4458   4461   4465   Ljava/lang/RuntimeException;
        //  4465   4479   4482   4486   Ljava/lang/RuntimeException;
        //  4476   4510   4513   4517   Ljava/lang/RuntimeException;
        //  4517   4531   4534   4538   Ljava/lang/RuntimeException;
        //  4528   4622   4625   4629   Ljava/lang/RuntimeException;
        //  4538   4642   4645   4649   Ljava/lang/RuntimeException;
        //  4629   4655   4658   4662   Ljava/lang/RuntimeException;
        //  4662   4676   4679   4683   Ljava/lang/RuntimeException;
        //  4673   4707   4710   4714   Ljava/lang/RuntimeException;
        //  4714   4728   4731   4735   Ljava/lang/RuntimeException;
        //  4725   4819   4822   4826   Ljava/lang/RuntimeException;
        //  4735   4839   4842   4846   Ljava/lang/RuntimeException;
        //  4826   4852   4855   4859   Ljava/lang/RuntimeException;
        //  4859   4873   4876   4880   Ljava/lang/RuntimeException;
        //  4870   4904   4907   4911   Ljava/lang/RuntimeException;
        //  4911   4925   4928   4932   Ljava/lang/RuntimeException;
        //  4922   5016   5019   5023   Ljava/lang/RuntimeException;
        //  4932   5036   5039   5043   Ljava/lang/RuntimeException;
        //  5023   5049   5052   5056   Ljava/lang/RuntimeException;
        //  5056   5070   5073   5077   Ljava/lang/RuntimeException;
        //  5067   5101   5104   5108   Ljava/lang/RuntimeException;
        //  5108   5122   5125   5129   Ljava/lang/RuntimeException;
        //  5119   5213   5216   5220   Ljava/lang/RuntimeException;
        //  5129   5233   5236   5240   Ljava/lang/RuntimeException;
        //  5220   5246   5249   5253   Ljava/lang/RuntimeException;
        //  5253   5267   5270   5274   Ljava/lang/RuntimeException;
        //  5264   5298   5301   5305   Ljava/lang/RuntimeException;
        //  5305   5319   5322   5326   Ljava/lang/RuntimeException;
        //  5316   5410   5413   5417   Ljava/lang/RuntimeException;
        //  5326   5430   5433   5437   Ljava/lang/RuntimeException;
        //  5417   5443   5446   5450   Ljava/lang/RuntimeException;
        //  5450   5464   5467   5471   Ljava/lang/RuntimeException;
        //  5461   5495   5498   5502   Ljava/lang/RuntimeException;
        //  5502   5516   5519   5523   Ljava/lang/RuntimeException;
        //  5513   5607   5610   5614   Ljava/lang/RuntimeException;
        //  5523   5627   5630   5634   Ljava/lang/RuntimeException;
        //  5614   5640   5643   5647   Ljava/lang/RuntimeException;
        //  5647   5661   5664   5668   Ljava/lang/RuntimeException;
        //  5658   5692   5695   5699   Ljava/lang/RuntimeException;
        //  5699   5713   5716   5720   Ljava/lang/RuntimeException;
        //  5710   5804   5807   5811   Ljava/lang/RuntimeException;
        //  5720   5824   5827   5831   Ljava/lang/RuntimeException;
        //  5811   5837   5840   5844   Ljava/lang/RuntimeException;
        //  5844   5858   5861   5865   Ljava/lang/RuntimeException;
        //  5855   5889   5892   5896   Ljava/lang/RuntimeException;
        //  5896   5910   5913   5917   Ljava/lang/RuntimeException;
        //  5907   6001   6004   6008   Ljava/lang/RuntimeException;
        //  5917   6021   6024   6028   Ljava/lang/RuntimeException;
        //  6008   6034   6037   6041   Ljava/lang/RuntimeException;
        //  6041   6049   6052   6056   Ljava/lang/RuntimeException;
        //  6046   6068   6071   6075   Ljava/lang/RuntimeException;
        //  6056   6098   6101   6105   Ljava/lang/RuntimeException;
        //  6109   6200   6203   6207   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0205:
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
    
    public static void Vulcan_o(final boolean vulcan_j) {
        StepC.Vulcan_j = vulcan_j;
    }
    
    public static boolean Vulcan_C() {
        return StepC.Vulcan_j;
    }
    
    public static boolean Vulcan_d() {
        final boolean vulcan_C = Vulcan_C();
        try {
            if (!vulcan_C) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        b = Vulcan_a.a(1900390408967674053L, -6803778059925173661L, MethodHandles.lookup().lookupClass()).a(116217662374410L);
        final boolean b2 = true;
        final long n = StepC.b ^ 0xA16102802E3L;
        Vulcan_o(b2);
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
        int n3 = (s = "H@Z\u0095\u000f\u00c4\u00ff~¨\u00e9U\u00f1¹\u00822~\u0010H@Z\u0095\u000f\u00c4\u00ff~¨\u00e9U\u00f1¹\u00822~\b\u00ce\u00fdd\u00e4\u00efJ\u00daD\u0010{\u00c3Z\u0010\u000f\u00e6]¾\u0011\u0087\u00fc¾\u0089s®\u007f\u0010{\u00c3Z\u0010\u000f\u00e6]¾\u0011\u0087\u00fc¾\u0089s®\u007f").length();
        int n4 = 16;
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
                    final String intern = b(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0147;
                            }
                            n3 = (s = "\u00ce\u00fdd\u00e4\u00efJ\u00daD\bP\u00ddCOC\u00f9µ\u00d4").length();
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
