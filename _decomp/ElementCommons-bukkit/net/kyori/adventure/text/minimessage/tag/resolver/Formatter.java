// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.tag.resolver;

import net.kyori.adventure.text.minimessage.Context;
import java.util.Arrays;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.JoinConfiguration;
import net.kyori.adventure.text.ComponentLike;
import java.text.ChoiceFormat;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import net.kyori.adventure.text.minimessage.tag.Tag;
import java.text.NumberFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.text.DecimalFormat;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.minimessage.tag.TagPattern;

public final class Formatter
{
    private Formatter() {
    }
    
    @NotNull
    public static TagResolver number(@TagPattern @NotNull final String key, @NotNull final Number number) {
        return TagResolver.resolver(key, (argumentQueue, context) -> {
            NumberFormat decimalFormat;
            if (argumentQueue.hasNext()) {
                final String locale = argumentQueue.pop().value();
                if (argumentQueue.hasNext()) {
                    final String format = argumentQueue.pop().value();
                    new DecimalFormat(format, new DecimalFormatSymbols(Locale.forLanguageTag(locale)));
                    final DecimalFormat decimalFormat2;
                    decimalFormat = decimalFormat2;
                }
                else if (locale.contains(".")) {
                    decimalFormat = new DecimalFormat(locale, DecimalFormatSymbols.getInstance());
                }
                else {
                    decimalFormat = NumberFormat.getInstance(Locale.forLanguageTag(locale));
                }
            }
            else {
                decimalFormat = NumberFormat.getInstance();
            }
            return Tag.inserting(context.deserialize(decimalFormat.format(number)));
        });
    }
    
    @NotNull
    public static TagResolver date(@TagPattern @NotNull final String key, @NotNull final TemporalAccessor time) {
        return TagResolver.resolver(key, (argumentQueue, context) -> {
            final String format = argumentQueue.popOr("Format expected.").value();
            return Tag.inserting(context.deserialize(DateTimeFormatter.ofPattern(format).format(time)));
        });
    }
    
    @NotNull
    public static TagResolver choice(@TagPattern @NotNull final String key, final Number number) {
        return TagResolver.resolver(key, (argumentQueue, context) -> {
            final String format = argumentQueue.popOr("Format expected.").value();
            final ChoiceFormat choiceFormat = new ChoiceFormat(format);
            return Tag.inserting(context.deserialize(choiceFormat.format(number)));
        });
    }
    
    public static TagResolver booleanChoice(@TagPattern @NotNull final String key, final boolean value) {
        return TagResolver.resolver(key, (argumentQueue, context) -> {
            final String trueCase = argumentQueue.popOr("True format expected.").value();
            final String falseCase = argumentQueue.popOr("False format expected.").value();
            return Tag.inserting(context.deserialize(value ? trueCase : falseCase));
        });
    }
    
    public static TagResolver joining(@TagPattern @NotNull final String key, @NotNull final Iterable<? extends ComponentLike> components) {
        return TagResolver.resolver(key, (argumentQueue, context) -> {
            if (!argumentQueue.hasNext()) {
                return Tag.inserting(Component.join(JoinConfiguration.noSeparators(), components));
            }
            else {
                final String separator = argumentQueue.pop().value();
                final JoinConfiguration.Builder configBuilder = JoinConfiguration.builder().separator(context.deserialize(separator));
                if (argumentQueue.hasNext()) {
                    final String lastSeparator = argumentQueue.pop().value();
                    configBuilder.lastSeparator(context.deserialize(lastSeparator));
                }
                if (argumentQueue.hasNext()) {
                    final String lastSeparatorIfSerial = argumentQueue.pop().value();
                    configBuilder.lastSeparatorIfSerial(context.deserialize(lastSeparatorIfSerial));
                }
                final JoinConfiguration config = configBuilder.build();
                return Tag.inserting(Component.join(config, components));
            }
        });
    }
    
    public static TagResolver joining(@TagPattern @NotNull final String key, @NotNull final ComponentLike... components) {
        return joining(key, Arrays.asList(components));
    }
}
