// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage;

import net.kyori.adventure.text.ComponentBuilder;
import java.util.function.Predicate;
import java.util.Deque;
import java.util.Collection;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.transformation.Inserting;
import net.kyori.adventure.text.minimessage.transformation.inbuild.PreTransformation;
import net.kyori.adventure.text.minimessage.transformation.InstantApplyTransformation;
import java.util.ArrayList;
import net.kyori.adventure.text.minimessage.parser.TokenType;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.transformation.OneTimeTransformation;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.ArrayDeque;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.io.IOException;
import net.kyori.adventure.text.minimessage.parser.MiniMessageLexer;
import java.util.Collections;
import java.util.List;
import java.util.HashMap;
import net.kyori.adventure.text.Component;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import net.kyori.adventure.text.ComponentLike;
import java.util.function.Function;
import net.kyori.adventure.text.minimessage.transformation.TransformationRegistry;
import java.util.regex.Pattern;

class MiniMessageParser
{
    private static final String START = "start";
    private static final String TOKEN = "token";
    private static final String INNER = "inner";
    private static final String END = "end";
    private static final Pattern pattern;
    private final TransformationRegistry registry;
    private final Function<String, ComponentLike> placeholderResolver;
    
    MiniMessageParser() {
        this.registry = new TransformationRegistry();
        this.placeholderResolver = MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER;
    }
    
    MiniMessageParser(final TransformationRegistry registry, final Function<String, ComponentLike> placeholderResolver) {
        this.registry = registry;
        this.placeholderResolver = placeholderResolver;
    }
    
    String escapeTokens(final String richMessage) {
        final StringBuilder sb = new StringBuilder();
        final Matcher matcher = MiniMessageParser.pattern.matcher(richMessage);
        int lastEnd = 0;
        while (matcher.find()) {
            final int startIndex = matcher.start();
            final int endIndex = matcher.end();
            if (startIndex > lastEnd) {
                sb.append(richMessage, lastEnd, startIndex);
            }
            lastEnd = endIndex;
            final String start = matcher.group("start");
            String token = matcher.group("token");
            final String inner = matcher.group("inner");
            final String end = matcher.group("end");
            if (inner != null) {
                token = token.replace(inner, this.escapeTokens(inner));
            }
            sb.append("\\").append(start).append(token).append(end);
        }
        if (richMessage.length() > lastEnd) {
            sb.append(richMessage.substring(lastEnd));
        }
        return sb.toString();
    }
    
    String stripTokens(final String richMessage) {
        final StringBuilder sb = new StringBuilder();
        final Matcher matcher = MiniMessageParser.pattern.matcher(richMessage);
        int lastEnd = 0;
        while (matcher.find()) {
            final int startIndex = matcher.start();
            final int endIndex = matcher.end();
            if (startIndex > lastEnd) {
                sb.append(richMessage, lastEnd, startIndex);
            }
            lastEnd = endIndex;
        }
        if (richMessage.length() > lastEnd) {
            sb.append(richMessage.substring(lastEnd));
        }
        return sb.toString();
    }
    
    String sanitizePlaceholder(final String input) {
        return input.replace("</pre>", "\\</pre>");
    }
    
    String handlePlaceholders(String richMessage, final Context context, final String... placeholders) {
        if (placeholders.length % 2 != 0) {
            throw new ParseException("Invalid number placeholders defined, usage: parseFormat(format, key, value, key, value...)");
        }
        for (int i = 0; i < placeholders.length; i += 2) {
            richMessage = richMessage.replace("<" + placeholders[i] + ">", this.sanitizePlaceholder(placeholders[i + 1]));
        }
        context.replacedMessage(richMessage);
        return richMessage;
    }
    
    String handlePlaceholders(String richMessage, final Context context, final Map<String, String> placeholders) {
        for (final Map.Entry<String, String> entry : placeholders.entrySet()) {
            richMessage = richMessage.replace("<" + entry.getKey() + ">", entry.getValue());
        }
        context.replacedMessage(richMessage);
        return richMessage;
    }
    
    Component parseFormat(final String richMessage, final Context context, final String... placeholders) {
        return this.parseFormat(this.handlePlaceholders(richMessage, context, placeholders), context);
    }
    
    Component parseFormat(final String richMessage, final Map<String, String> placeholders, final Context context) {
        return this.parseFormat(this.handlePlaceholders(richMessage, context, placeholders), context);
    }
    
