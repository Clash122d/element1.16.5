// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory;

import com.fastasyncworldedit.core.math.random.SimpleRandom;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.fastasyncworldedit.core.math.random.TrueRandom;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.VoronoiPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.SurfaceRandomOffsetPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.SolidRandomOffsetPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.SimplexPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.SaturatePatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.RidgedMultiFractalPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.RelativePatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.RandomOffsetPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.RandomFullClipboardPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.PerlinPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.OffsetPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.NoZPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.NoYPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.NoXPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.MaskedPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.LinearPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.Linear3DPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.Linear2DPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.LightenPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.ExpressionPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.ExistingPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.DesaturatePatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.DarkenPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.ColorPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.BufferedPattern2DParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.BufferedPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.BiomePatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.AverageColorPatternParser;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.AngleColorPatternParser;
import com.sk89q.worldedit.extension.factory.parser.pattern.BlockCategoryPatternParser;
import com.sk89q.worldedit.extension.factory.parser.pattern.RandomStatePatternParser;
import com.sk89q.worldedit.extension.factory.parser.pattern.TypeOrStateApplyingPatternParser;
import com.sk89q.worldedit.extension.factory.parser.pattern.ClipboardPatternParser;
import com.sk89q.worldedit.extension.factory.parser.pattern.RandomPatternParser;
import com.sk89q.worldedit.internal.registry.InputParser;
import com.sk89q.worldedit.extension.factory.parser.pattern.SingleBlockPatternParser;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.pattern.RichPatternParser;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.AbstractFactory;

public final class PatternFactory extends AbstractFactory<Pattern>
{
    private final RichPatternParser richPatternParser;
    
    public PatternFactory(final WorldEdit worldEdit) {
        super(worldEdit, new SingleBlockPatternParser(worldEdit));
        this.richPatternParser = new RichPatternParser(worldEdit);
        this.register(new RandomPatternParser(worldEdit));
        this.register(new ClipboardPatternParser(worldEdit));
        this.register(new TypeOrStateApplyingPatternParser(worldEdit));
        this.register(new RandomStatePatternParser(worldEdit));
        this.register(new BlockCategoryPatternParser(worldEdit));
        this.register(new AngleColorPatternParser(worldEdit));
        this.register(new AverageColorPatternParser(worldEdit));
        this.register(new BiomePatternParser(worldEdit));
        this.register(new BufferedPatternParser(worldEdit));
        this.register(new BufferedPattern2DParser(worldEdit));
        this.register(new ColorPatternParser(worldEdit));
        this.register(new DarkenPatternParser(worldEdit));
        this.register(new DesaturatePatternParser(worldEdit));
        this.register(new ExistingPatternParser(worldEdit));
        this.register(new ExpressionPatternParser(worldEdit));
        this.register(new LightenPatternParser(worldEdit));
        this.register(new Linear2DPatternParser(worldEdit));
        this.register(new Linear3DPatternParser(worldEdit));
        this.register(new LinearPatternParser(worldEdit));
        this.register(new MaskedPatternParser(worldEdit));
        this.register(new NoXPatternParser(worldEdit));
        this.register(new NoYPatternParser(worldEdit));
        this.register(new NoZPatternParser(worldEdit));
        this.register(new OffsetPatternParser(worldEdit));
        this.register(new PerlinPatternParser(worldEdit));
        this.register(new RandomFullClipboardPatternParser(worldEdit));
        this.register(new RandomOffsetPatternParser(worldEdit));
        this.register(new RelativePatternParser(worldEdit));
        this.register(new RidgedMultiFractalPatternParser(worldEdit));
        this.register(new SaturatePatternParser(worldEdit));
        this.register(new SimplexPatternParser(worldEdit));
        this.register(new SolidRandomOffsetPatternParser(worldEdit));
        this.register(new SurfaceRandomOffsetPatternParser(worldEdit));
        this.register(new VoronoiPatternParser(worldEdit));
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final List<Pattern> patterns = new ArrayList<Pattern>();
        for (final String component : input.split(" ")) {
            if (!component.isEmpty()) {
                final Pattern match = this.richPatternParser.parseFromInput(component, context);
                if (match != null) {
                    patterns.add(match);
                }
                else {
                    this.parseFromParsers(context, patterns, component);
                }
            }
        }
        return this.getPattern(input, patterns);
    }
    
    private void parseFromParsers(final ParserContext context, final List<Pattern> patterns, final String component) {
        Pattern match = null;
        for (final InputParser<Pattern> parser : this.getParsers()) {
            match = parser.parseFromInput(component, context);
            if (match != null) {
                break;
            }
        }
        if (match == null) {
            throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(component)));
        }
        patterns.add(match);
    }
    
    public Pattern parseWithoutRich(final String input, final ParserContext context) throws InputParseException {
        final List<Pattern> patterns = new ArrayList<Pattern>();
        for (final String component : input.split(" ")) {
            if (!component.isEmpty()) {
                this.parseFromParsers(context, patterns, component);
            }
        }
        return this.getPattern(input, patterns);
    }
    
    private Pattern getPattern(final String input, final List<Pattern> patterns) {
        switch (patterns.size()) {
            case 0: {
                throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(input)));
            }
            case 1: {
                return patterns.get(0);
            }
            default: {
                final RandomPattern randomPattern = new RandomPattern(new TrueRandom());
                for (final Pattern pattern : patterns) {
                    randomPattern.add(pattern, 1.0);
                }
                return randomPattern;
            }
        }
    }
}
