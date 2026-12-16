// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.Vulcan_sR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'S', complexType = "Distinct", description = "Checks for amount of distinct delays.")
public class AutoClickerS extends AbstractCheck
{
    private final Vulcan_sR Vulcan_R;
    private static final String b;
    
    public AutoClickerS(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_R = new Vulcan_sR(25);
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
        //    28: ldc2_w          84912472943740
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          111366497619682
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_c:()Z
        //    59: istore          15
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
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    80: iload           15
        //    82: ifeq            148
        //    85: ifeq            433
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iload           15
        //    98: ifeq            152
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_1       
        //   109: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   112: dup            
        //   113: iconst_0       
        //   114: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   117: aastore        
        //   118: lload           11
        //   120: iconst_2       
        //   121: anewarray       Ljava/lang/Object;
        //   124: dup_x2         
        //   125: dup_x2         
        //   126: pop            
        //   127: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   130: iconst_1       
        //   131: swap           
        //   132: aastore        
        //   133: dup_x1         
        //   134: swap           
        //   135: iconst_0       
        //   136: swap           
        //   137: aastore        
        //   138: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_H:([Ljava/lang/Object;)Z
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: ifne            433
        //   151: aload_0        
        //   152: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   155: iconst_0       
        //   156: anewarray       Ljava/lang/Object;
        //   159: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   169: lstore          16
        //   171: lload           16
        //   173: ldc2_w          5000
        //   176: lcmp           
        //   177: iload           15
        //   179: lload_3        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: iflt            247
        //   185: ifeq            245
        //   188: ifle            210
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_R:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   202: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.clear:()V
        //   205: return         
        //   206: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: aload_0        
        //   211: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_R:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   214: lload           16
        //   216: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   219: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   222: pop            
        //   223: aload_0        
        //   224: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_R:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   227: lload           9
        //   229: iconst_1       
        //   230: anewarray       Ljava/lang/Object;
        //   233: dup_x2         
        //   234: dup_x2         
        //   235: pop            
        //   236: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   239: iconst_0       
        //   240: swap           
        //   241: aastore        
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.Vulcan_Z:([Ljava/lang/Object;)Z
        //   245: iload           15
        //   247: ifeq            283
        //   250: ifeq            433
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: aload_0        
        //   261: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_R:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   264: iconst_1       
        //   265: anewarray       Ljava/lang/Object;
        //   268: dup_x1         
        //   269: swap           
        //   270: iconst_0       
        //   271: swap           
        //   272: aastore        
        //   273: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_l:([Ljava/lang/Object;)I
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: istore          18
        //   285: iload           18
        //   287: iload           15
        //   289: lload_3        
        //   290: lconst_0       
        //   291: lcmp           
        //   292: ifle            300
        //   295: ifeq            359
        //   298: bipush          6
        //   300: if_icmpge       418
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: aload_0        
        //   311: lload_3        
        //   312: lconst_0       
        //   313: lcmp           
        //   314: ifle            363
        //   317: iload           15
        //   319: ifeq            363
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: lload           13
        //   331: iconst_1       
        //   332: anewarray       Ljava/lang/Object;
        //   335: dup_x2         
        //   336: dup_x2         
        //   337: pop            
        //   338: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   341: iconst_0       
        //   342: swap           
        //   343: aastore        
        //   344: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_p:([Ljava/lang/Object;)D
        //   347: aload_0        
        //   348: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_A:D
        //   351: dcmpl          
        //   352: goto            359
        //   355: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   358: athrow         
        //   359: ifle            433
        //   362: aload_0        
        //   363: new             Ljava/lang/StringBuilder;
        //   366: dup            
        //   367: invokespecial   java/lang/StringBuilder.<init>:()V
        //   370: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.b:Ljava/lang/String;
        //   373: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   376: iload           18
        //   378: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   381: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   384: lload           5
        //   386: iconst_2       
        //   387: anewarray       Ljava/lang/Object;
        //   390: dup_x2         
        //   391: dup_x2         
        //   392: pop            
        //   393: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   396: iconst_1       
        //   397: swap           
        //   398: aastore        
        //   399: dup_x1         
        //   400: swap           
        //   401: iconst_0       
        //   402: swap           
        //   403: aastore        
        //   404: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_s:([Ljava/lang/Object;)V
        //   407: lload_3        
        //   408: lconst_0       
        //   409: lcmp           
        //   410: iflt            426
        //   413: iload           15
        //   415: ifne            433
        //   418: aload_0        
        //   419: iconst_0       
        //   420: anewarray       Ljava/lang/Object;
        //   423: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.Vulcan_f:([Ljava/lang/Object;)V
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   432: athrow         
        //   433: return         
        //    StackMapTable: 00 1D FF 00 5B 00 0A 07 00 02 07 00 45 07 00 29 04 04 04 04 04 04 01 00 01 07 00 21 03 48 07 00 21 43 07 00 02 63 07 00 21 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 45 07 00 29 04 04 04 04 04 04 01 04 00 01 07 00 21 03 47 07 00 21 03 62 01 FF 00 01 00 0B 07 00 02 07 00 45 07 00 29 04 04 04 04 04 04 01 04 00 02 01 01 48 07 00 21 03 52 07 00 21 43 01 FF 00 10 00 0C 07 00 02 07 00 45 07 00 29 04 04 04 04 04 04 01 04 01 00 02 01 01 45 07 00 21 03 4E 07 00 21 43 07 00 02 59 07 00 21 43 01 43 07 00 02 36 07 42 07 00 21 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     101    104    108    Ljava/lang/RuntimeException;
        //  95     141    144    148    Ljava/lang/RuntimeException;
        //  171    191    194    198    Ljava/lang/RuntimeException;
        //  188    206    206    210    Ljava/lang/RuntimeException;
        //  245    253    256    260    Ljava/lang/RuntimeException;
        //  250    276    279    283    Ljava/lang/RuntimeException;
        //  285    303    306    310    Ljava/lang/RuntimeException;
        //  298    322    325    329    Ljava/lang/RuntimeException;
        //  310    352    355    359    Ljava/lang/RuntimeException;
        //  363    426    429    433    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
        final int n = n2 = (n3 = 100);
        final char[] charArray = "\u0016\u0007!92\u0004\u0003\u0006S".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0127: {
                if (length > 1) {
                    break Label_0127;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 22;
                        case 1 -> 10;
                        case 2 -> 54;
                        case 3 -> 41;
                        case 4 -> 63;
                        case 5 -> 14;
                        default -> 4;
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