    Component parseFormat(String input, final Context context, final Template... placeholders) {
        final Map<String, Template.ComponentTemplate> map = new HashMap<String, Template.ComponentTemplate>();
        for (final Template placeholder : placeholders) {
            if (placeholder instanceof Template.StringTemplate) {
                final Template.StringTemplate stringTemplate = (Template.StringTemplate)placeholder;
                input = input.replace("<" + stringTemplate.key() + ">", this.sanitizePlaceholder(stringTemplate.value()));
            }
            else if (placeholder instanceof Template.ComponentTemplate) {
                final Template.ComponentTemplate componentTemplate = (Template.ComponentTemplate)placeholder;
                map.put(componentTemplate.key(), componentTemplate);
            }
        }
        return this.parseFormat0(input, map, context);
    }
    
    Component parseFormat(String input, final List<Template> placeholders, final Context context) {
        final Map<String, Template.ComponentTemplate> map = new HashMap<String, Template.ComponentTemplate>();
        for (final Template placeholder : placeholders) {
            if (placeholder instanceof Template.StringTemplate) {
                final Template.StringTemplate stringTemplate = (Template.StringTemplate)placeholder;
                input = input.replace("<" + stringTemplate.key() + ">", stringTemplate.value());
            }
            else {
                if (!(placeholder instanceof Template.ComponentTemplate)) {
                    continue;
                }
                final Template.ComponentTemplate componentTemplate = (Template.ComponentTemplate)placeholder;
                map.put(componentTemplate.key(), componentTemplate);
            }
        }
        return this.parseFormat0(input, map, context);
    }
    
    Component parseFormat(final String richMessage, final Context context) {
        return this.parseFormat0(richMessage, Collections.emptyMap(), context);
    }
    
    Component parseFormat0(final String richMessage, final Map<String, Template.ComponentTemplate> templates, final Context context) {
        return this.parseFormat0(richMessage, templates, this.registry, this.placeholderResolver, context);
    }
    
