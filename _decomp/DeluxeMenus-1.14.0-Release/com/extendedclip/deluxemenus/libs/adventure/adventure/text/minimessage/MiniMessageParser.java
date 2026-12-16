// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tree.Node;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.extendedclip.deluxemenus.libs.adventure.examination.Examiner;
import com.extendedclip.deluxemenus.libs.adventure.examination.string.MultiLineStringExaminer;
import java.util.stream.Stream;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.ComponentLike;
import java.util.Collection;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Inserting;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Modifying;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.node.TagNode;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.node.ValueNode;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.node.ElementNode;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Tag;
import java.util.function.Predicate;
import java.util.function.Consumer;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.ParsingExceptionImpl;
import com.extendedclip.deluxemenus.libs.adventure.examination.Examinable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.node.RootNode;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.TokenParser;
import java.util.function.BiConsumer;
import java.util.List;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.Token;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.parser.TokenType;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.TagResolver;

final class MiniMessageParser
{
    final TagResolver tagResolver;
    
    MiniMessageParser() {
        this.tagResolver = TagResolver.standard();
    }
    
    MiniMessageParser(final TagResolver tagResolver) {
        this.tagResolver = tagResolver;
    }
    
    @NotNull
    String escapeTokens(@NotNull final ContextImpl context) {
        final StringBuilder sb = new StringBuilder(context.message().length());
        this.escapeTokens(sb, context);
        return sb.toString();
    }
    
    void escapeTokens(final StringBuilder sb, @NotNull final ContextImpl context) {
        this.escapeTokens(sb, context.message(), context);
    }
    
    private void escapeTokens(final StringBuilder sb, final String richMessage, final ContextImpl context) {
        this.processTokens(sb, richMessage, context, (token, builder) -> {
            builder.append('\\').append('<');
            if (token.type() == TokenType.CLOSE_TAG) {
                builder.append('/');
            }
            final List<Token> childTokens = token.childTokens();
            for (int i = 0; i < childTokens.size(); ++i) {
                if (i != 0) {
                    builder.append(':');
                }
                this.escapeTokens(builder, childTokens.get(i).get(richMessage).toString(), context);
            }
            builder.append('>');
        });
    }
    
    @NotNull
    String stripTokens(@NotNull final ContextImpl context) {
        final StringBuilder sb = new StringBuilder(context.message().length());
        this.processTokens(sb, context, (token, builder) -> {});
        return sb.toString();
    }
    
    private void processTokens(@NotNull final StringBuilder sb, @NotNull final ContextImpl context, final BiConsumer<Token, StringBuilder> tagHandler) {
        this.processTokens(sb, context.message(), context, tagHandler);
    }
    
    private void processTokens(@NotNull final StringBuilder sb, @NotNull final String richMessage, @NotNull final ContextImpl context, final BiConsumer<Token, StringBuilder> tagHandler) {
        final TagResolver combinedResolver = TagResolver.resolver(this.tagResolver, context.extraTags());
        final List<Token> root = TokenParser.tokenize(richMessage, true);
        for (final Token token : root) {
            switch (token.type()) {
                case TEXT: {
                    sb.append(richMessage, token.startIndex(), token.endIndex());
                    continue;
                }
                case OPEN_TAG:
                case CLOSE_TAG:
                case OPEN_CLOSE_TAG: {
                    if (token.childTokens().isEmpty()) {
                        sb.append(richMessage, token.startIndex(), token.endIndex());
                        continue;
                    }
                    final String sanitized = TokenParser.TagProvider.sanitizePlaceholderName(token.childTokens().get(0).get(richMessage).toString());
                    if (combinedResolver.has(sanitized)) {
                        tagHandler.accept(token, sb);
                        continue;
                    }
                    sb.append(richMessage, token.startIndex(), token.endIndex());
                    continue;
                }
                default: {
                    throw new IllegalArgumentException("Unsupported token type " + token.type());
                }
            }
        }
    }
    
