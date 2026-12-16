// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'A', complexType = "Interact", description = "Interacted with the bottom of block.")
public class ScaffoldA extends AbstractCheck
{
    private static final String b;
    
    public ScaffoldA(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          24686935670595
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_p:()Z
        //    46: istore          11
        //    48: aload           4
        //    50: iload           11
        //    52: ifeq            106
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
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_O:([Ljava/lang/Object;)Z
        //    73: ifeq            557
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload           4
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: checkcast       Lorg/bukkit/event/player/PlayerInteractEvent;
        //   109: astore          12
        //   111: aload           12
        //   113: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getAction:()Lorg/bukkit/event/block/Action;
        //   116: getstatic       org/bukkit/event/block/Action.RIGHT_CLICK_BLOCK:Lorg/bukkit/event/block/Action;
        //   119: invokevirtual   org/bukkit/event/block/Action.equals:(Ljava/lang/Object;)Z
        //   122: iload           11
        //   124: lload_2        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: ifle            178
        //   130: ifeq            176
        //   133: ifeq            557
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: invokestatic    java/lang/System.currentTimeMillis:()J
        //   146: aload_0        
        //   147: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_t:([Ljava/lang/Object;)J
        //   164: lsub           
        //   165: ldc2_w          10000
        //   168: lcmp           
        //   169: goto            176
        //   172: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: iload           11
        //   178: ifeq            192
        //   181: ifge            195
        //   184: goto            191
        //   187: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   190: athrow         
        //   191: iconst_1       
        //   192: goto            196
        //   195: iconst_0       
        //   196: istore          13
        //   198: iload           13
        //   200: ifeq            208
        //   203: return         
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: aload_0        
        //   209: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   212: iconst_0       
        //   213: anewarray       Ljava/lang/Object;
        //   216: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   219: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   224: dconst_0       
        //   225: dconst_1       
        //   226: dconst_0       
        //   227: invokevirtual   org/bukkit/Location.subtract:(DDD)Lorg/bukkit/Location;
        //   230: invokevirtual   org/bukkit/Location.getBlock:()Lorg/bukkit/block/Block;
        //   233: astore          14
        //   235: aload_0        
        //   236: iconst_2       
        //   237: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   240: dup            
        //   241: iconst_0       
        //   242: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   245: aastore        
        //   246: dup            
        //   247: iconst_1       
        //   248: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   251: aastore        
        //   252: lload           9
        //   254: iconst_2       
        //   255: anewarray       Ljava/lang/Object;
        //   258: dup_x2         
        //   259: dup_x2         
        //   260: pop            
        //   261: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   264: iconst_1       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x1         
        //   268: swap           
        //   269: iconst_0       
        //   270: swap           
        //   271: aastore        
        //   272: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.Vulcan_H:([Ljava/lang/Object;)Z
        //   275: istore          15
        //   277: aload           12
        //   279: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   282: lload_2        
        //   283: lconst_0       
        //   284: lcmp           
        //   285: iflt            333
        //   288: iload           11
        //   290: ifeq            333
        //   293: ifnull          466
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: aload           12
        //   305: iload           11
        //   307: lload_2        
        //   308: lconst_0       
        //   309: lcmp           
        //   310: iflt            358
        //   313: ifeq            350
        //   316: goto            323
        //   319: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   326: goto            333
        //   329: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: aload           14
        //   335: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   338: ifeq            466
        //   341: aload           12
        //   343: goto            350
        //   346: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   349: athrow         
        //   350: lload_2        
        //   351: lconst_0       
        //   352: lcmp           
        //   353: ifle            386
        //   356: iload           11
        //   358: ifeq            386
        //   361: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getBlockFace:()Lorg/bukkit/block/BlockFace;
        //   364: getstatic       org/bukkit/block/BlockFace.DOWN:Lorg/bukkit/block/BlockFace;
        //   367: if_acmpne       466
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: aload           12
        //   379: goto            386
        //   382: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   385: athrow         
        //   386: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   389: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   394: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   397: iload           11
        //   399: lload_2        
        //   400: lconst_0       
        //   401: lcmp           
        //   402: ifle            449
        //   405: ifeq            447
        //   408: ifeq            466
        //   411: goto            418
        //   414: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   417: athrow         
        //   418: aload_0        
        //   419: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   422: iconst_0       
        //   423: anewarray       Ljava/lang/Object;
        //   426: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   429: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   434: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   437: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   440: goto            447
        //   443: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   446: athrow         
        //   447: iload           11
        //   449: ifeq            463
        //   452: ifeq            466
        //   455: goto            462
        //   458: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   461: athrow         
        //   462: iconst_1       
        //   463: goto            467
        //   466: iconst_0       
        //   467: istore          16
        //   469: iload           16
        //   471: lload_2        
        //   472: lconst_0       
        //   473: lcmp           
        //   474: ifle            494
        //   477: iload           11
        //   479: ifeq            494
        //   482: ifeq            557
        //   485: goto            492
        //   488: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   491: athrow         
        //   492: iload           15
        //   494: ifne            557
        //   497: aload_0        
        //   498: new             Ljava/lang/StringBuilder;
        //   501: dup            
        //   502: invokespecial   java/lang/StringBuilder.<init>:()V
        //   505: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.b:Ljava/lang/String;
        //   508: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   511: aload           12
        //   513: invokevirtual   org/bukkit/event/player/PlayerInteractEvent.getClickedBlock:()Lorg/bukkit/block/Block;
        //   516: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   521: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   524: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   527: lload           5
        //   529: iconst_2       
        //   530: anewarray       Ljava/lang/Object;
        //   533: dup_x2         
        //   534: dup_x2         
        //   535: pop            
        //   536: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   539: iconst_1       
        //   540: swap           
        //   541: aastore        
        //   542: dup_x1         
        //   543: swap           
        //   544: iconst_0       
        //   545: swap           
        //   546: aastore        
        //   547: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.Vulcan_s:([Ljava/lang/Object;)V
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: return         
        //    StackMapTable: 00 2C FF 00 4F 00 08 07 00 02 07 00 38 04 07 00 20 04 04 04 01 00 01 07 00 18 03 52 07 00 18 43 07 00 2E FF 00 20 00 09 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 00 01 07 00 18 03 5C 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 07 00 0A 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 01 00 01 07 00 18 03 FF 00 5A 00 0C 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 01 07 00 92 01 00 01 07 00 18 03 4F 07 00 18 43 07 00 48 45 07 00 18 43 07 00 92 4C 07 00 18 43 07 00 48 FF 00 07 00 0C 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 01 07 00 92 01 00 02 07 00 48 01 4E 07 00 18 03 44 07 00 18 43 07 00 48 5B 07 00 18 03 58 07 00 18 43 01 FF 00 01 00 0C 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 01 07 00 92 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 38 04 07 00 20 04 04 04 01 07 00 48 01 07 00 92 01 01 00 01 07 00 18 03 41 01 7A 07 00 18 FF 00 03 00 08 07 00 02 07 00 38 04 07 00 20 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  48     76     79     83     Ljava/lang/RuntimeException;
        //  55     99     102    106    Ljava/lang/RuntimeException;
        //  111    136    139    143    Ljava/lang/RuntimeException;
        //  133    169    172    176    Ljava/lang/RuntimeException;
        //  176    184    187    191    Ljava/lang/RuntimeException;
        //  198    204    204    208    Ljava/lang/RuntimeException;
        //  277    296    299    303    Ljava/lang/RuntimeException;
        //  293    316    319    323    Ljava/lang/RuntimeException;
        //  303    326    329    333    Ljava/lang/RuntimeException;
        //  333    343    346    350    Ljava/lang/RuntimeException;
        //  350    370    373    377    Ljava/lang/RuntimeException;
        //  361    379    382    386    Ljava/lang/RuntimeException;
        //  386    411    414    418    Ljava/lang/RuntimeException;
        //  408    440    443    447    Ljava/lang/RuntimeException;
        //  447    455    458    462    Ljava/lang/RuntimeException;
        //  469    485    488    492    Ljava/lang/RuntimeException;
        //  494    550    553    557    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0303:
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
        final int n = n2 = (n3 = 90);
        final char[] charArray = "*il\u0017\b\"".toCharArray();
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
                        case 0 -> 18;
                        case 1 -> 95;
                        case 2 -> 89;
                        case 3 -> 46;
                        case 4 -> 57;
                        case 5 -> 69;
                        default -> 32;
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
