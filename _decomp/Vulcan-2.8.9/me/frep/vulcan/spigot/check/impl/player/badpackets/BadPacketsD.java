// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'D', complexType = "Respawn", description = "Spoofed Respawn packet.")
public class BadPacketsD extends AbstractCheck
{
    private static final String b;
    
    public BadPacketsD(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          38415638806639
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          26090121226561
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
        //    64: lload           9
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_R:([Ljava/lang/Object;)Z
        //    82: aload           15
        //    84: ifnonnull       484
        //    87: ifeq            457
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: new             Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand;
        //   100: dup            
        //   101: aload           4
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   110: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   113: astore          16
        //   115: aload_0        
        //   116: iconst_4       
        //   117: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   120: dup            
        //   121: iconst_0       
        //   122: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   125: aastore        
        //   126: dup            
        //   127: iconst_1       
        //   128: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   131: aastore        
        //   132: dup            
        //   133: iconst_2       
        //   134: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   137: aastore        
        //   138: dup            
        //   139: iconst_3       
        //   140: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   143: aastore        
        //   144: lload           11
        //   146: iconst_2       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x2         
        //   151: dup_x2         
        //   152: pop            
        //   153: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   156: iconst_1       
        //   157: swap           
        //   158: aastore        
        //   159: dup_x1         
        //   160: swap           
        //   161: iconst_0       
        //   162: swap           
        //   163: aastore        
        //   164: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_H:([Ljava/lang/Object;)Z
        //   167: istore          17
        //   169: lload_2        
        //   170: lconst_0       
        //   171: lcmp           
        //   172: ifle            452
        //   175: aload           16
        //   177: iconst_0       
        //   178: anewarray       Ljava/lang/Object;
        //   181: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.Vulcan_K:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand;
        //   184: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand.PERFORM_RESPAWN:Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand;
        //   187: if_acmpne       452
        //   190: iload           17
        //   192: ifeq            209
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: goto            452
        //   205: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: aload_0        
        //   210: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   213: iconst_0       
        //   214: anewarray       Ljava/lang/Object;
        //   217: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   220: invokeinterface org/bukkit/entity/Player.getHealth:()D
        //   225: dstore          18
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //   234: aload           15
        //   236: ifnonnull       314
        //   239: ifeq            308
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: aload_0        
        //   250: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   253: iconst_0       
        //   254: anewarray       Ljava/lang/Object;
        //   257: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   260: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   265: getstatic       org/bukkit/GameRule.DO_IMMEDIATE_RESPAWN:Lorg/bukkit/GameRule;
        //   268: invokeinterface org/bukkit/World.getGameRuleValue:(Lorg/bukkit/GameRule;)Ljava/lang/Object;
        //   273: checkcast       Ljava/lang/Boolean;
        //   276: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   279: aload           15
        //   281: lload_2        
        //   282: lconst_0       
        //   283: lcmp           
        //   284: ifle            316
        //   287: ifnonnull       314
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: ifeq            308
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: return         
        //   308: dload           18
        //   310: ldc2_w          4.0
        //   313: dcmpl          
        //   314: aload           15
        //   316: ifnonnull       378
        //   319: ifle            437
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: aload_0        
        //   330: aload           15
        //   332: lload_2        
        //   333: lconst_0       
        //   334: lcmp           
        //   335: iflt            403
        //   338: ifnonnull       382
        //   341: goto            348
        //   344: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: lload           13
        //   350: iconst_1       
        //   351: anewarray       Ljava/lang/Object;
        //   354: dup_x2         
        //   355: dup_x2         
        //   356: pop            
        //   357: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   360: iconst_0       
        //   361: swap           
        //   362: aastore        
        //   363: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_p:([Ljava/lang/Object;)D
        //   366: aload_0        
        //   367: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_A:D
        //   370: dcmpl          
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: ifle            452
        //   381: aload_0        
        //   382: new             Ljava/lang/StringBuilder;
        //   385: dup            
        //   386: invokespecial   java/lang/StringBuilder.<init>:()V
        //   389: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.b:Ljava/lang/String;
        //   392: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   395: dload           18
        //   397: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   400: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   403: lload           5
        //   405: iconst_2       
        //   406: anewarray       Ljava/lang/Object;
        //   409: dup_x2         
        //   410: dup_x2         
        //   411: pop            
        //   412: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   415: iconst_1       
        //   416: swap           
        //   417: aastore        
        //   418: dup_x1         
        //   419: swap           
        //   420: iconst_0       
        //   421: swap           
        //   422: aastore        
        //   423: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_s:([Ljava/lang/Object;)V
        //   426: aload           15
        //   428: lload_2        
        //   429: lconst_0       
        //   430: lcmp           
        //   431: iflt            454
        //   434: ifnull          452
        //   437: aload_0        
        //   438: iconst_0       
        //   439: anewarray       Ljava/lang/Object;
        //   442: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_f:([Ljava/lang/Object;)V
        //   445: goto            452
        //   448: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   451: athrow         
        //   452: aload           15
        //   454: ifnull          502
        //   457: aload           4
        //   459: lload           7
        //   461: iconst_1       
        //   462: anewarray       Ljava/lang/Object;
        //   465: dup_x2         
        //   466: dup_x2         
        //   467: pop            
        //   468: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   471: iconst_0       
        //   472: swap           
        //   473: aastore        
        //   474: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   477: goto            484
        //   480: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   483: athrow         
        //   484: ifeq            502
        //   487: aload_0        
        //   488: iconst_0       
        //   489: anewarray       Ljava/lang/Object;
        //   492: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.Vulcan_f:([Ljava/lang/Object;)V
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: return         
        //    StackMapTable: 00 20 FF 00 5D 00 0A 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 07 00 3E 00 01 07 00 18 03 FF 00 64 00 0C 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 07 00 3E 07 00 44 01 00 01 07 00 18 03 42 07 00 18 03 FF 00 23 00 0D 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 07 00 3E 07 00 44 01 03 00 01 07 00 18 03 6B 07 00 18 43 01 45 07 00 18 03 00 45 01 FF 00 01 00 0D 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 07 00 3E 07 00 44 01 03 00 02 01 07 00 3E 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 14 00 0D 07 00 02 07 00 3C 04 07 00 20 04 04 04 04 04 07 00 3E 07 00 44 01 03 00 02 07 00 02 07 00 3E 21 4A 07 00 18 FA 00 03 41 07 00 3E F9 00 02 56 07 00 18 43 01 4D 07 00 18 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  169    195    198    202    Ljava/lang/RuntimeException;
        //  190    205    205    209    Ljava/lang/RuntimeException;
        //  227    242    245    249    Ljava/lang/RuntimeException;
        //  239    290    293    297    Ljava/lang/RuntimeException;
        //  249    300    303    307    Ljava/lang/RuntimeException;
        //  314    322    325    329    Ljava/lang/RuntimeException;
        //  319    341    344    348    Ljava/lang/RuntimeException;
        //  329    371    374    378    Ljava/lang/RuntimeException;
        //  382    445    448    452    Ljava/lang/RuntimeException;
        //  452    477    480    484    Ljava/lang/RuntimeException;
        //  484    495    498    502    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0249:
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
        final int n = n2 = (n3 = 61);
        final char[] charArray = "{\u0019@iu\u007fI".toCharArray();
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
                        case 0 -> 46;
                        case 1 -> 65;
                        case 2 -> 28;
                        case 3 -> 56;
                        case 4 -> 60;
                        case 5 -> 42;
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
