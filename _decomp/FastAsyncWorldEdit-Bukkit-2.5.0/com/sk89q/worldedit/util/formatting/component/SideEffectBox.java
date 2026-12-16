// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.util.SideEffect;
import java.util.List;
import com.sk89q.worldedit.util.concurrency.LazyReference;

public class SideEffectBox extends PaginationBox
{
    private static final LazyReference<List<SideEffect>> SIDE_EFFECTS;
    private final SideEffectSet sideEffectSet;
    private static final SideEffect.State[] SHOWN_VALUES;
    
    private static List<SideEffect> getSideEffects() {
        return SideEffectBox.SIDE_EFFECTS.getValue();
    }
    
    public SideEffectBox(final SideEffectSet sideEffectSet) {
        super("Side Effects");
        this.sideEffectSet = sideEffectSet;
    }
    
    @Override
    public Component getComponent(final int number) {
        final SideEffect effect = getSideEffects().get(number);
        final SideEffect.State state = this.sideEffectSet.getState(effect);
        TextComponent.Builder builder = TextComponent.builder();
        builder = ((ComponentBuilder<C, TextComponent.Builder>)builder).append(Caption.of(effect.getDisplayName(), TextColor.YELLOW).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, Caption.of(effect.getDescription(), new Object[0]))));
        final SideEffect.State[] shown_VALUES = SideEffectBox.SHOWN_VALUES;
        for (int length = shown_VALUES.length, i = 0; i < length; ++i) {
            final SideEffect.State uiState = shown_VALUES[i];
            builder = ((ComponentBuilder<C, TextComponent.Builder>)builder).append(TextComponent.space());
            builder = ((ComponentBuilder<C, TextComponent.Builder>)builder).append(Caption.of(uiState.getDisplayName(), (uiState == state) ? TextColor.WHITE : TextColor.GRAY).clickEvent(ClickEvent.runCommand("//perf -h " + effect.name().toLowerCase(Locale.US) + " " + uiState.name().toLowerCase(Locale.US))).hoverEvent(HoverEvent.showText((uiState == state) ? Caption.of("worldedit.sideeffect.box.current", new Object[0]) : Caption.of("worldedit.sideeffect.box.change-to", Caption.of(uiState.getDisplayName(), new Object[0])))));
        }
        return ((ComponentBuilder<Component, B>)builder).build();
    }
    
    @Override
    public int getComponentsSize() {
        return getSideEffects().size();
    }
    
    static {
        SIDE_EFFECTS = LazyReference.from(() -> WorldEdit.getInstance().getPlatformManager().getSupportedSideEffects().stream().filter(SideEffect::isExposed).sorted(Comparator.comparing(effect -> WorldEditText.reduceToText(TranslatableComponent.of(effect.getDisplayName()), Locale.US))).collect((Collector<? super SideEffect, ?, List<? super SideEffect>>)Collectors.toList()));
        SHOWN_VALUES = new SideEffect.State[] { SideEffect.State.OFF, SideEffect.State.ON };
    }
}
