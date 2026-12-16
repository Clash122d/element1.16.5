// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder;

import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import kotlin.jvm.internal.Intrinsics;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.ScopedBindingBuilder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\u0007\u001a\u00020\bH\u0096\u0001J\u0015\u0010\t\u001a\u00020\b\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u000bH\u0086\bJ\u0019\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rH\u0096\u0001J9\u0010\t\u001a\u00020\b2.\u0010\u000f\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00010\u000b0\u000b \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00100\u0010H\u0096\u0001R\u0014\u0010\u0004\u001a\u00020\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinScopedBindingBuilder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/ScopedBindingBuilder;", "self", "(Lcom/google/inject/binder/ScopedBindingBuilder;)V", "delegate", "getDelegate", "()Lcom/google/inject/binder/ScopedBindingBuilder;", "asEagerSingleton", "", "in", "TAnn", "", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "kotlin.jvm.PlatformType", "scopeAnnotation", "Ljava/lang/Class;", "kotlin-guice" })
public abstract class KotlinScopedBindingBuilder implements ScopedBindingBuilder
{
    @NotNull
    private final ScopedBindingBuilder delegate;
    private final ScopedBindingBuilder self;
    
    @NotNull
    public ScopedBindingBuilder getDelegate() {
        return this.delegate;
    }
    
    public KotlinScopedBindingBuilder(@NotNull final ScopedBindingBuilder self) {
        Intrinsics.checkNotNullParameter(self, "self");
        this.self = self;
        this.delegate = this.self;
    }
    
    @Override
    public void asEagerSingleton() {
        this.self.asEagerSingleton();
    }
    
    @Override
    public void in(final Scope scope) {
        this.self.in(scope);
    }
    
    @Override
    public void in(final Class<? extends Annotation> scopeAnnotation) {
        this.self.in(scopeAnnotation);
    }
}
