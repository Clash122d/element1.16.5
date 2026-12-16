// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ModuleAnnotatedMethodScanner;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverter;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.matcher.Matcher;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedConstantBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedElementBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinAnnotatedElementBuilder;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.PrivateBinder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u00ce\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nH\u0096\u0001JX\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\f0\f28\u0010\r\u001a(\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f \u000b*\u0014\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\u000e0\u000e\"\n \u000b*\u0004\u0018\u00010\u000f0\u000fH\u0096\u0001¢\u0006\u0002\u0010\u0010J\u0019\u0010\u0007\u001a\u00020\b2\u000e\u0010\u0011\u001a\n \u000b*\u0004\u0018\u00010\u00120\u0012H\u0096\u0001Jk\u0010\u0013\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u00140\u0014\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u0016\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u00170\u0017H\u0096\u0001Jk\u0010\u0013\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u00180\u0018\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u0019\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u001a0\u001aH\u0096\u0001Jk\u0010\u0013\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u00180\u0018\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u001b\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u001c0\u001cH\u0096\u0001J\u0011\u0010\u001d\u001a\n \u000b*\u0004\u0018\u00010\u001e0\u001eH\u0096\u0001J¸\u0001\u0010\u001f\u001a\u00020\b2>\u0010 \u001a:\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001c \u000b*\u001c\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001c\u0018\u00010!0!2.\u0010\"\u001a*\u0012\u000e\b\u0000\u0012\n \u000b*\u0004\u0018\u00010#0# \u000b*\u0014\u0012\u000e\b\u0000\u0012\n \u000b*\u0004\u0018\u00010#0#\u0018\u00010!0!28\u0010$\u001a(\u0012\f\u0012\n \u000b*\u0004\u0018\u00010%0% \u000b*\u0014\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010%0%\u0018\u00010\u000e0\u000e\"\n \u000b*\u0004\u0018\u00010%0%H\u0096\u0001¢\u0006\u0002\u0010&J\u0088\u0001\u0010'\u001a\u00020\b2>\u0010(\u001a:\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010)0) \u000b*\u001c\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010)0)\u0018\u00010!0!28\u0010*\u001a(\u0012\f\u0012\n \u000b*\u0004\u0018\u00010+0+ \u000b*\u0014\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010+0+\u0018\u00010\u000e0\u000e\"\n \u000b*\u0004\u0018\u00010+0+H\u0096\u0001¢\u0006\u0002\u0010,JY\u0010'\u001a\u00020\b2>\u0010-\u001a:\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001a0\u001a \u000b*\u001c\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001a0\u001a\u0018\u00010!0!2\u000e\u0010.\u001a\n \u000b*\u0004\u0018\u00010/0/H\u0096\u0001JI\u00100\u001a\u00020\b2.\u00101\u001a*\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010202 \u000b*\u0014\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010202\u0018\u00010\u001c0\u001c2\u000e\u00103\u001a\n \u000b*\u0004\u0018\u00010404H\u0096\u0001JY\u00105\u001a\u00020\b2>\u0010-\u001a:\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001a0\u001a \u000b*\u001c\u0012\u0016\b\u0000\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001a0\u001a\u0018\u00010!0!2\u000e\u00106\u001a\n \u000b*\u0004\u0018\u00010707H\u0096\u0001J\u0011\u00108\u001a\n \u000b*\u0004\u0018\u00010909H\u0096\u0001J\t\u0010:\u001a\u00020\bH\u0096\u0001J\u0011\u0010;\u001a\u00020<\"\u0006\b\u0000\u0010\u0015\u0018\u0001H\u0086\bJ!\u0010;\u001a\u00020\b2\u0016\u0010\u0016\u001a\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u00170\u0017H\u0096\u0001J)\u0010;\u001a\n \u000b*\u0004\u0018\u00010=0=2\u0016\u0010\u001b\u001a\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001a0\u001aH\u0096\u0001J)\u0010;\u001a\n \u000b*\u0004\u0018\u00010=0=2\u0016\u0010\u001b\u001a\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001cH\u0096\u0001Jk\u0010>\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010?0?\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u0019\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u001a0\u001aH\u0096\u0001Jk\u0010>\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010?0?\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u001b\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u001c0\u001cH\u0096\u0001Jk\u0010@\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010A0A\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u0016\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u00170\u0017H\u0096\u0001Jk\u0010@\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010A0A\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010B\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010C0CH\u0096\u0001Jk\u0010@\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010A0A\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u001b\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u001c0\u001cH\u0096\u0001J\u0019\u0010D\u001a\u00020\b2\u000e\u0010E\u001a\n \u000b*\u0004\u0018\u00010F0FH\u0096\u0001J\u0011\u0010G\u001a\n \u000b*\u0004\u0018\u00010\u00020\u0002H\u0096\u0001J\\\u0010H\u001a\u00020\b\"\u0010\b\u0000\u0010\u0015*\n \u000b*\u0004\u0018\u00010\u000f0\u000f2*\u0010\u001b\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u0001H\u0015H\u0015\u0018\u00010\u001a0\u001a2\u000e\u0010I\u001a\n \u000b*\u0004\u0018\u0001H\u0015H\u0015H\u0096\u0001¢\u0006\u0002\u0010JJ\u0019\u0010H\u001a\u00020\b2\u000e\u0010I\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000fH\u0096\u0001J`\u0010K\u001a\u00020\b2P\u0010L\u001a8\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001c \u000b*\u001c\u0012\u0016\b\u0001\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001c\u0018\u00010\u000e0\u000e\"\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0002\u0010MJ\t\u0010N\u001a\u00020\bH\u0096\u0001J\t\u0010O\u001a\u00020\bH\u0096\u0001J\t\u0010P\u001a\u00020\bH\u0096\u0001J\u0019\u0010Q\u001a\u00020\b2\u000e\u0010R\u001a\n \u000b*\u0004\u0018\u00010S0SH\u0096\u0001Jh\u0010T\u001a\n \u000b*\u0004\u0018\u00010\u00020\u00022P\u0010U\u001a8\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001c \u000b*\u001c\u0012\u0016\b\u0001\u0012\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001c\u0018\u00010\u000e0\u000e\"\u0012\u0012\u0002\b\u0003 \u000b*\b\u0012\u0002\b\u0003\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0002\u0010VJ!\u0010W\u001a\n \u000b*\u0004\u0018\u00010\u00020\u00022\u000e\u0010X\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000fH\u0096\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006Y" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinPrivateBinder;", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinBinder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/PrivateBinder;", "delegate", "(Lcom/google/inject/PrivateBinder;)V", "getDelegate", "()Lcom/google/inject/PrivateBinder;", "addError", "", "message", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/Message;", "kotlin.jvm.PlatformType", "", "arguments", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "bind", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/LinkedBindingBuilder;", "T", "key", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/AnnotatedBindingBuilder;", "typeLiteral", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "type", "Ljava/lang/Class;", "bindConstant", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/AnnotatedConstantBindingBuilder;", "bindInterceptor", "classMatcher", "Lru/elementcraft/commons/__libraries__/com/google/inject/matcher/Matcher;", "methodMatcher", "Ljava/lang/reflect/Method;", "interceptors", "Lru/elementcraft/commons/__libraries__/org/aopalliance/intercept/MethodInterceptor;", "(Lcom/google/inject/matcher/Matcher;Lcom/google/inject/matcher/Matcher;[Lorg/aopalliance/intercept/MethodInterceptor;)V", "bindListener", "bindingMatcher", "Lru/elementcraft/commons/__libraries__/com/google/inject/Binding;", "listeners", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/ProvisionListener;", "(Lcom/google/inject/matcher/Matcher;[Lcom/google/inject/spi/ProvisionListener;)V", "typeMatcher", "listener", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/TypeListener;", "bindScope", "annotationType", "", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "convertToTypes", "converter", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/TypeConverter;", "currentStage", "Lru/elementcraft/commons/__libraries__/com/google/inject/Stage;", "disableCircularProxies", "expose", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedElementBuilder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/AnnotatedElementBuilder;", "getMembersInjector", "Lru/elementcraft/commons/__libraries__/com/google/inject/MembersInjector;", "getProvider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "dependency", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/Dependency;", "install", "module", "Lru/elementcraft/commons/__libraries__/com/google/inject/Module;", "newPrivateBinder", "requestInjection", "instance", "(Lcom/google/inject/TypeLiteral;Ljava/lang/Object;)V", "requestStaticInjection", "types", "([Ljava/lang/Class;)V", "requireAtInjectOnConstructors", "requireExactBindingAnnotations", "requireExplicitBindings", "scanModulesForAnnotatedMethods", "scanner", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/ModuleAnnotatedMethodScanner;", "skipSources", "classesToSkip", "([Ljava/lang/Class;)Lcom/google/inject/PrivateBinder;", "withSource", "source", "kotlin-guice" })
public final class KotlinPrivateBinder extends KotlinBinder implements PrivateBinder
{
    @NotNull
    private final PrivateBinder delegate;
    
