// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.fastasyncworldedit.core.extent.clipboard.MultiClipboardHolder;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.List;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.io.IOException;
import com.fastasyncworldedit.core.function.pattern.RandomFullClipboardPattern;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import java.util.Collections;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.Locale;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class RandomFullClipboardPatternParser extends RichParser<Pattern>
{
    public RandomFullClipboardPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#fullcopy" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        switch (index) {
            case 0: {
                if (argumentInput.equals("#") || argumentInput.equals("#c")) {
                    return Stream.of(new String[] { "#copy", "#clipboard" });
                }
                if ("#copy".startsWith(argumentInput.toLowerCase(Locale.ROOT))) {
                    return Stream.of("#copy");
                }
                if ("#clipboard".startsWith(argumentInput.toLowerCase(Locale.ROOT))) {
                    return Stream.of("#clipboard");
                }
                return Stream.empty();
            }
            case 1:
            case 2: {
                return SuggestionHelper.suggestBoolean(argumentInput);
            }
            default: {
                return Stream.empty();
            }
        }
    }
    
    @Override
    protected Pattern parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length == 0 || arguments.length > 3) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[pattern] (e.g. " + this.getPrefix() + "[#copy][true][false])")));
        }
        try {
            final boolean rotate = arguments.length >= 2 && Boolean.parseBoolean(arguments[1]);
            final boolean flip = arguments.length == 3 && Boolean.parseBoolean(arguments[2]);
            List<ClipboardHolder> clipboards;
            if ("#copy".startsWith(arguments[0].toLowerCase(Locale.ROOT)) || "#clipboard".startsWith(arguments[0].toLowerCase(Locale.ROOT))) {
                final ClipboardHolder clipboard = context.requireSession().getExistingClipboard();
                if (clipboard == null) {
                    throw new InputParseException(Caption.of("fawe.error.parse.no-clipboard", this.getPrefix()));
                }
                clipboards = Collections.singletonList(clipboard);
            }
            else {
                final Actor player = context.requireActor();
                MultiClipboardHolder multi = ClipboardFormats.loadAllFromInput(player, arguments[0], ClipboardFormats.findByAlias("fast"), false);
                if (multi == null) {
                    multi = ClipboardFormats.loadAllFromInput(player, arguments[0], ClipboardFormats.findByAlias("mcedit"), false);
                }
                if (multi == null) {
                    multi = ClipboardFormats.loadAllFromInput(player, arguments[0], ClipboardFormats.findByAlias("sponge"), false);
                }
                if (multi == null) {
                    throw new InputParseException(Caption.of("fawe.error.parse.no-clipboard-source", arguments[0]));
                }
                clipboards = multi.getHolders();
            }
            return new RandomFullClipboardPattern(clipboards, rotate, flip);
        }
        catch (final IOException e) {
            throw new InputParseException(TextComponent.of(e.getMessage()), e);
        }
    }
}
