// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import java.util.function.IntSupplier;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.function.mask.ExpressionMask;
import com.sk89q.worldedit.internal.expression.ExpressionEnvironment;
import com.sk89q.worldedit.regions.shape.WorldEditExpressionEnvironment;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class ExpressionMaskParser extends InputParser<Mask> implements AliasedParser
{
    private final List<String> aliases;
    
    public ExpressionMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"=");
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of("=");
        }
        return Stream.empty();
    }
    
    @Override
    public Mask parseFromInput(String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("=")) {
            return null;
        }
        if (input.charAt(1) == '[') {
            final int end = input.lastIndexOf(93);
            if (end == -1) {
                return null;
            }
            input = input.substring(2, end);
        }
        else {
            input = input.substring(1);
        }
        try {
            final Expression exp = Expression.compile(input, "x", "y", "z");
            final WorldEditExpressionEnvironment env = new WorldEditExpressionEnvironment(context.requireExtent(), Vector3.ONE, Vector3.ZERO);
            exp.setEnvironment(env);
            if (context.getActor() != null) {
                final SessionOwner owner = context.getActor();
                final IntSupplier timeout = () -> WorldEdit.getInstance().getSessionManager().get(owner).getTimeout();
                return new ExpressionMask(exp, timeout);
            }
            return new ExpressionMask(exp);
        }
        catch (final ExpressionException e) {
            throw new InputParseException(Caption.of("worldedit.error.parser.invalid-expression", TextComponent.of(e.getMessage())));
        }
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
