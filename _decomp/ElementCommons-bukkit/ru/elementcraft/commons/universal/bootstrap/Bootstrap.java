// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.bootstrap;

import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.Guice;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00040\u0003"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010
                                                   \u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bR\u0018\u0010\u0002\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004
                                                   \u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010	X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006""" }, d2 = { "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "", "modules", "", "Lru/elementcraft/commons/__libraries__/com/google/inject/Module;", "<init>", "([Lcom/google/inject/Module;)V", "[Lru/elementcraft/commons/__libraries__/com/google/inject/Module;", "entryPoint", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "enable", "", "disable", "universal" })
public final class Bootstrap
{
    @NotNull
    private final Module[] modules;
    @Nullable
    private EntryPoint entryPoint;
    
    public Bootstrap(@NotNull final Module... modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.modules = modules;
    }
    
    public final void enable() {
        try {
            final Stage production = Stage.PRODUCTION;
            final Module[] modules = this.modules;
            final Injector injector = Guice.createInjector(production, (Module[])Arrays.copyOf(modules, modules.length));
            this.entryPoint = injector.getInstance(EntryPoint.class);
            final EntryPoint entryPoint = this.entryPoint;
            if (entryPoint != null) {
                entryPoint.enable();
            }
        }
        catch (final Throwable e) {
            LoggerFactory.getLogger((Class)this.getClass()).error("Failed to enable", e);
        }
    }
    
    public final void disable() {
        try {
            final EntryPoint entryPoint = this.entryPoint;
            if (entryPoint != null) {
                entryPoint.disable();
            }
        }
        catch (final Throwable e) {
            LoggerFactory.getLogger((Class)this.getClass()).error("Failed to disable", e);
        }
    }
}
