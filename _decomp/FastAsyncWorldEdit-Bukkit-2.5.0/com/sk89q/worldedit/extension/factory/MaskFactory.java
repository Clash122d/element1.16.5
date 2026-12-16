// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory;

import java.util.Collection;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.ArrayList;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.mask.SurfaceAngleMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.ZAxisMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.YAxisMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.XAxisMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.WallMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.TrueMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.SurfaceMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.SimplexMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.ROCAngleMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.RichOffsetMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.RadiusMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.LiquidMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.FalseMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.ExtremaMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.BesideMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.AngleMaskParser;
import com.fastasyncworldedit.core.extension.factory.parser.mask.AdjacentMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.BiomeMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.BlockCategoryMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.ExpressionMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.NegateMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.BlockStateMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.NoiseMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.OffsetMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.RegionMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.LazyRegionMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.SolidMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.AirMaskParser;
import com.sk89q.worldedit.extension.factory.parser.mask.ExistingMaskParser;
import com.sk89q.worldedit.internal.registry.InputParser;
import com.sk89q.worldedit.extension.factory.parser.mask.BlocksMaskParser;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.mask.RichMaskParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.AbstractFactory;

public final class MaskFactory extends AbstractFactory<Mask>
{
    private final RichMaskParser richMaskParser;
    
    public MaskFactory(final WorldEdit worldEdit) {
        super(worldEdit, new BlocksMaskParser(worldEdit));
        this.richMaskParser = new RichMaskParser(worldEdit);
        this.register(new ExistingMaskParser(worldEdit));
        this.register(new AirMaskParser(worldEdit));
        this.register(new SolidMaskParser(worldEdit));
        this.register(new LazyRegionMaskParser(worldEdit));
        this.register(new RegionMaskParser(worldEdit));
        this.register(new OffsetMaskParser(worldEdit));
        this.register(new NoiseMaskParser(worldEdit));
        this.register(new BlockStateMaskParser(worldEdit));
        this.register(new NegateMaskParser(worldEdit));
        this.register(new ExpressionMaskParser(worldEdit));
        this.register(new BlockCategoryMaskParser(worldEdit));
        this.register(new BiomeMaskParser(worldEdit));
        this.register(new AdjacentMaskParser(worldEdit));
        this.register(new AngleMaskParser(worldEdit));
        this.register(new BesideMaskParser(worldEdit));
        this.register(new ExtremaMaskParser(worldEdit));
        this.register(new FalseMaskParser(worldEdit));
        this.register(new LiquidMaskParser(worldEdit));
        this.register(new RadiusMaskParser(worldEdit));
        this.register(new RichOffsetMaskParser(worldEdit));
        this.register(new ROCAngleMaskParser(worldEdit));
        this.register(new SimplexMaskParser(worldEdit));
        this.register(new SurfaceMaskParser(worldEdit));
        this.register(new TrueMaskParser(worldEdit));
        this.register(new WallMaskParser(worldEdit));
        this.register(new XAxisMaskParser(worldEdit));
        this.register(new YAxisMaskParser(worldEdit));
        this.register(new ZAxisMaskParser(worldEdit));
        this.register(new SurfaceAngleMaskParser(worldEdit));
    }
    
    @Override
    public List<String> getSuggestions(final String input) {
        final String[] split = input.split(" ");
        if (split.length > 1) {
            final String prev = input.substring(0, input.lastIndexOf(" "));
            return super.getSuggestions(split[split.length - 1]).stream().map(s -> prev + s).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return super.getSuggestions(input);
    }
    
    @Override
    public Mask parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final List<Mask> masks = new ArrayList<Mask>();
        for (final String component : input.split(" ")) {
            if (!component.isEmpty()) {
                final Mask match = this.richMaskParser.parseFromInput(component, context);
                if (match != null) {
                    masks.add(match);
                }
                else {
                    this.parseFromParsers(context, masks, component);
                }
            }
        }
        return this.getMask(input, masks);
    }
    
    private void parseFromParsers(final ParserContext context, final List<Mask> masks, final String component) {
        Mask match = null;
        for (final InputParser<Mask> parser : this.getParsers()) {
            match = parser.parseFromInput(component, context);
            if (match != null) {
                break;
            }
        }
        if (match == null) {
            throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(component)));
        }
        masks.add(match);
    }
    
    public Mask parseWithoutRich(final String input, final ParserContext context) throws InputParseException {
        final List<Mask> masks = new ArrayList<Mask>();
        for (final String component : input.split(" ")) {
            if (!component.isEmpty()) {
                this.parseFromParsers(context, masks, component);
            }
        }
        return this.getMask(input, masks);
    }
    
    private Mask getMask(final String input, final List<Mask> masks) {
        switch (masks.size()) {
            case 0: {
                throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(input)));
            }
            case 1: {
                return masks.get(0).optimize();
            }
            default: {
                return new MaskIntersection(masks).optimize();
            }
        }
    }
}
