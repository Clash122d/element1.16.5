// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting;

import java.util.EnumSet;

final class EnumConfigurable<S extends Enum<S> & Setting> implements Configurable<S>
{
    private final EnumSet<S> settings;
    
    EnumConfigurable(final Class<S> settingClass) {
        this.settings = EnumSet.noneOf(settingClass);
    }
    
    EnumConfigurable(final S defaultSetting) {
        this.settings = EnumSet.of(defaultSetting);
    }
    
    @Override
    public EnumConfigurable<S> set(final S setting, final boolean value) {
        if (value) {
            this.settings.add(setting);
        }
        else {
            this.settings.remove(setting);
        }
        return this;
    }
    
    @Override
    public boolean get(final S setting) {
        return this.settings.contains(setting);
    }
}
