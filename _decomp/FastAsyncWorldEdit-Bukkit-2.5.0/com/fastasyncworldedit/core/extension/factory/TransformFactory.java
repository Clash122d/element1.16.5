// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory;

import com.fastasyncworldedit.core.math.random.SimpleRandom;
import com.fastasyncworldedit.core.extent.transform.RandomTransform;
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
import com.fastasyncworldedit.core.extension.factory.parser.transform.Linear3DTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.LinearTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.PatternTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.SpreadTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.RotateTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.ScaleTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.OffsetTransformParser;
import com.fastasyncworldedit.core.extension.factory.parser.transform.RandomTransformParser;
import com.sk89q.worldedit.internal.registry.InputParser;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.transform.RichTransformParser;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.sk89q.worldedit.internal.registry.AbstractFactory;

public class TransformFactory extends AbstractFactory<ResettableExtent>
{
    private final RichTransformParser richTransformParser;
    
    public TransformFactory(final WorldEdit worldEdit) {
        super(worldEdit, new NullTransformParser(worldEdit));
        this.richTransformParser = new RichTransformParser(worldEdit);
        this.register(new RandomTransformParser(worldEdit));
        this.register(new OffsetTransformParser(worldEdit));
        this.register(new ScaleTransformParser(worldEdit));
        this.register(new RotateTransformParser(worldEdit));
        this.register(new SpreadTransformParser(worldEdit));
        this.register(new PatternTransformParser(worldEdit));
        this.register(new LinearTransformParser(worldEdit));
        this.register(new Linear3DTransformParser(worldEdit));
    }
    
    @Override
    public ResettableExtent parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final List<ResettableExtent> transforms = new ArrayList<ResettableExtent>();
        for (final String component : input.split(" ")) {
            if (!component.isEmpty()) {
                final ResettableExtent match = this.richTransformParser.parseFromInput(component, context);
                if (match != null) {
                    transforms.add(match);
                }
                else {
                    this.parseFromParsers(context, transforms, component);
                }
            }
        }
        return this.getResettableExtent(input, transforms);
    }
    
    private void parseFromParsers(final ParserContext context, final List<ResettableExtent> transforms, final String component) {
        ResettableExtent match = null;
        for (final InputParser<ResettableExtent> parser : this.getParsers()) {
            match = parser.parseFromInput(component, context);
            if (match != null) {
                break;
            }
        }
        if (match == null) {
            throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(component)));
        }
        transforms.add(match);
    }
    
    public ResettableExtent parseWithoutRich(final String input, final ParserContext context) throws InputParseException {
        final List<ResettableExtent> transforms = new ArrayList<ResettableExtent>();
        for (final String component : input.split(" ")) {
            if (!component.isEmpty()) {
                this.parseFromParsers(context, transforms, component);
            }
        }
        return this.getResettableExtent(input, transforms);
    }
    
    private ResettableExtent getResettableExtent(final String input, final List<ResettableExtent> transforms) {
        switch (transforms.size()) {
            case 0: {
                throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(input)));
            }
            case 1: {
                return transforms.get(0);
            }
            default: {
                final RandomTransform randomTransform = new RandomTransform(new TrueRandom());
                for (final ResettableExtent transform : transforms) {
                    randomTransform.add(transform, 1.0);
                }
                return randomTransform;
            }
        }
    }
    
    private static final class NullTransformParser extends InputParser<ResettableExtent>
    {
        private NullTransformParser(final WorldEdit worldEdit) {
            super(worldEdit);
        }
        
        @Override
        public ResettableExtent parseFromInput(final String input, final ParserContext context) throws InputParseException {
            return null;
        }
    }
}
