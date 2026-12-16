// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.fastasyncworldedit.core.function.mask.AngleMask;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class AngleMaskParser extends RichParser<Mask>
{
    private final String[] flags;
    
    public AngleMaskParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "/", "#angle", "\\" });
        this.flags = new String[] { "-o" };
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0 || index == 1) {
            return SuggestionHelper.suggestPositiveDoubles(argumentInput).flatMap(s -> Stream.of(new String[] { s, s }));
        }
        if (index > 1 && index <= 1 + this.flags.length) {
            return Stream.of(this.flags);
        }
        return Stream.empty();
    }
    
    @Override
    protected Mask parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length < 2 || arguments.length > 2 + this.flags.length) {
            return null;
        }
        final String minArg = arguments[0];
        final String maxArg = arguments[1];
        final boolean degree = minArg.endsWith("d");
        if (degree ^ maxArg.endsWith("d")) {
            throw new InputParseException(Caption.of("fawe.error.mask.angle", new Object[0]));
        }
        boolean overlay = false;
        if (arguments.length > 2) {
            for (int index = 2; index < 2 + this.flags.length; ++index) {
                final String flag = arguments[index];
                if (!flag.equals("-o")) {
                    throw new InputParseException(Caption.of("fawe.error.invalid-flag", TextComponent.of(flag)));
                }
                overlay = true;
            }
        }
        double min;
        double max;
        if (degree) {
            final double minDeg = Double.parseDouble(minArg.substring(0, minArg.length() - 1));
            final double maxDeg = Double.parseDouble(maxArg.substring(0, maxArg.length() - 1));
            min = Math.tan(minDeg * 0.017453292519943295);
            max = Math.tan(maxDeg * 0.017453292519943295);
        }
        else {
            min = Double.parseDouble(minArg);
            max = Double.parseDouble(maxArg);
        }
        return new AngleMask(context.getExtent(), min, max, overlay, 1);
    }
}
