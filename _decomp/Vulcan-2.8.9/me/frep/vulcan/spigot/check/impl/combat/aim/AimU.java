// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'U', complexType = "GCD Flaw", description = "GCD bypass.")
public class AimU extends AbstractCheck
{
    private static final String[] b;
    
    public AimU(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          22394429842471
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          61933837691838
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    45: istore          11
        //    47: aload_2        
        //    48: lload           7
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    66: iload           11
        //    68: ifne            96
        //    71: ifeq            400
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: iconst_0       
        //    83: anewarray       Ljava/lang/Object;
        //    86: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimU.Vulcan_j:([Ljava/lang/Object;)I
        //    89: goto            96
        //    92: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: iload           11
        //    98: lload_3        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: iflt            108
        //   104: ifne            154
        //   107: iconst_3       
        //   108: if_icmpge       400
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimU.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   129: lload           9
        //   131: iconst_1       
        //   132: anewarray       Ljava/lang/Object;
        //   135: dup_x2         
        //   136: dup_x2         
        //   137: pop            
        //   138: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   141: iconst_0       
        //   142: swap           
        //   143: aastore        
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_b:([Ljava/lang/Object;)Z
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: istore          12
        //   156: iload           12
        //   158: ifne            168
        //   161: goto            400
        //   164: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimU.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_F:([Ljava/lang/Object;)D
        //   186: dstore          13
        //   188: dload           13
        //   190: d2f            
        //   191: ldc             0.6
        //   193: fmul           
        //   194: ldc             0.2
        //   196: fadd           
        //   197: fstore          15
        //   199: fload           15
        //   201: fload           15
        //   203: fmul           
        //   204: fload           15
        //   206: fmul           
        //   207: ldc             1.2
        //   209: fmul           
        //   210: fstore          16
        //   212: aload_0        
        //   213: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimU.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   216: iconst_0       
        //   217: anewarray       Ljava/lang/Object;
        //   220: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   223: iconst_0       
        //   224: anewarray       Ljava/lang/Object;
        //   227: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //   230: fstore          17
        //   232: aload_0        
        //   233: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimU.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   236: iconst_0       
        //   237: anewarray       Ljava/lang/Object;
        //   240: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   243: iconst_0       
        //   244: anewarray       Ljava/lang/Object;
        //   247: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   250: fstore          18
        //   252: fload           17
        //   254: fload           17
        //   256: fload           16
        //   258: frem           
        //   259: fsub           
        //   260: fstore          19
        //   262: fload           18
        //   264: fload           18
        //   266: fload           16
        //   268: frem           
        //   269: fsub           
        //   270: fstore          20
        //   272: fload           17
        //   274: fload           19
        //   276: fsub           
        //   277: invokestatic    java/lang/Math.abs:(F)F
        //   280: fstore          21
        //   282: fload           18
        //   284: fload           20
        //   286: fsub           
        //   287: invokestatic    java/lang/Math.abs:(F)F
        //   290: fstore          22
        //   292: fload           21
        //   294: ldc             0.01
        //   296: fcmpl          
        //   297: lload_3        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: iflt            330
        //   303: iload           11
        //   305: ifne            330
        //   308: ifeq            333
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: fload           22
        //   320: ldc             0.01
        //   322: fcmpl          
        //   323: goto            330
        //   326: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   329: athrow         
        //   330: ifne            400
        //   333: aload_0        
        //   334: new             Ljava/lang/StringBuilder;
        //   337: dup            
        //   338: invokespecial   java/lang/StringBuilder.<init>:()V
        //   341: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimU.b:[Ljava/lang/String;
        //   344: iconst_1       
        //   345: aaload         
        //   346: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   349: fload           21
        //   351: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   354: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimU.b:[Ljava/lang/String;
        //   357: iconst_0       
        //   358: aaload         
        //   359: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   362: fload           22
        //   364: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   367: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   370: lload           5
        //   372: iconst_2       
        //   373: anewarray       Ljava/lang/Object;
        //   376: dup_x2         
        //   377: dup_x2         
        //   378: pop            
        //   379: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   382: iconst_1       
        //   383: swap           
        //   384: aastore        
        //   385: dup_x1         
        //   386: swap           
        //   387: iconst_0       
        //   388: swap           
        //   389: aastore        
        //   390: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimU.Vulcan_s:([Ljava/lang/Object;)V
        //   393: goto            400
        //   396: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   399: athrow         
        //   400: return         
        //    StackMapTable: 00 12 FF 00 4D 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 01 00 01 07 00 18 03 4A 07 00 18 43 01 FF 00 0B 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 01 00 02 01 01 45 07 00 18 03 5F 07 00 18 43 01 FF 00 09 00 09 07 00 02 07 00 38 07 00 20 04 04 04 04 01 01 00 01 07 00 18 03 FF 00 91 00 12 07 00 02 07 00 38 07 00 20 04 04 04 04 01 01 03 02 02 02 02 02 02 02 02 00 01 07 00 18 03 47 07 00 18 43 01 02 7E 07 00 18 FF 00 03 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     89     92     96     Ljava/lang/RuntimeException;
        //  96     111    114    118    Ljava/lang/RuntimeException;
        //  107    147    150    154    Ljava/lang/RuntimeException;
        //  156    164    164    168    Ljava/lang/RuntimeException;
        //  292    311    314    318    Ljava/lang/RuntimeException;
        //  308    323    326    330    Ljava/lang/RuntimeException;
        //  330    393    396    400    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0108:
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
        final int length = (s = "W-_}\u0013\u0014\u001f\u001e;P4\f,\u0014k)\t\u001d,34PoM").length();
        int char1 = 11;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 55);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0191: {
                        if (length2 > 1) {
                            break Label_0191;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 64;
                                case 1 -> 106;
                                case 2 -> 1;
                                case 3 -> 62;
                                case 4 -> 71;
                                case 5 -> 75;
                                default -> 108;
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
