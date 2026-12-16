// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.noslow;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "No Slow", type = 'A', complexType = "Packet", description = "Placing while digging")
public class NoSlowA extends AbstractCheck
{
    public NoSlowA(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          49197618263586
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          53265413033219
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          94435839078785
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
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_U:()Ljava/lang/String;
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
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_L:([Ljava/lang/Object;)Z
        //    82: ifeq            357
        //    85: aload_0        
        //    86: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_t:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //    96: astore          16
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   102: iconst_0       
        //   103: anewarray       Ljava/lang/Object;
        //   106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   109: iconst_0       
        //   110: anewarray       Ljava/lang/Object;
        //   113: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_L:([Ljava/lang/Object;)Z
        //   116: istore          17
        //   118: aload_0        
        //   119: iconst_2       
        //   120: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   123: dup            
        //   124: iconst_0       
        //   125: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   128: aastore        
        //   129: dup            
        //   130: iconst_1       
        //   131: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   134: aastore        
        //   135: lload           11
        //   137: iconst_2       
        //   138: anewarray       Ljava/lang/Object;
        //   141: dup_x2         
        //   142: dup_x2         
        //   143: pop            
        //   144: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   147: iconst_1       
        //   148: swap           
        //   149: aastore        
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_0       
        //   153: swap           
        //   154: aastore        
        //   155: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_H:([Ljava/lang/Object;)Z
        //   158: istore          18
        //   160: aload           16
        //   162: lload           5
        //   164: iconst_1       
        //   165: anewarray       Ljava/lang/Object;
        //   168: dup_x2         
        //   169: dup_x2         
        //   170: pop            
        //   171: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   174: iconst_0       
        //   175: swap           
        //   176: aastore        
        //   177: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   180: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.RELEASE_USE_ITEM:Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   183: if_acmpne       194
        //   186: iconst_1       
        //   187: goto            195
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: iconst_0       
        //   195: istore          19
        //   197: iload           17
        //   199: aload           15
        //   201: lload_2        
        //   202: lconst_0       
        //   203: lcmp           
        //   204: ifle            224
        //   207: ifnull          222
        //   210: ifeq            342
        //   213: goto            220
        //   216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: iload           19
        //   222: aload           15
        //   224: lload_2        
        //   225: lconst_0       
        //   226: lcmp           
        //   227: ifle            247
        //   230: ifnull          245
        //   233: ifeq            342
        //   236: goto            243
        //   239: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: iload           18
        //   245: aload           15
        //   247: ifnull          309
        //   250: ifne            342
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: aload_0        
        //   261: lload_2        
        //   262: lconst_0       
        //   263: lcmp           
        //   264: ifle            313
        //   267: aload           15
        //   269: ifnull          313
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: lload           13
        //   281: iconst_1       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   291: iconst_0       
        //   292: swap           
        //   293: aastore        
        //   294: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_p:([Ljava/lang/Object;)D
        //   297: aload_0        
        //   298: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_A:D
        //   301: dcmpl          
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: ifle            357
        //   312: aload_0        
        //   313: lload           7
        //   315: iconst_1       
        //   316: anewarray       Ljava/lang/Object;
        //   319: dup_x2         
        //   320: dup_x2         
        //   321: pop            
        //   322: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   325: iconst_0       
        //   326: swap           
        //   327: aastore        
        //   328: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_x:([Ljava/lang/Object;)V
        //   331: lload_2        
        //   332: lconst_0       
        //   333: lcmp           
        //   334: ifle            350
        //   337: aload           15
        //   339: ifnonnull       357
        //   342: aload_0        
        //   343: iconst_0       
        //   344: anewarray       Ljava/lang/Object;
        //   347: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.Vulcan_f:([Ljava/lang/Object;)V
        //   350: goto            357
        //   353: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   356: athrow         
        //   357: return         
        //    StackMapTable: 00 16 FF 00 BE 00 0D 07 00 02 07 00 63 04 07 00 1E 04 04 04 04 04 07 00 65 07 00 57 01 01 00 01 07 00 16 03 40 01 FF 00 14 00 0E 07 00 02 07 00 63 04 07 00 1E 04 04 04 04 04 07 00 65 07 00 57 01 01 01 00 01 07 00 16 03 41 01 FF 00 01 00 0E 07 00 02 07 00 63 04 07 00 1E 04 04 04 04 04 07 00 65 07 00 57 01 01 01 00 02 01 07 00 65 4E 07 00 16 03 41 01 FF 00 01 00 0E 07 00 02 07 00 63 04 07 00 1E 04 04 04 04 04 07 00 65 07 00 57 01 01 01 00 02 01 07 00 65 48 07 00 16 03 4E 07 00 16 43 07 00 02 59 07 00 16 43 01 43 07 00 02 1C 07 42 07 00 16 FF 00 03 00 0A 07 00 02 07 00 63 04 07 00 1E 04 04 04 04 04 07 00 65 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  160    190    190    194    Ljava/lang/RuntimeException;
        //  197    213    216    220    Ljava/lang/RuntimeException;
        //  222    236    239    243    Ljava/lang/RuntimeException;
        //  245    253    256    260    Ljava/lang/RuntimeException;
        //  250    272    275    279    Ljava/lang/RuntimeException;
        //  260    302    305    309    Ljava/lang/RuntimeException;
        //  313    350    353    357    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0260:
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
}
