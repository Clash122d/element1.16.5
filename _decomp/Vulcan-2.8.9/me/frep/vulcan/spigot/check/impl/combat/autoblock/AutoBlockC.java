// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoblock;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Block", type = 'C', complexType = "Order", description = "Attacked while sending BlockDig packet.")
public class AutoBlockC extends AbstractCheck
{
    private static final String b;
    
    public AutoBlockC(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          87751047727932
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          53265413033219
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          46507136319829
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan__:()[I
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           9
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    80: ifeq            368
        //    83: aload_0        
        //    84: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //    94: astore          16
        //    96: aload           16
        //    98: lload           5
        //   100: iconst_1       
        //   101: anewarray       Ljava/lang/Object;
        //   104: dup_x2         
        //   105: dup_x2         
        //   106: pop            
        //   107: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   110: iconst_0       
        //   111: swap           
        //   112: aastore        
        //   113: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   119: if_acmpne       368
        //   122: aload_0        
        //   123: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   133: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   138: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   141: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   144: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.b:Ljava/lang/String;
        //   147: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   150: istore          17
        //   152: aload_0        
        //   153: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   156: iconst_0       
        //   157: anewarray       Ljava/lang/Object;
        //   160: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_o:([Ljava/lang/Object;)Z
        //   170: istore          18
        //   172: aload_0        
        //   173: iconst_1       
        //   174: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   177: dup            
        //   178: iconst_0       
        //   179: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   182: aastore        
        //   183: lload           11
        //   185: iconst_2       
        //   186: anewarray       Ljava/lang/Object;
        //   189: dup_x2         
        //   190: dup_x2         
        //   191: pop            
        //   192: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   195: iconst_1       
        //   196: swap           
        //   197: aastore        
        //   198: dup_x1         
        //   199: swap           
        //   200: iconst_0       
        //   201: swap           
        //   202: aastore        
        //   203: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_H:([Ljava/lang/Object;)Z
        //   206: istore          19
        //   208: iload           18
        //   210: aload           15
        //   212: lload_3        
        //   213: lconst_0       
        //   214: lcmp           
        //   215: iflt            235
        //   218: ifnonnull       233
        //   221: ifeq            353
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: iload           17
        //   233: aload           15
        //   235: lload_3        
        //   236: lconst_0       
        //   237: lcmp           
        //   238: ifle            258
        //   241: ifnonnull       256
        //   244: ifeq            353
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: iload           19
        //   256: aload           15
        //   258: ifnonnull       320
        //   261: ifne            353
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload_0        
        //   272: lload_3        
        //   273: lconst_0       
        //   274: lcmp           
        //   275: ifle            324
        //   278: aload           15
        //   280: ifnonnull       324
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: lload           13
        //   292: iconst_1       
        //   293: anewarray       Ljava/lang/Object;
        //   296: dup_x2         
        //   297: dup_x2         
        //   298: pop            
        //   299: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   302: iconst_0       
        //   303: swap           
        //   304: aastore        
        //   305: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_p:([Ljava/lang/Object;)D
        //   308: aload_0        
        //   309: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_A:D
        //   312: dcmpl          
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: ifle            368
        //   323: aload_0        
        //   324: lload           7
        //   326: iconst_1       
        //   327: anewarray       Ljava/lang/Object;
        //   330: dup_x2         
        //   331: dup_x2         
        //   332: pop            
        //   333: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   336: iconst_0       
        //   337: swap           
        //   338: aastore        
        //   339: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_x:([Ljava/lang/Object;)V
        //   342: lload_3        
        //   343: lconst_0       
        //   344: lcmp           
        //   345: iflt            361
        //   348: aload           15
        //   350: ifnull          368
        //   353: aload_0        
        //   354: iconst_0       
        //   355: anewarray       Ljava/lang/Object;
        //   358: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.Vulcan_f:([Ljava/lang/Object;)V
        //   361: goto            368
        //   364: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   367: athrow         
        //   368: return         
        //    StackMapTable: 00 13 FF 00 E3 00 0E 07 00 02 07 00 82 07 00 20 04 04 04 04 04 04 07 00 84 07 00 46 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0E 07 00 02 07 00 82 07 00 20 04 04 04 04 04 04 07 00 84 07 00 46 01 01 01 00 02 01 07 00 84 4E 07 00 18 03 41 01 FF 00 01 00 0E 07 00 02 07 00 82 07 00 20 04 04 04 04 04 04 07 00 84 07 00 46 01 01 01 00 02 01 07 00 84 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 1C 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 82 07 00 20 04 04 04 04 04 04 07 00 84 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  208    224    227    231    Ljava/lang/RuntimeException;
        //  233    247    250    254    Ljava/lang/RuntimeException;
        //  256    264    267    271    Ljava/lang/RuntimeException;
        //  261    283    286    290    Ljava/lang/RuntimeException;
        //  271    313    316    320    Ljava/lang/RuntimeException;
        //  324    361    364    368    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0271:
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
        final int n = n2 = (n3 = 119);
        final char[] charArray = "?/f8\u000f".toCharArray();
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
                        case 0 -> 27;
                        case 1 -> 15;
                        case 2 -> 94;
                        case 3 -> 29;
                        case 4 -> 60;
                        case 5 -> 32;
                        default -> 48;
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
