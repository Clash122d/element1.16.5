// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.ext;

import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0002\u001a\u000e\u0010\u0005\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0002\"\u001e\u0010\u0000\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "classNames", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "", "getFullName", "saveCache", "koin-core" })
public final class KClassExtKt
{
    @NotNull
    private static final Map<KClass<?>, String> classNames;
    
    @NotNull
    public static final String getFullName(@NotNull final KClass<?> $this$getFullName) {
        Intrinsics.checkNotNullParameter($this$getFullName, "<this>");
        String saveCache;
        if ((saveCache = KClassExtKt.classNames.get($this$getFullName)) == null) {
            saveCache = saveCache($this$getFullName);
        }
        return saveCache;
    }
    
    @NotNull
    public static final String saveCache(@NotNull final KClass<?> $this$saveCache) {
        Intrinsics.checkNotNullParameter($this$saveCache, "<this>");
        final String name = KoinPlatformTools.INSTANCE.getClassName($this$saveCache);
        KClassExtKt.classNames.put($this$saveCache, name);
        return name;
    }
    
    static {
        classNames = KoinPlatformTools.INSTANCE.safeHashMap();
    }
}
