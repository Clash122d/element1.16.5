// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import com.google.common.collect.ImmutableList;
import java.lang.invoke.LambdaConversionException;
import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.function.Function;
import org.enginehub.piston.util.CaseHelper;
import com.google.common.base.Throwables;
import com.google.common.base.Preconditions;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import com.google.common.reflect.TypeToken;
import java.util.List;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;

public class ArgumentConverters
{
    private static final ArgumentConverter<String> STRING_ARGUMENT_CONVERTER;
    private static final String CONVERTER_CONVERT = "convert";
    private static final MethodType HANDLE_TO_CONVERTER;
    private static final MethodType CONVERTER_SIG;
    private static final MethodHandle HANDLE_TO_CONVERTER_CONVERTER;
    private static final MethodHandle SUCCESSFUL_CONVERSION_FROM;
    private static final MethodHandle FAILED_CONVERSION_FROM;
    private static final List<ACProvider<Object>> PROVIDERS;
    
    public static ArgumentConverter<String> forString() {
        return ArgumentConverters.STRING_ARGUMENT_CONVERTER;
    }
    
    private static <T> Optional<ArgumentConverter<T>> valueOfConverters(final TypeToken<T> type) {
        final Class<?> c = type.wrap().getRawType();
        MethodHandle handle;
        try {
            handle = MethodHandles.publicLookup().findStatic(c, "valueOf", MethodType.methodType(c, String.class));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            return Optional.empty();
        }
        handle = noContextConverter(handle);
        return Optional.of((ArgumentConverter<T>)converterForHandle(handle, c));
    }
    
    private static <T> Optional<ArgumentConverter<T>> constructorConverters(final TypeToken<T> type) {
        final Class<?> c = type.wrap().getRawType();
        MethodHandle handle;
        try {
            handle = MethodHandles.publicLookup().findConstructor(c, MethodType.methodType(Void.TYPE, String.class));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            return Optional.empty();
        }
        handle = noContextConverter(handle);
        return Optional.of((ArgumentConverter<T>)converterForHandle(handle, c));
    }
    
    private static MethodHandle noContextConverter(final MethodHandle noContextHandle) {
        return MethodHandles.dropArguments(noContextHandle, 1, (Class<?>[])new Class[] { InjectedValueAccess.class });
    }
    
    private static <T> SimpleArgumentConverter<T> converterForHandle(MethodHandle handle, final Class<?> type) {
        final MethodType mType = handle.type();
        Preconditions.checkArgument(mType.parameterType(0).isAssignableFrom(String.class) && mType.parameterType(1).isAssignableFrom(InjectedValueAccess.class) && type.isAssignableFrom(mType.returnType()), "Incorrect signature: %s", (Object)handle);
        handle = augmentHandleForConversionResult(handle);
        Converter<T> converter;
        try {
            converter = ArgumentConverters.HANDLE_TO_CONVERTER_CONVERTER.invokeExact(handle);
        }
        catch (final Throwable throwable) {
            Throwables.throwIfUnchecked(throwable);
            throw new RuntimeException(throwable);
        }
        return SimpleArgumentConverter.from(converter, "any " + CaseHelper.titleToSpacedLower(type.getSimpleName()));
    }
    
    private static MethodHandle augmentHandleForConversionResult(final MethodHandle delegate) {
        MethodHandle result = MethodHandles.filterReturnValue(delegate, ArgumentConverters.SUCCESSFUL_CONVERSION_FROM.asType(MethodType.methodType(ConversionResult.class, delegate.type().returnType())));
        result = MethodHandles.catchException(result, Throwable.class, ArgumentConverters.FAILED_CONVERSION_FROM.asType(MethodType.methodType(ConversionResult.class, Throwable.class)));
        return result;
    }
    
    public static <T> ArgumentConverter<T> get(final TypeToken<T> type) {
        if (type.getRawType().equals(String.class)) {
            final ArgumentConverter<T> stringConv = (ArgumentConverter<T>)forString();
            return stringConv;
        }
        final TypeToken<Object> raw = (TypeToken<Object>)type;
        final ArgumentConverter<T> result = ArgumentConverters.PROVIDERS.stream().map(x -> x.provideAc(raw)).filter(Optional::isPresent).map((Function<? super Object, ? extends ArgumentConverter<T>>)Optional::get).findAny().orElseThrow(() -> {
            new IllegalArgumentException("No built-in converters for " + type);
            return;
        });
        return result;
    }
    
    private ArgumentConverters() {
    }
    
    static {
        STRING_ARGUMENT_CONVERTER = SimpleArgumentConverter.from((s, c) -> SuccessfulConversion.fromSingle(s), "any text");
        HANDLE_TO_CONVERTER = MethodType.methodType(Converter.class, MethodHandle.class);
        CONVERTER_SIG = MethodType.methodType(ConversionResult.class, String.class, InjectedValueAccess.class);
        final MethodHandle handleInvoker = MethodHandles.invoker(ArgumentConverters.CONVERTER_SIG);
        try {
            HANDLE_TO_CONVERTER_CONVERTER = LambdaMetafactory.metafactory(MethodHandles.lookup(), "convert", ArgumentConverters.HANDLE_TO_CONVERTER, ArgumentConverters.CONVERTER_SIG, handleInvoker, ArgumentConverters.CONVERTER_SIG).dynamicInvoker();
        }
        catch (final LambdaConversionException e) {
            throw new IllegalStateException("Failed to load ArgumentConverter MetaFactory", e);
        }
        try {
            SUCCESSFUL_CONVERSION_FROM = MethodHandles.lookup().findStatic(SuccessfulConversion.class, "fromSingle", MethodType.methodType(SuccessfulConversion.class, Object.class));
            FAILED_CONVERSION_FROM = MethodHandles.lookup().findStatic(FailedConversion.class, "from", MethodType.methodType(FailedConversion.class, Throwable.class));
        }
        catch (final NoSuchMethodException | IllegalAccessException e2) {
            throw new IllegalStateException(e2);
        }
        PROVIDERS = (List)ImmutableList.of((Object)ArgumentConverters::valueOfConverters, (Object)ArgumentConverters::constructorConverters, type -> {
            if (Objects.equals(type.wrap().getRawType(), Character.class)) {
                return (Optional<ArgumentConverter<?>>)Optional.of(SimpleArgumentConverter.from((s, c) -> SuccessfulConversion.fromSingle(s.charAt(0)), "any character"));
            }
            else {
                return (Optional<ArgumentConverter<?>>)Optional.empty();
            }
        });
    }
    
    private interface ACProvider<T>
    {
        Optional<ArgumentConverter<T>> provideAc(final TypeToken<T> p0);
    }
}
