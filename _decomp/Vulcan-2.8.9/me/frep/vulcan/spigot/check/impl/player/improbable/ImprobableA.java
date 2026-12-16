// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.improbable;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Improbable", type = 'A', complexType = "Combat", description = "Too many combined combat violations.")
public class ImprobableA extends AbstractCheck
{
    private long Vulcan__;
    private static final String b;
    
    public ImprobableA(final Vulcan_eR vulcan_eR) {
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
        //    36: ldc2_w          46507136319829
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableF.Vulcan_I:()I
        //    46: istore          11
        //    48: aload           4
        //    50: lload           9
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    68: ifeq            244
        //    71: aload_0        
        //    72: getfield        me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    75: iconst_0       
        //    76: anewarray       Ljava/lang/Object;
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //    82: astore          12
        //    84: aload           12
        //    86: lload           5
        //    88: iconst_1       
        //    89: anewarray       Ljava/lang/Object;
        //    92: dup_x2         
        //    93: dup_x2         
        //    94: pop            
        //    95: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    98: iconst_0       
        //    99: swap           
        //   100: aastore        
        //   101: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   104: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   107: if_acmpne       244
        //   110: invokestatic    java/lang/System.currentTimeMillis:()J
        //   113: aload_0        
        //   114: getfield        me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.Vulcan__:J
        //   117: lsub           
        //   118: ldc2_w          60000
        //   121: lcmp           
        //   122: iload           11
        //   124: ifne            157
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: ifge            150
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: lload_2        
        //   145: lconst_0       
        //   146: lcmp           
        //   147: ifge            244
        //   150: aload_0        
        //   151: getfield        me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getCombatViolations:()I
        //   157: istore          13
        //   159: iload           11
        //   161: lload_2        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: ifle            172
        //   167: ifne            237
        //   170: iload           13
        //   172: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mv:I
        //   175: if_icmple       244
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: aload_0        
        //   186: new             Ljava/lang/StringBuilder;
        //   189: dup            
        //   190: invokespecial   java/lang/StringBuilder.<init>:()V
        //   193: getstatic       me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.b:Ljava/lang/String;
        //   196: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   199: iload           13
        //   201: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   204: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   207: lload           7
        //   209: iconst_2       
        //   210: anewarray       Ljava/lang/Object;
        //   213: dup_x2         
        //   214: dup_x2         
        //   215: pop            
        //   216: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   219: iconst_1       
        //   220: swap           
        //   221: aastore        
        //   222: dup_x1         
        //   223: swap           
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.Vulcan_s:([Ljava/lang/Object;)V
        //   230: goto            237
        //   233: invokestatic    me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   236: athrow         
        //   237: aload_0        
        //   238: invokestatic    java/lang/System.currentTimeMillis:()J
        //   241: putfield        me/frep/vulcan/spigot/check/impl/player/improbable/ImprobableA.Vulcan__:J
        //   244: return         
        //    StackMapTable: 00 0C FF 00 82 00 09 07 00 02 07 00 59 04 07 00 22 04 04 04 01 07 00 44 00 01 07 00 1A 43 01 45 07 00 1A 03 05 46 01 FF 00 0E 00 0A 07 00 02 07 00 59 04 07 00 22 04 04 04 01 07 00 44 01 00 01 01 48 07 00 1A 03 6F 07 00 1A 03 F9 00 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  84     127    130    134    Ljava/lang/RuntimeException;
        //  110    137    140    144    Ljava/lang/RuntimeException;
        //  159    178    181    185    Ljava/lang/RuntimeException;
        //  170    230    233    237    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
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
        final char[] charArray = "3@p\u0001{\u0013h9@q\u0002n\u000eQ>\\ ".toCharArray();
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
                        case 0 -> 100;
                        case 1 -> 27;
                        case 2 -> 41;
                        case 3 -> 87;
                        case 4 -> 46;
                        case 5 -> 83;
                        default -> 10;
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
