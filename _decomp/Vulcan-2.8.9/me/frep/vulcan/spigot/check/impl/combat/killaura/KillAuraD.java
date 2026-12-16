// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'D', complexType = "Multi Aura", experimental = false, description = "Attacked two entities at once.")
public class KillAuraD extends AbstractCheck
{
    private int Vulcan_w;
    private int Vulcan_d;
    private static final String[] b;
    
    public KillAuraD(final Vulcan_eR vulcan_eR) {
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
        //    43: ldc2_w          8922562637652
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          46507136319829
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          101805075176407
        //    60: lxor           
        //    61: lstore          15
        //    63: pop2           
        //    64: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    67: astore          17
        //    69: aload           4
        //    71: lload           13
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
        //    91: ifnonnull       416
        //    94: ifeq            389
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   108: iconst_0       
        //   109: anewarray       Ljava/lang/Object;
        //   112: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   115: astore          18
        //   117: aload           18
        //   119: lload           5
        //   121: iconst_1       
        //   122: anewarray       Ljava/lang/Object;
        //   125: dup_x2         
        //   126: dup_x2         
        //   127: pop            
        //   128: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   131: iconst_0       
        //   132: swap           
        //   133: aastore        
        //   134: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   137: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   140: if_acmpeq       148
        //   143: return         
        //   144: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: aload_0        
        //   149: iconst_2       
        //   150: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   153: dup            
        //   154: iconst_0       
        //   155: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   158: aastore        
        //   159: dup            
        //   160: iconst_1       
        //   161: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   164: aastore        
        //   165: lload           15
        //   167: iconst_2       
        //   168: anewarray       Ljava/lang/Object;
        //   171: dup_x2         
        //   172: dup_x2         
        //   173: pop            
        //   174: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   177: iconst_1       
        //   178: swap           
        //   179: aastore        
        //   180: dup_x1         
        //   181: swap           
        //   182: iconst_0       
        //   183: swap           
        //   184: aastore        
        //   185: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_H:([Ljava/lang/Object;)Z
        //   188: istore          19
        //   190: aload           18
        //   192: lload           11
        //   194: iconst_1       
        //   195: anewarray       Ljava/lang/Object;
        //   198: dup_x2         
        //   199: dup_x2         
        //   200: pop            
        //   201: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   204: iconst_0       
        //   205: swap           
        //   206: aastore        
        //   207: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)I
        //   210: istore          20
        //   212: aload           17
        //   214: lload_2        
        //   215: lconst_0       
        //   216: lcmp           
        //   217: ifle            386
        //   220: ifnonnull       384
        //   223: iload           20
        //   225: aload_0        
        //   226: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_w:I
        //   229: if_icmpeq       378
        //   232: goto            239
        //   235: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: iload           19
        //   241: lload_2        
        //   242: lconst_0       
        //   243: lcmp           
        //   244: ifle            305
        //   247: aload           17
        //   249: ifnonnull       305
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: ifne            378
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: lload_2        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: ifle            384
        //   275: aload_0        
        //   276: dup            
        //   277: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_d:I
        //   280: iconst_1       
        //   281: iadd           
        //   282: aload           17
        //   284: ifnonnull       381
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: dup_x1         
        //   295: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_d:I
        //   298: goto            305
        //   301: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   304: athrow         
        //   305: iconst_1       
        //   306: if_icmple       378
        //   309: aload_0        
        //   310: new             Ljava/lang/StringBuilder;
        //   313: dup            
        //   314: invokespecial   java/lang/StringBuilder.<init>:()V
        //   317: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.b:[Ljava/lang/String;
        //   320: iconst_0       
        //   321: aaload         
        //   322: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   325: iload           20
        //   327: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   330: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.b:[Ljava/lang/String;
        //   333: iconst_1       
        //   334: aaload         
        //   335: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   338: aload_0        
        //   339: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_w:I
        //   342: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   345: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   348: lload           7
        //   350: iconst_2       
        //   351: anewarray       Ljava/lang/Object;
        //   354: dup_x2         
        //   355: dup_x2         
        //   356: pop            
        //   357: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   360: iconst_1       
        //   361: swap           
        //   362: aastore        
        //   363: dup_x1         
        //   364: swap           
        //   365: iconst_0       
        //   366: swap           
        //   367: aastore        
        //   368: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_s:([Ljava/lang/Object;)V
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: aload_0        
        //   379: iload           20
        //   381: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_w:I
        //   384: aload           17
        //   386: ifnull          431
        //   389: aload           4
        //   391: lload           9
        //   393: iconst_1       
        //   394: anewarray       Ljava/lang/Object;
        //   397: dup_x2         
        //   398: dup_x2         
        //   399: pop            
        //   400: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   403: iconst_0       
        //   404: swap           
        //   405: aastore        
        //   406: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   409: goto            416
        //   412: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   415: athrow         
        //   416: ifeq            431
        //   419: aload_0        
        //   420: iconst_0       
        //   421: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.Vulcan_d:I
        //   424: goto            431
        //   427: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   430: athrow         
        //   431: return         
        //    StackMapTable: 00 18 FF 00 64 00 0B 07 00 02 07 00 42 04 07 00 25 04 04 04 04 04 04 07 00 44 00 01 07 00 1D 03 FF 00 27 00 0C 07 00 02 07 00 42 04 07 00 25 04 04 04 04 04 04 07 00 44 07 00 54 00 01 07 00 1D 03 FF 00 56 00 0E 07 00 02 07 00 42 04 07 00 25 04 04 04 04 04 04 07 00 44 07 00 54 01 01 00 01 07 00 1D 03 4F 07 00 1D 43 01 45 07 00 1D 03 54 07 00 1D FF 00 03 00 0E 07 00 02 07 00 42 04 07 00 25 04 04 04 04 04 04 07 00 44 07 00 54 01 01 00 02 07 00 02 01 46 07 00 1D 43 01 F7 00 44 07 00 1D 03 FF 00 02 00 0E 07 00 02 07 00 42 04 07 00 25 04 04 04 04 04 04 07 00 44 07 00 54 01 01 00 02 07 00 02 01 02 41 07 00 44 F8 00 02 56 07 00 1D 43 01 4A 07 00 1D 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  69     97     100    104    Ljava/lang/RuntimeException;
        //  117    144    144    148    Ljava/lang/RuntimeException;
        //  212    232    235    239    Ljava/lang/RuntimeException;
        //  223    252    255    259    Ljava/lang/RuntimeException;
        //  239    262    265    269    Ljava/lang/RuntimeException;
        //  259    287    290    294    Ljava/lang/RuntimeException;
        //  269    298    301    305    Ljava/lang/RuntimeException;
        //  305    371    374    378    Ljava/lang/RuntimeException;
        //  384    409    412    416    Ljava/lang/RuntimeException;
        //  416    424    427    431    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0239:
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "\u000e)\u0006\bG!Z\u0016=6\rZ").length();
        int char1 = 3;
        int index = -1;
        Label_0021: {
            break Label_0021;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 1);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 102;
                                case 1 -> 76;
                                case 2 -> 58;
                                case 3 -> 100;
                                case 4 -> 72;
                                case 5 -> 126;
                                default -> 104;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                b2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