    @NotNull
    @Override
    public PrivateBinder getDelegate() {
        return this.delegate;
    }
    
    public KotlinPrivateBinder(@NotNull final PrivateBinder delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super(delegate);
        this.delegate = delegate;
    }
    
    @Override
    public void addError(final Message message) {
        this.delegate.addError(message);
    }
    
    @Override
    public void addError(final String message, final Object... arguments) {
        this.delegate.addError(message, arguments);
    }
    
    @Override
    public void addError(final Throwable t) {
        this.delegate.addError(t);
    }
    
    @Override
    public <T> LinkedBindingBuilder<T> bind(final Key<T> key) {
        return this.delegate.bind(key);
    }
    
    @Override
    public <T> AnnotatedBindingBuilder<T> bind(final TypeLiteral<T> typeLiteral) {
        return this.delegate.bind(typeLiteral);
    }
    
    @Override
    public <T> AnnotatedBindingBuilder<T> bind(final Class<T> type) {
        return this.delegate.bind(type);
    }
    
    @Override
    public AnnotatedConstantBindingBuilder bindConstant() {
        return this.delegate.bindConstant();
    }
    
    @Override
    public void bindInterceptor(final Matcher<? super Class<?>> classMatcher, final Matcher<? super Method> methodMatcher, final MethodInterceptor... interceptors) {
        this.delegate.bindInterceptor(classMatcher, methodMatcher, interceptors);
    }
    
