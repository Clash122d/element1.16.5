// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.BasicConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.AttributedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

final class SnapshottingConfigurateDataComponentValue implements ConfigurateDataComponentValue
{
    private final ConfigurationNode ownedNode;
    
    @NotNull
    static SnapshottingConfigurateDataComponentValue create(final ConfigurationNode existing) {
        ConfigurationNode owned;
        if (existing instanceof AttributedConfigurationNode) {
            owned = AttributedConfigurationNode.root(((AttributedConfigurationNode)existing).tagName(), existing.options());
        }
        else if (existing instanceof CommentedConfigurationNode) {
            owned = CommentedConfigurationNode.root(existing.options());
        }
        else {
            owned = BasicConfigurationNode.root(existing.options());
        }
        owned.from(existing);
        return new SnapshottingConfigurateDataComponentValue(owned);
    }
    
    private SnapshottingConfigurateDataComponentValue(final ConfigurationNode owned) {
        this.ownedNode = owned;
    }
    
    @Override
    public void applyTo(@NotNull final ConfigurationNode node) {
        node.from(this.ownedNode);
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("ownedNode", this.ownedNode));
    }
}
