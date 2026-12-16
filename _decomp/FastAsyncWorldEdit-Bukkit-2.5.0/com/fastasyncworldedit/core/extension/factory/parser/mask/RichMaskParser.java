// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import java.util.Collections;
import org.enginehub.piston.inject.MemoizingValueAccess;
import java.util.Iterator;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.fastasyncworldedit.core.function.mask.MaskUnion;
import org.enginehub.piston.suggestion.Suggestion;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.event.Event;
import java.util.function.Function;
import com.sk89q.worldedit.internal.util.Substring;
import com.sk89q.worldedit.internal.command.CommandArgParser;
import java.util.regex.PatternSyntaxException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.fastasyncworldedit.core.function.mask.BlockMaskBuilder;
import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.Collection;
import java.util.Map;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandLocals;
import java.util.ArrayList;
import com.sk89q.worldedit.session.request.Request;
import com.fastasyncworldedit.core.command.SuggestInputParseException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.List;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extension.factory.parser.FaweParser;

public class RichMaskParser extends FaweParser<Mask>
{
    public RichMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Mask parseFromInput(String input, final ParserContext context) throws InputParseException {
        if (input.isEmpty()) {
            throw new SuggestInputParseException("No input provided", "", () -> Stream.of(new String[] { "#", ",", "&" }).map(n -> n).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        Extent extent = context.getExtent();
        if (extent == null) {
            extent = Request.request().getExtent();
        }
        final List<List<Mask>> masks = new ArrayList<List<Mask>>();
        masks.add(new ArrayList<Mask>());
        final CommandLocals locals = new CommandLocals();
        final Actor actor = context.getActor();
        if (actor != null) {
            locals.put(Actor.class, actor);
        }
        try {
            final List<Map.Entry<ParseEntry, List<String>>> parsed = FaweParser.parse(input);
            for (Map.Entry<ParseEntry, List<String>> entry : parsed) {
                final ParseEntry pe = entry.getKey();
                final String command = pe.getInput();
                final String full = pe.getFull();
                Mask mask = null;
                if (command.isEmpty()) {
                    mask = this.parseFromInput(StringMan.join(entry.getValue(), ','), context);
                }
                else if (!this.worldEdit.getMaskFactory().containsAlias(command)) {
                    final char char0 = command.charAt(0);
                    final boolean charMask = input.length() > 1 && input.charAt(1) != '[';
                    if (charMask && input.charAt(0) == '=') {
                        mask = this.parseFromInput(char0 + "[" + input.substring(1), context);
                    }
                    if (char0 == '#' && command.length() > 1 && command.charAt(1) != '#') {
                        throw new SuggestInputParseException((InputParseException)new NoMatchException(Caption.of("fawe.error.parse.unknown-mask", full, TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/patterns/patterns").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/patterns/patterns")))), full, () -> {
                            if (full.length() == 1) {
                                return new ArrayList(this.worldEdit.getMaskFactory().getSuggestions(""));
                            }
                            else {
                                return new ArrayList(this.worldEdit.getMaskFactory().getSuggestions(command.toLowerCase(Locale.ROOT)));
                            }
                        });
                    }
                    if (charMask) {
                        switch (char0) {
                            case '/':
                            case '\\':
                            case '{':
                            case '|':
                            case '~': {
                                String value = command.substring(1) + (entry.getValue().isEmpty() ? "" : ("[" + StringMan.join(entry.getValue(), "][")));
                                if (value.contains(":")) {
                                    if (value.charAt(0) == ':') {
                                        value = value.replaceFirst(":", "");
                                    }
                                    value = value.replaceAll(":", "][");
                                }
                                mask = this.parseFromInput(char0 + "[" + value, context);
                                break;
                            }
                            case '!':
                            case '$':
                            case '%':
                            case '<':
                            case '>': {
                                input = input.substring(input.indexOf(char0) + 1);
                                mask = this.parseFromInput(char0 + "[" + input, context);
                                if (mask != null) {
                                    return mask;
                                }
                                break;
                            }
                            case '#': {
                                if (input.charAt(1) != '#') {
                                    break;
                                }
                                mask = this.worldEdit.getMaskFactory().parseWithoutRich(full, context);
                                break;
                            }
                        }
                    }
                    if (mask == null) {
                        if (command.startsWith("[")) {
                            final int end = command.lastIndexOf(93);
                            mask = this.parseFromInput(command.substring(1, (end == -1) ? command.length() : end), context);
                        }
                        else {
                            final BlockMaskBuilder builder = new BlockMaskBuilder();
                            try {
                                builder.addRegex(full);
                            }
                            catch (final InputParseException ignored) {
                                context.setPreferringWildcard(false);
                                context.setRestricted(false);
                                final BaseBlock block = this.worldEdit.getBlockFactory().parseFromInput(full, context);
                                builder.add((BlockStateHolder<BlockStateHolder>)block);
                            }
                            catch (final PatternSyntaxException e) {
                                throw new SuggestInputParseException((InputParseException)new NoMatchException(Caption.of("fawe.error.parse.unknown-mask", full, TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/masks/masks").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/masks/masks")))), full, () -> {
                                    if (full.length() == 1) {
                                        return new ArrayList(this.worldEdit.getMaskFactory().getSuggestions(""));
                                    }
                                    else {
                                        return new ArrayList(this.worldEdit.getMaskFactory().getSuggestions(command.toLowerCase(Locale.ROOT)));
                                    }
                                });
                            }
                            mask = builder.build(extent);
                        }
                    }
                }
                else {
                    final List<String> args = entry.getValue();
                    try {
                        mask = this.worldEdit.getMaskFactory().parseWithoutRich(full, context);
                    }
                    catch (final SuggestInputParseException rethrow) {
                        throw rethrow;
                    }
                    catch (final Throwable e2) {
                        throw SuggestInputParseException.of(e2, full, () -> {
                            try {
                                final String cmdArgs = args.isEmpty() ? "" : (" " + StringMan.join(args, " "));
                                final List<Substring> split = CommandArgParser.forArgString(cmdArgs).parseArgs().toList();
                                final List<String> argStrings = split.stream().map((Function<? super Object, ?>)Substring::getSubstring).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                                final MemoizingValueAccess access = this.getPlatform().initializeInjectedValues(() -> cmdArgs, actor, null, true);
                                final List<String> suggestions = this.getPlatform().getCommandManager().getSuggestions(access, argStrings).stream().map(Suggestion::getSuggestion).collect((Collector<? super Object, ?, List<String>>)Collectors.toUnmodifiableList());
                                final List<String> result = new ArrayList<String>();
                                if (suggestions.size() <= 2) {
                                    for (int i = 0; i < suggestions.size(); ++i) {
                                        final String suggestion = suggestions.get(i);
                                        if (suggestion.indexOf(32) != 0) {
                                            final String[] splitSuggestion = suggestion.split(" ");
                                            final String suggestion2 = "[" + StringMan.join(splitSuggestion, "][");
                                            result.set(i, suggestion2);
                                        }
                                    }
                                }
                                return result;
                            }
                            catch (final Throwable e4) {
                                e4.printStackTrace();
                                throw new InputParseException(TextComponent.of(e4.getMessage()));
                            }
                        });
                    }
                }
                if (pe.isAnd()) {
                    masks.add(new ArrayList<Mask>());
                }
                masks.get(masks.size() - 1).add(mask);
            }
        }
        catch (final InputParseException rethrow2) {
            throw rethrow2;
        }
        catch (final Throwable e3) {
            e3.printStackTrace();
            throw new InputParseException(TextComponent.of(e3.getMessage()), e3);
        }
        final List<Mask> maskUnions = new ArrayList<Mask>();
        for (final List<Mask> maskList : masks) {
            if (maskList.size() == 1) {
                maskUnions.add(maskList.get(0));
            }
            else {
                if (maskList.size() == 0) {
                    continue;
                }
                maskUnions.add(new MaskUnion(maskList));
            }
        }
        if (maskUnions.size() == 1) {
            return maskUnions.get(0);
        }
        if (maskUnions.size() != 0) {
            return new MaskIntersection(maskUnions);
        }
        return null;
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Collections.emptyList();
    }
}
