// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'R', complexType = "Post HeldItemSlot", experimental = false, description = "Post HeldItemSlot packets.")
public class BadPacketsR extends AbstractCheck
{
    private long Vulcan_i;
    private boolean Vulcan_c;
    private static final String b;
    
    public BadPacketsR(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_i = 0L;
        this.Vulcan_c = false;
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
        //    21: ldc2_w          38415638806639
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          8555729354682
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           5
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       431
        //    85: ifeq            405
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: invokestatic    java/lang/System.currentTimeMillis:()J
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_i:J
        //   102: lsub           
        //   103: lstore          16
        //   105: aload_0        
        //   106: iconst_2       
        //   107: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   110: dup            
        //   111: iconst_0       
        //   112: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   115: aastore        
        //   116: dup            
        //   117: iconst_1       
        //   118: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   121: aastore        
        //   122: lload           11
        //   124: iconst_2       
        //   125: anewarray       Ljava/lang/Object;
        //   128: dup_x2         
        //   129: dup_x2         
        //   130: pop            
        //   131: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   134: iconst_1       
        //   135: swap           
        //   136: aastore        
        //   137: dup_x1         
        //   138: swap           
        //   139: iconst_0       
        //   140: swap           
        //   141: aastore        
        //   142: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_H:([Ljava/lang/Object;)Z
        //   145: istore          18
        //   147: aload_0        
        //   148: lload_3        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            394
        //   154: aload           15
        //   156: ifnonnull       394
        //   159: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_c:Z
        //   162: ifeq            393
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: iload           18
        //   174: aload           15
        //   176: lload_3        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: iflt            217
        //   182: ifnonnull       215
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: ifne            393
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: lload           16
        //   204: ldc2_w          40
        //   207: lcmp           
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: aload           15
        //   217: lload_3        
        //   218: lconst_0       
        //   219: lcmp           
        //   220: ifle            257
        //   223: ifnonnull       249
        //   226: ifle            373
        //   229: goto            236
        //   232: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: lload           16
        //   238: ldc2_w          100
        //   241: lcmp           
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: lload_3        
        //   250: lconst_0       
        //   251: lcmp           
        //   252: ifle            313
        //   255: aload           15
        //   257: ifnonnull       313
        //   260: ifge            373
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: aload_0        
        //   271: aload           15
        //   273: ifnonnull       389
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: lload           13
        //   285: iconst_1       
        //   286: anewarray       Ljava/lang/Object;
        //   289: dup_x2         
        //   290: dup_x2         
        //   291: pop            
        //   292: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   295: iconst_0       
        //   296: swap           
        //   297: aastore        
        //   298: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_p:([Ljava/lang/Object;)D
        //   301: aload_0        
        //   302: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_A:D
        //   305: dcmpl          
        //   306: goto            313
        //   309: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: ifle            388
        //   316: aload_0        
        //   317: new             Ljava/lang/StringBuilder;
        //   320: dup            
        //   321: invokespecial   java/lang/StringBuilder.<init>:()V
        //   324: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.b:Ljava/lang/String;
        //   327: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   330: lload           16
        //   332: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   335: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   338: lload           7
        //   340: iconst_2       
        //   341: anewarray       Ljava/lang/Object;
        //   344: dup_x2         
        //   345: dup_x2         
        //   346: pop            
        //   347: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   350: iconst_1       
        //   351: swap           
        //   352: aastore        
        //   353: dup_x1         
        //   354: swap           
        //   355: iconst_0       
        //   356: swap           
        //   357: aastore        
        //   358: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_s:([Ljava/lang/Object;)V
        //   361: aload           15
        //   363: ifnull          388
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: aload_0        
        //   374: iconst_0       
        //   375: anewarray       Ljava/lang/Object;
        //   378: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_f:([Ljava/lang/Object;)V
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: aload_0        
        //   389: iconst_0       
        //   390: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_c:Z
        //   393: aload_0        
        //   394: invokestatic    java/lang/System.currentTimeMillis:()J
        //   397: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_i:J
        //   400: aload           15
        //   402: ifnull          471
        //   405: aload_2        
        //   406: lload           9
        //   408: iconst_1       
        //   409: anewarray       Ljava/lang/Object;
        //   412: dup_x2         
        //   413: dup_x2         
        //   414: pop            
        //   415: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   418: iconst_0       
        //   419: swap           
        //   420: aastore        
        //   421: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_g:([Ljava/lang/Object;)Z
        //   424: goto            431
        //   427: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   430: athrow         
        //   431: ifeq            471
        //   434: invokestatic    java/lang/System.currentTimeMillis:()J
        //   437: aload_0        
        //   438: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_i:J
        //   441: lsub           
        //   442: lstore          16
        //   444: lload_3        
        //   445: lconst_0       
        //   446: lcmp           
        //   447: ifle            464
        //   450: lload           16
        //   452: ldc2_w          5
        //   455: lcmp           
        //   456: ifge            471
        //   459: aload_0        
        //   460: iconst_1       
        //   461: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.Vulcan_c:Z
        //   464: goto            471
        //   467: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   470: athrow         
        //   471: return         
        //    StackMapTable: 00 23 FF 00 5B 00 0A 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 07 00 48 00 01 07 00 22 03 FF 00 48 00 0C 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 07 00 48 04 01 00 01 07 00 22 03 4F 07 00 22 43 01 45 07 00 22 03 48 07 00 22 43 01 FF 00 01 00 0C 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 07 00 48 04 01 00 02 01 07 00 48 4E 07 00 22 03 48 07 00 22 43 01 FF 00 07 00 0C 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 07 00 48 04 01 00 02 01 07 00 48 48 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 07 00 22 03 4A 07 00 22 03 40 07 00 02 03 40 07 00 02 F9 00 0A 55 07 00 22 43 01 FC 00 20 04 42 07 00 22 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  147    165    168    172    Ljava/lang/RuntimeException;
        //  159    185    188    192    Ljava/lang/RuntimeException;
        //  172    195    198    202    Ljava/lang/RuntimeException;
        //  192    208    211    215    Ljava/lang/RuntimeException;
        //  215    229    232    236    Ljava/lang/RuntimeException;
        //  226    242    245    249    Ljava/lang/RuntimeException;
        //  249    263    266    270    Ljava/lang/RuntimeException;
        //  260    276    279    283    Ljava/lang/RuntimeException;
        //  270    306    309    313    Ljava/lang/RuntimeException;
        //  313    366    369    373    Ljava/lang/RuntimeException;
        //  316    381    384    388    Ljava/lang/RuntimeException;
        //  394    424    427    431    Ljava/lang/RuntimeException;
        //  444    464    467    471    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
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
        final int n = n2 = (n3 = 85);
        final char[] charArray = "y9tJcT".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 72;
                        case 1 -> 9;
                        case 2 -> 77;
                        case 3 -> 126;
                        case 4 -> 79;
                        case 5 -> 60;
                        default -> 73;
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
