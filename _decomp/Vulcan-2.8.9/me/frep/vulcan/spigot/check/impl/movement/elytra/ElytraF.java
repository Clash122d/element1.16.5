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
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'F', complexType = "Packet", description = "Sending Elytra packets too quickly.")
public class ElytraF extends AbstractCheck
{
    private long Vulcan_s;
    private static final long b;
    private static final String d;
    
    public ElytraF(final Vulcan_eR vulcan_eR) {
        final long n = ElytraF.b ^ 0x66ADEB9D4236L;
        ElytraN.Vulcan_B();
        super(vulcan_eR);
        this.Vulcan_s = 0L;
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                ElytraN.Vulcan_Y("RD1sP");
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
        //    28: ldc2_w          69226156387839
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          5205288039344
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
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
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_y:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnull          110
        //    85: ifeq            410
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           15
        //   112: ifnull          139
        //   115: ifne            410
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: ifeq            143
        //   142: return         
        //   143: aload_0        
        //   144: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction;
        //   154: astore          16
        //   156: aload           16
        //   158: lload           9
        //   160: iconst_1       
        //   161: anewarray       Ljava/lang/Object;
        //   164: dup_x2         
        //   165: dup_x2         
        //   166: pop            
        //   167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   170: iconst_0       
        //   171: swap           
        //   172: aastore        
        //   173: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   176: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.START_FALL_FLYING:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   179: if_acmpeq       189
        //   182: goto            410
        //   185: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: invokestatic    java/lang/System.currentTimeMillis:()J
        //   192: aload_0        
        //   193: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_s:J
        //   196: lsub           
        //   197: lstore          17
        //   199: aload_0        
        //   200: iconst_1       
        //   201: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   204: dup            
        //   205: iconst_0       
        //   206: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   209: aastore        
        //   210: lload           11
        //   212: iconst_2       
        //   213: anewarray       Ljava/lang/Object;
        //   216: dup_x2         
        //   217: dup_x2         
        //   218: pop            
        //   219: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   222: iconst_1       
        //   223: swap           
        //   224: aastore        
        //   225: dup_x1         
        //   226: swap           
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_H:([Ljava/lang/Object;)Z
        //   233: istore          19
        //   235: lload           17
        //   237: ldc2_w          110
        //   240: lcmp           
        //   241: aload           15
        //   243: lload_3        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: iflt            272
        //   249: ifnull          264
        //   252: ifge            388
        //   255: goto            262
        //   258: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: iload           19
        //   264: lload_3        
        //   265: lconst_0       
        //   266: lcmp           
        //   267: iflt            328
        //   270: aload           15
        //   272: ifnull          328
        //   275: ifne            388
        //   278: goto            285
        //   281: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   284: athrow         
        //   285: aload_0        
        //   286: aload           15
        //   288: ifnull          404
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: lload           13
        //   300: iconst_1       
        //   301: anewarray       Ljava/lang/Object;
        //   304: dup_x2         
        //   305: dup_x2         
        //   306: pop            
        //   307: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   310: iconst_0       
        //   311: swap           
        //   312: aastore        
        //   313: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_p:([Ljava/lang/Object;)D
        //   316: aload_0        
        //   317: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_A:D
        //   320: dcmpl          
        //   321: goto            328
        //   324: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: ifle            403
        //   331: aload_0        
        //   332: new             Ljava/lang/StringBuilder;
        //   335: dup            
        //   336: invokespecial   java/lang/StringBuilder.<init>:()V
        //   339: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.d:Ljava/lang/String;
        //   342: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   345: lload           17
        //   347: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   350: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   353: lload           5
        //   355: iconst_2       
        //   356: anewarray       Ljava/lang/Object;
        //   359: dup_x2         
        //   360: dup_x2         
        //   361: pop            
        //   362: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   365: iconst_1       
        //   366: swap           
        //   367: aastore        
        //   368: dup_x1         
        //   369: swap           
        //   370: iconst_0       
        //   371: swap           
        //   372: aastore        
        //   373: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_s:([Ljava/lang/Object;)V
        //   376: aload           15
        //   378: ifnonnull       403
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: aload_0        
        //   389: iconst_0       
        //   390: anewarray       Ljava/lang/Object;
        //   393: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_f:([Ljava/lang/Object;)V
        //   396: goto            403
        //   399: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: aload_0        
        //   404: invokestatic    java/lang/System.currentTimeMillis:()J
        //   407: putfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraF.Vulcan_s:J
        //   410: return         
        //    StackMapTable: 00 1B FF 00 5B 00 0A 07 00 02 07 00 57 07 00 41 04 04 04 04 04 04 07 00 33 00 01 07 00 17 03 4A 07 00 17 43 01 4A 07 00 17 03 49 07 00 17 43 01 03 FF 00 29 00 0B 07 00 02 07 00 57 07 00 41 04 04 04 04 04 04 07 00 33 07 00 68 00 01 07 00 17 03 FF 00 44 00 0D 07 00 02 07 00 57 07 00 41 04 04 04 04 04 04 07 00 33 07 00 68 04 01 00 01 07 00 17 03 41 01 FF 00 07 00 0D 07 00 02 07 00 57 07 00 41 04 04 04 04 04 04 07 00 33 07 00 68 04 01 00 02 01 07 00 33 48 07 00 17 03 48 07 00 17 43 07 00 02 59 07 00 17 43 01 77 07 00 17 03 4A 07 00 17 03 40 07 00 02 F8 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     103    106    110    Ljava/lang/RuntimeException;
        //  110    118    121    125    Ljava/lang/RuntimeException;
        //  115    132    135    139    Ljava/lang/RuntimeException;
        //  156    185    185    189    Ljava/lang/RuntimeException;
        //  235    255    258    262    Ljava/lang/RuntimeException;
        //  264    278    281    285    Ljava/lang/RuntimeException;
        //  275    291    294    298    Ljava/lang/RuntimeException;
        //  285    321    324    328    Ljava/lang/RuntimeException;
        //  328    381    384    388    Ljava/lang/RuntimeException;
        //  331    396    399    403    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0285:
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
        b = Vulcan_a.a(-8384297345362449782L, -6788287966551872594L, MethodHandles.lookup().lookupClass()).a(74532938228672L);
        final long n = ElytraF.b ^ 0x3B2D0CBB5A39L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        d = b(instance.doFinal("\u00e7\u00c9\u001a\u0082&,n\u0011".getBytes("ISO-8859-1"))).intern();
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
