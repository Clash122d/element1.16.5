// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class Vulcan__x extends PlaceholderExpansion
{
    private final VulcanPlugin Vulcan_F;
    private static AbstractCheck[] Vulcan_j;
    private static final long a;
    private static final String[] b;
    
    public Vulcan__x() {
        final long n = Vulcan__x.a ^ 0x630C4A5FCE8CL;
        final AbstractCheck[] vulcan_z = Vulcan_z();
        this.Vulcan_F = Vulcan_ez.INSTANCE.Vulcan_p();
        if (vulcan_z == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return this.Vulcan_F.getDescription().getAuthors().toString();
    }
    
    public String getIdentifier() {
        return Vulcan__x.b[0];
    }
    
    public String getVersion() {
        return this.Vulcan_F.getDescription().getVersion();
    }
    
    public String onPlaceholderRequest(final Player p0, final String p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          59828641102814
        //     6: lxor           
        //     7: lstore_3       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan__x.Vulcan_z:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: astore          5
        //    13: aload_1        
        //    14: ifnonnull       24
        //    17: ldc             ""
        //    19: areturn        
        //    20: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    23: athrow         
        //    24: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    27: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    30: aload_1        
        //    31: iconst_1       
        //    32: anewarray       Ljava/lang/Object;
        //    35: dup_x1         
        //    36: swap           
        //    37: iconst_0       
        //    38: swap           
        //    39: aastore        
        //    40: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //    43: astore          6
        //    45: aload           6
        //    47: ifnonnull       57
        //    50: ldc             ""
        //    52: areturn        
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: aload_2        
        //    58: astore          7
        //    60: iconst_m1      
        //    61: istore          8
        //    63: aload           7
        //    65: invokevirtual   java/lang/String.hashCode:()I
        //    68: aload           5
        //    70: ifnull          424
        //    73: lookupswitch {
        //          -1219056987: 385
        //          -1105699309: 345
        //          -705049655: 184
        //            98726: 144
        //          67478910: 265
        //          1208973849: 225
        //          2068256780: 305
        //          default: 422
        //        }
        //   140: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: aload           7
        //   146: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   149: iconst_1       
        //   150: aaload         
        //   151: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   154: aload           5
        //   156: ifnull          424
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: ifeq            422
        //   169: goto            176
        //   172: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: iconst_0       
        //   177: istore          8
        //   179: aload           5
        //   181: ifnonnull       422
        //   184: aload           7
        //   186: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   189: bipush          6
        //   191: aaload         
        //   192: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   195: aload           5
        //   197: ifnull          424
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: ifeq            422
        //   210: goto            217
        //   213: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: iconst_1       
        //   218: istore          8
        //   220: aload           5
        //   222: ifnonnull       422
        //   225: aload           7
        //   227: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   230: iconst_4       
        //   231: aaload         
        //   232: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   235: aload           5
        //   237: ifnull          424
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: ifeq            422
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: iconst_2       
        //   258: istore          8
        //   260: aload           5
        //   262: ifnonnull       422
        //   265: aload           7
        //   267: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   270: iconst_5       
        //   271: aaload         
        //   272: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   275: aload           5
        //   277: ifnull          424
        //   280: goto            287
        //   283: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: ifeq            422
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: iconst_3       
        //   298: istore          8
        //   300: aload           5
        //   302: ifnonnull       422
        //   305: aload           7
        //   307: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   310: iconst_2       
        //   311: aaload         
        //   312: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   315: aload           5
        //   317: ifnull          424
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: ifeq            422
        //   330: goto            337
        //   333: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   336: athrow         
        //   337: iconst_4       
        //   338: istore          8
        //   340: aload           5
        //   342: ifnonnull       422
        //   345: aload           7
        //   347: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   350: iconst_3       
        //   351: aaload         
        //   352: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   355: aload           5
        //   357: ifnull          424
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: ifeq            422
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: iconst_5       
        //   378: istore          8
        //   380: aload           5
        //   382: ifnonnull       422
        //   385: aload           7
        //   387: getstatic       me/frep/vulcan/spigot/Vulcan__x.b:[Ljava/lang/String;
        //   390: bipush          7
        //   392: aaload         
        //   393: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   396: aload           5
        //   398: ifnull          424
        //   401: goto            408
        //   404: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   407: athrow         
        //   408: ifeq            422
        //   411: goto            418
        //   414: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   417: athrow         
        //   418: bipush          6
        //   420: istore          8
        //   422: iload           8
        //   424: tableswitch {
        //                0: 468
        //                1: 492
        //                2: 501
        //                3: 510
        //                4: 519
        //                5: 528
        //                6: 534
        //          default: 545
        //        }
        //   468: aload           6
        //   470: iconst_0       
        //   471: anewarray       Ljava/lang/Object;
        //   474: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   477: iconst_0       
        //   478: anewarray       Ljava/lang/Object;
        //   481: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_a:([Ljava/lang/Object;)D
        //   484: invokestatic    java/lang/Double.toString:(D)Ljava/lang/String;
        //   487: areturn        
        //   488: invokestatic    me/frep/vulcan/spigot/Vulcan__x.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   491: athrow         
        //   492: aload           6
        //   494: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getTotalViolations:()I
        //   497: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   500: areturn        
        //   501: aload           6
        //   503: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getCombatViolations:()I
        //   506: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   509: areturn        
        //   510: aload           6
        //   512: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getMovementViolations:()I
        //   515: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   518: areturn        
        //   519: aload           6
        //   521: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getPlayerViolations:()I
        //   524: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   527: areturn        
        //   528: aload           6
        //   530: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   533: areturn        
        //   534: iconst_0       
        //   535: anewarray       Ljava/lang/Object;
        //   538: invokestatic    me/frep/vulcan/spigot/Vulcan_ef.Vulcan_O:([Ljava/lang/Object;)I
        //   541: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   544: areturn        
        //   545: aconst_null    
        //   546: areturn        
        //    StackMapTable: 00 33 FF 00 14 00 05 07 00 02 07 00 56 07 00 58 04 07 00 30 00 01 07 00 50 03 FF 00 1C 00 06 07 00 02 07 00 56 07 00 58 04 07 00 30 07 00 67 00 01 07 00 50 03 FF 00 52 00 08 07 00 02 07 00 56 07 00 58 04 07 00 30 07 00 67 07 00 58 01 00 01 07 00 50 03 51 07 00 50 43 01 45 07 00 50 03 07 52 07 00 50 43 01 45 07 00 50 03 07 51 07 00 50 43 01 45 07 00 50 03 07 51 07 00 50 43 01 45 07 00 50 03 07 51 07 00 50 43 01 45 07 00 50 03 07 51 07 00 50 43 01 45 07 00 50 03 07 52 07 00 50 43 01 45 07 00 50 03 03 41 01 2B 53 07 00 50 03 08 08 08 08 05 0A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  13     20     20     24     Ljava/lang/RuntimeException;
        //  45     53     53     57     Ljava/lang/RuntimeException;
        //  63     140    140    144    Ljava/lang/RuntimeException;
        //  73     159    162    166    Ljava/lang/RuntimeException;
        //  144    169    172    176    Ljava/lang/RuntimeException;
        //  179    200    203    207    Ljava/lang/RuntimeException;
        //  184    210    213    217    Ljava/lang/RuntimeException;
        //  220    240    243    247    Ljava/lang/RuntimeException;
        //  225    250    253    257    Ljava/lang/RuntimeException;
        //  260    280    283    287    Ljava/lang/RuntimeException;
        //  265    290    293    297    Ljava/lang/RuntimeException;
        //  300    320    323    327    Ljava/lang/RuntimeException;
        //  305    330    333    337    Ljava/lang/RuntimeException;
        //  340    360    363    367    Ljava/lang/RuntimeException;
        //  345    370    373    377    Ljava/lang/RuntimeException;
        //  380    401    404    408    Ljava/lang/RuntimeException;
        //  385    411    414    418    Ljava/lang/RuntimeException;
        //  424    488    488    492    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0144:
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
    
    public static void Vulcan_H(final AbstractCheck[] vulcan_j) {
        Vulcan__x.Vulcan_j = vulcan_j;
    }
    
    public static AbstractCheck[] Vulcan_z() {
        return Vulcan__x.Vulcan_j;
    }
    
    static {
        a = Vulcan_a.a(4969560848368632746L, -3833521829186122266L, MethodHandles.lookup().lookupClass()).a(208771782548302L);
        final AbstractCheck[] array = new AbstractCheck[5];
        final long n = Vulcan__x.a ^ 0x1F4A36524245L;
        Vulcan_H(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[8];
        int n2 = 0;
        String s;
        int n3 = (s = "1c)5\u0091%\u0003\u00d9\b\u00df\u00c61\u000eª<»\u007f\u0018\u0082\u008f.\u000e§ \u000f\u00d0\u0080ek\u00fe\u0095\u0010q\u00c9\u001b\u0099¼e}®\u001er\u00107\u00ed\u0099k¼\u00e5\u00e9<BO;\u008f\u0015\u00e1\u00ea\u00ad\u0018=\u0091x0\"\u00c4\u0098U\u00c4\u00ef\u00c3¹\u001d¢\u001d\u001f\u0085/\u00d6\u0084\u00e3\u00c3¼\u00f1\u0018\u0081L©g\u00e6¦R\b8\u00e7©\u00e1%\u0091¥\u00996(\u00824{-+s").length();
        int n4 = 8;
        int n5 = -1;
    Label_0147:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0147;
                            }
                            n3 = (s = "\u00cdZ\u0010\u0090°M\u001d\u00e7z\u00ad\u0084\u0007\u0087we\u007fR\u000b\u009f5\u0093\u0010£\u00f6\u0018X´§¿\u00e4´14|\u0082\u0005\u00f2\u00ee\u00de\u000e\u001e\u0019\u00d8dH¾\u0090\u00d8'").length();
                            n4 = 24;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0147;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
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
