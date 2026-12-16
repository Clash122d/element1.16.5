// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.function.pattern.ExpressionPattern;
import com.sk89q.worldedit.internal.expression.ExpressionEnvironment;
import com.sk89q.worldedit.regions.shape.WorldEditExpressionEnvironment;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.Collections;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class ExpressionPatternParser extends SimpleInputParser<Pattern>
{
    private final List<String> aliases;
    
    public ExpressionPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = Collections.singletonList("=");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Pattern parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException {
        try {
            final Expression exp = Expression.compile(input.substring(1), "x", "y", "z");
            final WorldEditExpressionEnvironment env = new WorldEditExpressionEnvironment(context.requireExtent(), Vector3.ONE, Vector3.ZERO);
            exp.setEnvironment(env);
            return new ExpressionPattern(exp);
        }
        catch (final ExpressionException e) {
            throw new InputParseException(Caption.of("worldedit.error.parser.invalid-expression", TextComponent.of(e.getMessage())));
        }
    }
}
