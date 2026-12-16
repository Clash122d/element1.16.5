// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import java.util.List;
import java.util.Iterator;
import java.util.ServiceLoader;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.MainCoroutineDispatcher;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/MainDispatcherLoader;", "", "()V", "FAST_SERVICE_LOADER_ENABLED", "", "dispatcher", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/MainCoroutineDispatcher;", "loadMainDispatcher", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class MainDispatcherLoader
{
    private static final boolean FAST_SERVICE_LOADER_ENABLED;
    @JvmField
    @NotNull
    public static final MainCoroutineDispatcher dispatcher;
    public static final MainDispatcherLoader INSTANCE;
    
    private final MainCoroutineDispatcher loadMainDispatcher() {
        MainCoroutineDispatcher mainCoroutineDispatcher;
        try {
            final List factories = MainDispatcherLoader.FAST_SERVICE_LOADER_ENABLED ? FastServiceLoader.INSTANCE.loadMainDispatcherFactory$kotlinx_coroutines_core() : SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence((Iterator<? extends MainDispatcherFactory>)ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            final Iterable $this$maxBy$iv = factories;
            final int $i$f$maxBy = 0;
            final Iterable $this$maxByOrNull$iv$iv = $this$maxBy$iv;
            final int $i$f$maxByOrNull = 0;
            final Iterator iterator$iv$iv = $this$maxByOrNull$iv$iv.iterator();
            Object o;
            if (!iterator$iv$iv.hasNext()) {
                o = null;
            }
            else {
                Object maxElem$iv$iv = iterator$iv$iv.next();
                if (!iterator$iv$iv.hasNext()) {
                    o = maxElem$iv$iv;
                }
                else {
                    final MainDispatcherFactory it = (MainDispatcherFactory)maxElem$iv$iv;
                    final int n = 0;
                    int maxValue$iv$iv = it.getLoadPriority();
                    do {
                        final Object e$iv$iv = iterator$iv$iv.next();
                        final MainDispatcherFactory it2 = (MainDispatcherFactory)e$iv$iv;
                        final int n2 = 0;
                        final int v$iv$iv = it2.getLoadPriority();
                        if (maxValue$iv$iv < v$iv$iv) {
                            maxElem$iv$iv = e$iv$iv;
                            maxValue$iv$iv = v$iv$iv;
                        }
                    } while (iterator$iv$iv.hasNext());
                    o = maxElem$iv$iv;
                }
            }
            final MainDispatcherFactory $this$tryCreateDispatcher = (MainDispatcherFactory)o;
            MainCoroutineDispatcher tryCreateDispatcher;
            if ($this$tryCreateDispatcher == null || (tryCreateDispatcher = MainDispatchersKt.tryCreateDispatcher($this$tryCreateDispatcher, factories)) == null) {
                tryCreateDispatcher = MainDispatchersKt.createMissingDispatcher$default(null, null, 3, null);
            }
            mainCoroutineDispatcher = tryCreateDispatcher;
        }
        catch (final Throwable e) {
            mainCoroutineDispatcher = MainDispatchersKt.createMissingDispatcher$default(e, null, 2, null);
        }
        return mainCoroutineDispatcher;
    }
    
    private MainDispatcherLoader() {
    }
    
    static {
        final MainDispatcherLoader mainDispatcherLoader = INSTANCE = new MainDispatcherLoader();
        FAST_SERVICE_LOADER_ENABLED = SystemPropsKt.systemProp("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.fast.service.loader", true);
        dispatcher = mainDispatcherLoader.loadMainDispatcher();
    }
}
