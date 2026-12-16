// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import java.util.Set;
import com.fastasyncworldedit.core.function.pattern.Linear2DBlockPattern;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class Linear2DPatternParser extends RichParser<Pattern>
{
    public Linear2DPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#linear2d", "#l2d" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        return switch (index) {
            case 0 -> this.worldEdit.getPatternFactory().getSuggestions(argumentInput).stream();
            case 1,  2 -> SuggestionHelper.suggestPositiveIntegers(argumentInput);
            default -> Stream.empty();
        };
    }
    
    @Override
    protected Pattern parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length == 0 || arguments.length > 3) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[pattern] (e.g. " + this.getPrefix() + "[stone,dirt])")));
        }
        final Pattern inner = this.worldEdit.getPatternFactory().parseFromInput(arguments[0], context);
        if (inner instanceof BlockStateHolder) {
            return inner;
        }
        int xScale = 1;
        int zScale = 1;
        if (arguments.length > 1) {
            xScale = Integer.parseInt(arguments[1]);
            Preconditions.checkArgument(xScale != 0);
        }
        if (arguments.length > 2) {
            zScale = Integer.parseInt(arguments[2]);
            Preconditions.checkArgument(zScale != 0);
        }
        if (inner instanceof final RandomPattern randomPattern) {
            final Set<Pattern> patterns = randomPattern.getPatterns();
            return new Linear2DBlockPattern(patterns.toArray(new Pattern[0]), xScale, zScale);
        }
        throw new InputParseException(TextComponent.of("Pattern " + inner.getClass().getSimpleName() + " cannot be used with " + this.getPrefix()));
    }
}
