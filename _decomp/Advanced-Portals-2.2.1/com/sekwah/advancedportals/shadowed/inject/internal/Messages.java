// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.internal.util.Classes;
import java.lang.reflect.Member;
import java.util.Arrays;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.inject.spi.ElementSource;
import java.util.stream.Stream;
import com.sekwah.advancedportals.shadowed.guava.base.Equivalence;
import com.sekwah.advancedportals.shadowed.guava.base.Throwables;
import java.util.function.Predicate;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sekwah.advancedportals.shadowed.inject.spi.ErrorDetail;
import java.util.Formatter;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import java.util.List;
import java.util.Collection;

public final class Messages
{
    private static final Collection<Converter<?>> converters;
    
    private Messages() {
    }
    
    static Message mergeSources(final List<Object> sources, final Message message) {
        List<Object> messageSources = message.getSources();
        if (!sources.isEmpty() && !messageSources.isEmpty() && Objects.equal(messageSources.get(0), sources.get(sources.size() - 1))) {
            messageSources = messageSources.subList(1, messageSources.size());
        }
        return message.withSource(ImmutableList.builder().addAll(sources).addAll(messageSources).build());
    }
    
    public static String format(final String messageFormat, final Object... arguments) {
        for (int i = 0; i < arguments.length; ++i) {
            arguments[i] = convert(arguments[i]);
        }
        return String.format(messageFormat, arguments);
    }
    
    public static String formatMessages(final String heading, final Collection<Message> errorMessages) {
        final Formatter fmt = new Formatter().format(heading, new Object[0]).format(":%n%n", new Object[0]);
        int index = 1;
        final boolean displayCauses = getOnlyCause(errorMessages) == null;
        List<ErrorDetail<?>> remainingErrors = errorMessages.stream().map((Function<? super Message, ?>)Message::getErrorDetail).collect((Collector<? super Object, ?, List<ErrorDetail<?>>>)Collectors.toList());
        final Map<Equivalence.Wrapper<Throwable>, Integer> causes = (Map<Equivalence.Wrapper<Throwable>, Integer>)Maps.newHashMap();
        while (!remainingErrors.isEmpty()) {
            final ErrorDetail<?> currentError = remainingErrors.get(0);
            final Stream<Object> stream = remainingErrors.subList(1, remainingErrors.size()).stream();
            final ErrorDetail<?> obj = currentError;
            java.util.Objects.requireNonNull(obj);
            final Map<Boolean, List<ErrorDetail<?>>> partitionedByMergeable = stream.collect((Collector<? super Object, ?, Map<Boolean, List<ErrorDetail<?>>>>)Collectors.partitioningBy((Predicate<? super Object>)obj::isMergeable));
            remainingErrors = partitionedByMergeable.get(false);
            currentError.format(index, partitionedByMergeable.get(true), fmt);
            final Throwable cause = currentError.getCause();
            if (displayCauses && cause != null) {
                final Equivalence.Wrapper<Throwable> causeEquivalence = ThrowableEquivalence.INSTANCE.wrap(cause);
                if (!causes.containsKey(causeEquivalence)) {
                    causes.put(causeEquivalence, index);
                    fmt.format("Caused by: %s", Throwables.getStackTraceAsString(cause));
                }
                else {
                    final int causeIdx = causes.get(causeEquivalence);
                    fmt.format("Caused by: %s (same stack trace as error #%s)", cause.getClass().getName(), causeIdx);
                }
            }
            fmt.format("%n", new Object[0]);
            ++index;
        }
        if (index == 2) {
            fmt.format("1 error", new Object[0]);
        }
        else {
            fmt.format("%s errors", index - 1);
        }
        return PackageNameCompressor.compressPackagesInMessage(fmt.toString());
    }
    
    public static Message create(final ErrorId errorId, final String messageFormat, final Object... arguments) {
        return create(errorId, null, messageFormat, arguments);
    }
    
    public static Message create(final ErrorId errorId, final Throwable cause, final String messageFormat, final Object... arguments) {
        return create(errorId, cause, ImmutableList.of(), messageFormat, arguments);
    }
    
    public static Message create(final ErrorId errorId, final Throwable cause, final List<Object> sources, final String messageFormat, final Object... arguments) {
        final String message = format(messageFormat, arguments);
        return new Message(errorId, sources, message, cause);
    }
    
