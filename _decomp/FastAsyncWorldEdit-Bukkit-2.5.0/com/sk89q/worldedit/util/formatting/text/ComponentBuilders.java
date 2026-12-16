// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public interface ComponentBuilders
{
    default BlockNbtComponent.Builder blockNbt() {
        return BlockNbtComponent.builder();
    }
    
    default EntityNbtComponent.Builder entityNbt() {
        return EntityNbtComponent.builder();
    }
    
    default StorageNbtComponent.Builder storageNbt() {
        return StorageNbtComponent.builder();
    }
    
    default KeybindComponent.Builder keybind() {
        return KeybindComponent.builder();
    }
    
    default KeybindComponent.Builder keybind(final String keybind) {
        return KeybindComponent.builder(keybind);
    }
    
    default ScoreComponent.Builder score() {
        return ScoreComponent.builder();
    }
    
    default ScoreComponent.Builder score(final String name, final String objective) {
        return ScoreComponent.builder(name, objective);
    }
    
    default SelectorComponent.Builder selector() {
        return SelectorComponent.builder();
    }
    
    default SelectorComponent.Builder selector(final String pattern) {
        return SelectorComponent.builder(pattern);
    }
    
    default TextComponent.Builder text() {
        return TextComponent.builder();
    }
    
    default TextComponent.Builder text(final String content, final TextColor color) {
        return ((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder(content)).color(color);
    }
    
    default TextComponent.Builder text(final char value) {
        return text(String.valueOf(value));
    }
    
    default TextComponent.Builder text(final double value) {
        return text(String.valueOf(value));
    }
    
    default TextComponent.Builder text(final float value) {
        return text(String.valueOf(value));
    }
    
    default TextComponent.Builder text(final int value) {
        return text(String.valueOf(value));
    }
    
    default TextComponent.Builder text(final long value) {
        return text(String.valueOf(value));
    }
    
    default TextComponent.Builder text(final String content) {
        return TextComponent.builder(content);
    }
    
    default TranslatableComponent.Builder translatable() {
        return TranslatableComponent.builder();
    }
    
    default TranslatableComponent.Builder translatable(final String key) {
        return TranslatableComponent.builder(key);
    }
}
