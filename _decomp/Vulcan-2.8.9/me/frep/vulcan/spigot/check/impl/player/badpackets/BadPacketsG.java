// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'G', complexType = "Hotbar", description = "Invalid HeldItemSlot packet.")
public class BadPacketsG extends AbstractCheck
{
    private int Vulcan_J;
    private int Vulcan_c;
    private static final String[] b;
    
    public BadPacketsG(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_J = -1;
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
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          8555729354682
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          27572298920598
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    46: astore          11
        //    48: aload           4
        //    50: lload           7
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_g:([Ljava/lang/Object;)Z
        //    68: aload           11
        //    70: ifnonnull       309
        //    73: ifeq            282
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload_0        
        //    84: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_c:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/helditemslot/WrappedPacketInHeldItemSlot;
        //    94: astore          12
        //    96: aload           12
        //    98: iconst_0       
        //    99: anewarray       Ljava/lang/Object;
        //   102: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/helditemslot/WrappedPacketInHeldItemSlot.Vulcan_X:([Ljava/lang/Object;)I
        //   105: istore          13
        //   107: aload_0        
        //   108: iconst_0       
        //   109: anewarray       Ljava/lang/Object;
        //   112: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_A:([Ljava/lang/Object;)I
        //   115: aload_0        
        //   116: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_c:I
        //   119: lload_2        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: ifle            133
        //   125: isub           
        //   126: aload           11
        //   128: ifnonnull       151
        //   131: bipush          100
        //   133: if_icmpge       154
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: iconst_1       
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: goto            155
        //   154: iconst_0       
        //   155: istore          14
        //   157: aload           11
        //   159: lload_2        
        //   160: lconst_0       
        //   161: lcmp           
        //   162: iflt            279
        //   165: ifnonnull       277
        //   168: iload           13
        //   170: aload_0        
        //   171: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_J:I
        //   174: if_icmpne       271
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: lload_2        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            277
        //   190: iload           14
        //   192: ifne            271
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: aload_0        
        //   203: new             Ljava/lang/StringBuilder;
        //   206: dup            
        //   207: invokespecial   java/lang/StringBuilder.<init>:()V
        //   210: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.b:[Ljava/lang/String;
        //   213: iconst_1       
        //   214: aaload         
        //   215: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   218: iload           13
        //   220: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   223: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.b:[Ljava/lang/String;
        //   226: iconst_0       
        //   227: aaload         
        //   228: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   231: aload_0        
        //   232: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_J:I
        //   235: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   238: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   241: lload           5
        //   243: iconst_2       
        //   244: anewarray       Ljava/lang/Object;
        //   247: dup_x2         
        //   248: dup_x2         
        //   249: pop            
        //   250: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   253: iconst_1       
        //   254: swap           
        //   255: aastore        
        //   256: dup_x1         
        //   257: swap           
        //   258: iconst_0       
        //   259: swap           
        //   260: aastore        
        //   261: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_s:([Ljava/lang/Object;)V
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload_0        
        //   272: iload           13
        //   274: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_J:I
        //   277: aload           11
        //   279: ifnull          331
        //   282: aload           4
        //   284: lload           9
        //   286: iconst_1       
        //   287: anewarray       Ljava/lang/Object;
        //   290: dup_x2         
        //   291: dup_x2         
        //   292: pop            
        //   293: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   296: iconst_0       
        //   297: swap           
        //   298: aastore        
        //   299: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_I:([Ljava/lang/Object;)Z
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: ifeq            331
        //   312: aload_0        
        //   313: aload_0        
        //   314: iconst_0       
        //   315: anewarray       Ljava/lang/Object;
        //   318: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_A:([Ljava/lang/Object;)I
        //   321: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.Vulcan_c:I
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: return         
        //    StackMapTable: 00 16 FF 00 4F 00 08 07 00 02 07 00 3D 04 07 00 25 04 04 04 07 00 3F 00 01 07 00 1D 03 FF 00 31 00 0A 07 00 02 07 00 3D 04 07 00 25 04 04 04 07 00 3F 07 00 4E 01 00 02 01 01 45 07 00 1D 03 43 07 00 1D 43 01 02 40 01 FF 00 18 00 0B 07 00 02 07 00 3D 04 07 00 25 04 04 04 07 00 3F 07 00 4E 01 01 00 01 07 00 1D 03 4D 07 00 1D 03 F7 00 40 07 00 1D 03 05 41 07 00 3F F8 00 02 56 07 00 1D 43 01 51 07 00 1D 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  48     76     79     83     Ljava/lang/RuntimeException;
        //  107    136    139    143    Ljava/lang/RuntimeException;
        //  131    144    147    151    Ljava/lang/RuntimeException;
        //  157    177    180    184    Ljava/lang/RuntimeException;
        //  168    195    198    202    Ljava/lang/RuntimeException;
        //  184    264    267    271    Ljava/lang/RuntimeException;
        //  277    302    305    309    Ljava/lang/RuntimeException;
        //  309    324    327    331    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0133:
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
        final int length = (s = "pr\u0014Zh[7?jH\u0005#r\u001a]!").length();
        int char1 = 10;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 120);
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
                                case 0 -> 40;
                                case 1 -> 102;
                                case 2 -> 13;
                                case 3 -> 81;
                                case 4 -> 100;
                                case 5 -> 112;
                                default -> 35;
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
