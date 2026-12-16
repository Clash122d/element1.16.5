// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'O', complexType = "Spikes", description = "Impossible spike in CPS.")
public class AutoClickerO extends AbstractCheck
{
    private final Deque Vulcan_o;
    private double Vulcan_v;
    private static final long b;
    private static final String[] d;
    
    public AutoClickerO(final Vulcan_eR vulcan_eR) {
        final long n = AutoClickerO.b ^ 0xEB8D28D0684L;
        final boolean vulcan_c = AutoClickerT.Vulcan_c();
        super(vulcan_eR);
        final boolean b = vulcan_c;
        this.Vulcan_o = Lists.newLinkedList();
        this.Vulcan_v = -1.0;
        if (!b) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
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
        //    29: ldc2_w          84912472943740
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          28338028017533
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
        //    60: istore          15
        //    62: aload           4
        //    64: lload           7
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    82: iload           15
        //    84: ifne            150
        //    87: ifeq            588
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_1       
        //   111: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   114: dup            
        //   115: iconst_0       
        //   116: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   119: aastore        
        //   120: lload           9
        //   122: iconst_2       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   132: iconst_1       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_0       
        //   138: swap           
        //   139: aastore        
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            588
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   171: lstore          16
        //   173: lload           16
        //   175: ldc2_w          5000
        //   178: lcmp           
        //   179: iload           15
        //   181: lload_2        
        //   182: lconst_0       
        //   183: lcmp           
        //   184: ifle            258
        //   187: ifne            256
        //   190: ifle            214
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_o:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_o:Ljava/util/Deque;
        //   218: lload           16
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: iflt            274
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_o:Ljava/util/Deque;
        //   239: iload           15
        //   241: ifne            272
        //   244: invokeinterface java/util/Deque.size:()I
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          10
        //   258: if_icmpne       588
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_o:Ljava/util/Deque;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: lload           13
        //   274: iconst_2       
        //   275: anewarray       Ljava/lang/Object;
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   284: iconst_1       
        //   285: swap           
        //   286: aastore        
        //   287: dup_x1         
        //   288: swap           
        //   289: iconst_0       
        //   290: swap           
        //   291: aastore        
        //   292: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_G:([Ljava/lang/Object;)D
        //   295: dstore          18
        //   297: aload_0        
        //   298: iload           15
        //   300: ifne            580
        //   303: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_v:D
        //   306: dconst_0       
        //   307: dcmpl          
        //   308: ifle            573
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: dload           18
        //   320: aload_0        
        //   321: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_v:D
        //   324: dsub           
        //   325: invokestatic    java/lang/Math.abs:(D)D
        //   328: dstore          20
        //   330: aload_0        
        //   331: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_v:D
        //   334: dload           18
        //   336: dadd           
        //   337: ldc2_w          2.0
        //   340: ddiv           
        //   341: dstore          22
        //   343: dload           22
        //   345: ldc2_w          9.25
        //   348: dcmpl          
        //   349: iload           15
        //   351: lload_2        
        //   352: lconst_0       
        //   353: lcmp           
        //   354: ifle            385
        //   357: ifne            383
        //   360: ifle            402
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: dload           20
        //   372: ldc2_w          2.8
        //   375: dcmpl          
        //   376: goto            383
        //   379: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   382: athrow         
        //   383: iload           15
        //   385: ifne            399
        //   388: ifle            402
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: iconst_1       
        //   399: goto            403
        //   402: iconst_0       
        //   403: istore          24
        //   405: iload           24
        //   407: lload_2        
        //   408: lconst_0       
        //   409: lcmp           
        //   410: ifle            471
        //   413: iload           15
        //   415: ifne            471
        //   418: ifeq            558
        //   421: goto            428
        //   424: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   427: athrow         
        //   428: aload_0        
        //   429: iload           15
        //   431: ifne            580
        //   434: goto            441
        //   437: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   440: athrow         
        //   441: lload           11
        //   443: iconst_1       
        //   444: anewarray       Ljava/lang/Object;
        //   447: dup_x2         
        //   448: dup_x2         
        //   449: pop            
        //   450: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   453: iconst_0       
        //   454: swap           
        //   455: aastore        
        //   456: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_p:([Ljava/lang/Object;)D
        //   459: aload_0        
        //   460: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_A:D
        //   463: dcmpl          
        //   464: goto            471
        //   467: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   470: athrow         
        //   471: lload_2        
        //   472: lconst_0       
        //   473: lcmp           
        //   474: ifle            548
        //   477: ifle            573
        //   480: aload_0        
        //   481: new             Ljava/lang/StringBuilder;
        //   484: dup            
        //   485: invokespecial   java/lang/StringBuilder.<init>:()V
        //   488: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.d:[Ljava/lang/String;
        //   491: iconst_1       
        //   492: aaload         
        //   493: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   496: dload           22
        //   498: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   501: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.d:[Ljava/lang/String;
        //   504: iconst_0       
        //   505: aaload         
        //   506: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   509: dload           20
        //   511: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   514: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   517: lload           5
        //   519: iconst_2       
        //   520: anewarray       Ljava/lang/Object;
        //   523: dup_x2         
        //   524: dup_x2         
        //   525: pop            
        //   526: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   529: iconst_1       
        //   530: swap           
        //   531: aastore        
        //   532: dup_x1         
        //   533: swap           
        //   534: iconst_0       
        //   535: swap           
        //   536: aastore        
        //   537: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_s:([Ljava/lang/Object;)V
        //   540: lload_2        
        //   541: lconst_0       
        //   542: lcmp           
        //   543: ifle            579
        //   546: iload           15
        //   548: ifeq            573
        //   551: goto            558
        //   554: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   557: athrow         
        //   558: aload_0        
        //   559: iconst_0       
        //   560: anewarray       Ljava/lang/Object;
        //   563: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_f:([Ljava/lang/Object;)V
        //   566: goto            573
        //   569: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   572: athrow         
        //   573: aload_0        
        //   574: dload           18
        //   576: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_v:D
        //   579: aload_0        
        //   580: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerO.Vulcan_o:Ljava/util/Deque;
        //   583: invokeinterface java/util/Deque.clear:()V
        //   588: return         
        //    StackMapTable: 00 2B FF 00 5D 00 0A 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 00 01 07 00 3E 03 48 07 00 3E 43 07 00 02 63 07 00 3E 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 00 01 07 00 3E 03 49 07 00 3E 03 65 07 00 3E 43 01 FF 00 01 00 0B 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 00 02 01 01 49 07 00 3E 43 07 00 7D FF 00 01 00 0B 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 00 02 07 00 7D 04 FF 00 27 00 0C 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 03 00 01 07 00 3E 03 FF 00 2F 00 0E 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 03 03 03 00 01 07 00 3E 03 48 07 00 3E 43 01 FF 00 01 00 0E 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 03 03 03 00 02 01 01 48 07 00 3E 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 5F 04 07 00 46 04 04 04 04 04 01 04 03 03 03 01 00 01 07 00 3E 03 48 07 00 3E 43 07 00 02 59 07 00 3E 43 01 F7 00 4C 01 45 07 00 3E 03 4A 07 00 3E F8 00 03 05 40 07 00 02 F9 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     143    146    150    Ljava/lang/RuntimeException;
        //  173    193    196    200    Ljava/lang/RuntimeException;
        //  190    210    210    214    Ljava/lang/RuntimeException;
        //  214    249    252    256    Ljava/lang/RuntimeException;
        //  256    265    268    272    Ljava/lang/RuntimeException;
        //  297    311    314    318    Ljava/lang/RuntimeException;
        //  343    363    366    370    Ljava/lang/RuntimeException;
        //  360    376    379    383    Ljava/lang/RuntimeException;
        //  383    391    394    398    Ljava/lang/RuntimeException;
        //  405    421    424    428    Ljava/lang/RuntimeException;
        //  418    434    437    441    Ljava/lang/RuntimeException;
        //  428    464    467    471    Ljava/lang/RuntimeException;
        //  471    551    554    558    Ljava/lang/RuntimeException;
        //  480    566    569    573    Ljava/lang/RuntimeException;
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
    
    static {
        b = Vulcan_a.a(-4600591147834062837L, 3583384877923442662L, MethodHandles.lookup().lookupClass()).a(51884293495972L);
        final long n = AutoClickerO.b ^ 0x5B9BD614934EL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "\u0088\u00f7,6*\u00d7J\u00e7\u00de\u0004Lº\u0091I\n\u0011\u0010\u009f)±\u00d0nM#F[\u008dX»¦²\u0089b").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
