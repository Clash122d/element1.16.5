// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.setting;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class SettingMap<S extends Setting<V>, V extends Setting.State>
{
    private final SettingMapFactory<S, V> factory;
    private final byte[] states;
    
    SettingMap(final SettingMapFactory<S, V> factory, final byte[] states) {
        this.factory = factory;
        this.states = states;
    }
    
    public V get(final S setting) {
        final int stateOrdinal = Byte.toUnsignedInt(this.states[setting.ordinal()]);
        return this.factory.states[stateOrdinal];
    }
    
    public V set(final S setting, final V state) {
        final V prev = this.get(setting);
        if (state == prev) {
            return state;
        }
        this.states[setting.ordinal()] = (byte)state.ordinal();
        return prev;
    }
    
    public Map<S, V> exportToMap() {
        final Map<S, V> map = new HashMap<S, V>();
        final S[] settings = this.factory.settings;
        for (int i = 0; i < settings.length; ++i) {
            final S setting = settings[i];
            final int stateOrdinal = Byte.toUnsignedInt(this.states[i]);
            map.put(setting, this.factory.states[stateOrdinal]);
        }
        return map;
    }
    
    public boolean isDifferentFromDefault() {
        return this.factory.isDifferentFromDefault(this.states);
    }
    
    public byte[] encode() {
        return this.factory.encode(this.states);
    }
    
    public String encodeToString() {
        return SettingMapFactory.ENCODING.encode(this.encode());
    }
    
    @Override
    public String toString() {
        return this.exportToMap().toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SettingMap<?, ?> that = (SettingMap<?, ?>)o;
        return this.factory.equals(that.factory) && Arrays.equals(this.states, that.states);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.states);
    }
}