    static Object convert(Object o) {
        ElementSource source = null;
        if (o instanceof ElementSource) {
            source = (ElementSource)o;
            o = source.getDeclaringSource();
        }
        return convert(o, source);
    }
    
    static Object convert(final Object o, final ElementSource source) {
        for (final Converter<?> converter : Messages.converters) {
            if (converter.appliesTo(o)) {
                return appendModules(converter.convert(o), source);
            }
        }
        return appendModules(o, source);
    }
    
    private static Object appendModules(final Object source, final ElementSource elementSource) {
        final String modules = SourceFormatter.getModuleStack(elementSource);
        if (modules.length() == 0) {
            return source;
        }
        final String value = String.valueOf(source);
        return new StringBuilder(17 + String.valueOf(value).length() + String.valueOf(modules).length()).append(value).append(" (installed by: ").append(modules).append(")").toString();
    }
    
    public static Throwable getOnlyCause(final Collection<Message> messages) {
        Throwable onlyCause = null;
        for (final Message message : messages) {
            final Throwable messageCause = message.getCause();
            if (messageCause == null) {
                continue;
            }
            if (onlyCause != null && !ThrowableEquivalence.INSTANCE.equivalent(onlyCause, messageCause)) {
                return null;
            }
            onlyCause = messageCause;
        }
        return onlyCause;
    }
    
    private static final String formatText(final String text, final FormatOptions... options) {
        if (!InternalFlags.enableColorizeErrorMessages()) {
            return text;
        }
        return String.format("%s%s%s", Arrays.stream(options).map(option -> option.ansiCode).collect((Collector<? super Object, ?, String>)Collectors.joining()), text, FormatOptions.RESET.ansiCode);
    }
    
    public static final String bold(final String text) {
        return formatText(text, FormatOptions.BOLD);
    }
    
    public static final String redBold(final String text) {
        return formatText(text, FormatOptions.RED, FormatOptions.BOLD);
    }
    
    public static final String underline(final String text) {
        return formatText(text, FormatOptions.UNDERLINE);
    }
    
    public static final String faint(final String text) {
        return formatText(text, FormatOptions.FAINT);
    }
    
    static {
        converters = ImmutableList.of(new Converter<Class>() {
            public String toString(final Class c) {
                return c.getName();
            }
        }, new Converter<Member>() {
            public String toString(final Member member) {
                return Classes.toString(member);
            }
        }, new Converter<Key>() {
            public String toString(final Key key) {
                if (key.getAnnotationType() != null) {
                    final String value = String.valueOf(key.getTypeLiteral());
                    final String value2 = String.valueOf((key.getAnnotation() != null) ? key.getAnnotation() : key.getAnnotationType());
                    return new StringBuilder(16 + String.valueOf(value).length() + String.valueOf(value2).length()).append(value).append(" annotated with ").append(value2).toString();
                }
                return key.getTypeLiteral().toString();
            }
        });
    }
    
    private abstract static class Converter<T>
    {
        final Class<T> type;
        
        Converter(final Class<T> type) {
            this.type = type;
        }
        
        boolean appliesTo(final Object o) {
            return o != null && this.type.isAssignableFrom(o.getClass());
        }
        
        String convert(final Object o) {
            return this.toString(this.type.cast(o));
        }
        
        abstract String toString(final T p0);
    }
    
    private static final class ThrowableEquivalence extends Equivalence<Throwable>
    {
        static final ThrowableEquivalence INSTANCE;
        
        @Override
        protected boolean doEquivalent(final Throwable a, final Throwable b) {
            return a.getClass().equals(b.getClass()) && Objects.equal(a.getMessage(), b.getMessage()) && Arrays.equals(a.getStackTrace(), b.getStackTrace()) && this.equivalent(a.getCause(), b.getCause());
        }
        
        @Override
        protected int doHash(final Throwable t) {
            return Objects.hashCode(t.getClass().hashCode(), t.getMessage(), this.hash(t.getCause()));
        }
        
        static {
            INSTANCE = new ThrowableEquivalence();
        }
    }
    
    private enum FormatOptions
    {
        RED("\u001b[31m"), 
        BOLD("\u001b[1m"), 
        FAINT("\u001b[2m"), 
        ITALIC("\u001b[3m"), 
        UNDERLINE("\u001b[4m"), 
        RESET("\u001b[0m");
        
        private final String ansiCode;
        
        private FormatOptions(final String ansiCode) {
            this.ansiCode = ansiCode;
        }
    }
}