    Component parseFormat0(final String richMessage, final Map<String, Template.ComponentTemplate> templates, final TransformationRegistry registry, final Function<String, ComponentLike> placeholderResolver, final Context context) {
        final MiniMessageLexer lexer = new MiniMessageLexer(richMessage, context);
        try {
            lexer.scan();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        lexer.clean();
        final List<Token> tokens = lexer.getTokens();
        context.tokens(tokens);
        return this.parse(tokens, registry, templates, placeholderResolver, context);
    }
    
    Component parse(final List<Token> tokens, final TransformationRegistry registry, final Map<String, Template.ComponentTemplate> templates, final Function<String, ComponentLike> placeholderResolver, final Context context) {
        final TextComponent.Builder parent = Component.text();
        final Deque<Transformation> transformations = new ArrayDeque<Transformation>();
        final Deque<OneTimeTransformation> oneTimeTransformations = new ArrayDeque<OneTimeTransformation>();
        boolean preActive = false;
        int i = 0;
        while (i < tokens.size()) {
            final Token token = tokens.get(i);
            switch (token.type()) {
                case ESCAPED_OPEN_TAG_START:
                case OPEN_TAG_START: {
                    if (tokens.size() - 1 == i) {
                        if (context.isStrict()) {
                            throw new ParsingException("Expected name after open tag, but got nothing", -1);
                        }
                        tokens.set(i, new Token(TokenType.STRING, token.value()));
                        continue;
                    }
                    else {
                        final Token name = tokens.get(++i);
                        if (name.type() == TokenType.OPEN_TAG_START && token.type() == TokenType.ESCAPED_OPEN_TAG_START) {
                            --i;
                            tokens.set(i, new Token(TokenType.STRING, name.value()));
                            continue;
                        }
                        if (name.type() != TokenType.NAME && token.type() != TokenType.ESCAPED_OPEN_TAG_START) {
                            if (context.isStrict()) {
                                throw new ParsingException("Expected name after open tag, but got " + name, -1);
                            }
                            context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected name after open tag, but got " + name));
                            continue;
                        }
                        else if (tokens.size() - 1 == i) {
                            if (context.isStrict()) {
                                throw new ParsingException("Expected param or end after open tag + name, but got nothing", -1);
                            }
                            context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected param or end after open tag + name, but got nothing"));
                            continue;
                        }
                        else {
                            final Token paramOrEnd = tokens.get(++i);
                            if (paramOrEnd.type() == TokenType.PARAM_SEPARATOR) {
                                final List<Token> inners = new ArrayList<Token>();
                                Token next = null;
                                while (i < tokens.size() - 1 && (next = tokens.get(++i)).type() != TokenType.TAG_END) {
                                    inners.add(next);
                                }
                                if (next == null) {
                                    if (context.isStrict()) {
                                        throw new ParsingException("Expected end sometimes after open tag + name, but got name = " + name + " and inners = " + inners, -1);
                                    }
                                    context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected end sometimes after open tag + name, but got name = " + name + " and inners = " + inners));
                                    continue;
                                }
                                else {
                                    final Transformation transformation = registry.get(name.value(), inners, templates, placeholderResolver, context);
                                    if (transformation == null || (preActive && !transformation.allowedInPre()) || token.type() == TokenType.ESCAPED_OPEN_TAG_START) {
                                        i -= 3 + inners.size();
                                        final StringBuilder string = new StringBuilder(tokens.get(i).value()).append(name.value()).append(paramOrEnd.value());
                                        inners.forEach(t -> string.append(t.value()));
                                        string.append(next.value());
                                        tokens.set(i, new Token(TokenType.STRING, string.toString()));
                                        for (int c = 0; c < inners.size() + 3; ++c) {
                                            tokens.remove(i + 1);
                                        }
                                        continue;
                                    }
                                    if (transformation instanceof InstantApplyTransformation) {
                                        ((InstantApplyTransformation)transformation).applyInstant(parent, transformations);
                                    }
                                    else if (transformation instanceof OneTimeTransformation) {
                                        oneTimeTransformations.addLast((OneTimeTransformation)transformation);
                                    }
                                    else {
                                        if (transformation instanceof PreTransformation) {
                                            preActive = true;
                                        }
                                        transformations.addLast(transformation);
                                    }
                                    break;
                                }
                            }
                            else if (paramOrEnd.type() == TokenType.TAG_END || paramOrEnd.type() == TokenType.ESCAPED_CLOSE_TAG_START) {
                                final Transformation transformation2 = registry.get(name.value(), Collections.emptyList(), templates, placeholderResolver, context);
                                if (transformation2 == null || (preActive && !transformation2.allowedInPre()) || token.type() == TokenType.ESCAPED_OPEN_TAG_START) {
                                    i -= 2;
                                    final String string2 = tokens.get(i).value() + name.value() + paramOrEnd.value();
                                    tokens.set(i, new Token(TokenType.STRING, string2));
                                    tokens.remove(i + 1);
                                    tokens.remove(i + 1);
                                    continue;
                                }
                                if (transformation2 instanceof InstantApplyTransformation) {
                                    ((InstantApplyTransformation)transformation2).applyInstant(parent, transformations);
                                }
                                else if (transformation2 instanceof OneTimeTransformation) {
                                    oneTimeTransformations.addLast((OneTimeTransformation)transformation2);
                                }
                                else {
                                    if (transformation2 instanceof PreTransformation) {
                                        preActive = true;
                                    }
                                    transformations.addLast(transformation2);
                                }
                                break;
                            }
                            else {
                                if (context.isStrict()) {
                                    throw new ParsingException("Expected tag end or param separator after tag name, but got " + paramOrEnd, -1);
                                }
                                context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected tag end or param separator after tag name, but got " + paramOrEnd));
                                continue;
                            }
                        }
                    }
                    break;
                }
                case ESCAPED_CLOSE_TAG_START:
                case CLOSE_TAG_START: {
                    if (tokens.size() - 1 == i) {
                        if (context.isStrict()) {
                            throw new ParsingException("Expected name after open tag, but got nothing", -1);
                        }
                        tokens.set(i, new Token(TokenType.STRING, token.value()));
                        continue;
                    }
                    else {
                        final Token name = tokens.get(++i);
                        if (name.type() != TokenType.NAME && token.type() != TokenType.ESCAPED_CLOSE_TAG_START) {
                            if (context.isStrict()) {
                                throw new ParsingException("Expected name after close tag start, but got " + name, -1);
                            }
                            context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected name after close tag start, but got " + name));
                            continue;
                        }
                        else if (tokens.size() - 1 == i) {
                            if (context.isStrict()) {
                                throw new ParsingException("Expected param or end after open tag + name, but got nothing", -1);
                            }
                            context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected param or end after open tag + name, but got nothing"));
                            continue;
                        }
                        else {
                            final Token paramOrEnd = tokens.get(++i);
                            if (paramOrEnd.type() == TokenType.TAG_END) {
                                if (!registry.exists(name.value()) || (preActive && !name.value().equalsIgnoreCase("pre")) || token.type() == TokenType.ESCAPED_CLOSE_TAG_START) {
                                    i -= 2;
                                    final String string3 = tokens.get(i).value() + name.value() + paramOrEnd.value();
                                    tokens.set(i, new Token(TokenType.STRING, string3));
                                    tokens.remove(i + 1);
                                    tokens.remove(i + 1);
                                    continue;
                                }
                                final Transformation removed = this.removeFirst(transformations, t -> t.name().equals(name.value()));
                                if (removed instanceof PreTransformation) {
                                    preActive = false;
                                }
                                else if (removed == null && !registry.couldBeOnetimeTransformation(name.value())) {
                                    i -= 2;
                                    final String string2 = tokens.get(i).value() + name.value() + paramOrEnd.value();
                                    tokens.set(i, new Token(TokenType.STRING, string2));
                                    tokens.remove(i + 1);
                                    tokens.remove(i + 1);
                                    --i;
                                }
                                break;
                            }
                            else {
                                if (paramOrEnd.type() == TokenType.PARAM_SEPARATOR) {
                                    final List<Token> inners = new ArrayList<Token>();
                                    Token next;
                                    while ((next = tokens.get(++i)).type() != TokenType.TAG_END) {
                                        inners.add(next);
                                    }
                                    final Transformation transformation = registry.get(name.value(), inners, templates, placeholderResolver, context);
                                    transformations.removeFirstOccurrence(transformation);
                                    break;
                                }
                                if (context.isStrict()) {
                                    throw new ParsingException("Expected tag end or param separator after tag name, but got " + paramOrEnd, -1);
                                }
                                context.miniMessage().parsingErrorMessageConsumer().accept(Collections.singletonList("Expected tag end or param separator after tag name, but got " + paramOrEnd));
                                continue;
                            }
                        }
                    }
                    break;
                }
                default: {
                    Component current = Component.text(token.value());
                    for (final Transformation transformation : transformations) {
                        current = transformation.apply(current, parent);
                    }
                    while (!oneTimeTransformations.isEmpty()) {
                        current = oneTimeTransformations.removeLast().applyOneTime(current, parent, transformations);
                    }
                    if (current != null) {
                        parent.append(current);
                        break;
                    }
                    break;
                }
            }
            ++i;
        }
        final List<Component> children = parent.asComponent().children();
        final Component last = children.isEmpty() ? Component.empty() : children.get(children.size() - 1);
        final Iterator<Transformation> iterator2 = transformations.iterator();
        while (iterator2.hasNext()) {
            final Transformation transformation2 = iterator2.next();
            if (transformation2 instanceof Inserting) {
                transformation2.apply(last, parent);
            }
        }
        boolean didApplyOneTime = false;
        while (!oneTimeTransformations.isEmpty()) {
            didApplyOneTime = true;
            oneTimeTransformations.removeFirst().applyOneTime(last, parent, transformations);
        }
        TextComponent parentBuild;
        if (didApplyOneTime && !transformations.isEmpty()) {
            List<Component> newChildren = parent.asComponent().children();
            Component newLast = newChildren.isEmpty() ? Component.empty() : newChildren.get(newChildren.size() - 1);
            for (final Transformation transformation3 : transformations) {
                newLast = transformation3.apply(newLast, parent);
            }
            parentBuild = ((ComponentBuilder<TextComponent, B>)parent).build();
            newChildren = new ArrayList<Component>(newChildren);
            newChildren.set(newChildren.size() - 1, newLast);
            parentBuild = (TextComponent)parentBuild.children(newChildren);
        }
        else {
            parentBuild = ((ComponentBuilder<TextComponent, B>)parent).build();
        }
        if (parentBuild.content().equals("") && parentBuild.children().size() == 1) {
            return parentBuild.children().get(0);
        }
        return parentBuild;
    }
    
    private Transformation removeFirst(final Deque<Transformation> transformations, final Predicate<Transformation> filter) {
        final Iterator<Transformation> each = transformations.descendingIterator();
        while (each.hasNext()) {
            final Transformation next = each.next();
            if (filter.test(next)) {
                each.remove();
                return next;
            }
        }
        return null;
    }
    
    static {
        pattern = Pattern.compile("((?<start><)(?<token>[^<>]+(:(?<inner>['\"]?([^'\"](\\\\['\"])?)+['\"]?))*)(?<end>>))+?");
    }
}
