// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;

public final class Vulcan__m
{
    private static final long a;
    private static final String b;
    
    public static boolean Vulcan_v(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/util/Collection;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/util/function/Predicate;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan__m.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    36: astore          5
        //    38: aload_3        
        //    39: ifnonnull       48
        //    42: iconst_0       
        //    43: ireturn        
        //    44: invokestatic    me/frep/vulcan/spigot/Vulcan__m.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    47: athrow         
        //    48: aload           4
        //    50: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    55: astore          6
        //    57: aload           6
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            124
        //    67: aload           6
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          7
        //    76: aload_3        
        //    77: aload           7
        //    79: invokeinterface java/util/function/Predicate.test:(Ljava/lang/Object;)Z
        //    84: aload           5
        //    86: lload_1        
        //    87: lconst_0       
        //    88: lcmp           
        //    89: iflt            97
        //    92: ifnull          125
        //    95: aload           5
        //    97: ifnull          118
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan__m.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   106: athrow         
        //   107: ifeq            119
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan__m.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: iconst_1       
        //   118: ireturn        
        //   119: aload           5
        //   121: ifnonnull       57
        //   124: iconst_0       
        //   125: ireturn        
        //    StackMapTable: 00 0C FF 00 2C 00 05 07 00 21 04 07 00 17 07 00 15 07 00 23 00 01 07 00 0D 03 FC 00 08 07 00 2C FF 00 27 00 07 07 00 21 04 07 00 17 07 00 15 07 00 23 07 00 2C 07 00 04 00 02 01 07 00 23 45 07 00 0D 43 01 45 07 00 0D 03 40 01 00 FA 00 04 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  38     44     44     48     Ljava/lang/UnsupportedOperationException;
        //  76     100    103    107    Ljava/lang/UnsupportedOperationException;
        //  95     110    113    117    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
    
    public static boolean Vulcan_T(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/Collection;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/util/function/Predicate;
        //    25: astore_1       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan__m.a:J
        //    30: lload_2        
        //    31: lxor           
        //    32: lstore_2       
        //    33: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    36: astore          5
        //    38: aload_1        
        //    39: ifnonnull       48
        //    42: iconst_0       
        //    43: ireturn        
        //    44: invokestatic    me/frep/vulcan/spigot/Vulcan__m.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    47: athrow         
        //    48: aload           4
        //    50: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    55: astore          6
        //    57: aload           6
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            124
        //    67: aload           6
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          7
        //    76: aload_1        
        //    77: aload           7
        //    79: invokeinterface java/util/function/Predicate.test:(Ljava/lang/Object;)Z
        //    84: aload           5
        //    86: lload_2        
        //    87: lconst_0       
        //    88: lcmp           
        //    89: ifle            97
        //    92: ifnull          125
        //    95: aload           5
        //    97: ifnull          118
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan__m.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   106: athrow         
        //   107: ifne            119
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan__m.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: iconst_0       
        //   118: ireturn        
        //   119: aload           5
        //   121: ifnonnull       57
        //   124: iconst_1       
        //   125: ireturn        
        //    StackMapTable: 00 0C FF 00 2C 00 05 07 00 21 07 00 17 04 07 00 15 07 00 23 00 01 07 00 0D 03 FC 00 08 07 00 2C FF 00 27 00 07 07 00 21 07 00 17 04 07 00 15 07 00 23 07 00 2C 07 00 04 00 02 01 07 00 23 45 07 00 0D 43 01 45 07 00 0D 03 40 01 00 FA 00 04 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  38     44     44     48     Ljava/lang/UnsupportedOperationException;
        //  76     100    103    107    Ljava/lang/UnsupportedOperationException;
        //  95     110    113    117    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
    
    private Vulcan__m() {
        throw new UnsupportedOperationException(Vulcan__m.b);
    }
    
    static {
        a = Vulcan_a.a(218176555451517729L, 5095380277916174508L, MethodHandles.lookup().lookupClass()).a(228266359325288L);
        final long n = Vulcan__m.a ^ 0x30B97E532249L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        b = a(instance.doFinal("\u00d5´\u0097YZ\u00c3\u008b¿\u00cd\u00f1\u008c\u00fb\u00da\u0019\u008dt\u008d\u00fb4®B\u00ed\u00dc\u00e0\u00ceTb7\u0011\u0092\ru,(U\u00fc\u00f0g^N\u001a6\u00c8/\u0081²-±5|\u0080\"»c{±".getBytes("ISO-8859-1"))).intern();
    }
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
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
