// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'T', complexType = "Keep Alive", experimental = false, description = "Invalid KeepAlive packets.")
public class BadPacketsT extends AbstractCheck
{
    private long Vulcan_X;
    private static final String[] b;
    
    public BadPacketsT(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_X = -1L;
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
        //    29: ldc2_w          86609843597036
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          13521159291712
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_r:([Ljava/lang/Object;)Z
        //    75: ifeq            288
        //    78: new             Lio/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive;
        //    81: dup            
        //    82: aload           4
        //    84: iconst_0       
        //    85: anewarray       Ljava/lang/Object;
        //    88: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    91: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //    94: astore          14
        //    96: aload           14
        //    98: lload           9
        //   100: iconst_1       
        //   101: anewarray       Ljava/lang/Object;
        //   104: dup_x2         
        //   105: dup_x2         
        //   106: pop            
        //   107: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   110: iconst_0       
        //   111: swap           
        //   112: aastore        
        //   113: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.Vulcan_E:([Ljava/lang/Object;)J
        //   116: lstore          15
        //   118: aload_0        
        //   119: iconst_1       
        //   120: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   123: dup            
        //   124: iconst_0       
        //   125: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   128: aastore        
        //   129: lload           11
        //   131: iconst_2       
        //   132: anewarray       Ljava/lang/Object;
        //   135: dup_x2         
        //   136: dup_x2         
        //   137: pop            
        //   138: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   141: iconst_1       
        //   142: swap           
        //   143: aastore        
        //   144: dup_x1         
        //   145: swap           
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.Vulcan_H:([Ljava/lang/Object;)Z
        //   152: istore          17
        //   154: lload           15
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.Vulcan_X:J
        //   160: lcmp           
        //   161: aload           13
        //   163: ifnonnull       210
        //   166: ifeq            208
        //   169: goto            176
        //   172: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: lload           15
        //   178: lconst_0       
        //   179: lcmp           
        //   180: lload_2        
        //   181: lconst_0       
        //   182: lcmp           
        //   183: ifle            210
        //   186: aload           13
        //   188: ifnonnull       210
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: ifne            282
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: iload           17
        //   210: ifne            282
        //   213: aload_0        
        //   214: new             Ljava/lang/StringBuilder;
        //   217: dup            
        //   218: invokespecial   java/lang/StringBuilder.<init>:()V
        //   221: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.b:[Ljava/lang/String;
        //   224: iconst_0       
        //   225: aaload         
        //   226: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   229: lload           15
        //   231: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   234: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.b:[Ljava/lang/String;
        //   237: iconst_1       
        //   238: aaload         
        //   239: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   242: aload_0        
        //   243: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.Vulcan_X:J
        //   246: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   249: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   252: lload           5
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
        //   272: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.Vulcan_s:([Ljava/lang/Object;)V
        //   275: goto            282
        //   278: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: aload_0        
        //   283: lload           15
        //   285: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsT.Vulcan_X:J
        //   288: return         
        //    StackMapTable: 00 0A FF 00 AC 00 0C 07 00 02 07 00 58 04 07 00 28 04 04 04 04 07 00 5A 07 00 42 04 01 00 01 07 00 20 03 51 07 00 20 43 01 45 07 00 20 03 41 01 F7 00 43 07 00 20 03 F8 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  154    169    172    176    Ljava/lang/RuntimeException;
        //  166    191    194    198    Ljava/lang/RuntimeException;
        //  176    201    204    208    Ljava/lang/RuntimeException;
        //  210    275    278    282    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0176:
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "bRf\b+Z:I\baJ6").length();
        int char1 = 3;
        int index = -1;
        Label_0021: {
            break Label_0021;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 108);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 103;
                                case 1 -> 90;
                                case 2 -> 55;
                                case 3 -> 86;
                                case 4 -> 16;
                                case 5 -> 68;
                                default -> 66;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                b2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
