// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'F', complexType = "Steer Vehicle", description = "Invalid Steer Vehicle packet.")
public class BadPacketsF extends AbstractCheck
{
    private static final String[] b;
    
    public BadPacketsF(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: pop2           
        //    35: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    38: astore          9
        //    40: aload_2        
        //    41: lload           5
        //    43: iconst_1       
        //    44: anewarray       Ljava/lang/Object;
        //    47: dup_x2         
        //    48: dup_x2         
        //    49: pop            
        //    50: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    53: iconst_0       
        //    54: swap           
        //    55: aastore        
        //    56: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_k:([Ljava/lang/Object;)Z
        //    59: ifeq            239
        //    62: new             Lio/github/repooper/packetevents/packetwrappers/play/in/steervehicle/WrappedPacketInSteerVehicle;
        //    65: dup            
        //    66: aload_2        
        //    67: iconst_0       
        //    68: anewarray       Ljava/lang/Object;
        //    71: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    74: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/steervehicle/WrappedPacketInSteerVehicle.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //    77: astore          10
        //    79: aload           10
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/steervehicle/WrappedPacketInSteerVehicle.Vulcan_C:([Ljava/lang/Object;)F
        //    88: fstore          11
        //    90: aload           10
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/steervehicle/WrappedPacketInSteerVehicle.Vulcan_i:([Ljava/lang/Object;)F
        //    99: fstore          12
        //   101: fload           11
        //   103: invokestatic    java/lang/Math.abs:(F)F
        //   106: ldc             0.98
        //   108: fcmpl          
        //   109: aload           9
        //   111: ifnonnull       155
        //   114: ifgt            154
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: fload           12
        //   126: invokestatic    java/lang/Math.abs:(F)F
        //   129: ldc             0.98
        //   131: fcmpl          
        //   132: aload           9
        //   134: ifnonnull       155
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: ifle            158
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: iconst_1       
        //   155: goto            159
        //   158: iconst_0       
        //   159: istore          13
        //   161: lload_3        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: iflt            232
        //   167: iload           13
        //   169: ifeq            239
        //   172: aload_0        
        //   173: new             Ljava/lang/StringBuilder;
        //   176: dup            
        //   177: invokespecial   java/lang/StringBuilder.<init>:()V
        //   180: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.b:[Ljava/lang/String;
        //   183: iconst_1       
        //   184: aaload         
        //   185: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   188: fload           11
        //   190: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   193: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.b:[Ljava/lang/String;
        //   196: iconst_0       
        //   197: aaload         
        //   198: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   201: fload           12
        //   203: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   206: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   209: lload           7
        //   211: iconst_2       
        //   212: anewarray       Ljava/lang/Object;
        //   215: dup_x2         
        //   216: dup_x2         
        //   217: pop            
        //   218: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   221: iconst_1       
        //   222: swap           
        //   223: aastore        
        //   224: dup_x1         
        //   225: swap           
        //   226: iconst_0       
        //   227: swap           
        //   228: aastore        
        //   229: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.Vulcan_s:([Ljava/lang/Object;)V
        //   232: goto            239
        //   235: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: return         
        //    StackMapTable: 00 0C FF 00 78 00 0A 07 00 02 07 00 4D 07 00 20 04 04 04 07 00 4F 07 00 36 02 02 00 01 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FC 00 48 01 42 07 00 18 FF 00 03 00 07 07 00 02 07 00 4D 07 00 20 04 04 04 07 00 4F 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  101    117    120    124    Ljava/lang/RuntimeException;
        //  114    137    140    144    Ljava/lang/RuntimeException;
        //  124    147    150    154    Ljava/lang/RuntimeException;
        //  161    232    235    239    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0124:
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
        final int length = (s = "sp2u(\u0016\b5l)f,Ymn").length();
        int char1 = 6;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 105);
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
                                case 0 -> 58;
                                case 1 -> 106;
                                case 2 -> 50;
                                case 3 -> 120;
                                case 4 -> 36;
                                case 5 -> 66;
                                default -> 96;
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
