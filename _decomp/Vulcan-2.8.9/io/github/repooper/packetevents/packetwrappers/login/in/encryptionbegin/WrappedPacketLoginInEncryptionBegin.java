// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.in.encryptionbegin;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Client;
import io.github.repooper.packetevents.utils.ConditionalValue;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginInEncryptionBegin extends WrappedPacket
{
    private static Class VANILLA_SALT_SIGNATURE_CLASS;
    private static Constructor VANILLA_SALT_SIGNATURE_CONSTRUCTOR;
    private static boolean Vulcan_K;
    private static final long b;
    
    public WrappedPacketLoginInEncryptionBegin(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long l = (long)array[0] ^ 0x99BE6547CF3L;
        final boolean vulcan_W = Vulcan_W();
        final Class vulcan_K = Reflection.Vulcan_K(new Object[] { "net.minecraft.util.MinecraftEncryption" });
        final boolean b = vulcan_W;
        Label_0097: {
            Class clazz;
            try {
                clazz = vulcan_K;
                if (b) {
                    break Label_0097;
                }
                if (clazz == null) {
                    return;
                }
            }
            catch (final NoSuchMethodException ex) {
                throw a(ex);
            }
            WrappedPacketLoginInEncryptionBegin.VANILLA_SALT_SIGNATURE_CLASS = SubclassUtil.Vulcan_J(new Object[] { l, vulcan_K, "b" });
            try {
                final Class vanilla_SALT_SIGNATURE_CLASS = WrappedPacketLoginInEncryptionBegin.VANILLA_SALT_SIGNATURE_CLASS;
                WrappedPacketLoginInEncryptionBegin.VANILLA_SALT_SIGNATURE_CONSTRUCTOR = clazz.getConstructor(Long.TYPE, byte[].class);
            }
            catch (final NoSuchMethodException ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    public byte[] Vulcan_o(final Object[] array) {
        return this.readByteArray(0);
    }
    
    public void Vulcan_k(final Object[] array) {
        this.writeByteArray(0, (byte[])array[0]);
    }
    
    public ConditionalValue Vulcan_S(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          67330552473252
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.Vulcan_W:()Z
        //    30: istore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    35: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    38: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    41: ifeq            198
        //    44: aload_0        
        //    45: lload           4
        //    47: iconst_0       
        //    48: iconst_2       
        //    49: anewarray       Ljava/lang/Object;
        //    52: dup_x1         
        //    53: swap           
        //    54: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    57: iconst_1       
        //    58: swap           
        //    59: aastore        
        //    60: dup_x2         
        //    61: dup_x2         
        //    62: pop            
        //    63: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    66: iconst_0       
        //    67: swap           
        //    68: aastore        
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.Vulcan_u:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/ConditionalValue;
        //    72: astore          7
        //    74: aload           7
        //    76: iconst_0       
        //    77: anewarray       Ljava/lang/Object;
        //    80: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_e:([Ljava/lang/Object;)Ljava/util/Optional;
        //    83: iload           6
        //    85: ifne            142
        //    88: invokevirtual   java/util/Optional.isPresent:()Z
        //    91: ifeq            130
        //    94: goto            101
        //    97: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   100: athrow         
        //   101: aload           7
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_e:([Ljava/lang/Object;)Ljava/util/Optional;
        //   110: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   113: iconst_1       
        //   114: anewarray       Ljava/lang/Object;
        //   117: dup_x1         
        //   118: swap           
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokestatic    io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_r:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/ConditionalValue;
        //   125: areturn        
        //   126: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: aload           7
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_v:([Ljava/lang/Object;)Ljava/util/Optional;
        //   139: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   142: astore          8
        //   144: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   147: dup            
        //   148: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   151: dup            
        //   152: aload           8
        //   154: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   157: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   160: astore          9
        //   162: new             Lio/github/repooper/packetevents/utils/SaltSignature;
        //   165: dup            
        //   166: aload           9
        //   168: iconst_0       
        //   169: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readLong:(I)J
        //   172: aload           9
        //   174: iconst_0       
        //   175: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readByteArray:(I)[B
        //   178: invokespecial   io/github/repooper/packetevents/utils/SaltSignature.<init>:(J[B)V
        //   181: astore          10
        //   183: aload           10
        //   185: iconst_1       
        //   186: anewarray       Ljava/lang/Object;
        //   189: dup_x1         
        //   190: swap           
        //   191: iconst_0       
        //   192: swap           
        //   193: aastore        
        //   194: invokestatic    io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_Z:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/ConditionalValue;
        //   197: areturn        
        //   198: aload_0        
        //   199: iconst_1       
        //   200: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.readByteArray:(I)[B
        //   203: iconst_1       
        //   204: anewarray       Ljava/lang/Object;
        //   207: dup_x1         
        //   208: swap           
        //   209: iconst_0       
        //   210: swap           
        //   211: aastore        
        //   212: invokestatic    io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_r:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/ConditionalValue;
        //   215: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   218: lload_2        
        //   219: lconst_0       
        //   220: lcmp           
        //   221: ifle            229
        //   224: ifne            251
        //   227: iload           6
        //   229: ifeq            247
        //   232: goto            239
        //   235: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   238: athrow         
        //   239: iconst_0       
        //   240: goto            248
        //   243: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   246: athrow         
        //   247: iconst_1       
        //   248: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.Vulcan_W:(Z)V
        //   251: areturn        
        //    StackMapTable: 00 0D FF 00 61 00 06 07 00 02 07 00 2C 04 04 01 07 00 77 00 01 07 00 5C 03 58 07 00 5C 03 4B 07 00 25 FA 00 37 FF 00 1E 00 05 07 00 02 07 00 2C 04 04 01 00 02 07 00 77 01 45 07 00 5C 43 07 00 77 43 07 00 5C 43 07 00 77 FF 00 00 00 05 07 00 02 07 00 2C 04 04 01 00 02 07 00 77 01 42 07 00 77
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  74     94     97     101    Ljava/lang/RuntimeException;
        //  88     126    126    130    Ljava/lang/RuntimeException;
        //  198    232    235    239    Ljava/lang/RuntimeException;
        //  227    243    243    247    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0229:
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
    
    public void Vulcan_G(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/ConditionalValue;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          133605599216544
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.Vulcan_W:()Z
        //    37: istore          7
        //    39: getstatic       io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    42: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    45: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    48: iload           7
        //    50: ifne            93
        //    53: ifeq            283
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: aload_2        
        //    64: iconst_0       
        //    65: anewarray       Ljava/lang/Object;
        //    68: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_e:([Ljava/lang/Object;)Ljava/util/Optional;
        //    71: iload           7
        //    73: ifne            156
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: invokevirtual   java/util/Optional.isPresent:()Z
        //    86: goto            93
        //    89: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    92: athrow         
        //    93: ifeq            145
        //    96: aload_2        
        //    97: iconst_0       
        //    98: anewarray       Ljava/lang/Object;
        //   101: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_e:([Ljava/lang/Object;)Ljava/util/Optional;
        //   104: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   107: iconst_1       
        //   108: anewarray       Ljava/lang/Object;
        //   111: dup_x1         
        //   112: swap           
        //   113: iconst_0       
        //   114: swap           
        //   115: aastore        
        //   116: invokestatic    io/github/repooper/packetevents/utils/MojangEitherUtil.Vulcan_R:([Ljava/lang/Object;)Lcom/mojang/datafixers/util/Either;
        //   119: astore          9
        //   121: iload           7
        //   123: lload_3        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: ifle            280
        //   129: ifeq            229
        //   132: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   135: istore          8
        //   137: iinc            8, 1
        //   140: iload           8
        //   142: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   145: aload_2        
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_v:([Ljava/lang/Object;)Ljava/util/Optional;
        //   153: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   156: checkcast       Lio/github/repooper/packetevents/utils/SaltSignature;
        //   159: astore          10
        //   161: aconst_null    
        //   162: astore          11
        //   164: getstatic       io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.VANILLA_SALT_SIGNATURE_CONSTRUCTOR:Ljava/lang/reflect/Constructor;
        //   167: iconst_2       
        //   168: anewarray       Ljava/lang/Object;
        //   171: dup            
        //   172: iconst_0       
        //   173: aload           10
        //   175: iconst_0       
        //   176: anewarray       Ljava/lang/Object;
        //   179: invokevirtual   io/github/repooper/packetevents/utils/SaltSignature.Vulcan_J:([Ljava/lang/Object;)J
        //   182: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   185: aastore        
        //   186: dup            
        //   187: iconst_1       
        //   188: aload           10
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   io/github/repooper/packetevents/utils/SaltSignature.Vulcan_e:([Ljava/lang/Object;)[B
        //   197: aastore        
        //   198: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   201: astore          11
        //   203: goto            213
        //   206: astore          12
        //   208: aload           12
        //   210: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   213: aload           11
        //   215: iconst_1       
        //   216: anewarray       Ljava/lang/Object;
        //   219: dup_x1         
        //   220: swap           
        //   221: iconst_0       
        //   222: swap           
        //   223: aastore        
        //   224: invokestatic    io/github/repooper/packetevents/utils/MojangEitherUtil.Vulcan_c:([Ljava/lang/Object;)Lcom/mojang/datafixers/util/Either;
        //   227: astore          9
        //   229: aload_0        
        //   230: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherClass:Ljava/lang/Class;
        //   233: lload           5
        //   235: iconst_0       
        //   236: aload           9
        //   238: iconst_4       
        //   239: anewarray       Ljava/lang/Object;
        //   242: dup_x1         
        //   243: swap           
        //   244: iconst_3       
        //   245: swap           
        //   246: aastore        
        //   247: dup_x1         
        //   248: swap           
        //   249: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   252: iconst_2       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   261: iconst_1       
        //   262: swap           
        //   263: aastore        
        //   264: dup_x1         
        //   265: swap           
        //   266: iconst_0       
        //   267: swap           
        //   268: aastore        
        //   269: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.Vulcan_u:([Ljava/lang/Object;)V
        //   272: lload_3        
        //   273: lconst_0       
        //   274: lcmp           
        //   275: iflt            302
        //   278: iload           7
        //   280: ifeq            309
        //   283: aload_0        
        //   284: iconst_1       
        //   285: aload_2        
        //   286: iconst_0       
        //   287: anewarray       Ljava/lang/Object;
        //   290: invokevirtual   io/github/repooper/packetevents/utils/ConditionalValue.Vulcan_e:([Ljava/lang/Object;)Ljava/util/Optional;
        //   293: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   296: checkcast       [B
        //   299: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.writeByteArray:(I[B)V
        //   302: goto            309
        //   305: invokestatic    io/github/repooper/packetevents/packetwrappers/login/in/encryptionbegin/WrappedPacketLoginInEncryptionBegin.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   308: athrow         
        //   309: return         
        //    StackMapTable: 00 10 FF 00 3B 00 06 07 00 02 07 00 2C 07 00 77 04 04 01 00 01 07 00 A8 03 4F 07 00 A8 43 07 00 7D 45 07 00 A8 43 01 33 4A 07 00 25 FF 00 31 00 0A 07 00 02 07 00 2C 07 00 77 04 04 01 00 00 07 00 91 07 00 25 00 01 07 00 C7 06 FF 00 0F 00 08 07 00 02 07 00 2C 07 00 77 04 04 01 00 07 00 CD 00 00 72 01 F9 00 02 12 42 07 00 A8 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  63     86     89     93     Ljava/lang/InstantiationException;
        //  53     76     79     83     Ljava/lang/InstantiationException;
        //  39     56     59     63     Ljava/lang/InstantiationException;
        //  164    203    206    213    Ljava/lang/InstantiationException;
        //  164    203    206    213    Ljava/lang/IllegalAccessException;
        //  164    203    206    213    Ljava/lang/reflect/InvocationTargetException;
        //  229    302    305    309    Ljava/lang/InstantiationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0063:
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
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Login$Client.ENCRYPTION_BEGIN != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_W(final boolean vulcan_K) {
        WrappedPacketLoginInEncryptionBegin.Vulcan_K = vulcan_K;
    }
    
    public static boolean Vulcan_a() {
        return WrappedPacketLoginInEncryptionBegin.Vulcan_K;
    }
    
    public static boolean Vulcan_W() {
        final boolean vulcan_a = Vulcan_a();
        try {
            if (!vulcan_a) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        b = Vulcan_a.a(8988399328435989983L, -8288934947757185344L, MethodHandles.lookup().lookupClass()).a(215465614688390L);
        if (Vulcan_W()) {
            Vulcan_W(true);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
