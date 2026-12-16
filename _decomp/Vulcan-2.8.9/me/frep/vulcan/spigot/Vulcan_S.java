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
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import org.bukkit.command.CommandExecutor;

public class Vulcan_S extends Vulcan_j implements CommandExecutor
{
    private final ExecutorService Vulcan_U;
    private static final long b;
    private static final String[] d;
    
    public Vulcan_S() {
        this.Vulcan_U = Executors.newSingleThreadExecutor();
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        final long n = Vulcan_S.b ^ 0x2D69DC185CCDL ^ 0x11C63BDBC2F7L;
        final String vulcan_V = Vulcan_n.Vulcan_V();
        int hasPermission = 0;
        Label_0166: {
            Label_0108: {
                int length = 0;
                Label_0092: {
                    Label_0050: {
                        int n2;
                        try {
                            n2 = (length = (hasPermission = (commandSender.hasPermission(Vulcan_S.d[2]) ? 1 : 0)));
                            if (vulcan_V == null) {
                                break Label_0092;
                            }
                            if (n2 == 0) {
                                break Label_0050;
                            }
                            break Label_0050;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                this.Vulcan_W(new Object[] { commandSender, Vulcan__j.Vulcan_rY, n });
                                return true;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    hasPermission = (length = array.length);
                    try {
                        if (vulcan_V == null) {
                            break Label_0166;
                        }
                        final int n3 = 1;
                        if (length < n3) {
                            break Label_0108;
                        }
                        break Label_0108;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 1;
                    if (length < n3) {
                        this.Vulcan_W(new Object[] { commandSender, Vulcan__j.Vulcan_qs, n });
                        return true;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            this.Vulcan_U.execute(this::lambda$onCommand$0);
            hasPermission = 1;
            try {
                if (AbstractCheck.Vulcan_K() != 0) {
                    Vulcan_n.Vulcan_o("pWumab");
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return hasPermission != 0;
    }
    
    private void lambda$onCommand$0(final String[] p0, final CommandSender p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          126283682372585
        //     6: lxor           
        //     7: lstore_3       
        //     8: lload_3        
        //     9: dup2           
        //    10: ldc2_w          86265789990355
        //    13: lxor           
        //    14: lstore          5
        //    16: pop2           
        //    17: invokestatic    me/frep/vulcan/spigot/Vulcan_n.Vulcan_V:()Ljava/lang/String;
        //    20: aload_1        
        //    21: iconst_0       
        //    22: aaload         
        //    23: astore          8
        //    25: new             Ljava/lang/StringBuilder;
        //    28: dup            
        //    29: invokespecial   java/lang/StringBuilder.<init>:()V
        //    32: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //    38: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //    41: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    44: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //    47: astore          17
        //    49: aload           17
        //    51: iconst_4       
        //    52: aaload         
        //    53: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    56: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    59: astore          9
        //    61: astore          7
        //    63: new             Ljava/io/File;
        //    66: dup            
        //    67: aload           9
        //    69: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //    72: astore          10
        //    74: aload           7
        //    76: ifnull          134
        //    79: aload           10
        //    81: invokevirtual   java/io/File.exists:()Z
        //    84: ifne            135
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aload_0        
        //    95: aload_2        
        //    96: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iJ:Ljava/lang/String;
        //    99: lload           5
        //   101: iconst_3       
        //   102: anewarray       Ljava/lang/Object;
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   111: iconst_2       
        //   112: swap           
        //   113: aastore        
        //   114: dup_x1         
        //   115: swap           
        //   116: iconst_1       
        //   117: swap           
        //   118: aastore        
        //   119: dup_x1         
        //   120: swap           
        //   121: iconst_0       
        //   122: swap           
        //   123: aastore        
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan_S.Vulcan_W:([Ljava/lang/Object;)V
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: return         
        //   135: new             Ljava/util/ArrayList;
        //   138: dup            
        //   139: invokespecial   java/util/ArrayList.<init>:()V
        //   142: astore          11
        //   144: new             Ljava/util/Scanner;
        //   147: dup            
        //   148: aload           10
        //   150: invokespecial   java/util/Scanner.<init>:(Ljava/io/File;)V
        //   153: astore          12
        //   155: aload           12
        //   157: invokevirtual   java/util/Scanner.hasNext:()Z
        //   160: ifeq            268
        //   163: aload           12
        //   165: invokevirtual   java/util/Scanner.nextLine:()Ljava/lang/String;
        //   168: astore          13
        //   170: aload           7
        //   172: ifnull          668
        //   175: aload           13
        //   177: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   180: aload           8
        //   182: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   185: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   188: aload           7
        //   190: ifnull          231
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   199: athrow         
        //   200: ifeq            263
        //   203: goto            210
        //   206: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   209: athrow         
        //   210: aload           13
        //   212: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   215: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //   218: bipush          6
        //   220: aaload         
        //   221: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   230: athrow         
        //   231: aload           7
        //   233: ifnull          262
        //   236: ifeq            263
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   245: athrow         
        //   246: aload           11
        //   248: aload           13
        //   250: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   255: goto            262
        //   258: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   261: athrow         
        //   262: pop            
        //   263: aload           7
        //   265: ifnonnull       155
        //   268: new             Ljava/util/ArrayList;
        //   271: dup            
        //   272: invokespecial   java/util/ArrayList.<init>:()V
        //   275: astore          13
        //   277: aload           11
        //   279: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   284: astore          14
        //   286: aload           14
        //   288: invokeinterface java/util/Iterator.hasNext:()Z
        //   293: ifeq            370
        //   296: aload           14
        //   298: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   303: checkcast       Ljava/lang/String;
        //   306: astore          15
        //   308: aload           15
        //   310: ldc             "-"
        //   312: ldc             ""
        //   314: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   317: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //   320: astore          17
        //   322: aload           17
        //   324: bipush          8
        //   326: aaload         
        //   327: ldc             ""
        //   329: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   332: aload           17
        //   334: iconst_5       
        //   335: aaload         
        //   336: ldc             ""
        //   338: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   341: astore          16
        //   343: aload           13
        //   345: aload           16
        //   347: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   352: pop            
        //   353: aload           7
        //   355: ifnull          375
        //   358: aload           7
        //   360: ifnonnull       286
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   369: athrow         
        //   370: aload           13
        //   372: invokestatic    java/util/Collections.reverse:(Ljava/util/List;)V
        //   375: iconst_1       
        //   376: istore          14
        //   378: aload           11
        //   380: aload           7
        //   382: ifnull          498
        //   385: invokeinterface java/util/List.isEmpty:()Z
        //   390: ifeq            445
        //   393: goto            400
        //   396: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   399: athrow         
        //   400: aload_0        
        //   401: aload_2        
        //   402: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y_:Ljava/lang/String;
        //   405: lload           5
        //   407: iconst_3       
        //   408: anewarray       Ljava/lang/Object;
        //   411: dup_x2         
        //   412: dup_x2         
        //   413: pop            
        //   414: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   417: iconst_2       
        //   418: swap           
        //   419: aastore        
        //   420: dup_x1         
        //   421: swap           
        //   422: iconst_1       
        //   423: swap           
        //   424: aastore        
        //   425: dup_x1         
        //   426: swap           
        //   427: iconst_0       
        //   428: swap           
        //   429: aastore        
        //   430: invokevirtual   me/frep/vulcan/spigot/Vulcan_S.Vulcan_W:([Ljava/lang/Object;)V
        //   433: aload           7
        //   435: ifnonnull       658
        //   438: goto            445
        //   441: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   444: athrow         
        //   445: aload_0        
        //   446: aload_2        
        //   447: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iS:Ljava/lang/String;
        //   450: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //   453: iconst_3       
        //   454: aaload         
        //   455: aload_1        
        //   456: iconst_0       
        //   457: aaload         
        //   458: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   461: lload           5
        //   463: iconst_3       
        //   464: anewarray       Ljava/lang/Object;
        //   467: dup_x2         
        //   468: dup_x2         
        //   469: pop            
        //   470: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   473: iconst_2       
        //   474: swap           
        //   475: aastore        
        //   476: dup_x1         
        //   477: swap           
        //   478: iconst_1       
        //   479: swap           
        //   480: aastore        
        //   481: dup_x1         
        //   482: swap           
        //   483: iconst_0       
        //   484: swap           
        //   485: aastore        
        //   486: invokevirtual   me/frep/vulcan/spigot/Vulcan_S.Vulcan_W:([Ljava/lang/Object;)V
        //   489: aload           13
        //   491: goto            498
        //   494: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   497: athrow         
        //   498: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   503: astore          15
        //   505: aload           15
        //   507: invokeinterface java/util/Iterator.hasNext:()Z
        //   512: ifeq            614
        //   515: aload           15
        //   517: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   522: checkcast       Ljava/lang/String;
        //   525: astore          16
        //   527: aload_0        
        //   528: aload_2        
        //   529: new             Ljava/lang/StringBuilder;
        //   532: dup            
        //   533: invokespecial   java/lang/StringBuilder.<init>:()V
        //   536: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //   539: iconst_0       
        //   540: aaload         
        //   541: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   544: iload           14
        //   546: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   549: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //   552: bipush          7
        //   554: aaload         
        //   555: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   558: aload           16
        //   560: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   563: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   566: lload           5
        //   568: iconst_3       
        //   569: anewarray       Ljava/lang/Object;
        //   572: dup_x2         
        //   573: dup_x2         
        //   574: pop            
        //   575: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   578: iconst_2       
        //   579: swap           
        //   580: aastore        
        //   581: dup_x1         
        //   582: swap           
        //   583: iconst_1       
        //   584: swap           
        //   585: aastore        
        //   586: dup_x1         
        //   587: swap           
        //   588: iconst_0       
        //   589: swap           
        //   590: aastore        
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan_S.Vulcan_W:([Ljava/lang/Object;)V
        //   594: iinc            14, 1
        //   597: aload           7
        //   599: ifnull          658
        //   602: aload           7
        //   604: ifnonnull       505
        //   607: goto            614
        //   610: invokestatic    me/frep/vulcan/spigot/Vulcan_S.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   613: athrow         
        //   614: aload_0        
        //   615: aload_2        
        //   616: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iS:Ljava/lang/String;
        //   619: getstatic       me/frep/vulcan/spigot/Vulcan_S.d:[Ljava/lang/String;
        //   622: iconst_1       
        //   623: aaload         
        //   624: aload_1        
        //   625: iconst_0       
        //   626: aaload         
        //   627: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   630: lload           5
        //   632: iconst_3       
        //   633: anewarray       Ljava/lang/Object;
        //   636: dup_x2         
        //   637: dup_x2         
        //   638: pop            
        //   639: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   642: iconst_2       
        //   643: swap           
        //   644: aastore        
        //   645: dup_x1         
        //   646: swap           
        //   647: iconst_1       
        //   648: swap           
        //   649: aastore        
        //   650: dup_x1         
        //   651: swap           
        //   652: iconst_0       
        //   653: swap           
        //   654: aastore        
        //   655: invokevirtual   me/frep/vulcan/spigot/Vulcan_S.Vulcan_W:([Ljava/lang/Object;)V
        //   658: goto            668
        //   661: astore          11
        //   663: aload           11
        //   665: invokevirtual   java/io/FileNotFoundException.printStackTrace:()V
        //   668: return         
        //    StackMapTable: 00 22 FF 00 5A 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 00 00 00 00 00 00 07 00 36 00 01 07 00 74 03 63 07 00 74 03 00 FF 00 13 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 00 00 00 00 07 00 36 00 00 FF 00 28 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 35 00 00 00 07 00 36 00 01 07 00 74 43 01 45 07 00 74 03 50 07 00 74 43 01 4A 07 00 74 03 4B 07 00 74 43 01 00 FF 00 04 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 00 00 00 00 07 00 36 00 00 FF 00 11 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 07 00 C1 00 00 07 00 36 00 00 FF 00 4F 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 07 00 C1 07 00 35 07 00 35 07 00 36 00 01 07 00 74 FF 00 03 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 07 00 C1 00 00 07 00 36 00 00 04 FF 00 14 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 01 00 00 07 00 36 00 01 07 00 74 03 68 07 00 74 03 70 07 00 74 43 07 00 A2 FF 00 06 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 01 07 00 C1 00 07 00 36 00 00 FF 00 68 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 01 07 00 C1 07 00 35 07 00 36 00 01 07 00 74 FF 00 03 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 01 07 00 C1 00 07 00 36 00 00 FF 00 2B 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 A2 07 00 A5 07 00 A2 01 00 00 07 00 36 00 00 FF 00 02 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 00 00 00 00 00 00 07 00 36 00 01 07 00 74 FF 00 06 00 10 07 00 02 07 00 36 07 00 2D 04 04 07 00 35 07 00 35 07 00 35 07 00 97 07 00 E5 00 00 00 00 00 07 00 36 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  527    607    610    614    Ljava/io/FileNotFoundException;
        //  400    491    494    498    Ljava/io/FileNotFoundException;
        //  385    438    441    445    Ljava/io/FileNotFoundException;
        //  378    393    396    400    Ljava/io/FileNotFoundException;
        //  343    363    366    370    Ljava/io/FileNotFoundException;
        //  236    255    258    262    Ljava/io/FileNotFoundException;
        //  231    239    242    246    Ljava/io/FileNotFoundException;
        //  200    224    227    231    Ljava/io/FileNotFoundException;
        //  175    203    206    210    Ljava/io/FileNotFoundException;
        //  170    193    196    200    Ljava/io/FileNotFoundException;
        //  79     127    130    134    Ljava/io/FileNotFoundException;
        //  74     87     90     94     Ljava/io/FileNotFoundException;
        //  135    658    661    668    Ljava/io/FileNotFoundException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0200:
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
        b = Vulcan_a.a(-3809930063180221468L, 1903351772049744358L, MethodHandles.lookup().lookupClass()).a(154407862945295L);
        final long n = Vulcan_S.b ^ 0x44B796A1B245L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[9];
        int n2 = 0;
        String s;
        int n3 = (s = "\u00cc\u009a[}ke\u009e\u0016\u0010\u00c2T\u008f\u0012ba\u00cc1¬\u0096|\f{ª\u0011\u0099\u0018?\u0086$\u00caz\u0014\u009d\u001c\u00d8\u00e1\u00cf\u0091N\u001c\u00d2\u00d07ºDr\u0081ªXw\u0010\u00c2T\u008f\u0012ba\u00cc1¬\u0096|\f{ª\u0011\u0099\u0018\r\u00f3\u00e7»\u00eaN©·°-\u00db¹p\u00e8atq\u00e7\u009d¹E\u001fµ\u00e1\b\u00f3¼\u0003\u00daj\u000b,\u000f\u0010\u00f3\u0018\u00c0\u0097B¯C{\u0084\u0000¿\u0088\u0011´\u00f4\u00d4").length();
        int n4 = 8;
        int n5 = -1;
    Label_0143:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = b(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0143;
                            }
                            n3 = (s = "\u00d0\u00f5\u00174\u0096\u008am\u008f\b\u001c\u0007p?¹w\"\u0086").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0143;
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
        d = d2;
    }
    
    private static Exception a(final Exception ex) {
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
