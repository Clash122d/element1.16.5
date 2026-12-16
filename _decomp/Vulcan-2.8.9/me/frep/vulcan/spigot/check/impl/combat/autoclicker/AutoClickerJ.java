// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.List;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'J', complexType = "Range", description = "Impossible consistency.")
public class AutoClickerJ extends AbstractCheck
{
    private final List Vulcan_E;
    private static final String b;
    
    public AutoClickerJ(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_E = Lists.newArrayList();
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
        //    29: ldc2_w          84912472943740
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_c:()Z
        //    53: istore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    75: iload           13
        //    77: ifeq            143
        //    80: ifeq            473
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifeq            147
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_1       
        //   104: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   107: dup            
        //   108: iconst_0       
        //   109: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   112: aastore        
        //   113: lload           9
        //   115: iconst_2       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x2         
        //   120: dup_x2         
        //   121: pop            
        //   122: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   125: iconst_1       
        //   126: swap           
        //   127: aastore        
        //   128: dup_x1         
        //   129: swap           
        //   130: iconst_0       
        //   131: swap           
        //   132: aastore        
        //   133: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_H:([Ljava/lang/Object;)Z
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: ifne            473
        //   146: aload_0        
        //   147: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   164: lstore          14
        //   166: lload           14
        //   168: ldc2_w          5000
        //   171: lcmp           
        //   172: iload           13
        //   174: lload_2        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: ifle            251
        //   180: ifeq            249
        //   183: ifle            207
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   197: invokeinterface java/util/List.clear:()V
        //   202: return         
        //   203: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   211: lload           14
        //   213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   216: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   221: lload_2        
        //   222: lconst_0       
        //   223: lcmp           
        //   224: iflt            242
        //   227: pop            
        //   228: aload_0        
        //   229: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   232: iload           13
        //   234: ifeq            288
        //   237: invokeinterface java/util/List.size:()I
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: bipush          10
        //   251: if_icmpne       473
        //   254: aload_0        
        //   255: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   258: invokestatic    java/util/Collections.sort:(Ljava/util/List;)V
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   265: aload_0        
        //   266: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   269: invokeinterface java/util/List.size:()I
        //   274: iconst_1       
        //   275: isub           
        //   276: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: checkcast       Ljava/lang/Long;
        //   291: invokevirtual   java/lang/Long.longValue:()J
        //   294: aload_0        
        //   295: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   298: iconst_0       
        //   299: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   304: checkcast       Ljava/lang/Long;
        //   307: invokevirtual   java/lang/Long.longValue:()J
        //   310: lsub           
        //   311: lstore          16
        //   313: lload           16
        //   315: ldc2_w          50
        //   318: lcmp           
        //   319: lload_2        
        //   320: lconst_0       
        //   321: lcmp           
        //   322: iflt            383
        //   325: iload           13
        //   327: ifeq            383
        //   330: ifge            449
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: aload_0        
        //   341: iload           13
        //   343: ifeq            465
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: lload           11
        //   355: iconst_1       
        //   356: anewarray       Ljava/lang/Object;
        //   359: dup_x2         
        //   360: dup_x2         
        //   361: pop            
        //   362: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   365: iconst_0       
        //   366: swap           
        //   367: aastore        
        //   368: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_p:([Ljava/lang/Object;)D
        //   371: aload_0        
        //   372: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_A:D
        //   375: dcmpl          
        //   376: goto            383
        //   379: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   382: athrow         
        //   383: lload_2        
        //   384: lconst_0       
        //   385: lcmp           
        //   386: iflt            439
        //   389: ifle            464
        //   392: aload_0        
        //   393: new             Ljava/lang/StringBuilder;
        //   396: dup            
        //   397: invokespecial   java/lang/StringBuilder.<init>:()V
        //   400: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.b:Ljava/lang/String;
        //   403: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   406: lload           16
        //   408: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   411: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   414: lload           5
        //   416: iconst_2       
        //   417: anewarray       Ljava/lang/Object;
        //   420: dup_x2         
        //   421: dup_x2         
        //   422: pop            
        //   423: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   426: iconst_1       
        //   427: swap           
        //   428: aastore        
        //   429: dup_x1         
        //   430: swap           
        //   431: iconst_0       
        //   432: swap           
        //   433: aastore        
        //   434: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_s:([Ljava/lang/Object;)V
        //   437: iload           13
        //   439: ifne            464
        //   442: goto            449
        //   445: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   448: athrow         
        //   449: aload_0        
        //   450: iconst_0       
        //   451: anewarray       Ljava/lang/Object;
        //   454: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_f:([Ljava/lang/Object;)V
        //   457: goto            464
        //   460: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   463: athrow         
        //   464: aload_0        
        //   465: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerJ.Vulcan_E:Ljava/util/List;
        //   468: invokeinterface java/util/List.clear:()V
        //   473: return         
        //    StackMapTable: 00 1E FF 00 56 00 09 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0A 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 00 01 07 00 22 03 49 07 00 22 03 62 01 42 07 00 22 43 01 FF 00 01 00 0A 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 00 02 01 01 60 07 00 22 43 07 00 3A FF 00 2F 00 0B 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 04 00 01 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 01 45 07 00 22 03 4A 07 00 22 03 40 07 00 02 F9 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     136    139    143    Ljava/lang/RuntimeException;
        //  166    186    189    193    Ljava/lang/RuntimeException;
        //  183    203    203    207    Ljava/lang/RuntimeException;
        //  207    242    245    249    Ljava/lang/RuntimeException;
        //  249    281    284    288    Ljava/lang/RuntimeException;
        //  313    333    336    340    Ljava/lang/RuntimeException;
        //  330    346    349    353    Ljava/lang/RuntimeException;
        //  340    376    379    383    Ljava/lang/RuntimeException;
        //  383    442    445    449    Ljava/lang/RuntimeException;
        //  392    457    460    464    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
        final int n = n2 = (n3 = 52);
        final char[] charArray = "\u000fHsj|\u007f".toCharArray();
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
                        case 0 -> 73;
                        case 1 -> 29;
                        case 2 -> 41;
                        case 3 -> 57;
                        case 4 -> 45;
                        case 5 -> 118;
                        default -> 118;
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
