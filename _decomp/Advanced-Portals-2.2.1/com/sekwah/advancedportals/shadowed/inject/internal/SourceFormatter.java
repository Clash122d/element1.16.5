// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.Strings;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.lang.reflect.Parameter;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import java.lang.reflect.Field;
import com.sekwah.advancedportals.shadowed.inject.internal.util.Classes;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import java.lang.reflect.Member;
import com.sekwah.advancedportals.shadowed.inject.internal.util.StackTraceElements;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import com.sekwah.advancedportals.shadowed.inject.spi.ElementSource;
import java.util.Formatter;

final class SourceFormatter
{
    static final String INDENT;
    private final Object source;
    private final Formatter formatter;
    private final boolean omitPreposition;
    private final String moduleStack;
    
    SourceFormatter(final Object source, final Formatter formatter, final boolean omitPreposition) {
        if (source instanceof ElementSource) {
            final ElementSource elementSource = (ElementSource)source;
            this.source = elementSource.getDeclaringSource();
            this.moduleStack = getModuleStack(elementSource);
        }
        else {
            this.source = source;
            this.moduleStack = "";
        }
        this.formatter = formatter;
        this.omitPreposition = omitPreposition;
    }
    
    void format() {
        boolean appendModuleSource = !this.moduleStack.isEmpty();
        if (this.source instanceof Dependency) {
            this.formatDependency((Dependency<?>)this.source);
        }
        else if (this.source instanceof InjectionPoint) {
            this.formatInjectionPoint(null, (InjectionPoint)this.source);
        }
        else if (this.source instanceof Class) {
            this.formatter.format("%s%s%n", this.preposition("at "), StackTraceElements.forType((Class<?>)this.source));
        }
        else if (this.source instanceof Member) {
            this.formatMember((Member)this.source);
        }
        else if (this.source instanceof TypeLiteral) {
            this.formatter.format("%s%s%n", this.preposition("while locating "), this.source);
        }
        else if (this.source instanceof Key) {
            this.formatKey((Key<?>)this.source);
        }
        else if (this.source instanceof Thread) {
            appendModuleSource = false;
            this.formatter.format("%s%s%n", this.preposition("in thread "), this.source);
        }
        else {
            this.formatter.format("%s%s%n", this.preposition("at "), this.source);
        }
        if (appendModuleSource) {
            this.formatter.format("%s \\_ installed by: %s%n", SourceFormatter.INDENT, this.moduleStack);
        }
    }
    
    private String preposition(final String prepostition) {
        if (this.omitPreposition) {
            return "";
        }
        return prepostition;
    }
    
    private void formatDependency(final Dependency<?> dependency) {
        final InjectionPoint injectionPoint = dependency.getInjectionPoint();
        if (injectionPoint != null) {
            this.formatInjectionPoint(dependency, injectionPoint);
        }
        else {
            this.formatKey(dependency.getKey());
        }
    }
    
    private void formatKey(final Key<?> key) {
        this.formatter.format("%s%s%n", this.preposition("while locating "), Messages.convert(key));
    }
    
    private void formatMember(final Member member) {
        this.formatter.format("%s%s%n", this.preposition("at "), StackTraceElements.forMember(member));
    }
    
    private void formatInjectionPoint(final Dependency<?> dependency, final InjectionPoint injectionPoint) {
        final Member member = injectionPoint.getMember();
        final Class<? extends Member> memberType = Classes.memberType(member);
        this.formatMember(injectionPoint.getMember());
        if (memberType == Field.class) {
            this.formatter.format("%s \\_ for field %s%n", SourceFormatter.INDENT, Messages.redBold(member.getName()));
        }
        else if (dependency != null) {
            this.formatter.format("%s \\_ for %s%n", SourceFormatter.INDENT, getParameterName(dependency));
        }
    }
    
    static String getModuleStack(ElementSource elementSource) {
        if (elementSource == null) {
            return "";
        }
        final List<String> modules = (List<String>)Lists.newArrayList((Iterable<?>)elementSource.getModuleClassNames());
        while (elementSource.getOriginalElementSource() != null) {
            elementSource = elementSource.getOriginalElementSource();
            modules.addAll(0, elementSource.getModuleClassNames());
        }
        if (modules.size() <= 1) {
            return "";
        }
        return String.join(" -> ", Lists.reverse(modules));
    }
    
    static String getParameterName(final Dependency<?> dependency) {
        final int parameterIndex = dependency.getParameterIndex();
        final int ordinal = parameterIndex + 1;
        final Member member = dependency.getInjectionPoint().getMember();
        Parameter parameter = null;
        if (member instanceof Constructor) {
            parameter = ((Constructor)member).getParameters()[parameterIndex];
        }
        else if (member instanceof Method) {
            parameter = ((Method)member).getParameters()[parameterIndex];
        }
        String parameterName = "";
        if (parameter != null && parameter.isNamePresent()) {
            parameterName = parameter.getName();
        }
        final String format = "%s%s parameter%s";
        final Object[] args = { ordinal, getOrdinalSuffix(ordinal), null };
        final int n = 2;
        String s;
        if (parameterName.isEmpty()) {
            s = "";
        }
        else {
            final String original = " ";
            final String value = String.valueOf(Messages.redBold(parameterName));
            s = ((value.length() != 0) ? original.concat(value) : new String(original));
        }
        args[n] = s;
        return String.format(format, args);
    }
    
    private static String getOrdinalSuffix(final int ordinal) {
        Preconditions.checkArgument(ordinal >= 0);
        if (ordinal / 10 % 10 == 1) {
            return "th";
        }
        switch (ordinal % 10) {
            case 1: {
                return "st";
            }
            case 2: {
                return "nd";
            }
            case 3: {
                return "rd";
            }
            default: {
                return "th";
            }
        }
    }
    
    static {
        INDENT = Strings.repeat(" ", 5);
    }
}
