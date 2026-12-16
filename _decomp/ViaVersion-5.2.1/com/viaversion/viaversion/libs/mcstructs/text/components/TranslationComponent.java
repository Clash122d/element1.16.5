// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components;

import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.util.regex.Pattern;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class TranslationComponent extends ATextComponent
{
    private static final Function<String, String> NULL_TRANSLATOR;
    private static final Pattern ARG_PATTERN;
    private String key;
    private Object[] args;
    @Nullable
    private String fallback;
    private Function<String, String> translator;
    
    public TranslationComponent(final String key, final List<?> args) {
        this.translator = TranslationComponent.NULL_TRANSLATOR;
        this.key = key;
        this.args = args.toArray();
    }
    
    public TranslationComponent(final String key, final Object... args) {
        this.translator = TranslationComponent.NULL_TRANSLATOR;
        this.key = key;
        this.args = args;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public TranslationComponent setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public Object[] getArgs() {
        return this.args;
    }
    
    public TranslationComponent setArgs(final Object[] args) {
        this.args = args;
        return this;
    }
    
    @Nullable
    public String getFallback() {
        return this.fallback;
    }
    
    public TranslationComponent setFallback(@Nullable final String fallback) {
        this.fallback = fallback;
        return this;
    }
    
    public TranslationComponent setTranslator(@Nullable final Function<String, String> translator) {
        if (translator == null) {
            this.translator = TranslationComponent.NULL_TRANSLATOR;
        }
        else {
            this.translator = translator;
        }
        return this;
    }
    
    public ATextComponent resolveIntoComponents() {
        final List<ATextComponent> components = new ArrayList<ATextComponent>();
        String translated = this.translator.apply(this.key);
        if (translated == null) {
            translated = this.fallback;
        }
        if (translated == null) {
            translated = this.key;
        }
        final Matcher matcher = TranslationComponent.ARG_PATTERN.matcher(translated);
        int argIndex = 0;
        int start = 0;
        while (matcher.find(start)) {
            final int matchStart = matcher.start();
            final int matchEnd = matcher.end();
            if (matchStart > start) {
                components.add(new StringComponent(String.format(translated.substring(start, matchStart), new Object[0])));
            }
            start = matchEnd;
            final String argType = matcher.group(2);
            final String match = translated.substring(matchStart, matchEnd);
            if (argType.equals("%") && match.equals("%%")) {
                components.add(new StringComponent("%"));
            }
            else {
                if (!argType.equals("s")) {
                    throw new IllegalStateException("Unsupported format: '" + match + "'");
                }
                final String rawIndex = matcher.group(1);
                int index;
                if (rawIndex == null) {
                    index = argIndex++;
                }
                else {
                    index = Integer.parseInt(rawIndex) - 1;
                }
                if (index >= this.args.length) {
                    continue;
                }
                final Object arg = this.args[index];
                if (arg instanceof ATextComponent) {
                    components.add((ATextComponent)arg);
                }
                else if (arg == null) {
                    components.add(new StringComponent("null"));
                }
                else {
                    components.add(new StringComponent(arg.toString()));
                }
            }
        }
        if (start < translated.length()) {
            components.add(new StringComponent(String.format(translated.substring(start), new Object[0])));
        }
        final ATextComponent out = new StringComponent();
        out.setStyle(this.getStyle());
        components.forEach(out::append);
        return out;
    }
    
    @Override
    public void visit(final Consumer<String> consumer) {
        if (consumer instanceof TranslatableContentConsumer) {
            this.resolveIntoComponents().visit(consumer);
        }
        else {
            this.resolveIntoComponents().visit(new TranslatableContentConsumer((Consumer)consumer));
        }
    }
    
    @Override
    public String asSingleString() {
        return this.resolveIntoComponents().asUnformattedString();
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        final Object[] copyArgs = new Object[this.args.length];
        for (int i = 0; i < this.args.length; ++i) {
            final Object arg = this.args[i];
            if (arg instanceof ATextComponent) {
                copyArgs[i] = ((ATextComponent)arg).copy();
            }
            else {
                copyArgs[i] = arg;
            }
        }
        final TranslationComponent copy = new TranslationComponent(this.key, copyArgs);
        copy.translator = this.translator;
        return copy.setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TranslationComponent that = (TranslationComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.key, that.key) && Arrays.equals(this.args, that.args) && Objects.equals(this.translator, that.translator);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.getSiblings(), this.getStyle(), this.key, this.translator);
        result = 31 * result + Arrays.hashCode(this.args);
        return result;
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("key", this.key).add("args", this.args, args -> args.length > 0, Arrays::toString).add("translator", this.translator, translator -> translator != TranslationComponent.NULL_TRANSLATOR).toString();
    }
    
    static {
        NULL_TRANSLATOR = (s -> null);
        ARG_PATTERN = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");
    }
    
    private static final class TranslatableContentConsumer implements Consumer<String>
    {
        private static final IllegalArgumentException EX;
        private final Consumer<String> runnable;
        private int visited;
        
        private TranslatableContentConsumer(final Consumer<String> runnable) {
            this.runnable = runnable;
        }
        
        @Override
        public void accept(final String s) {
            if (this.visited++ > 32) {
                throw TranslatableContentConsumer.EX;
            }
            this.runnable.accept(s);
        }
        
        static {
            EX = new IllegalArgumentException("Too long");
        }
    }
}
