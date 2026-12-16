// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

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

@CheckInfo(name = "Kill Aura", type = 'A', complexType = "Post", description = "Post UseEntity packets.")
public class KillAuraA extends AbstractCheck
{
    private long Vulcan_k;
    private boolean Vulcan_o;
    private static final long b;
    private static final String d;
    
    public KillAuraA(final Vulcan_eR vulcan_eR) {
        final long n = KillAuraA.b ^ 0x5A6BE74B59E7L;
        KillAuraL.Vulcan_U();
        super(vulcan_eR);
        try {
            this.Vulcan_k = 0L;
            this.Vulcan_o = false;
            if (AbstractCheck.Vulcan_U() == 0) {
                KillAuraL.Vulcan_C(new AbstractCheck[1]);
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
        //    21: ldc2_w          87751047727932
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          38415638806639
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          99927444616179
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          46507136319829
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          101805075176407
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          127598532482992
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    66: astore          17
        //    68: aload_2        
        //    69: lload           7
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    87: aload           17
        //    89: ifnonnull       418
        //    92: ifeq            392
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: invokestatic    java/lang/System.currentTimeMillis:()J
        //   105: aload_0        
        //   106: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_k:J
        //   109: lsub           
        //   110: lstore          18
        //   112: aload_0        
        //   113: lload_3        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: iflt            381
        //   119: aload           17
        //   121: ifnonnull       381
        //   124: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_o:Z
        //   127: ifeq            380
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload_0        
        //   138: iconst_1       
        //   139: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   142: dup            
        //   143: iconst_0       
        //   144: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   147: aastore        
        //   148: lload           13
        //   150: iconst_2       
        //   151: anewarray       Ljava/lang/Object;
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_H:([Ljava/lang/Object;)Z
        //   171: istore          20
        //   173: lload           18
        //   175: ldc2_w          40
        //   178: lcmp           
        //   179: aload           17
        //   181: lload_3        
        //   182: lconst_0       
        //   183: lcmp           
        //   184: iflt            215
        //   187: ifnonnull       213
        //   190: ifle            360
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: lload           18
        //   202: ldc2_w          100
        //   205: lcmp           
        //   206: goto            213
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: aload           17
        //   215: lload_3        
        //   216: lconst_0       
        //   217: lcmp           
        //   218: iflt            244
        //   221: ifnonnull       236
        //   224: ifge            360
        //   227: goto            234
        //   230: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: iload           20
        //   236: lload_3        
        //   237: lconst_0       
        //   238: lcmp           
        //   239: iflt            300
        //   242: aload           17
        //   244: ifnonnull       300
        //   247: ifne            360
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: aload_0        
        //   258: aload           17
        //   260: ifnonnull       376
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: lload           15
        //   272: iconst_1       
        //   273: anewarray       Ljava/lang/Object;
        //   276: dup_x2         
        //   277: dup_x2         
        //   278: pop            
        //   279: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   282: iconst_0       
        //   283: swap           
        //   284: aastore        
        //   285: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_p:([Ljava/lang/Object;)D
        //   288: aload_0        
        //   289: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_A:D
        //   292: dcmpl          
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: ifle            375
        //   303: aload_0        
        //   304: new             Ljava/lang/StringBuilder;
        //   307: dup            
        //   308: invokespecial   java/lang/StringBuilder.<init>:()V
        //   311: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.d:Ljava/lang/String;
        //   314: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   317: lload           18
        //   319: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   322: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   325: lload           9
        //   327: iconst_2       
        //   328: anewarray       Ljava/lang/Object;
        //   331: dup_x2         
        //   332: dup_x2         
        //   333: pop            
        //   334: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   337: iconst_1       
        //   338: swap           
        //   339: aastore        
        //   340: dup_x1         
        //   341: swap           
        //   342: iconst_0       
        //   343: swap           
        //   344: aastore        
        //   345: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_s:([Ljava/lang/Object;)V
        //   348: aload           17
        //   350: ifnull          375
        //   353: goto            360
        //   356: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   359: athrow         
        //   360: aload_0        
        //   361: iconst_0       
        //   362: anewarray       Ljava/lang/Object;
        //   365: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_f:([Ljava/lang/Object;)V
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: aload_0        
        //   376: iconst_0       
        //   377: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_o:Z
        //   380: aload_0        
        //   381: invokestatic    java/lang/System.currentTimeMillis:()J
        //   384: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_k:J
        //   387: aload           17
        //   389: ifnull          502
        //   392: aload_2        
        //   393: lload           11
        //   395: iconst_1       
        //   396: anewarray       Ljava/lang/Object;
        //   399: dup_x2         
        //   400: dup_x2         
        //   401: pop            
        //   402: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   405: iconst_0       
        //   406: swap           
        //   407: aastore        
        //   408: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //   411: goto            418
        //   414: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   417: athrow         
        //   418: ifeq            502
        //   421: aload_0        
        //   422: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   425: iconst_0       
        //   426: anewarray       Ljava/lang/Object;
        //   429: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   432: astore          18
        //   434: aload           18
        //   436: lload           5
        //   438: iconst_1       
        //   439: anewarray       Ljava/lang/Object;
        //   442: dup_x2         
        //   443: dup_x2         
        //   444: pop            
        //   445: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   448: iconst_0       
        //   449: swap           
        //   450: aastore        
        //   451: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   454: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   457: if_acmpeq       465
        //   460: return         
        //   461: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: invokestatic    java/lang/System.currentTimeMillis:()J
        //   468: aload_0        
        //   469: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_k:J
        //   472: lsub           
        //   473: lstore          19
        //   475: lload_3        
        //   476: lconst_0       
        //   477: lcmp           
        //   478: ifle            495
        //   481: lload           19
        //   483: ldc2_w          5
        //   486: lcmp           
        //   487: ifge            502
        //   490: aload_0        
        //   491: iconst_1       
        //   492: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.Vulcan_o:Z
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: return         
        //    StackMapTable: 00 22 FF 00 62 00 0B 07 00 02 07 00 5A 07 00 42 04 04 04 04 04 04 04 07 00 34 00 01 07 00 19 03 FF 00 1E 00 0C 07 00 02 07 00 5A 07 00 42 04 04 04 04 04 04 04 07 00 34 04 00 01 07 00 19 03 FF 00 3A 00 0D 07 00 02 07 00 5A 07 00 42 04 04 04 04 04 04 04 07 00 34 04 01 00 01 07 00 19 03 48 07 00 19 43 01 FF 00 01 00 0D 07 00 02 07 00 5A 07 00 42 04 04 04 04 04 04 04 07 00 34 04 01 00 02 01 07 00 34 4E 07 00 19 03 41 01 FF 00 07 00 0D 07 00 02 07 00 5A 07 00 42 04 04 04 04 04 04 04 07 00 34 04 01 00 02 01 07 00 34 48 07 00 19 03 48 07 00 19 43 07 00 02 59 07 00 19 43 01 77 07 00 19 03 4A 07 00 19 03 40 07 00 02 FA 00 03 40 07 00 02 FA 00 0A 55 07 00 19 43 01 FF 00 2A 00 0C 07 00 02 07 00 5A 07 00 42 04 04 04 04 04 04 04 07 00 34 07 00 98 00 01 07 00 19 03 FC 00 1D 04 42 07 00 19 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  112    130    133    137    Ljava/lang/RuntimeException;
        //  173    193    196    200    Ljava/lang/RuntimeException;
        //  190    206    209    213    Ljava/lang/RuntimeException;
        //  213    227    230    234    Ljava/lang/RuntimeException;
        //  236    250    253    257    Ljava/lang/RuntimeException;
        //  247    263    266    270    Ljava/lang/RuntimeException;
        //  257    293    296    300    Ljava/lang/RuntimeException;
        //  300    353    356    360    Ljava/lang/RuntimeException;
        //  303    368    371    375    Ljava/lang/RuntimeException;
        //  381    411    414    418    Ljava/lang/RuntimeException;
        //  434    461    461    465    Ljava/lang/RuntimeException;
        //  475    495    498    502    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0257:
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
    
    static {
        b = Vulcan_a.a(7799586136135604947L, 806003486359728147L, MethodHandles.lookup().lookupClass()).a(264635216811448L);
        final long n = KillAuraA.b ^ 0x3C3CB2469897L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        d = b(instance.doFinal(">x\u00f0\u00dd\u00ad9°\u00f0".getBytes("ISO-8859-1"))).intern();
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
