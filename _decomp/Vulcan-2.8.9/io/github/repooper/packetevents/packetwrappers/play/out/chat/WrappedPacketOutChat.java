// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.chat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.api.chat.BaseComponent;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.util.UUID;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketOutChat extends WrappedPacket implements SendableWrapper
{
    private static Constructor chatClassConstructor;
    private static Class chatMessageTypeEnum;
    private static Class PLAYER_CHAT_MESSAGE_CLASS;
    private static Class SIGNED_MESSAGE_BODY_CLASS;
    private static Class CHAT_MESSAGE_CONTENT_CLASS;
    private static Class CHAT_MESSAGE_TYPE_CLASS;
    private static Class NETWORK_BOUND_CHAT_TYPE_CLASS;
    private static byte constructorMode;
    private String message;
    private WrappedPacketOutChat$ChatPosition chatPosition;
    private UUID uuid;
    private static final long b;
    
    public WrappedPacketOutChat(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutChat(final String s, final UUID uuid, final boolean b) {
        this(s, WrappedPacketOutChat$ChatPosition.CHAT, uuid, b);
    }
    
    public WrappedPacketOutChat(final BaseComponent baseComponent, final UUID uuid) {
        this(baseComponent, WrappedPacketOutChat$ChatPosition.CHAT, uuid);
    }
    
    public WrappedPacketOutChat(final BaseComponent baseComponent, final WrappedPacketOutChat$ChatPosition wrappedPacketOutChat$ChatPosition, final UUID uuid) {
        this(ComponentSerializer.toString(baseComponent), wrappedPacketOutChat$ChatPosition, uuid, true);
    }
    
    public WrappedPacketOutChat(final String s, final WrappedPacketOutChat$ChatPosition chatPosition, final UUID uuid, final boolean b) {
        final long l = WrappedPacketOutChat.b ^ 0x3EE5857C3C61L ^ 0x168F78D8658DL;
        WrappedPacketOutChat$ChatPosition.Vulcan_j();
        Label_0071: {
            try {
                this.uuid = uuid;
                if (b) {
                    final String vulcan_Q = s;
                    break Label_0071;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            final String vulcan_Q = NMSUtils.Vulcan_Q(new Object[] { s, l });
            try {
                this.message = vulcan_Q;
                this.chatPosition = chatPosition;
                if (AbstractCheck.Vulcan_U() == 0) {
                    WrappedPacketOutChat$ChatPosition.Vulcan_f(new int[1]);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] p0) {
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
        //    12: lload_2        
        //    13: dup2           
        //    14: ldc2_w          54673878488012
        //    17: lxor           
        //    18: lstore          4
        //    20: pop2           
        //    21: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    24: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CHAT:Ljava/lang/Class;
        //    27: astore          7
        //    29: astore          6
        //    31: aload           6
        //    33: ifnonnull       244
        //    36: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    39: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    42: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    45: ifeq            220
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    58: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    61: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    64: lload_2        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: ifle            206
        //    70: aload           6
        //    72: ifnonnull       206
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: ifeq            205
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: ldc             "network.chat.PlayerChatMessage"
        //    94: iconst_1       
        //    95: anewarray       Ljava/lang/Object;
        //    98: dup_x1         
        //    99: swap           
        //   100: iconst_0       
        //   101: swap           
        //   102: aastore        
        //   103: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   106: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.PLAYER_CHAT_MESSAGE_CLASS:Ljava/lang/Class;
        //   109: ldc             "network.chat.SignedMessageBody"
        //   111: iconst_1       
        //   112: anewarray       Ljava/lang/Object;
        //   115: dup_x1         
        //   116: swap           
        //   117: iconst_0       
        //   118: swap           
        //   119: aastore        
        //   120: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   123: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.SIGNED_MESSAGE_BODY_CLASS:Ljava/lang/Class;
        //   126: ldc             "network.chat.ChatMessageContent"
        //   128: iconst_1       
        //   129: anewarray       Ljava/lang/Object;
        //   132: dup_x1         
        //   133: swap           
        //   134: iconst_0       
        //   135: swap           
        //   136: aastore        
        //   137: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   140: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.CHAT_MESSAGE_CONTENT_CLASS:Ljava/lang/Class;
        //   143: ldc             "network.chat.ChatMessageType"
        //   145: iconst_1       
        //   146: anewarray       Ljava/lang/Object;
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   157: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.CHAT_MESSAGE_TYPE_CLASS:Ljava/lang/Class;
        //   160: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.CHAT_MESSAGE_TYPE_CLASS:Ljava/lang/Class;
        //   163: iconst_1       
        //   164: lload           4
        //   166: iconst_3       
        //   167: anewarray       Ljava/lang/Object;
        //   170: dup_x2         
        //   171: dup_x2         
        //   172: pop            
        //   173: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   176: iconst_2       
        //   177: swap           
        //   178: aastore        
        //   179: dup_x1         
        //   180: swap           
        //   181: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   184: iconst_1       
        //   185: swap           
        //   186: aastore        
        //   187: dup_x1         
        //   188: swap           
        //   189: iconst_0       
        //   190: swap           
        //   191: aastore        
        //   192: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //   195: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.NETWORK_BOUND_CHAT_TYPE_CLASS:Ljava/lang/Class;
        //   198: goto            205
        //   201: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   204: athrow         
        //   205: iconst_4       
        //   206: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //   209: lload_2        
        //   210: lconst_0       
        //   211: lcmp           
        //   212: ifle            237
        //   215: aload           6
        //   217: ifnull          493
        //   220: ldc             "ChatMessageType"
        //   222: iconst_1       
        //   223: anewarray       Ljava/lang/Object;
        //   226: dup_x1         
        //   227: swap           
        //   228: iconst_0       
        //   229: swap           
        //   230: aastore        
        //   231: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //   234: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   237: goto            244
        //   240: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   243: athrow         
        //   244: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   247: aload           6
        //   249: lload_2        
        //   250: lconst_0       
        //   251: lcmp           
        //   252: ifle            297
        //   255: ifnonnull       295
        //   258: ifnonnull       292
        //   261: goto            268
        //   264: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   267: athrow         
        //   268: ldc             "network.chat.ChatMessageType"
        //   270: iconst_1       
        //   271: anewarray       Ljava/lang/Object;
        //   274: dup_x1         
        //   275: swap           
        //   276: iconst_0       
        //   277: swap           
        //   278: aastore        
        //   279: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //   282: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   285: goto            292
        //   288: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   295: aload           6
        //   297: ifnonnull       397
        //   300: ifnull          395
        //   303: goto            310
        //   306: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   309: athrow         
        //   310: aload           7
        //   312: iconst_2       
        //   313: anewarray       Ljava/lang/Class;
        //   316: dup            
        //   317: iconst_0       
        //   318: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //   321: aastore        
        //   322: dup            
        //   323: iconst_1       
        //   324: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   327: aastore        
        //   328: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   331: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatClassConstructor:Ljava/lang/reflect/Constructor;
        //   334: iconst_2       
        //   335: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //   338: goto            493
        //   341: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   344: athrow         
        //   345: astore          8
        //   347: aload           7
        //   349: iconst_3       
        //   350: anewarray       Ljava/lang/Class;
        //   353: dup            
        //   354: iconst_0       
        //   355: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //   358: aastore        
        //   359: dup            
        //   360: iconst_1       
        //   361: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   364: aastore        
        //   365: dup            
        //   366: iconst_2       
        //   367: ldc             Ljava/util/UUID;.class
        //   369: aastore        
        //   370: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   373: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatClassConstructor:Ljava/lang/reflect/Constructor;
        //   376: iconst_3       
        //   377: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //   380: goto            390
        //   383: astore          9
        //   385: aload           9
        //   387: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   390: aload           6
        //   392: ifnull          493
        //   395: aload           7
        //   397: iconst_2       
        //   398: anewarray       Ljava/lang/Class;
        //   401: dup            
        //   402: iconst_0       
        //   403: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //   406: aastore        
        //   407: dup            
        //   408: iconst_1       
        //   409: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //   412: aastore        
        //   413: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   416: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatClassConstructor:Ljava/lang/reflect/Constructor;
        //   419: iconst_0       
        //   420: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //   423: goto            493
        //   426: astore          8
        //   428: aload           7
        //   430: iconst_2       
        //   431: anewarray       Ljava/lang/Class;
        //   434: dup            
        //   435: iconst_0       
        //   436: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //   439: aastore        
        //   440: dup            
        //   441: iconst_1       
        //   442: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   445: aastore        
        //   446: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   449: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatClassConstructor:Ljava/lang/reflect/Constructor;
        //   452: iconst_1       
        //   453: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //   456: goto            493
        //   459: astore          9
        //   461: aload           7
        //   463: iconst_1       
        //   464: anewarray       Ljava/lang/Class;
        //   467: dup            
        //   468: iconst_0       
        //   469: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //   472: aastore        
        //   473: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   476: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatClassConstructor:Ljava/lang/reflect/Constructor;
        //   479: iconst_m1      
        //   480: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //   483: goto            493
        //   486: astore          10
        //   488: aload           10
        //   490: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   493: return         
        //    StackMapTable: 00 1F FF 00 33 00 06 07 00 02 07 00 85 04 04 07 00 48 07 00 87 00 01 07 00 6C 03 56 07 00 6C 43 01 45 07 00 6C 03 F7 00 6C 07 00 6C 03 40 01 0D 10 42 07 00 6C 03 53 07 00 6C 03 53 07 00 6C 03 42 07 00 87 FF 00 01 00 06 07 00 02 07 00 85 04 04 07 00 48 07 00 87 00 02 07 00 87 07 00 48 48 07 00 6C 03 5E 07 00 33 43 07 00 6C FF 00 25 00 07 07 00 02 07 00 85 04 04 07 00 48 07 00 87 07 00 6C 00 01 07 00 6C 06 FA 00 04 41 07 00 87 5C 07 00 6C FF 00 20 00 07 07 00 02 07 00 85 04 04 07 00 48 07 00 87 07 00 6C 00 01 07 00 6C FF 00 1A 00 08 07 00 02 07 00 85 04 04 07 00 48 07 00 87 07 00 6C 07 00 6C 00 01 07 00 6C F9 00 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  295    303    306    310    Ljava/lang/NoSuchMethodException;
        //  258    285    288    292    Ljava/lang/NoSuchMethodException;
        //  244    261    264    268    Ljava/lang/NoSuchMethodException;
        //  206    237    240    244    Ljava/lang/NoSuchMethodException;
        //  82     198    201    205    Ljava/lang/NoSuchMethodException;
        //  55     85     88     92     Ljava/lang/NoSuchMethodException;
        //  36     75     78     82     Ljava/lang/NoSuchMethodException;
        //  31     48     51     55     Ljava/lang/NoSuchMethodException;
        //  310    338    345    395    Ljava/lang/NoSuchMethodException;
        //  300    341    341    345    Ljava/lang/IllegalStateException;
        //  347    380    383    390    Ljava/lang/NoSuchMethodException;
        //  395    423    426    493    Ljava/lang/NoSuchMethodException;
        //  428    456    459    493    Ljava/lang/NoSuchMethodException;
        //  461    483    486    493    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    public Object asNMSPacket() {
        final long n = WrappedPacketOutChat.b ^ 0x4BF6EC85D3C8L;
        final long l = n ^ 0x65E0DA98E212L;
        final long i = n ^ 0x627C1B3B56L;
        final long j = n ^ 0x5868953940CL;
        final int[] vulcan_j = WrappedPacketOutChat$ChatPosition.Vulcan_j();
        byte vulcan_i = 0;
        Label_0096: {
            Label_0059: {
                int n2;
                try {
                    n2 = (vulcan_i = (byte)(WrappedPacketOutChat.version.Vulcan_i(ServerVersion.v_1_19) ? 1 : 0));
                    if (vulcan_j != null) {
                        break Label_0096;
                    }
                    if (n2 != 0) {
                        break Label_0059;
                    }
                    break Label_0059;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    if (n2 != 0) {
                        throw new IllegalStateException("You are trying to send the WrappedPacketOutChat packet on 1.19 or above. Please update to packetevents 2.0, this is not supported.");
                    }
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            vulcan_i = (byte)this.Vulcan_F(new Object[] { i }).ordinal();
        }
        final byte b = vulcan_i;
        Object vulcan_d = null;
        Label_0496: {
            Label_0146: {
                Class chatMessageTypeEnum = null;
                Label_0122: {
                    try {
                        chatMessageTypeEnum = WrappedPacketOutChat.chatMessageTypeEnum;
                        if (vulcan_j != null) {
                            break Label_0122;
                        }
                        if (chatMessageTypeEnum == null) {
                            break Label_0146;
                        }
                    }
                    catch (final Exception ex3) {
                        throw a(ex3);
                    }
                    final Class chatMessageTypeEnum2 = WrappedPacketOutChat.chatMessageTypeEnum;
                }
                vulcan_d = EnumUtil.Vulcan_d(new Object[] { chatMessageTypeEnum, b });
                try {
                    switch (WrappedPacketOutChat.constructorMode) {
                        case -1: {
                            return WrappedPacketOutChat.chatClassConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { this.Vulcan_N(new Object[] { l }), j }));
                        }
                        case 0: {
                            break;
                        }
                        case 1: {
                            return WrappedPacketOutChat.chatClassConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { this.Vulcan_N(new Object[] { l }), j }), b);
                        }
                        case 2: {
                            return WrappedPacketOutChat.chatClassConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { this.Vulcan_N(new Object[] { l }), j }), vulcan_d);
                        }
                        case 3: {
                            return WrappedPacketOutChat.chatClassConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { this.Vulcan_N(new Object[] { l }), j }), vulcan_d, this.uuid);
                        }
                        default: {
                            break Label_0496;
                        }
                    }
                }
                catch (final Exception ex4) {
                    throw a(ex4);
                }
            }
            return WrappedPacketOutChat.chatClassConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { this.Vulcan_N(new Object[] { l }), j }), b);
        }
        final Object o = null;
        if (vulcan_j != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return o;
    }
    
    public String Vulcan_N(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          81469516097283
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    30: astore          6
        //    32: aload_0        
        //    33: aload           6
        //    35: ifnonnull       235
        //    38: getfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    41: ifnull          234
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    54: aload           6
        //    56: ifnonnull       97
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    69: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    72: ifeq            205
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: aload_0        
        //    83: iconst_0       
        //    84: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.PLAYER_CHAT_MESSAGE_CLASS:Ljava/lang/Class;
        //    87: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: astore          7
        //    99: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   102: dup            
        //   103: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   106: dup            
        //   107: aload           7
        //   109: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   112: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   115: astore          8
        //   117: aload           8
        //   119: iconst_0       
        //   120: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.SIGNED_MESSAGE_BODY_CLASS:Ljava/lang/Class;
        //   123: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   126: astore          9
        //   128: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   131: dup            
        //   132: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   135: dup            
        //   136: aload           9
        //   138: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   141: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   144: astore          10
        //   146: aload           10
        //   148: iconst_0       
        //   149: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.CHAT_MESSAGE_CONTENT_CLASS:Ljava/lang/Class;
        //   152: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   155: astore          11
        //   157: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   160: dup            
        //   161: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   164: dup            
        //   165: aload           11
        //   167: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   170: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   173: astore          12
        //   175: aload           12
        //   177: lload           4
        //   179: iconst_0       
        //   180: iconst_2       
        //   181: anewarray       Ljava/lang/Object;
        //   184: dup_x1         
        //   185: swap           
        //   186: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   189: iconst_1       
        //   190: swap           
        //   191: aastore        
        //   192: dup_x2         
        //   193: dup_x2         
        //   194: pop            
        //   195: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   198: iconst_0       
        //   199: swap           
        //   200: aastore        
        //   201: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/String;
        //   204: areturn        
        //   205: aload_0        
        //   206: lload           4
        //   208: iconst_0       
        //   209: iconst_2       
        //   210: anewarray       Ljava/lang/Object;
        //   213: dup_x1         
        //   214: swap           
        //   215: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   218: iconst_1       
        //   219: swap           
        //   220: aastore        
        //   221: dup_x2         
        //   222: dup_x2         
        //   223: pop            
        //   224: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/String;
        //   233: areturn        
        //   234: aload_0        
        //   235: getfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.message:Ljava/lang/String;
        //   238: areturn        
        //    StackMapTable: 00 0B FF 00 2F 00 05 07 00 02 07 00 85 04 04 07 00 48 00 01 07 00 33 03 4A 07 00 33 43 07 00 7C 4B 07 00 33 03 4A 07 00 33 43 07 00 4E FB 00 6B 1C 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  32     44     47     51     Ljava/lang/IllegalStateException;
        //  38     59     62     66     Ljava/lang/IllegalStateException;
        //  51     75     78     82     Ljava/lang/IllegalStateException;
        //  66     90     93     97     Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0051:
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
    
    public void Vulcan_W(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          106380622983409
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnonnull       271
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          263
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    61: aload           7
        //    63: ifnonnull       104
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    76: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    79: ifeq            218
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aload_0        
        //    90: iconst_0       
        //    91: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.PLAYER_CHAT_MESSAGE_CLASS:Ljava/lang/Class;
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: astore          8
        //   106: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   109: dup            
        //   110: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   113: dup            
        //   114: aload           8
        //   116: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   119: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   122: astore          9
        //   124: aload           9
        //   126: iconst_0       
        //   127: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.SIGNED_MESSAGE_BODY_CLASS:Ljava/lang/Class;
        //   130: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   133: astore          10
        //   135: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   138: dup            
        //   139: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   142: dup            
        //   143: aload           10
        //   145: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   148: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   151: astore          11
        //   153: aload           11
        //   155: iconst_0       
        //   156: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.CHAT_MESSAGE_CONTENT_CLASS:Ljava/lang/Class;
        //   159: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   162: astore          12
        //   164: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   167: dup            
        //   168: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   171: dup            
        //   172: aload           12
        //   174: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   177: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   180: astore          13
        //   182: aload           13
        //   184: iconst_0       
        //   185: lload           5
        //   187: aload_2        
        //   188: iconst_3       
        //   189: anewarray       Ljava/lang/Object;
        //   192: dup_x1         
        //   193: swap           
        //   194: iconst_2       
        //   195: swap           
        //   196: aastore        
        //   197: dup_x2         
        //   198: dup_x2         
        //   199: pop            
        //   200: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   203: iconst_1       
        //   204: swap           
        //   205: aastore        
        //   206: dup_x1         
        //   207: swap           
        //   208: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   211: iconst_0       
        //   212: swap           
        //   213: aastore        
        //   214: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_B:([Ljava/lang/Object;)V
        //   217: return         
        //   218: aload_0        
        //   219: lload_3        
        //   220: lconst_0       
        //   221: lcmp           
        //   222: ifle            264
        //   225: iconst_0       
        //   226: lload           5
        //   228: aload_2        
        //   229: iconst_3       
        //   230: anewarray       Ljava/lang/Object;
        //   233: dup_x1         
        //   234: swap           
        //   235: iconst_2       
        //   236: swap           
        //   237: aastore        
        //   238: dup_x2         
        //   239: dup_x2         
        //   240: pop            
        //   241: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   244: iconst_1       
        //   245: swap           
        //   246: aastore        
        //   247: dup_x1         
        //   248: swap           
        //   249: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   252: iconst_0       
        //   253: swap           
        //   254: aastore        
        //   255: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.Vulcan_B:([Ljava/lang/Object;)V
        //   258: aload           7
        //   260: ifnull          275
        //   263: aload_0        
        //   264: goto            271
        //   267: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   270: athrow         
        //   271: aload_2        
        //   272: putfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.message:Ljava/lang/String;
        //   275: return         
        //    StackMapTable: 00 0E FF 00 36 00 06 07 00 02 07 00 85 07 00 44 04 04 07 00 48 00 01 07 00 33 03 4A 07 00 33 43 07 00 7C 4B 07 00 33 03 4A 07 00 33 43 07 00 4E FB 00 71 2C 40 07 00 02 42 07 00 33 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  39     51     54     58     Ljava/lang/IllegalStateException;
        //  45     66     69     73     Ljava/lang/IllegalStateException;
        //  58     82     85     89     Ljava/lang/IllegalStateException;
        //  73     97     100    104    Ljava/lang/IllegalStateException;
        //  218    264    267    271    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public Optional Vulcan_D(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          49677139473170
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    30: astore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    35: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    38: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    41: aload           6
        //    43: ifnonnull       200
        //    46: ifeq            172
        //    49: goto            56
        //    52: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    55: athrow         
        //    56: aload_0        
        //    57: iconst_0       
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.PLAYER_CHAT_MESSAGE_CLASS:Ljava/lang/Class;
        //    61: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    64: astore          7
        //    66: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //    69: dup            
        //    70: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    73: dup            
        //    74: aload           7
        //    76: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //    79: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //    82: astore          8
        //    84: aload           8
        //    86: iconst_0       
        //    87: ldc_w           Ljava/util/Optional;.class
        //    90: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    93: checkcast       Ljava/util/Optional;
        //    96: astore          9
        //    98: aload           9
        //   100: aload           6
        //   102: ifnonnull       130
        //   105: invokevirtual   java/util/Optional.isPresent:()Z
        //   108: ifeq            161
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: aload           9
        //   120: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   123: goto            130
        //   126: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: astore          10
        //   132: lload           4
        //   134: aload           10
        //   136: iconst_2       
        //   137: anewarray       Ljava/lang/Object;
        //   140: dup_x1         
        //   141: swap           
        //   142: iconst_1       
        //   143: swap           
        //   144: aastore        
        //   145: dup_x2         
        //   146: dup_x2         
        //   147: pop            
        //   148: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //   157: invokestatic    java/util/Optional.ofNullable:(Ljava/lang/Object;)Ljava/util/Optional;
        //   160: areturn        
        //   161: lload_2        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: ifle            172
        //   167: aload           6
        //   169: ifnull          279
        //   172: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   175: aload           6
        //   177: ifnonnull       218
        //   180: goto            187
        //   183: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   186: athrow         
        //   187: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   190: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   193: goto            200
        //   196: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   199: athrow         
        //   200: ifeq            279
        //   203: aload_0        
        //   204: iconst_0       
        //   205: ldc_w           Ljava/util/Optional;.class
        //   208: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   211: goto            218
        //   214: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   217: athrow         
        //   218: checkcast       Ljava/util/Optional;
        //   221: astore          7
        //   223: aload           7
        //   225: aload           6
        //   227: ifnonnull       282
        //   230: invokevirtual   java/util/Optional.isPresent:()Z
        //   233: ifeq            279
        //   236: goto            243
        //   239: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   242: athrow         
        //   243: aload           7
        //   245: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   248: astore          8
        //   250: lload           4
        //   252: aload           8
        //   254: iconst_2       
        //   255: anewarray       Ljava/lang/Object;
        //   258: dup_x1         
        //   259: swap           
        //   260: iconst_1       
        //   261: swap           
        //   262: aastore        
        //   263: dup_x2         
        //   264: dup_x2         
        //   265: pop            
        //   266: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   269: iconst_0       
        //   270: swap           
        //   271: aastore        
        //   272: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //   275: invokestatic    java/util/Optional.ofNullable:(Ljava/lang/Object;)Ljava/util/Optional;
        //   278: areturn        
        //   279: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   282: areturn        
        //    StackMapTable: 00 12 FF 00 34 00 05 07 00 02 07 00 85 04 04 07 00 48 00 01 07 00 33 03 FF 00 39 00 08 07 00 02 07 00 85 04 04 07 00 48 07 00 4E 07 00 04 07 01 1A 00 01 07 00 33 03 47 07 00 33 43 07 00 4E 1E F8 00 0A 4A 07 00 33 43 07 00 7C 48 07 00 33 43 01 4D 07 00 33 43 07 00 4E FF 00 14 00 06 07 00 02 07 00 85 04 04 07 00 48 07 01 1A 00 01 07 00 33 03 FA 00 23 42 07 01 1A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  32     49     52     56     Ljava/lang/IllegalStateException;
        //  98     111    114    118    Ljava/lang/IllegalStateException;
        //  105    123    126    130    Ljava/lang/IllegalStateException;
        //  161    180    183    187    Ljava/lang/IllegalStateException;
        //  172    193    196    200    Ljava/lang/IllegalStateException;
        //  200    211    214    218    Ljava/lang/IllegalStateException;
        //  223    236    239    243    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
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
    
    public void Vulcan_d(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          96419990624357
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          58278674154200
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    44: astore          9
        //    46: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    49: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    52: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    55: aload           9
        //    57: ifnonnull       210
        //    60: ifeq            182
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: iconst_0       
        //    72: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.PLAYER_CHAT_MESSAGE_CLASS:Ljava/lang/Class;
        //    75: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    78: astore          10
        //    80: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //    83: dup            
        //    84: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    87: dup            
        //    88: aload           10
        //    90: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //    93: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //    96: astore          11
        //    98: aload_2        
        //    99: lload           7
        //   101: iconst_2       
        //   102: anewarray       Ljava/lang/Object;
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   111: iconst_1       
        //   112: swap           
        //   113: aastore        
        //   114: dup_x1         
        //   115: swap           
        //   116: iconst_0       
        //   117: swap           
        //   118: aastore        
        //   119: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/Object;
        //   122: astore          12
        //   124: aload           11
        //   126: ldc_w           Ljava/util/Optional;.class
        //   129: lload           5
        //   131: iconst_0       
        //   132: aload           12
        //   134: invokestatic    java/util/Optional.ofNullable:(Ljava/lang/Object;)Ljava/util/Optional;
        //   137: iconst_4       
        //   138: anewarray       Ljava/lang/Object;
        //   141: dup_x1         
        //   142: swap           
        //   143: iconst_3       
        //   144: swap           
        //   145: aastore        
        //   146: dup_x1         
        //   147: swap           
        //   148: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   151: iconst_2       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_u:([Ljava/lang/Object;)V
        //   171: lload_3        
        //   172: lconst_0       
        //   173: lcmp           
        //   174: iflt            182
        //   177: aload           9
        //   179: ifnull          292
        //   182: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   185: aload           9
        //   187: ifnonnull       244
        //   190: goto            197
        //   193: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   196: athrow         
        //   197: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   200: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   203: goto            210
        //   206: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   209: athrow         
        //   210: ifeq            292
        //   213: aload_2        
        //   214: lload           7
        //   216: iconst_2       
        //   217: anewarray       Ljava/lang/Object;
        //   220: dup_x2         
        //   221: dup_x2         
        //   222: pop            
        //   223: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   226: iconst_1       
        //   227: swap           
        //   228: aastore        
        //   229: dup_x1         
        //   230: swap           
        //   231: iconst_0       
        //   232: swap           
        //   233: aastore        
        //   234: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/Object;
        //   237: goto            244
        //   240: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   243: athrow         
        //   244: astore          10
        //   246: aload_0        
        //   247: ldc_w           Ljava/util/Optional;.class
        //   250: lload           5
        //   252: iconst_0       
        //   253: aload           10
        //   255: invokestatic    java/util/Optional.ofNullable:(Ljava/lang/Object;)Ljava/util/Optional;
        //   258: iconst_4       
        //   259: anewarray       Ljava/lang/Object;
        //   262: dup_x1         
        //   263: swap           
        //   264: iconst_3       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x1         
        //   268: swap           
        //   269: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   272: iconst_2       
        //   273: swap           
        //   274: aastore        
        //   275: dup_x2         
        //   276: dup_x2         
        //   277: pop            
        //   278: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   281: iconst_1       
        //   282: swap           
        //   283: aastore        
        //   284: dup_x1         
        //   285: swap           
        //   286: iconst_0       
        //   287: swap           
        //   288: aastore        
        //   289: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.Vulcan_u:([Ljava/lang/Object;)V
        //   292: return         
        //    StackMapTable: 00 0A FF 00 42 00 07 07 00 02 07 00 85 07 00 44 04 04 04 07 00 48 00 01 07 00 33 03 FB 00 6F 4A 07 00 33 43 07 00 7C 48 07 00 33 43 01 5D 07 00 33 43 07 00 4E 2F
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  46     63     66     70     Ljava/lang/IllegalStateException;
        //  124    190    193    197    Ljava/lang/IllegalStateException;
        //  182    203    206    210    Ljava/lang/IllegalStateException;
        //  210    237    240    244    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0182:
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
    
    public WrappedPacketOutChat$ChatPosition Vulcan_F(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       248
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          247
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //    45: aload           4
        //    47: ifnonnull       236
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: tableswitch {
        //               -2: 100
        //               -1: 123
        //                0: 141
        //                1: 160
        //                2: 160
        //                3: 180
        //          default: 228
        //        }
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.CHAT:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   103: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   106: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_U:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)I
        //   109: i2b            
        //   110: istore          5
        //   112: aload           4
        //   114: lload_2        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: ifle            132
        //   120: ifnull          238
        //   123: aload_0        
        //   124: iconst_0       
        //   125: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readByte:(I)B
        //   128: istore          5
        //   130: aload           4
        //   132: lload_2        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: iflt            157
        //   138: ifnull          238
        //   141: aload_0        
        //   142: iconst_0       
        //   143: lload_2        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: iflt            162
        //   149: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readInt:(I)I
        //   152: i2b            
        //   153: istore          5
        //   155: aload           4
        //   157: ifnull          238
        //   160: aload_0        
        //   161: iconst_0       
        //   162: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   165: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   168: astore          6
        //   170: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   173: aload           6
        //   175: invokevirtual   java/lang/Enum.ordinal:()I
        //   178: aaload         
        //   179: areturn        
        //   180: aload_0        
        //   181: iconst_0       
        //   182: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.NETWORK_BOUND_CHAT_TYPE_CLASS:Ljava/lang/Class;
        //   185: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   188: astore          7
        //   190: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   193: dup            
        //   194: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   197: dup            
        //   198: aload           7
        //   200: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   203: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   206: astore          8
        //   208: aload           8
        //   210: iconst_0       
        //   211: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readInt:(I)I
        //   214: i2b            
        //   215: lload_2        
        //   216: lconst_0       
        //   217: lcmp           
        //   218: iflt            229
        //   221: istore          5
        //   223: aload           4
        //   225: ifnull          238
        //   228: iconst_0       
        //   229: goto            236
        //   232: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: istore          5
        //   238: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   241: iload           5
        //   243: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_M:(Lio/github/repooper/packetevents/utils/server/ServerVersion;I)Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   246: areturn        
        //   247: aload_0        
        //   248: getfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatPosition:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   251: areturn        
        //    StackMapTable: 00 14 FF 00 26 00 04 07 00 02 07 00 85 04 07 00 48 00 01 07 00 33 03 4A 07 00 33 43 01 66 07 00 33 03 16 FF 00 08 00 05 07 00 02 07 00 85 04 07 00 48 01 00 01 07 00 48 FA 00 08 FF 00 0F 00 05 07 00 02 07 00 85 04 07 00 48 01 00 01 07 00 48 FA 00 02 FF 00 01 00 04 07 00 02 07 00 85 04 07 00 48 00 02 07 00 02 01 11 2F 40 01 42 07 00 33 43 01 FC 00 01 01 FA 00 08 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  23     35     38     42     Ljava/lang/IllegalStateException;
        //  29     50     53     57     Ljava/lang/IllegalStateException;
        //  42     96     96     100    Ljava/lang/IllegalStateException;
        //  223    229    232    236    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_P(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_j:()[I
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnonnull       261
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          253
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: lload_3        
        //    50: lconst_0       
        //    51: lcmp           
        //    52: iflt            248
        //    55: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.constructorMode:B
        //    58: tableswitch {
        //                0: 96
        //                1: 127
        //                2: 157
        //                3: 157
        //                4: 207
        //          default: 248
        //        }
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: aload_0        
        //    97: iconst_0       
        //    98: aload_2        
        //    99: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   102: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_U:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)I
        //   105: i2b            
        //   106: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.writeByte:(IB)V
        //   109: aload           5
        //   111: lload_3        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: ifle            250
        //   117: ifnull          248
        //   120: goto            127
        //   123: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: aload_0        
        //   128: iconst_0       
        //   129: aload_2        
        //   130: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   133: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_U:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)I
        //   136: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.writeInt:(II)V
        //   139: aload           5
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            250
        //   147: ifnull          248
        //   150: goto            157
        //   153: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   156: athrow         
        //   157: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatMessageTypeEnum:Ljava/lang/Class;
        //   160: aload_2        
        //   161: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   164: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_U:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)I
        //   167: iconst_2       
        //   168: anewarray       Ljava/lang/Object;
        //   171: dup_x1         
        //   172: swap           
        //   173: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   176: iconst_1       
        //   177: swap           
        //   178: aastore        
        //   179: dup_x1         
        //   180: swap           
        //   181: iconst_0       
        //   182: swap           
        //   183: aastore        
        //   184: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   187: astore          6
        //   189: aload_0        
        //   190: iconst_0       
        //   191: aload           6
        //   193: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.writeEnumConstant:(ILjava/lang/Enum;)V
        //   196: aload           5
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: ifle            250
        //   204: ifnull          248
        //   207: aload_0        
        //   208: iconst_0       
        //   209: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.NETWORK_BOUND_CHAT_TYPE_CLASS:Ljava/lang/Class;
        //   212: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   215: astore          7
        //   217: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   220: dup            
        //   221: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   224: dup            
        //   225: aload           7
        //   227: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   230: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   233: astore          8
        //   235: aload           8
        //   237: iconst_0       
        //   238: aload_2        
        //   239: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   242: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_U:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)I
        //   245: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeInt:(II)V
        //   248: aload           5
        //   250: ifnull          265
        //   253: aload_0        
        //   254: goto            261
        //   257: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: aload_2        
        //   262: putfield        io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat.chatPosition:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   265: return         
        //    StackMapTable: 00 0F FF 00 2D 00 05 07 00 02 07 00 85 07 00 21 04 07 00 48 00 01 07 00 33 03 6A 07 00 33 03 5A 07 00 33 03 59 07 00 33 03 31 28 41 07 00 48 02 43 07 00 33 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  30     42     45     49     Ljava/lang/IllegalStateException;
        //  36     92     92     96     Ljava/lang/IllegalStateException;
        //  49     120    123    127    Ljava/lang/IllegalStateException;
        //  96     150    153    157    Ljava/lang/IllegalStateException;
        //  248    254    257    261    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
        b = Vulcan_a.a(6165106976707307949L, 1038258899661747737L, MethodHandles.lookup().lookupClass()).a(279679968537582L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
