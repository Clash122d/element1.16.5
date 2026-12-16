// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.List;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'K', complexType = "Pattern", description = "Attack pattern.")
public class KillAuraK extends AbstractCheck
{
    private final List Vulcan_R;
    private long Vulcan_Z;
    private static final String b;
    
    public KillAuraK(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_R = Lists.newArrayList();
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
        //    28: ldc2_w          99927444616179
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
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
        //    80: ifeq            441
        //    83: aload_0        
        //    84: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   119: if_acmpne       166
        //   122: aload_0        
        //   123: iconst_1       
        //   124: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   127: dup            
        //   128: iconst_0       
        //   129: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   132: aastore        
        //   133: lload           11
        //   135: iconst_2       
        //   136: anewarray       Ljava/lang/Object;
        //   139: dup_x2         
        //   140: dup_x2         
        //   141: pop            
        //   142: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_H:([Ljava/lang/Object;)Z
        //   156: ifeq            171
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: return         
        //   167: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: invokestatic    java/lang/System.currentTimeMillis:()J
        //   174: aload_0        
        //   175: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_Z:J
        //   178: lsub           
        //   179: lstore          17
        //   181: aload_0        
        //   182: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   185: lload           17
        //   187: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   190: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   195: lload_3        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            216
        //   201: pop            
        //   202: aload_0        
        //   203: aload           15
        //   205: ifnonnull       435
        //   208: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   211: invokeinterface java/util/List.size:()I
        //   216: bipush          10
        //   218: if_icmpne       434
        //   221: goto            228
        //   224: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   232: invokestatic    java/util/Collections.sort:(Ljava/util/List;)V
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   239: aload_0        
        //   240: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   243: invokeinterface java/util/List.size:()I
        //   248: iconst_1       
        //   249: isub           
        //   250: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   255: checkcast       Ljava/lang/Long;
        //   258: invokevirtual   java/lang/Long.longValue:()J
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   265: iconst_0       
        //   266: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   271: checkcast       Ljava/lang/Long;
        //   274: invokevirtual   java/lang/Long.longValue:()J
        //   277: lsub           
        //   278: lstore          19
        //   280: lload           19
        //   282: ldc2_w          50
        //   285: lcmp           
        //   286: lload_3        
        //   287: lconst_0       
        //   288: lcmp           
        //   289: iflt            350
        //   292: aload           15
        //   294: ifnonnull       350
        //   297: ifge            410
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: aload_0        
        //   308: aload           15
        //   310: ifnonnull       426
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: lload           13
        //   322: iconst_1       
        //   323: anewarray       Ljava/lang/Object;
        //   326: dup_x2         
        //   327: dup_x2         
        //   328: pop            
        //   329: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   332: iconst_0       
        //   333: swap           
        //   334: aastore        
        //   335: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_p:([Ljava/lang/Object;)D
        //   338: aload_0        
        //   339: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_A:D
        //   342: dcmpl          
        //   343: goto            350
        //   346: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   349: athrow         
        //   350: ifle            425
        //   353: aload_0        
        //   354: new             Ljava/lang/StringBuilder;
        //   357: dup            
        //   358: invokespecial   java/lang/StringBuilder.<init>:()V
        //   361: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.b:Ljava/lang/String;
        //   364: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   367: lload           19
        //   369: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   372: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   375: lload           7
        //   377: iconst_2       
        //   378: anewarray       Ljava/lang/Object;
        //   381: dup_x2         
        //   382: dup_x2         
        //   383: pop            
        //   384: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   387: iconst_1       
        //   388: swap           
        //   389: aastore        
        //   390: dup_x1         
        //   391: swap           
        //   392: iconst_0       
        //   393: swap           
        //   394: aastore        
        //   395: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_s:([Ljava/lang/Object;)V
        //   398: aload           15
        //   400: ifnull          425
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: aload_0        
        //   411: iconst_0       
        //   412: anewarray       Ljava/lang/Object;
        //   415: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_f:([Ljava/lang/Object;)V
        //   418: goto            425
        //   421: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   424: athrow         
        //   425: aload_0        
        //   426: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_R:Ljava/util/List;
        //   429: invokeinterface java/util/List.clear:()V
        //   434: aload_0        
        //   435: invokestatic    java/lang/System.currentTimeMillis:()J
        //   438: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraK.Vulcan_Z:J
        //   441: return         
        //    StackMapTable: 00 15 FF 00 A2 00 0B 07 00 02 07 00 65 07 00 2B 04 04 04 04 04 04 07 00 67 07 00 50 00 01 07 00 23 03 40 07 00 23 03 FF 00 2C 00 0C 07 00 02 07 00 65 07 00 2B 04 04 04 04 04 04 07 00 67 07 00 50 04 00 01 01 47 07 00 23 03 FF 00 4A 00 0D 07 00 02 07 00 65 07 00 2B 04 04 04 04 04 04 07 00 67 07 00 50 04 04 00 01 07 00 23 03 48 07 00 23 43 07 00 02 59 07 00 23 43 01 77 07 00 23 03 4A 07 00 23 03 40 07 00 02 FA 00 07 40 07 00 02 F9 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  96     159    162    166    Ljava/lang/RuntimeException;
        //  122    167    167    171    Ljava/lang/RuntimeException;
        //  181    221    224    228    Ljava/lang/RuntimeException;
        //  280    300    303    307    Ljava/lang/RuntimeException;
        //  297    313    316    320    Ljava/lang/RuntimeException;
        //  307    343    346    350    Ljava/lang/RuntimeException;
        //  350    403    406    410    Ljava/lang/RuntimeException;
        //  353    418    421    425    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0307:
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
        final int n = n2 = (n3 = 5);
        final char[] charArray = "}D\u000bU)4".toCharArray();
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
                        case 0 -> 10;
                        case 1 -> 32;
                        case 2 -> 96;
                        case 3 -> 55;
                        case 4 -> 73;
                        case 5 -> 12;
                        default -> 68;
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
