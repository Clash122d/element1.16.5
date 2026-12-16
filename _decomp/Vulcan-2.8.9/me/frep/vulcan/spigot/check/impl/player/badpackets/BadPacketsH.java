// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'H', complexType = "Packet Order", description = "Invalid attack packet order.")
public class BadPacketsH extends AbstractCheck
{
    private boolean Vulcan_t;
    private static final String b;
    
    public BadPacketsH(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          38415638806639
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          46507136319829
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          84912472943740
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          101805075176407
        //    60: lxor           
        //    61: lstore          15
        //    63: pop2           
        //    64: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    67: astore          17
        //    69: aload           4
        //    71: lload           11
        //    73: iconst_1       
        //    74: anewarray       Ljava/lang/Object;
        //    77: dup_x2         
        //    78: dup_x2         
        //    79: pop            
        //    80: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    83: iconst_0       
        //    84: swap           
        //    85: aastore        
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    89: aload           17
        //    91: ifnonnull       331
        //    94: ifeq            304
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   108: iconst_0       
        //   109: anewarray       Ljava/lang/Object;
        //   112: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   115: astore          18
        //   117: aload_0        
        //   118: iconst_3       
        //   119: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   122: dup            
        //   123: iconst_0       
        //   124: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   127: aastore        
        //   128: dup            
        //   129: iconst_1       
        //   130: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   133: aastore        
        //   134: dup            
        //   135: iconst_2       
        //   136: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   139: aastore        
        //   140: lload           15
        //   142: iconst_2       
        //   143: anewarray       Ljava/lang/Object;
        //   146: dup_x2         
        //   147: dup_x2         
        //   148: pop            
        //   149: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   152: iconst_1       
        //   153: swap           
        //   154: aastore        
        //   155: dup_x1         
        //   156: swap           
        //   157: iconst_0       
        //   158: swap           
        //   159: aastore        
        //   160: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_H:([Ljava/lang/Object;)Z
        //   163: istore          19
        //   165: lload_2        
        //   166: lconst_0       
        //   167: lcmp           
        //   168: iflt            299
        //   171: aload           18
        //   173: lload           5
        //   175: iconst_1       
        //   176: anewarray       Ljava/lang/Object;
        //   179: dup_x2         
        //   180: dup_x2         
        //   181: pop            
        //   182: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   185: iconst_0       
        //   186: swap           
        //   187: aastore        
        //   188: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   191: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   194: if_acmpne       299
        //   197: iload           19
        //   199: aload           17
        //   201: ifnonnull       249
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: ifeq            227
        //   214: goto            221
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: lload_2        
        //   222: lconst_0       
        //   223: lcmp           
        //   224: ifgt            299
        //   227: aload_0        
        //   228: aload           17
        //   230: lload_2        
        //   231: lconst_0       
        //   232: lcmp           
        //   233: ifle            276
        //   236: ifnonnull       253
        //   239: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_t:Z
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: ifne            299
        //   252: aload_0        
        //   253: new             Ljava/lang/StringBuilder;
        //   256: dup            
        //   257: invokespecial   java/lang/StringBuilder.<init>:()V
        //   260: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.b:Ljava/lang/String;
        //   263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   266: aload_0        
        //   267: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_t:Z
        //   270: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   273: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   276: lload           7
        //   278: iconst_2       
        //   279: anewarray       Ljava/lang/Object;
        //   282: dup_x2         
        //   283: dup_x2         
        //   284: pop            
        //   285: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   288: iconst_1       
        //   289: swap           
        //   290: aastore        
        //   291: dup_x1         
        //   292: swap           
        //   293: iconst_0       
        //   294: swap           
        //   295: aastore        
        //   296: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_s:([Ljava/lang/Object;)V
        //   299: aload           17
        //   301: ifnull          411
        //   304: aload           4
        //   306: lload           13
        //   308: iconst_1       
        //   309: anewarray       Ljava/lang/Object;
        //   312: dup_x2         
        //   313: dup_x2         
        //   314: pop            
        //   315: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   318: iconst_0       
        //   319: swap           
        //   320: aastore        
        //   321: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: lload_2        
        //   332: lconst_0       
        //   333: lcmp           
        //   334: iflt            396
        //   337: aload           17
        //   339: ifnonnull       396
        //   342: ifeq            369
        //   345: goto            352
        //   348: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   351: athrow         
        //   352: aload_0        
        //   353: iconst_1       
        //   354: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_t:Z
        //   357: aload           17
        //   359: ifnull          411
        //   362: goto            369
        //   365: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   368: athrow         
        //   369: aload           4
        //   371: lload           9
        //   373: iconst_1       
        //   374: anewarray       Ljava/lang/Object;
        //   377: dup_x2         
        //   378: dup_x2         
        //   379: pop            
        //   380: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   383: iconst_0       
        //   384: swap           
        //   385: aastore        
        //   386: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   395: athrow         
        //   396: ifeq            411
        //   399: aload_0        
        //   400: iconst_0       
        //   401: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.Vulcan_t:Z
        //   404: goto            411
        //   407: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: return         
        //    StackMapTable: 00 17 FF 00 64 00 0B 07 00 02 07 00 40 04 07 00 22 04 04 04 04 04 04 07 00 42 00 01 07 00 1A 03 FF 00 66 00 0D 07 00 02 07 00 40 04 07 00 22 04 04 04 04 04 04 07 00 42 07 00 61 01 00 01 07 00 1A 43 01 45 07 00 1A 03 05 51 07 00 1A 43 01 43 07 00 02 FF 00 16 00 0D 07 00 02 07 00 40 04 07 00 22 04 04 04 04 04 04 07 00 42 07 00 61 01 00 02 07 00 02 07 00 42 16 F9 00 04 56 07 00 1A 43 01 50 07 00 1A 03 4C 07 00 1A 03 56 07 00 1A 43 01 4A 07 00 1A 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  69     97     100    104    Ljava/lang/RuntimeException;
        //  165    204    207    211    Ljava/lang/RuntimeException;
        //  197    214    217    221    Ljava/lang/RuntimeException;
        //  227    242    245    249    Ljava/lang/RuntimeException;
        //  299    324    327    331    Ljava/lang/RuntimeException;
        //  331    345    348    352    Ljava/lang/RuntimeException;
        //  342    362    365    369    Ljava/lang/RuntimeException;
        //  352    389    392    396    Ljava/lang/RuntimeException;
        //  396    404    407    411    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0352:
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 58);
        final char[] charArray = "J ]\nz\"".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0126: {
                if (length > 1) {
                    break Label_0126;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 3;
                        case 1 -> 109;
                        case 2 -> 18;
                        case 3 -> 94;
                        case 4 -> 39;
                        case 5 -> 37;
                        default -> 1;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
