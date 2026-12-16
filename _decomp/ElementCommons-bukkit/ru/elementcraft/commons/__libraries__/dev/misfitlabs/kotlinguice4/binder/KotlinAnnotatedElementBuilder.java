// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder;

import kotlin.jvm.internal.Intrinsics;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedElementBuilder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u0007\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\tH\u0086\bJ9\u0010\u0006\u001a\u00020\u00072.\u0010\n\u001a*\u0012\u000e\b\u0001\u0012\n \f*\u0004\u0018\u00010\t0\t \f*\u0014\u0012\u000e\b\u0001\u0012\n \f*\u0004\u0018\u00010\t0\t\u0018\u00010\u000b0\u000bH\u0096\u0001J\u0019\u0010\u0006\u001a\u00020\u00072\u000e\u0010\r\u001a\n \f*\u0004\u0018\u00010\t0\tH\u0096\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedElementBuilder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/AnnotatedElementBuilder;", "delegate", "(Lcom/google/inject/binder/AnnotatedElementBuilder;)V", "getDelegate", "()Lcom/google/inject/binder/AnnotatedElementBuilder;", "annotatedWith", "", "TAnn", "", "annotationType", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "annotation", "kotlin-guice" })
public final class KotlinAnnotatedElementBuilder implements AnnotatedElementBuilder
{
    @NotNull
    private final AnnotatedElementBuilder delegate;
    
    @NotNull
    public final AnnotatedElementBuilder getDelegate() {
        return this.delegate;
    }
    
    public KotlinAnnotatedElementBuilder(@NotNull final AnnotatedElementBuilder delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
    
    @Override
    public void annotatedWith(final Class<? extends Annotation> annotationType) {
        this.delegate.annotatedWith(annotationType);
    }
    
    @Override
    public void annotatedWith(final Annotation annotation) {
        this.delegate.annotatedWith(annotation);
    }
}
