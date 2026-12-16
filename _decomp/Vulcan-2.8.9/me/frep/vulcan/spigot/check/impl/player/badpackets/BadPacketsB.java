// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'B', complexType = "Sequence", description = "More than 20 flying packets in a row.")
public class BadPacketsB extends AbstractCheck
{
    private int Vulcan_g;
    private static final String b;
    
    public BadPacketsB(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          56857080497635
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          38415638806639
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          99927444616179
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    52: astore          13
        //    54: aload_2        
        //    55: lload           7
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    73: aload           13
        //    75: ifnonnull       349
        //    78: ifeq            323
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying;
        //    99: astore          14
        //   101: aload           13
        //   103: ifnonnull       175
        //   106: aload           14
        //   108: iconst_0       
        //   109: anewarray       Ljava/lang/Object;
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_z:([Ljava/lang/Object;)Z
        //   115: ifne            163
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   136: invokeinterface org/bukkit/entity/Player.isInsideVehicle:()Z
        //   141: aload           13
        //   143: ifnonnull       216
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: ifeq            176
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: aload_0        
        //   164: iconst_0       
        //   165: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_g:I
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: return         
        //   176: aload_0        
        //   177: iconst_2       
        //   178: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   181: dup            
        //   182: iconst_0       
        //   183: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   186: aastore        
        //   187: dup            
        //   188: iconst_1       
        //   189: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   192: aastore        
        //   193: lload           11
        //   195: iconst_2       
        //   196: anewarray       Ljava/lang/Object;
        //   199: dup_x2         
        //   200: dup_x2         
        //   201: pop            
        //   202: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   205: iconst_1       
        //   206: swap           
        //   207: aastore        
        //   208: dup_x1         
        //   209: swap           
        //   210: iconst_0       
        //   211: swap           
        //   212: aastore        
        //   213: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_H:([Ljava/lang/Object;)Z
        //   216: istore          15
        //   218: aload_0        
        //   219: dup            
        //   220: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_g:I
        //   223: iconst_1       
        //   224: iadd           
        //   225: dup_x1         
        //   226: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_g:I
        //   229: lload_3        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            261
        //   235: aload           13
        //   237: ifnonnull       261
        //   240: bipush          20
        //   242: if_icmple       318
        //   245: goto            252
        //   248: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: iload           15
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: ifne            318
        //   264: aload_0        
        //   265: new             Ljava/lang/StringBuilder;
        //   268: dup            
        //   269: invokespecial   java/lang/StringBuilder.<init>:()V
        //   272: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.b:Ljava/lang/String;
        //   275: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   278: aload_0        
        //   279: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_g:I
        //   282: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   285: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   288: lload           9
        //   290: iconst_2       
        //   291: anewarray       Ljava/lang/Object;
        //   294: dup_x2         
        //   295: dup_x2         
        //   296: pop            
        //   297: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   300: iconst_1       
        //   301: swap           
        //   302: aastore        
        //   303: dup_x1         
        //   304: swap           
        //   305: iconst_0       
        //   306: swap           
        //   307: aastore        
        //   308: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_s:([Ljava/lang/Object;)V
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: aload           13
        //   320: ifnull          364
        //   323: aload_2        
        //   324: lload           5
        //   326: iconst_1       
        //   327: anewarray       Ljava/lang/Object;
        //   330: dup_x2         
        //   331: dup_x2         
        //   332: pop            
        //   333: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   336: iconst_0       
        //   337: swap           
        //   338: aastore        
        //   339: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_k:([Ljava/lang/Object;)Z
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: ifeq            364
        //   352: aload_0        
        //   353: iconst_0       
        //   354: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.Vulcan_g:I
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: return         
        //    StackMapTable: 00 17 FF 00 54 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3E 00 01 07 00 1A 03 FF 00 20 00 0A 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3E 07 00 4E 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 47 07 00 1A 03 00 67 01 FF 00 1F 00 0B 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3E 07 00 4E 01 00 01 07 00 1A 03 44 07 00 1A 43 01 74 07 00 1A 03 F9 00 04 55 07 00 1A 43 01 4A 07 00 1A 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  101    118    121    125    Ljava/lang/RuntimeException;
        //  106    146    149    153    Ljava/lang/RuntimeException;
        //  125    156    159    163    Ljava/lang/RuntimeException;
        //  153    168    171    175    Ljava/lang/RuntimeException;
        //  218    245    248    252    Ljava/lang/RuntimeException;
        //  240    254    257    261    Ljava/lang/RuntimeException;
        //  261    311    314    318    Ljava/lang/RuntimeException;
        //  318    342    345    349    Ljava/lang/RuntimeException;
        //  349    357    360    364    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0125:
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
        final int n = n2 = (n3 = 67);
        final char[] charArray = "&z(C\u0017\u0012\u001e".toCharArray();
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
                        case 0 -> 22;
                        case 1 -> 77;
                        case 2 -> 25;
                        case 3 -> 101;
                        case 4 -> 53;
                        case 5 -> 58;
                        default -> 96;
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
