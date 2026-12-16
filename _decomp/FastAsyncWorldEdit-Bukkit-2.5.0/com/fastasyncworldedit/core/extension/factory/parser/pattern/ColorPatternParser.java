// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import java.awt.Color;
import com.fastasyncworldedit.core.util.MathMan;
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

public class ColorPatternParser extends RichParser<Pattern>
{
    public ColorPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#color", "#colour" });
    }
    
    public Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index > 4) {
            return Stream.empty();
        }
        return SuggestionHelper.suggestPositiveIntegers(argumentInput);
    }
    
    public Pattern parseFromInput(@Nonnull final String[] input, final ParserContext context) throws InputParseException {
        if (input.length != 4) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[r][g][b][a] (e.g. " + this.getPrefix() + "[156][100][0][120])")));
        }
        final Color color = new Color(MathMan.clamp(Integer.parseInt(input[0]), 0, 255), MathMan.clamp(Integer.parseInt(input[1]), 0, 255), MathMan.clamp(Integer.parseInt(input[2]), 0, 255), MathMan.clamp(Integer.parseInt(input[3]), 0, 255));
        return context.requireSession().getTextureUtil().getNearestBlock(color.getRGB());
    }
}
