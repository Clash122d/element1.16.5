// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.pattern;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.EmptyClipboardException;
import com.sk89q.worldedit.function.pattern.ClipboardPattern;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.Locale;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.InputParser;

public class ClipboardPatternParser extends InputParser<Pattern> implements AliasedParser
{
    private final List<String> aliases;
    
    public ClipboardPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"#clipboard", (Object)"#clipboard@");
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of("#clipboard");
        }
        final String[] offsetParts = input.split("@", 2);
        final String firstLower = offsetParts[0].toLowerCase(Locale.ROOT);
        final boolean isClip = "#clipboard".startsWith(firstLower);
        final boolean isCopy = "#copy".startsWith(firstLower);
        if (isClip || isCopy) {
            if (offsetParts.length == 2) {
                final String coords = offsetParts[1];
                if (coords.isEmpty()) {
                    return Stream.of(input + "[x,y,z]");
                }
            }
            else {
                if (isClip) {
                    return Stream.of(new String[] { "#clipboard", "#clipboard@[x,y,z]" });
                }
                return Stream.of(new String[] { "#copy", "#copy@[x,y,z]" });
            }
        }
        return Stream.empty();
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final String[] offsetParts = input.split("@", 2);
        if (!offsetParts[0].equalsIgnoreCase("#clipboard") && !offsetParts[0].equalsIgnoreCase("#copy")) {
            return null;
        }
        final LocalSession session = context.requireSession();
        BlockVector3 offset = BlockVector3.ZERO;
        if (offsetParts.length == 2) {
            final String coords = offsetParts[1];
            if (coords.length() < 7 || coords.charAt(0) != '[' || coords.charAt(coords.length() - 1) != ']') {
                throw new InputParseException(Caption.of("worldedit.error.parser.clipboard.missing-offset", new Object[0]));
            }
            final String[] offsetSplit = coords.substring(1, coords.length() - 1).split(",");
            if (offsetSplit.length != 3) {
                throw new InputParseException(Caption.of("worldedit.error.parser.clipboard.missing-coordinates", new Object[0]));
            }
            offset = BlockVector3.at(Integer.parseInt(offsetSplit[0]), Integer.parseInt(offsetSplit[1]), Integer.parseInt(offsetSplit[2]));
        }
        if (session != null) {
            try {
                final ClipboardHolder holder = session.getClipboard();
                final Clipboard clipboard = holder.getClipboard();
                return new ClipboardPattern(clipboard, offset);
            }
            catch (final EmptyClipboardException e) {
                throw new InputParseException(Caption.of("worldedit.error.empty-clipboard", new Object[0]));
            }
        }
        throw new InputParseException(Caption.of("worldedit.error.missing-session", new Object[0]));
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
