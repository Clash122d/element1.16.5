// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;

public class LegacyTitleConfigurationReplacer
{
    private final Boolean enabled;
    private ComponentWrapper title;
    private ComponentWrapper subTitle;
    private final LegacyTitleConfiguration.Times times;
    
    public LegacyTitleConfigurationReplacer(final LegacyTitleConfiguration legacyTitleConfiguration) {
        this.enabled = legacyTitleConfiguration.getEnabled();
        this.title = legacyTitleConfiguration.getTitle();
        this.subTitle = legacyTitleConfiguration.getSubtitle();
        this.times = legacyTitleConfiguration.getTimes();
    }
    
    public LegacyTitleConfigurationReplacer replace(final String what, final String with) {
        this.title = new ComponentWrapper(new JavaComponentReplacer(this.title).replace(what, with).get().asComponent());
        this.subTitle = new ComponentWrapper(new JavaComponentReplacer(this.subTitle).replace(what, with).get().asComponent());
        return this;
    }
    
    public LegacyTitleConfigurationReplacer replace(final String what, final ComponentLike with) {
        this.title = new ComponentWrapper(new JavaComponentReplacer(this.title).replace(what, with).get().asComponent());
        this.subTitle = new ComponentWrapper(new JavaComponentReplacer(this.subTitle).replace(what, with).get().asComponent());
        return this;
    }
    
    public LegacyTitleConfiguration build() {
        return new LegacyTitleConfiguration(this.enabled, this.title, this.subTitle, this.times);
    }
}
