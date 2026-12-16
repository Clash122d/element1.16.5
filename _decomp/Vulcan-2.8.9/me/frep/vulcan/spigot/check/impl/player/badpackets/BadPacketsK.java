// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'K', complexType = "Sneak", description = "Sending EntityAction packets too quickly")
public class BadPacketsK extends AbstractCheck
{
    private long Vulcan_r;
    private static final String b;
    
    public BadPacketsK(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_r = -1L;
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
        //    29: ldc2_w          69226156387839
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          5205288039344
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           7
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_y:([Ljava/lang/Object;)Z
        //    82: ifeq            355
        //    85: aload_0        
        //    86: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction;
        //    96: astore          16
        //    98: aload           16
        //   100: lload           9
        //   102: iconst_1       
        //   103: anewarray       Ljava/lang/Object;
        //   106: dup_x2         
        //   107: dup_x2         
        //   108: pop            
        //   109: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   112: iconst_0       
        //   113: swap           
        //   114: aastore        
        //   115: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   118: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.START_SNEAKING:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   121: if_acmpeq       131
        //   124: goto            355
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: invokestatic    java/lang/System.currentTimeMillis:()J
        //   134: lstore          17
        //   136: lload           17
        //   138: aload_0        
        //   139: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_r:J
        //   142: lsub           
        //   143: lstore          19
        //   145: aload_0        
        //   146: iconst_1       
        //   147: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   150: dup            
        //   151: iconst_0       
        //   152: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   155: aastore        
        //   156: lload           11
        //   158: iconst_2       
        //   159: anewarray       Ljava/lang/Object;
        //   162: dup_x2         
        //   163: dup_x2         
        //   164: pop            
        //   165: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   168: iconst_1       
        //   169: swap           
        //   170: aastore        
        //   171: dup_x1         
        //   172: swap           
        //   173: iconst_0       
        //   174: swap           
        //   175: aastore        
        //   176: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_H:([Ljava/lang/Object;)Z
        //   179: istore          21
        //   181: lload           19
        //   183: ldc2_w          90
        //   186: lcmp           
        //   187: aload           15
        //   189: lload_2        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: iflt            218
        //   195: ifnonnull       210
        //   198: ifge            334
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: iload           21
        //   210: lload_2        
        //   211: lconst_0       
        //   212: lcmp           
        //   213: ifle            274
        //   216: aload           15
        //   218: ifnonnull       274
        //   221: ifne            334
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: aload_0        
        //   232: aload           15
        //   234: ifnonnull       350
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: lload           13
        //   246: iconst_1       
        //   247: anewarray       Ljava/lang/Object;
        //   250: dup_x2         
        //   251: dup_x2         
        //   252: pop            
        //   253: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   256: iconst_0       
        //   257: swap           
        //   258: aastore        
        //   259: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_p:([Ljava/lang/Object;)D
        //   262: aload_0        
        //   263: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_A:D
        //   266: dcmpl          
        //   267: goto            274
        //   270: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   273: athrow         
        //   274: ifle            349
        //   277: aload_0        
        //   278: new             Ljava/lang/StringBuilder;
        //   281: dup            
        //   282: invokespecial   java/lang/StringBuilder.<init>:()V
        //   285: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.b:Ljava/lang/String;
        //   288: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   291: lload           19
        //   293: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   296: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   299: lload           5
        //   301: iconst_2       
        //   302: anewarray       Ljava/lang/Object;
        //   305: dup_x2         
        //   306: dup_x2         
        //   307: pop            
        //   308: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   311: iconst_1       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_0       
        //   317: swap           
        //   318: aastore        
        //   319: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_s:([Ljava/lang/Object;)V
        //   322: aload           15
        //   324: ifnull          349
        //   327: goto            334
        //   330: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   333: athrow         
        //   334: aload_0        
        //   335: iconst_0       
        //   336: anewarray       Ljava/lang/Object;
        //   339: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_f:([Ljava/lang/Object;)V
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: aload_0        
        //   350: lload           17
        //   352: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsK.Vulcan_r:J
        //   355: return         
        //    StackMapTable: 00 12 FF 00 7F 00 0B 07 00 02 07 00 58 04 07 00 26 04 04 04 04 04 07 00 5A 07 00 4C 00 01 07 00 1E 03 FF 00 48 00 0E 07 00 02 07 00 58 04 07 00 26 04 04 04 04 04 07 00 5A 07 00 4C 04 04 01 00 01 07 00 1E 03 41 01 FF 00 07 00 0E 07 00 02 07 00 58 04 07 00 26 04 04 04 04 04 07 00 5A 07 00 4C 04 04 01 00 02 01 07 00 5A 48 07 00 1E 03 48 07 00 1E 43 07 00 02 59 07 00 1E 43 01 77 07 00 1E 03 4A 07 00 1E 03 40 07 00 02 FF 00 04 00 0A 07 00 02 07 00 58 04 07 00 26 04 04 04 04 04 07 00 5A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  98     127    127    131    Ljava/lang/RuntimeException;
        //  181    201    204    208    Ljava/lang/RuntimeException;
        //  210    224    227    231    Ljava/lang/RuntimeException;
        //  221    237    240    244    Ljava/lang/RuntimeException;
        //  231    267    270    274    Ljava/lang/RuntimeException;
        //  274    327    330    334    Ljava/lang/RuntimeException;
        //  277    342    345    349    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0231:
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
        final int n = n2 = (n3 = 17);
        final char[] charArray = "b+\u001b\ruW".toCharArray();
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
                        case 0 -> 23;
                        case 1 -> 95;
                        case 2 -> 102;
                        case 3 -> 125;
                        case 4 -> 29;
                        case 5 -> 123;
                        default -> 15;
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
