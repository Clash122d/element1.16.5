// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate.type;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u000b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010	J	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration;", "", "address", "", "port", "", "user", "password", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getPort", "()I", "getUser", "getPassword", "redissonConfig", "Lru/elementcraft/commons/__libraries__/org/redisson/config/Config;", "getRedissonConfig", "()Lorg/redisson/config/Config;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        RedisConfiguration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 RedisConfiguration.kt
                        ru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,24:1
                        1#2:25
                        *E
                        """ })
public final class RedisConfiguration
{
    @NotNull
    private final String address;
    private final int port;
    @NotNull
    private final String user;
    @NotNull
    private final String password;
    
    public RedisConfiguration(@NotNull final String address, final int port, @NotNull final String user, @NotNull final String password) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(password, "password");
        this.address = address;
        this.port = port;
        this.user = user;
        this.password = password;
    }
    
    @NotNull
    public final String getAddress() {
        return this.address;
    }
    
    public final int getPort() {
        return this.port;
    }
    
    @NotNull
    public final String getUser() {
        return this.user;
    }
    
    @NotNull
    public final String getPassword() {
        return this.password;
    }
    
    @NotNull
    public final Config getRedissonConfig() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   ru/elementcraft/commons/__libraries__/org/redisson/config/Config.<init>:()V
        //     7: astore_1       
        //     8: aload_1        
        //     9: astore_2        /* $this$_get_redissonConfig__u24lambda_u242 */
        //    10: iconst_0       
        //    11: istore_3        /* $i$a$-apply-RedisConfiguration$redissonConfig$1 */
        //    12: aload_2         /* $this$_get_redissonConfig__u24lambda_u242 */
        //    13: invokevirtual   ru/elementcraft/commons/__libraries__/org/redisson/config/Config.useSingleServer:()Lru/elementcraft/commons/__libraries__/org/redisson/config/SingleServerConfig;
        //    16: aload_0         /* this */
        //    17: getfield        ru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration.address:Ljava/lang/String;
        //    20: aload_0         /* this */
        //    21: getfield        ru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration.port:I
        //    24: invokedynamic   BootstrapMethod #0, makeConcatWithConstants:(Ljava/lang/String;I)Ljava/lang/String;
        //    29: invokevirtual   ru/elementcraft/commons/__libraries__/org/redisson/config/SingleServerConfig.setAddress:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/org/redisson/config/SingleServerConfig;
        //    32: aload_0         /* this */
        //    33: getfield        ru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration.user:Ljava/lang/String;
        //    36: astore          4
        //    38: aload           4
        //    40: astore          5
        //    42: astore          6
        //    44: iconst_0       
        //    45: istore          $i$a$-takeIf-RedisConfiguration$redissonConfig$1$1
        //    47: aload           it
        //    49: checkcast       Ljava/lang/CharSequence;
        //    52: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    55: ifne            62
        //    58: iconst_1       
        //    59: goto            63
        //    62: iconst_0       
        //    63: nop            
        //    64: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    67: aload           6
        //    69: swap           
        //    70: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    73: ifeq            81
        //    76: aload           4
        //    78: goto            82
        //    81: aconst_null    
        //    82: invokevirtual   ru/elementcraft/commons/__libraries__/org/redisson/config/SingleServerConfig.setUsername:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/org/redisson/config/BaseConfig;
        //    85: checkcast       Lru/elementcraft/commons/__libraries__/org/redisson/config/SingleServerConfig;
        //    88: aload_0         /* this */
        //    89: getfield        ru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration.password:Ljava/lang/String;
        //    92: astore          4
        //    94: aload           4
        //    96: astore          5
        //    98: astore          6
        //   100: iconst_0       
        //   101: istore          $i$a$-takeIf-RedisConfiguration$redissonConfig$1$2
        //   103: aload           it
        //   105: checkcast       Ljava/lang/CharSequence;
        //   108: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   111: ifne            118
        //   114: iconst_1       
        //   115: goto            119
        //   118: iconst_0       
        //   119: nop            
        //   120: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   123: aload           6
        //   125: swap           
        //   126: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   129: ifeq            137
        //   132: aload           4
        //   134: goto            138
        //   137: aconst_null    
        //   138: invokevirtual   ru/elementcraft/commons/__libraries__/org/redisson/config/SingleServerConfig.setPassword:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/org/redisson/config/BaseConfig;
        //   141: pop            
        //   142: nop            
        //   143: aload_1        
        //   144: areturn        
        //    StackMapTable: 00 08 FF 00 3E 00 08 07 00 02 07 00 51 07 00 51 01 07 00 72 07 00 72 07 00 64 01 00 00 40 01 51 07 00 64 FF 00 00 00 08 07 00 02 07 00 51 07 00 51 01 07 00 72 07 00 72 07 00 64 01 00 02 07 00 64 07 00 72 23 40 01 51 07 00 64 FF 00 00 00 08 07 00 02 07 00 51 07 00 51 01 07 00 72 07 00 72 07 00 64 01 00 02 07 00 64 07 00 72
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    @NotNull
    public final String component1() {
        return this.address;
    }
    
    public final int component2() {
        return this.port;
    }
    
    @NotNull
    public final String component3() {
        return this.user;
    }
    
    @NotNull
    public final String component4() {
        return this.password;
    }
    
    @NotNull
    public final RedisConfiguration copy(@NotNull final String address, final int port, @NotNull final String user, @NotNull final String password) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(password, "password");
        return new RedisConfiguration(address, port, user, password);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "RedisConfiguration(address=" + this.address + ", port=" + this.port + ", user=" + this.user + ", password=" + this.password;
    }
    
    @Override
    public int hashCode() {
        int result = this.address.hashCode();
        result = result * 31 + Integer.hashCode(this.port);
        result = result * 31 + this.user.hashCode();
        result = result * 31 + this.password.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedisConfiguration)) {
            return false;
        }
        final RedisConfiguration redisConfiguration = (RedisConfiguration)other;
        return Intrinsics.areEqual(this.address, redisConfiguration.address) && this.port == redisConfiguration.port && Intrinsics.areEqual(this.user, redisConfiguration.user) && Intrinsics.areEqual(this.password, redisConfiguration.password);
    }
    
    public RedisConfiguration() {
        this(null, 0, null, null, 15, null);
    }
}
