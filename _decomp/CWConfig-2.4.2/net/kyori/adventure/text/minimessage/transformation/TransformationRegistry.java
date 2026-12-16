// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation;

import net.kyori.adventure.text.minimessage.parser.ParsingException;
import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import net.kyori.adventure.text.minimessage.transformation.inbuild.TemplateTransformation;
import net.kyori.adventure.text.minimessage.Context;
import net.kyori.adventure.text.ComponentLike;
import java.util.function.Function;
import net.kyori.adventure.text.minimessage.Template;
import java.util.Map;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.ArrayList;
import java.util.List;

public final class TransformationRegistry
{
    public static final TransformationRegistry EMPTY;
    private final List<TransformationType<? extends Transformation>> types;
    
    public TransformationRegistry() {
        this.types = new ArrayList<TransformationType<? extends Transformation>>();
        this.register(TransformationType.COLOR);
        this.register(TransformationType.DECORATION);
        this.register(TransformationType.HOVER_EVENT);
        this.register(TransformationType.CLICK_EVENT);
        this.register(TransformationType.KEYBIND);
        this.register(TransformationType.TRANSLATABLE);
        this.register(TransformationType.INSERTION);
        this.register(TransformationType.FONT);
        this.register(TransformationType.GRADIENT);
        this.register(TransformationType.RAINBOW);
        this.register(TransformationType.RESET);
        this.register(TransformationType.PRE);
    }
    
    @SafeVarargs
    public TransformationRegistry(final TransformationType<? extends Transformation>... types) {
        this.types = new ArrayList<TransformationType<? extends Transformation>>();
        for (final TransformationType<? extends Transformation> type : types) {
            this.register(type);
        }
    }
    
    public void clear() {
        this.types.clear();
    }
    
    public <T extends Transformation> void register(final TransformationType<T> type) {
        this.types.add(type);
    }
    
    public Transformation get(final String name, final List<Token> inners, final Map<String, Template.ComponentTemplate> templates, final Function<String, ComponentLike> placeholderResolver, final Context context) {
        final ComponentLike potentialTemplate = placeholderResolver.apply(name);
        if (potentialTemplate != null) {
            return this.tryLoad(new TemplateTransformation(new Template.ComponentTemplate(name, potentialTemplate.asComponent())), name, inners, context);
        }
        for (final TransformationType<? extends Transformation> type : this.types) {
            if (type.canParse.test(name)) {
                return this.tryLoad((Transformation)type.parser.parse(), name, inners, context);
            }
            if (templates.containsKey(name)) {
                return this.tryLoad(new TemplateTransformation(templates.get(name)), name, inners, context);
            }
        }
        return null;
    }
    
    private Transformation tryLoad(final Transformation transformation, final String name, final List<Token> inners, final Context context) {
        try {
            transformation.context(context);
            transformation.load(name, inners);
            return transformation;
        }
        catch (final ParsingException exception) {
            if (context.isStrict()) {
                throw exception;
            }
            final List<String> errorMessage = new ArrayList<String>(Arrays.asList("[MiniMessage] Encountered parse exception while trying to load " + transformation.getClass().getSimpleName(), "\tmsg=" + exception.getMessage(), "\twith name=" + name + " and inners=" + inners + "", "\tinput=" + context.ogMessage()));
            if (context.replacedMessage() != null) {
                errorMessage.add("\twith placeholders=" + context.replacedMessage());
            }
            if (inners != null && inners.isEmpty()) {
                errorMessage.add("\thint: did you mean to enter '</" + name + ">'?");
            }
            context.miniMessage().parsingErrorMessageConsumer().accept(errorMessage);
            return null;
        }
    }
    
    public boolean exists(final String name) {
        for (final TransformationType<? extends Transformation> type : this.types) {
            if (type.canParse.test(name)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean couldBeOnetimeTransformation(final String name) {
        for (final TransformationType<? extends Transformation> type : this.types) {
            if (type.canParse.test(name) && type.parser.parse() instanceof OneTimeTransformation) {
                return true;
            }
        }
        return false;
    }
    
    static {
        (EMPTY = new TransformationRegistry()).clear();
    }
}
