// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'X', complexType = "Post ArmAnimation", experimental = false, description = "Post ArmAnimation packets.")
public class BadPacketsX extends AbstractCheck
{
    private long Vulcan_d;
    private boolean Vulcan_J;
    private static final long b;
    
    public BadPacketsX(final Vulcan_eR vulcan_eR) {
        final long n = BadPacketsX.b ^ 0x8082CAC9BE1L;
        super(vulcan_eR);
        final String vulcan_m = BadPacketsZ.Vulcan_m();
        this.Vulcan_d = 0L;
        final String s = vulcan_m;
        this.Vulcan_J = false;
        if (s != null) {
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
        //    21: ldc2_w          38415638806639
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          53265413033219
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          84912472943740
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
        //    82: ifnonnull       401
        //    85: ifeq            375
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: invokestatic    java/lang/System.currentTimeMillis:()J
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_d:J
        //   102: lsub           
        //   103: lstore          16
        //   105: aload_0        
        //   106: iconst_2       
        //   107: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   110: dup            
        //   111: iconst_0       
        //   112: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   115: aastore        
        //   116: dup            
        //   117: iconst_1       
        //   118: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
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
        //   142: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_H:([Ljava/lang/Object;)Z
        //   145: lload_3        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: ifle            189
        //   151: aload           15
        //   153: ifnonnull       189
        //   156: ifeq            167
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: return         
        //   167: aload_0        
        //   168: lload_3        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: iflt            364
        //   174: aload           15
        //   176: ifnonnull       364
        //   179: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_J:Z
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: lload_3        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: ifle            204
        //   195: ifeq            363
        //   198: lload           16
        //   200: ldc2_w          40
        //   203: lcmp           
        //   204: aload           15
        //   206: lload_3        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: ifle            253
        //   212: ifnonnull       245
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: ifle            343
        //   225: goto            232
        //   228: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: lload           16
        //   234: ldc2_w          100
        //   237: lcmp           
        //   238: goto            245
        //   241: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   244: athrow         
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: iflt            309
        //   251: aload           15
        //   253: ifnonnull       309
        //   256: ifge            343
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: aload_0        
        //   267: aload           15
        //   269: ifnonnull       359
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: lload           13
        //   281: iconst_1       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   291: iconst_0       
        //   292: swap           
        //   293: aastore        
        //   294: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_p:([Ljava/lang/Object;)D
        //   297: aload_0        
        //   298: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_A:D
        //   301: dcmpl          
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: ifle            358
        //   312: aload_0        
        //   313: lload           7
        //   315: iconst_1       
        //   316: anewarray       Ljava/lang/Object;
        //   319: dup_x2         
        //   320: dup_x2         
        //   321: pop            
        //   322: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   325: iconst_0       
        //   326: swap           
        //   327: aastore        
        //   328: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_x:([Ljava/lang/Object;)V
        //   331: aload           15
        //   333: ifnull          358
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: aload_0        
        //   344: iconst_0       
        //   345: anewarray       Ljava/lang/Object;
        //   348: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_f:([Ljava/lang/Object;)V
        //   351: goto            358
        //   354: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   357: athrow         
        //   358: aload_0        
        //   359: iconst_0       
        //   360: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_J:Z
        //   363: aload_0        
        //   364: invokestatic    java/lang/System.currentTimeMillis:()J
        //   367: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_d:J
        //   370: aload           15
        //   372: ifnull          441
        //   375: aload_2        
        //   376: lload           9
        //   378: iconst_1       
        //   379: anewarray       Ljava/lang/Object;
        //   382: dup_x2         
        //   383: dup_x2         
        //   384: pop            
        //   385: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   388: iconst_0       
        //   389: swap           
        //   390: aastore        
        //   391: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //   394: goto            401
        //   397: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   400: athrow         
        //   401: ifeq            441
        //   404: invokestatic    java/lang/System.currentTimeMillis:()J
        //   407: aload_0        
        //   408: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_d:J
        //   411: lsub           
        //   412: lstore          16
        //   414: lload_3        
        //   415: lconst_0       
        //   416: lcmp           
        //   417: ifle            434
        //   420: lload           16
        //   422: ldc2_w          5
        //   425: lcmp           
        //   426: ifge            441
        //   429: aload_0        
        //   430: iconst_1       
        //   431: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.Vulcan_J:Z
        //   434: goto            441
        //   437: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   440: athrow         
        //   441: return         
        //    StackMapTable: 00 22 FF 00 5B 00 0A 07 00 02 07 00 55 07 00 3F 04 04 04 04 04 04 07 00 33 00 01 07 00 37 03 FF 00 42 00 0B 07 00 02 07 00 55 07 00 3F 04 04 04 04 04 04 07 00 33 04 00 01 07 00 37 03 00 51 07 00 37 43 01 4E 01 4D 07 00 37 43 01 45 07 00 37 03 48 07 00 37 43 01 FF 00 07 00 0B 07 00 02 07 00 55 07 00 3F 04 04 04 04 04 04 07 00 33 04 00 02 01 07 00 33 48 07 00 37 03 48 07 00 37 43 07 00 02 59 07 00 37 43 01 5D 07 00 37 03 4A 07 00 37 03 40 07 00 02 03 40 07 00 02 FA 00 0A 55 07 00 37 43 01 FC 00 20 04 42 07 00 37 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  105    159    162    166    Ljava/lang/RuntimeException;
        //  167    182    185    189    Ljava/lang/RuntimeException;
        //  189    215    218    222    Ljava/lang/RuntimeException;
        //  198    225    228    232    Ljava/lang/RuntimeException;
        //  222    238    241    245    Ljava/lang/RuntimeException;
        //  245    259    262    266    Ljava/lang/RuntimeException;
        //  256    272    275    279    Ljava/lang/RuntimeException;
        //  266    302    305    309    Ljava/lang/RuntimeException;
        //  309    336    339    343    Ljava/lang/RuntimeException;
        //  312    351    354    358    Ljava/lang/RuntimeException;
        //  364    394    397    401    Ljava/lang/RuntimeException;
        //  414    434    437    441    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0204:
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
        b = Vulcan_a.a(-4500102524528974614L, 5235203389181651454L, MethodHandles.lookup().lookupClass()).a(202263030959166L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
