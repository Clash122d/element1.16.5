// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = '6', complexType = "Nuker", description = "Invalid Block Dig packets.")
public class BadPackets6 extends AbstractCheck
{
    private int Vulcan_d;
    private static final String b;
    
    public BadPackets6(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_d = 0;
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
        //    29: ldc2_w          49197618263586
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          84912472943740
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          94435839078785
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
        //    64: lload           11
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
        //    82: aload           15
        //    84: ifnonnull       360
        //    87: ifeq            333
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: new             Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //   100: dup            
        //   101: aload           4
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   110: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   113: astore          16
        //   115: lload_2        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: iflt            176
        //   121: aload           15
        //   123: ifnonnull       176
        //   126: aload           16
        //   128: lload           7
        //   130: iconst_1       
        //   131: anewarray       Ljava/lang/Object;
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   146: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.START_DESTROY_BLOCK:Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   149: if_acmpne       328
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: aload_0        
        //   160: dup            
        //   161: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_d:I
        //   164: iconst_1       
        //   165: iadd           
        //   166: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_d:I
        //   169: goto            176
        //   172: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: aload_0        
        //   177: aload           15
        //   179: ifnonnull       321
        //   182: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_d:I
        //   185: iconst_3       
        //   186: if_icmple       313
        //   189: goto            196
        //   192: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   195: athrow         
        //   196: aload_0        
        //   197: aload           15
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: iflt            279
        //   205: ifnonnull       256
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: lload           13
        //   217: iconst_1       
        //   218: anewarray       Ljava/lang/Object;
        //   221: dup_x2         
        //   222: dup_x2         
        //   223: pop            
        //   224: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_p:([Ljava/lang/Object;)D
        //   233: aload_0        
        //   234: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_A:D
        //   237: dcmpl          
        //   238: ifle            328
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: aload_0        
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: new             Ljava/lang/StringBuilder;
        //   259: dup            
        //   260: invokespecial   java/lang/StringBuilder.<init>:()V
        //   263: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.b:Ljava/lang/String;
        //   266: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   269: aload_0        
        //   270: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_d:I
        //   273: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   276: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   279: lload           5
        //   281: iconst_2       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   291: iconst_1       
        //   292: swap           
        //   293: aastore        
        //   294: dup_x1         
        //   295: swap           
        //   296: iconst_0       
        //   297: swap           
        //   298: aastore        
        //   299: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_s:([Ljava/lang/Object;)V
        //   302: aload           15
        //   304: lload_2        
        //   305: lconst_0       
        //   306: lcmp           
        //   307: iflt            330
        //   310: ifnull          328
        //   313: aload_0        
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: iconst_0       
        //   322: anewarray       Ljava/lang/Object;
        //   325: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_f:([Ljava/lang/Object;)V
        //   328: aload           15
        //   330: ifnull          375
        //   333: aload           4
        //   335: lload           9
        //   337: iconst_1       
        //   338: anewarray       Ljava/lang/Object;
        //   341: dup_x2         
        //   342: dup_x2         
        //   343: pop            
        //   344: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   347: iconst_0       
        //   348: swap           
        //   349: aastore        
        //   350: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //   353: goto            360
        //   356: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   359: athrow         
        //   360: ifeq            375
        //   363: aload_0        
        //   364: iconst_0       
        //   365: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.Vulcan_d:I
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets6.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: return         
        //    StackMapTable: 00 19 FF 00 5D 00 0A 07 00 02 07 00 40 04 07 00 24 04 04 04 04 04 07 00 42 00 01 07 00 1C 03 FF 00 39 00 0B 07 00 02 07 00 40 04 07 00 24 04 04 04 04 04 07 00 42 07 00 48 00 01 07 00 1C 03 4C 07 00 1C 03 4F 07 00 1C 03 4E 07 00 1C 43 07 00 02 5C 07 00 1C 03 43 07 00 1C 43 07 00 02 FF 00 16 00 0B 07 00 02 07 00 40 04 07 00 24 04 04 04 04 04 07 00 42 07 00 48 00 02 07 00 02 07 00 42 21 43 07 00 1C 43 07 00 02 06 41 07 00 42 FA 00 02 56 07 00 1C 43 01 4A 07 00 1C 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  115    152    155    159    Ljava/lang/RuntimeException;
        //  126    169    172    176    Ljava/lang/RuntimeException;
        //  176    189    192    196    Ljava/lang/RuntimeException;
        //  182    208    211    215    Ljava/lang/RuntimeException;
        //  196    241    244    248    Ljava/lang/RuntimeException;
        //  215    249    252    256    Ljava/lang/RuntimeException;
        //  256    314    317    321    Ljava/lang/RuntimeException;
        //  328    353    356    360    Ljava/lang/RuntimeException;
        //  360    368    371    375    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0196:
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
        final int n = n2 = (n3 = 18);
        final char[] charArray = " Gp\u00018".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0127: {
                if (length > 1) {
                    break Label_0127;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 86;
                        case 1 -> 60;
                        case 2 -> 5;
                        case 3 -> 96;
                        case 4 -> 23;
                        case 5 -> 125;
                        default -> 110;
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
