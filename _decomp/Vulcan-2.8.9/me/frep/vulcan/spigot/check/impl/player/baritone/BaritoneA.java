// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.baritone;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Baritone", type = 'A', complexType = "Rotations", description = "Checks for Baritone like rotations.")
public class BaritoneA extends AbstractCheck
{
    private int Vulcan_f;
    private static final String[] b;
    
    public BaritoneA(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          49197618263586
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          22394429842471
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          94435839078785
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_r:()Ljava/lang/String;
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
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    82: aload           15
        //    84: ifnull          535
        //    87: ifeq            508
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: dup            
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_f:I
        //   102: iconst_1       
        //   103: iadd           
        //   104: dup_x1         
        //   105: putfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_f:I
        //   108: aload           15
        //   110: ifnull          535
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: bipush          10
        //   122: if_icmpge       508
        //   125: goto            132
        //   128: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: aload_0        
        //   133: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   150: fstore          17
        //   152: aload_0        
        //   153: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   156: iconst_0       
        //   157: anewarray       Ljava/lang/Object;
        //   160: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   170: fstore          18
        //   172: aload_0        
        //   173: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)Z
        //   190: istore          19
        //   192: fload           17
        //   194: f2d            
        //   195: ldc2_w          0.005
        //   198: dcmpg          
        //   199: aload           15
        //   201: lload_2        
        //   202: lconst_0       
        //   203: lcmp           
        //   204: ifle            236
        //   207: ifnull          234
        //   210: ifge            342
        //   213: goto            220
        //   216: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   219: athrow         
        //   220: fload           18
        //   222: f2d            
        //   223: ldc2_w          0.005
        //   226: dcmpg          
        //   227: goto            234
        //   230: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: aload           15
        //   236: lload_2        
        //   237: lconst_0       
        //   238: lcmp           
        //   239: iflt            269
        //   242: ifnull          267
        //   245: ifge            342
        //   248: goto            255
        //   251: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   254: athrow         
        //   255: fload           17
        //   257: f2d            
        //   258: dconst_0       
        //   259: dcmpl          
        //   260: goto            267
        //   263: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   266: athrow         
        //   267: aload           15
        //   269: lload_2        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: iflt            302
        //   275: ifnull          300
        //   278: ifle            342
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: fload           18
        //   290: f2d            
        //   291: dconst_0       
        //   292: dcmpl          
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: aload           15
        //   302: lload_2        
        //   303: lconst_0       
        //   304: lcmp           
        //   305: ifle            325
        //   308: ifnull          323
        //   311: ifle            342
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: iload           19
        //   323: aload           15
        //   325: ifnull          339
        //   328: ifne            342
        //   331: goto            338
        //   334: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   337: athrow         
        //   338: iconst_1       
        //   339: goto            343
        //   342: iconst_0       
        //   343: istore          20
        //   345: iload           20
        //   347: aload           15
        //   349: ifnull          405
        //   352: ifeq            495
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: aload_0        
        //   363: aload           15
        //   365: ifnull          409
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: lload           11
        //   377: iconst_1       
        //   378: anewarray       Ljava/lang/Object;
        //   381: dup_x2         
        //   382: dup_x2         
        //   383: pop            
        //   384: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   387: iconst_0       
        //   388: swap           
        //   389: aastore        
        //   390: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_p:([Ljava/lang/Object;)D
        //   393: aload_0        
        //   394: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_A:D
        //   397: dcmpl          
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: ifle            503
        //   408: aload_0        
        //   409: new             Ljava/lang/StringBuilder;
        //   412: dup            
        //   413: invokespecial   java/lang/StringBuilder.<init>:()V
        //   416: getstatic       me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.b:[Ljava/lang/String;
        //   419: astore          21
        //   421: aload           21
        //   423: iconst_0       
        //   424: aaload         
        //   425: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   428: fload           17
        //   430: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   433: aload           21
        //   435: iconst_1       
        //   436: aaload         
        //   437: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   440: fload           18
        //   442: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   445: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   448: lload           5
        //   450: iconst_2       
        //   451: anewarray       Ljava/lang/Object;
        //   454: dup_x2         
        //   455: dup_x2         
        //   456: pop            
        //   457: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   460: iconst_1       
        //   461: swap           
        //   462: aastore        
        //   463: dup_x1         
        //   464: swap           
        //   465: iconst_0       
        //   466: swap           
        //   467: aastore        
        //   468: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_s:([Ljava/lang/Object;)V
        //   471: aload           15
        //   473: lload_2        
        //   474: lconst_0       
        //   475: lcmp           
        //   476: ifle            505
        //   479: ifnonnull       503
        //   482: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   485: istore          16
        //   487: iinc            16, 1
        //   490: iload           16
        //   492: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   495: aload_0        
        //   496: iconst_0       
        //   497: anewarray       Ljava/lang/Object;
        //   500: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_f:([Ljava/lang/Object;)V
        //   503: aload           15
        //   505: ifnonnull       589
        //   508: aload           4
        //   510: lload           13
        //   512: iconst_1       
        //   513: anewarray       Ljava/lang/Object;
        //   516: dup_x2         
        //   517: dup_x2         
        //   518: pop            
        //   519: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   522: iconst_0       
        //   523: swap           
        //   524: aastore        
        //   525: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_L:([Ljava/lang/Object;)Z
        //   528: goto            535
        //   531: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   534: athrow         
        //   535: ifeq            589
        //   538: aload_0        
        //   539: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   542: iconst_0       
        //   543: anewarray       Ljava/lang/Object;
        //   546: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_t:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //   549: astore          17
        //   551: aload           17
        //   553: lload           7
        //   555: iconst_1       
        //   556: anewarray       Ljava/lang/Object;
        //   559: dup_x2         
        //   560: dup_x2         
        //   561: pop            
        //   562: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   565: iconst_0       
        //   566: swap           
        //   567: aastore        
        //   568: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   571: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.STOP_DESTROY_BLOCK:Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   574: if_acmpeq       584
        //   577: goto            589
        //   580: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   583: athrow         
        //   584: aload_0        
        //   585: iconst_0       
        //   586: putfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneA.Vulcan_f:I
        //   589: return         
        //    StackMapTable: 00 2E FF 00 5D 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 01 07 00 1A 03 52 07 00 1A 43 01 47 07 00 1A 03 FF 00 53 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 02 02 01 00 01 07 00 1A 03 49 07 00 1A 43 01 FF 00 01 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 02 02 01 00 02 01 07 00 40 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 02 02 01 00 02 01 07 00 40 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 02 02 01 00 02 01 07 00 40 4E 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 02 02 01 00 02 01 07 00 40 48 07 00 1A 03 40 01 02 40 01 FF 00 0E 00 0F 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 02 02 01 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 55 07 41 07 00 40 FF 00 02 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 00 56 07 00 1A 43 01 FF 00 2C 00 0C 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 07 00 40 00 07 00 8D 00 01 07 00 1A 03 F9 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     113    116    120    Ljava/lang/RuntimeException;
        //  97     125    128    132    Ljava/lang/RuntimeException;
        //  192    213    216    220    Ljava/lang/RuntimeException;
        //  210    227    230    234    Ljava/lang/RuntimeException;
        //  234    248    251    255    Ljava/lang/RuntimeException;
        //  245    260    263    267    Ljava/lang/RuntimeException;
        //  267    281    284    288    Ljava/lang/RuntimeException;
        //  278    293    296    300    Ljava/lang/RuntimeException;
        //  300    314    317    321    Ljava/lang/RuntimeException;
        //  323    331    334    338    Ljava/lang/RuntimeException;
        //  345    355    358    362    Ljava/lang/RuntimeException;
        //  352    368    371    375    Ljava/lang/RuntimeException;
        //  362    398    401    405    Ljava/lang/RuntimeException;
        //  503    528    531    535    Ljava/lang/RuntimeException;
        //  551    580    580    584    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
        final int length = (s = "J\u0015Y $8\u0005YM\f\u000e\u0014P81\u00004G\u0004V<x").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 83);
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
                                case 0 -> 125;
                                case 1 -> 35;
                                case 2 -> 102;
                                case 3 -> 7;
                                case 4 -> 22;
                                case 5 -> 50;
                                default -> 55;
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
