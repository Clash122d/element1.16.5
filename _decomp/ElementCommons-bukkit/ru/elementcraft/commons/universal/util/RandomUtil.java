// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.util;

import java.util.concurrent.ThreadLocalRandom;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import org.jetbrains.annotations.Contract;
import java.util.function.Supplier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.security.SecureRandom;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/universal/util/RandomUtil;", "", "<init>", "()V", "Companion", "universal" })
public final class RandomUtil
{
    @NotNull
    public static final Companion Companion;
    private static final ThreadLocal<SecureRandom> secureRandom;
    
    private static final SecureRandom secureRandom$lambda$0() {
        return new SecureRandom();
    }
    
    public static final /* synthetic */ ThreadLocal access$getSecureRandom$cp() {
        return RandomUtil.secureRandom;
    }
    
    static {
        Companion = new Companion(null);
        secureRandom = ThreadLocal.withInitial((Supplier<? extends SecureRandom>)RandomUtil::secureRandom$lambda$0);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00004
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u001e
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0007J!\u0010\f\u001a\u0002H\r"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000fH\u0007¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0006H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007R2\u0010\u0004\u001a&\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/commons/universal/util/RandomUtil$Companion;", "", "<init>", "()V", "secureRandom", "Ljava/lang/ThreadLocal;", "Ljava/security/SecureRandom;", "kotlin.jvm.PlatformType", "lucky", "", "chance", "", "randomElement", "T", "collection", "", "(Ljava/util/Collection;)Ljava/lang/Object;", "secure", "engine", "Ljava/util/concurrent/ThreadLocalRandom;", "universal" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Contract(pure = true)
        public final boolean lucky(final int chance) {
            return switch (chance) {
                case 100 -> true;
                case 0 -> false;
                case 50 -> this.engine().nextBoolean();
                default -> this.engine().nextInt(0, 101) <= chance;
            };
        }
        
        @Contract(pure = true)
        public final <T> T randomElement(@NotNull final Collection<? extends T> collection) {
            Intrinsics.checkNotNullParameter(collection, "collection");
            Validate.notEmpty((CharSequence)"Collection is empty");
            final int result = this.engine().nextInt(0, collection.size());
            final Iterator iterator = collection.iterator();
            int n = 0;
            while (iterator.hasNext()) {
                final int current = n;
                ++n;
                final Object t = iterator.next();
                if (current == result) {
                    return (T)t;
                }
            }
            throw new IllegalStateException("Should never reach here");
        }
        
        @Contract(pure = true)
        @NotNull
        public final SecureRandom secure() {
            final SecureRandom value = RandomUtil.access$getSecureRandom$cp().get();
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            return value;
        }
        
        @Contract(pure = true)
        @NotNull
        public final ThreadLocalRandom engine() {
            final ThreadLocalRandom current = ThreadLocalRandom.current();
            Intrinsics.checkNotNullExpressionValue(current, "current(...)");
            return current;
        }
    }
}
