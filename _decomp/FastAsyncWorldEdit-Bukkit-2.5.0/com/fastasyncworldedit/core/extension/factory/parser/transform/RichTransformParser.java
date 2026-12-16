// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.transform;

import java.util.Collections;
import java.util.Iterator;
import com.fastasyncworldedit.core.math.random.SimpleRandom;
import com.fastasyncworldedit.core.extent.transform.RandomTransform;
import com.fastasyncworldedit.core.math.random.TrueRandom;
import com.fastasyncworldedit.core.extent.transform.MultiTransform;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.command.SuggestInputParseException;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandLocals;
import java.util.ArrayList;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.extension.factory.parser.FaweParser;

public class RichTransformParser extends FaweParser<ResettableExtent>
{
    public RichTransformParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public ResettableExtent parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (input.isEmpty()) {
            return null;
        }
        final List<Double> unionChances = new ArrayList<Double>();
        final List<Double> intersectionChances = new ArrayList<Double>();
        final List<ResettableExtent> intersection = new ArrayList<ResettableExtent>();
        final List<ResettableExtent> union = new ArrayList<ResettableExtent>();
        final CommandLocals locals = new CommandLocals();
        final Actor actor = (context != null) ? context.getActor() : null;
        if (actor != null) {
            locals.put(Actor.class, actor);
        }
        try {
            final List<Map.Entry<ParseEntry, List<String>>> parsed = FaweParser.parse(input);
            for (Map.Entry<ParseEntry, List<String>> entry : parsed) {
                final ParseEntry pe = entry.getKey();
                String command = pe.getInput();
                double chance = 1.0;
                ResettableExtent transform;
                if (command.isEmpty()) {
                    transform = this.parseFromInput(StringMan.join(entry.getValue(), ','), context);
                }
                else if (!this.worldEdit.getTransformFactory().containsAlias(command)) {
                    final int percentIndex = command.indexOf(37);
                    if (percentIndex == -1) {
                        throw new NoMatchException(Caption.of("fawe.error.parse.unknown-transform", pe.getFull(), TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/transforms/transforms").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/transforms/transforms"))));
                    }
                    chance = Expression.compile(command.substring(0, percentIndex), new String[0]).evaluate(new double[0]);
                    command = command.substring(percentIndex + 1);
                    if (!entry.getValue().isEmpty()) {
                        if (!command.isEmpty()) {
                            command = command;
                        }
                        command += StringMan.join(entry.getValue(), " ");
                    }
                    transform = this.parseFromInput(command, context);
                }
                else {
                    try {
                        transform = this.worldEdit.getTransformFactory().parseWithoutRich(pe.getFull(), context);
                    }
                    catch (final SuggestInputParseException rethrow) {
                        throw rethrow;
                    }
                    catch (final Throwable e) {
                        throw new NoMatchException(Caption.of("fawe.error.parse.unknown-transform", pe.getFull(), TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/transforms/transforms").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/transforms/transforms"))));
                    }
                }
                if (pe.isAnd()) {
                    intersectionChances.add(chance);
                    intersection.add(transform);
                }
                else {
                    if (!intersection.isEmpty()) {
                        if (intersection.size() == 1) {
                            throw new InputParseException(Caption.of("fawe.error.parse.invalid-dangling-character", "&"));
                        }
                        final MultiTransform multi = new MultiTransform();
                        double total = 0.0;
                        for (int i = 0; i < intersection.size(); ++i) {
                            final Double value = intersectionChances.get(i);
                            total += value;
                            multi.add(intersection.get(i), value);
                        }
                        union.add(multi);
                        unionChances.add(total);
                        intersection.clear();
                        intersectionChances.clear();
                    }
                    unionChances.add(chance);
                    union.add(transform);
                }
            }
        }
        catch (final Throwable e2) {
            throw new InputParseException(TextComponent.of(e2.getMessage()), e2);
        }
        if (!intersection.isEmpty()) {
            if (intersection.size() == 1) {
                throw new InputParseException(Caption.of("fawe.error.parse.invalid-dangling-character", "&"));
            }
            final MultiTransform multi2 = new MultiTransform();
            double total2 = 0.0;
            for (int j = 0; j < intersection.size(); ++j) {
                final Double value2 = intersectionChances.get(j);
                total2 += value2;
                multi2.add(intersection.get(j), value2);
            }
            union.add(multi2);
            unionChances.add(total2);
            intersection.clear();
            intersectionChances.clear();
        }
        if (union.isEmpty()) {
            throw new NoMatchException(Caption.of("fawe.error.parse.unknown-transform", input, TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/transforms/transforms").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/transforms/transforms"))));
        }
        if (union.size() == 1) {
            return union.get(0);
        }
        final RandomTransform random = new RandomTransform(new TrueRandom());
        for (int k = 0; k < union.size(); ++k) {
            random.add(union.get(k), unionChances.get(k));
        }
        return random;
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Collections.emptyList();
    }
}
