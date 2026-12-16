// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.config;

import com.sk89q.worldedit.util.formatting.text.BuildableComponent;
import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import java.util.Arrays;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public class ColorConfig extends Config<TextColor>
{
    private static final ColorConfig TEXT_MODIFIER;
    private static final ColorConfig MAIN_TEXT;
    private static final ColorConfig HELP_TEXT;
    private static final ColorConfig PART_WRAPPING;
    private static final Set<Style.Merge> MERGE_NO_COLOR;
    
    public static ColorConfig textModifier() {
        return ColorConfig.TEXT_MODIFIER;
    }
    
    public static ColorConfig mainText() {
        return ColorConfig.MAIN_TEXT;
    }
    
    public static ColorConfig helpText() {
        return ColorConfig.HELP_TEXT;
    }
    
    public static ColorConfig partWrapping() {
        return ColorConfig.PART_WRAPPING;
    }
    
    private ColorConfig(final String key, @Nullable final TextColor color) {
        super(key, color);
    }
    
    @Override
    protected Config<TextColor> copyForDefault() {
        return new ColorConfig(this.getKey(), this.getValue());
    }
    
    @Override
    public ColorConfig value(@Nullable final TextColor value) {
        super.value(value);
        return this;
    }
    
    public Component wrap(final String text) {
        return this.wrap((List<Component>)ImmutableList.of((Object)TextComponent.of(text)));
    }
    
    public Component wrap(final Component... args) {
        return this.wrap(Arrays.asList(args));
    }
    
    public Component wrap(final List<Component> args) {
        return super.wrapInternal(args);
    }
    
    @Override
    protected Component apply(final TranslatableComponent placeholder) {
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)this.renderFromArgs(placeholder.args())).mergeStyle(placeholder, ColorConfig.MERGE_NO_COLOR)).append(placeholder.children())).build();
    }
    
    private TextComponent.Builder renderFromArgs(final List<Component> args) {
        final TextColor color = this.getValue();
        switch (args.size()) {
            case 0: {
                return TextComponent.builder("", color);
            }
            case 1: {
                final Component only = args.get(0);
                if (only instanceof TextComponent) {
                    return ((ComponentBuilder<C, TextComponent.Builder>)((BuildableComponent<C, TextComponent.Builder>)only).toBuilder()).color(color);
                }
                break;
            }
        }
        return ((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).color(color)).append(args);
    }
    
    static {
        TEXT_MODIFIER = new ColorConfig("piston.style.text.modifier", TextColor.YELLOW);
        MAIN_TEXT = new ColorConfig("piston.style.main.text", TextColor.GOLD);
        HELP_TEXT = new ColorConfig("piston.style.help.text", TextColor.GRAY);
        PART_WRAPPING = new ColorConfig("piston.style.part.wrapping", TextColor.YELLOW);
        MERGE_NO_COLOR = Style.Merge.of(Style.Merge.DECORATIONS, Style.Merge.INSERTION, Style.Merge.EVENTS);
    }
}