    @Override
    public void bindListener(final Matcher<? super Binding<?>> bindingMatcher, final ProvisionListener... listeners) {
        this.delegate.bindListener(bindingMatcher, listeners);
    }
    
    @Override
    public void bindListener(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeListener listener) {
        this.delegate.bindListener(typeMatcher, listener);
    }
    
    @Override
    public void bindScope(final Class<? extends Annotation> annotationType, final Scope scope) {
        this.delegate.bindScope(annotationType, scope);
    }
    
    @Override
    public void convertToTypes(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeConverter converter) {
        this.delegate.convertToTypes(typeMatcher, converter);
    }
    
    @Override
    public Stage currentStage() {
        return this.delegate.currentStage();
    }
    
    @Override
    public void disableCircularProxies() {
        this.delegate.disableCircularProxies();
    }
    
    @Override
    public void expose(final Key<?> key) {
        this.delegate.expose(key);
    }
    
    @Override
    public AnnotatedElementBuilder expose(final TypeLiteral<?> type) {
        return this.delegate.expose(type);
    }
    
    @Override
    public AnnotatedElementBuilder expose(final Class<?> type) {
        return this.delegate.expose(type);
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral) {
        return this.delegate.getMembersInjector(typeLiteral);
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final Class<T> type) {
        return this.delegate.getMembersInjector(type);
    }
    
    @Override
    public <T> Provider<T> getProvider(final Key<T> key) {
        return this.delegate.getProvider(key);
    }
    
    @Override
    public <T> Provider<T> getProvider(final Dependency<T> dependency) {
        return this.delegate.getProvider(dependency);
    }
    
    @Override
    public <T> Provider<T> getProvider(final Class<T> type) {
        return this.delegate.getProvider(type);
    }
    
    @Override
    public void install(final Module module) {
        this.delegate.install(module);
    }
    
    @Override
    public PrivateBinder newPrivateBinder() {
        return this.delegate.newPrivateBinder();
    }
    
    @Override
    public <T> void requestInjection(final TypeLiteral<T> type, final T instance) {
        this.delegate.requestInjection(type, instance);
    }
    
    @Override
    public void requestInjection(final Object instance) {
        this.delegate.requestInjection(instance);
    }
    
    @Override
    public void requestStaticInjection(final Class<?>... types) {
        this.delegate.requestStaticInjection(types);
    }
    
    @Override
    public void requireAtInjectOnConstructors() {
        this.delegate.requireAtInjectOnConstructors();
    }
    
    @Override
    public void requireExactBindingAnnotations() {
        this.delegate.requireExactBindingAnnotations();
    }
    
    @Override
    public void requireExplicitBindings() {
        this.delegate.requireExplicitBindings();
    }
    
    @Override
    public void scanModulesForAnnotatedMethods(final ModuleAnnotatedMethodScanner scanner) {
        this.delegate.scanModulesForAnnotatedMethods(scanner);
    }
    
    @Override
    public PrivateBinder skipSources(final Class<?>... classesToSkip) {
        return this.delegate.skipSources(classesToSkip);
    }
    
    @Override
    public PrivateBinder withSource(final Object source) {
        return this.delegate.withSource(source);
    }
}