    @NotNull
    RootNode parseToTree(@NotNull final ContextImpl context) {
        final TagResolver combinedResolver = TagResolver.resolver(this.tagResolver, context.extraTags());
        final String processedMessage = context.preProcessor().apply(context.message());
        final Consumer<String> debug = context.debugOutput();
        if (debug != null) {
            debug.accept("Beginning parsing message ");
            debug.accept(processedMessage);
            debug.accept("\n");
        }
        TokenParser.TagProvider transformationFactory;
        if (debug != null) {
            transformationFactory = ((name, args, token) -> {
                try {
                    debug.accept("Attempting to match node '");
                    debug.accept(name);
                    debug.accept("'");
                    if (token != null) {
                        debug.accept(" at column ");
                        debug.accept(String.valueOf(token.startIndex()));
                    }
                    debug.accept("\n");
                    final Tag transformation = combinedResolver.resolve(name, new ArgumentQueueImpl<Object>(context, args), context);
                    if (transformation == null) {
                        debug.accept("Could not match node '");
                        debug.accept(name);
                        debug.accept("'\n");
                    }
                    else {
                        debug.accept("Successfully matched node '");
                        debug.accept(name);
                        debug.accept("' to tag ");
                        debug.accept((transformation instanceof Examinable) ? ((Examinable)transformation).examinableName() : transformation.getClass().getName());
                        debug.accept("\n");
                    }
                    return transformation;
                }
                catch (final ParsingException e) {
                    if (token != null && e instanceof ParsingExceptionImpl) {
                        final ParsingExceptionImpl impl = (ParsingExceptionImpl)e;
                        if (impl.tokens().length == 0) {
                            impl.tokens(new Token[] { token });
                        }
                    }
                    debug.accept("Could not match node '");
                    debug.accept(name);
                    debug.accept("' - ");
                    debug.accept(e.getMessage());
                    debug.accept("\n");
                    return null;
                }
            });
        }
        else {
            transformationFactory = ((name, args, token) -> {
                try {
                    return combinedResolver.resolve(name, new ArgumentQueueImpl<Object>(context, args), context);
                }
                catch (final ParsingException ignored) {
                    return null;
                }
            });
        }
        final Predicate<String> tagNameChecker = name -> {
            final String sanitized = TokenParser.TagProvider.sanitizePlaceholderName(name);
            return combinedResolver.has(sanitized);
        };
        final String preProcessed = TokenParser.resolvePreProcessTags(processedMessage, transformationFactory);
        context.message(preProcessed);
        final RootNode root = TokenParser.parse(transformationFactory, tagNameChecker, preProcessed, processedMessage, context.strict());
        if (debug != null) {
            debug.accept("Text parsed into element tree:\n");
            debug.accept(root.toString());
        }
        return root;
    }
    
    @NotNull
    Component parseFormat(@NotNull final ContextImpl context) {
        final ElementNode root = this.parseToTree(context);
        return Objects.requireNonNull(context.postProcessor().apply(this.treeToComponent(root, context)), "Post-processor must not return null");
    }
    
    @NotNull
    Component treeToComponent(@NotNull final ElementNode node, @NotNull final ContextImpl context) {
        Component comp = Component.empty();
        Tag tag = null;
        if (node instanceof ValueNode) {
            comp = Component.text(((ValueNode)node).value());
        }
        else if (node instanceof TagNode) {
            final TagNode tagNode = (TagNode)node;
            tag = tagNode.tag();
            if (tag instanceof Modifying) {
                final Modifying modTransformation = (Modifying)tag;
                this.visitModifying(modTransformation, tagNode, 0);
                modTransformation.postVisit();
            }
            if (tag instanceof Inserting) {
                comp = ((Inserting)tag).value();
            }
        }
        if (!node.unsafeChildren().isEmpty()) {
            final List<Component> children = new ArrayList<Component>(comp.children().size() + node.children().size());
            children.addAll(comp.children());
            for (final ElementNode child : node.unsafeChildren()) {
                children.add(this.treeToComponent(child, context));
            }
            comp = comp.children(children);
        }
        if (tag instanceof Modifying) {
            comp = this.handleModifying((Modifying)tag, comp, 0);
        }
        final Consumer<String> debug = context.debugOutput();
        if (debug != null) {
            debug.accept("==========\ntreeToComponent \n");
            debug.accept(node.toString());
            debug.accept("\n");
            debug.accept(comp.examine((Examiner<Stream<Object>>)MultiLineStringExaminer.simpleEscaping()).collect((Collector<? super Object, ?, String>)Collectors.joining("\n")));
            debug.accept("\n==========\n");
        }
        return comp;
    }
    
    private void visitModifying(final Modifying modTransformation, final ElementNode node, final int depth) {
        modTransformation.visit(node, depth);
        for (final ElementNode child : node.unsafeChildren()) {
            this.visitModifying(modTransformation, child, depth + 1);
        }
    }
    
    private Component handleModifying(final Modifying modTransformation, final Component current, final int depth) {
        Component newComp = modTransformation.apply(current, depth);
        for (final Component child : current.children()) {
            newComp = newComp.append(this.handleModifying(modTransformation, child, depth + 1));
        }
        return newComp;
    }
}
