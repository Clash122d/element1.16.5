// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'H', complexType = "Inventory", experimental = false, description = "Attacked while opening inventory.")
public class KillAuraH extends AbstractCheck
{
    private boolean Vulcan_X;
    
    public KillAuraH(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          38415638806639
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73311158974746
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          26090121226561
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          53265413033219
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          46507136319829
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    66: astore          17
        //    68: aload_2        
        //    69: lload           7
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    87: aload           17
        //    89: ifnonnull       145
        //    92: ifeq            119
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: iconst_0       
        //   104: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.Vulcan_X:Z
        //   107: aload           17
        //   109: ifnull          387
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: aload_2        
        //   120: lload           15
        //   122: iconst_1       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   132: iconst_0       
        //   133: swap           
        //   134: aastore        
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: aload           17
        //   147: ifnonnull       242
        //   150: ifeq            216
        //   153: goto            160
        //   156: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   171: astore          18
        //   173: aload           18
        //   175: lload           5
        //   177: iconst_1       
        //   178: anewarray       Ljava/lang/Object;
        //   181: dup_x2         
        //   182: dup_x2         
        //   183: pop            
        //   184: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   187: iconst_0       
        //   188: swap           
        //   189: aastore        
        //   190: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   193: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   196: if_acmpeq       206
        //   199: goto            211
        //   202: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: aload_0        
        //   207: iconst_1       
        //   208: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.Vulcan_X:Z
        //   211: aload           17
        //   213: ifnull          387
        //   216: aload_2        
        //   217: lload           11
        //   219: iconst_1       
        //   220: anewarray       Ljava/lang/Object;
        //   223: dup_x2         
        //   224: dup_x2         
        //   225: pop            
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: iconst_0       
        //   230: swap           
        //   231: aastore        
        //   232: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_R:([Ljava/lang/Object;)Z
        //   235: goto            242
        //   238: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   241: athrow         
        //   242: ifeq            387
        //   245: new             Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand;
        //   248: dup            
        //   249: aload_2        
        //   250: iconst_0       
        //   251: anewarray       Ljava/lang/Object;
        //   254: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   257: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   260: astore          18
        //   262: aload           18
        //   264: iconst_0       
        //   265: anewarray       Ljava/lang/Object;
        //   268: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.Vulcan_K:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand;
        //   271: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand.OPEN_INVENTORY_ACHIEVEMENT:Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand;
        //   274: if_acmpne       387
        //   277: aload_0        
        //   278: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.Vulcan_X:Z
        //   281: aload           17
        //   283: ifnonnull       362
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: ifeq            387
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: aload_0        
        //   304: aload           17
        //   306: lload_3        
        //   307: lconst_0       
        //   308: lcmp           
        //   309: iflt            384
        //   312: ifnonnull       369
        //   315: goto            322
        //   318: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   321: athrow         
        //   322: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   325: iconst_0       
        //   326: anewarray       Ljava/lang/Object;
        //   329: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   332: lload           9
        //   334: iconst_2       
        //   335: anewarray       Ljava/lang/Object;
        //   338: dup_x2         
        //   339: dup_x2         
        //   340: pop            
        //   341: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   344: iconst_1       
        //   345: swap           
        //   346: aastore        
        //   347: dup_x1         
        //   348: swap           
        //   349: iconst_0       
        //   350: swap           
        //   351: aastore        
        //   352: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_E:([Ljava/lang/Object;)Z
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: ifeq            368
        //   365: goto            387
        //   368: aload_0        
        //   369: lload           13
        //   371: iconst_1       
        //   372: anewarray       Ljava/lang/Object;
        //   375: dup_x2         
        //   376: dup_x2         
        //   377: pop            
        //   378: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   381: iconst_0       
        //   382: swap           
        //   383: aastore        
        //   384: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraH.Vulcan_x:([Ljava/lang/Object;)V
        //   387: return         
        //    StackMapTable: 00 1A FF 00 62 00 0B 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 00 01 07 00 1A 03 4C 07 00 1A 03 55 07 00 1A 43 01 4A 07 00 1A 03 FF 00 29 00 0C 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 07 00 56 00 01 07 00 1A 03 04 FA 00 04 55 07 00 1A 43 01 FF 00 2E 00 0C 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 07 00 65 00 01 07 00 1A 43 01 45 07 00 1A 03 4E 07 00 1A 43 07 00 02 63 07 00 1A 43 01 05 40 07 00 02 FF 00 0E 00 0C 07 00 02 07 00 40 07 00 22 04 04 04 04 04 04 04 07 00 42 07 00 65 00 02 07 00 02 07 00 40 FA 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  92     112    115    119    Ljava/lang/RuntimeException;
        //  102    138    141    145    Ljava/lang/RuntimeException;
        //  145    153    156    160    Ljava/lang/RuntimeException;
        //  173    202    202    206    Ljava/lang/RuntimeException;
        //  211    235    238    242    Ljava/lang/RuntimeException;
        //  262    286    289    293    Ljava/lang/RuntimeException;
        //  277    296    299    303    Ljava/lang/RuntimeException;
        //  293    315    318    322    Ljava/lang/RuntimeException;
        //  303    355    358    362    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
