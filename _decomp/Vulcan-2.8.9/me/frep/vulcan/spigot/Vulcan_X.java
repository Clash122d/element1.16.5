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
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class Vulcan_x extends Vulcan_j implements CommandExecutor
{
    private static final long b;
    private static final String d;
    
    public boolean onCommand(final CommandSender p0, final Command p1, final String p2, final String[] p3) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          13966609151223
        //     6: lxor           
        //     7: lstore          5
        //     9: lload           5
        //    11: dup2           
        //    12: ldc2_w          113534220793489
        //    15: lxor           
        //    16: lstore          7
        //    18: dup2           
        //    19: ldc2_w          138344933269433
        //    22: lxor           
        //    23: lstore          9
        //    25: pop2           
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_n.Vulcan_V:()Ljava/lang/String;
        //    29: astore          11
        //    31: aload_1        
        //    32: aload           11
        //    34: ifnull          90
        //    37: instanceof      Lorg/bukkit/entity/Player;
        //    40: ifne            89
        //    43: goto            50
        //    46: invokestatic    me/frep/vulcan/spigot/Vulcan_x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: aload_0        
        //    51: aload_1        
        //    52: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qO:Ljava/lang/String;
        //    55: lload           7
        //    57: iconst_3       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_2       
        //    68: swap           
        //    69: aastore        
        //    70: dup_x1         
        //    71: swap           
        //    72: iconst_1       
        //    73: swap           
        //    74: aastore        
        //    75: dup_x1         
        //    76: swap           
        //    77: iconst_0       
        //    78: swap           
        //    79: aastore        
        //    80: invokevirtual   me/frep/vulcan/spigot/Vulcan_x.Vulcan_W:([Ljava/lang/Object;)V
        //    83: iconst_1       
        //    84: ireturn        
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: aload_1        
        //    90: checkcast       Lorg/bukkit/entity/Player;
        //    93: astore          12
        //    95: aload           12
        //    97: getstatic       me/frep/vulcan/spigot/Vulcan_x.d:Ljava/lang/String;
        //   100: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   105: aload           11
        //   107: ifnull          204
        //   110: ifeq            163
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/Vulcan_x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   123: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   126: aload           12
        //   128: lload           9
        //   130: iconst_2       
        //   131: anewarray       Ljava/lang/Object;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_1       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_0       
        //   146: swap           
        //   147: aastore        
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_K:([Ljava/lang/Object;)V
        //   151: aload           11
        //   153: ifnonnull       205
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: aload_0        
        //   164: aload_1        
        //   165: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //   168: lload           7
        //   170: iconst_3       
        //   171: anewarray       Ljava/lang/Object;
        //   174: dup_x2         
        //   175: dup_x2         
        //   176: pop            
        //   177: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   180: iconst_2       
        //   181: swap           
        //   182: aastore        
        //   183: dup_x1         
        //   184: swap           
        //   185: iconst_1       
        //   186: swap           
        //   187: aastore        
        //   188: dup_x1         
        //   189: swap           
        //   190: iconst_0       
        //   191: swap           
        //   192: aastore        
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_x.Vulcan_W:([Ljava/lang/Object;)V
        //   196: iconst_1       
        //   197: goto            204
        //   200: invokestatic    me/frep/vulcan/spigot/Vulcan_x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   203: athrow         
        //   204: ireturn        
        //   205: iconst_1       
        //   206: ireturn        
        //    StackMapTable: 00 0C FF 00 2E 00 09 07 00 02 07 00 25 07 00 27 07 00 29 07 00 2B 04 04 04 07 00 29 00 01 07 00 13 03 62 07 00 13 03 40 07 00 25 FF 00 19 00 0A 07 00 02 07 00 25 07 00 27 07 00 29 07 00 2B 04 04 04 07 00 29 07 00 23 00 01 07 00 13 03 66 07 00 13 03 64 07 00 13 43 01 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  37     85     85     89     Ljava/lang/RuntimeException;
        //  95     113    116    120    Ljava/lang/RuntimeException;
        //  110    156    159    163    Ljava/lang/RuntimeException;
        //  120    197    200    204    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0120:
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
        b = Vulcan_a.a(2856042146611046787L, 4584680285519566731L, MethodHandles.lookup().lookupClass()).a(142101285642126L);
        final long n = Vulcan_x.b ^ 0x111DFCE6502DL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        d = b(instance.doFinal("q\u00df\u0019\u00e3\u0011\u00d6\u0080\u00d0y®\u000f\u001el¹\u0096\u007f".getBytes("ISO-8859-1"))).intern();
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
