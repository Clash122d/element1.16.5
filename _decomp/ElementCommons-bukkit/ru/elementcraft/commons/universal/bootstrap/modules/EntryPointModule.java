// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.bootstrap.modules;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0016\u0010\u0002\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006	""" }, d2 = { "Lru/elementcraft/commons/universal/bootstrap/modules/EntryPointModule;", "Lru/elementcraft/commons/__libraries__/com/google/inject/AbstractModule;", "entryPointClazz", "Ljava/lang/Class;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "<init>", "(Ljava/lang/Class;)V", "configure", "", "universal" })
public final class EntryPointModule extends AbstractModule
{
    @NotNull
    private final Class<? extends EntryPoint> entryPointClazz;
    
    public EntryPointModule(@NotNull final Class<? extends EntryPoint> entryPointClazz) {
        Intrinsics.checkNotNullParameter(entryPointClazz, "entryPointClazz");
        this.entryPointClazz = entryPointClazz;
    }
    
    @Override
    protected void configure() {
        this.bind(EntryPoint.class).to((Class<?>)this.entryPointClazz);
    }
}
