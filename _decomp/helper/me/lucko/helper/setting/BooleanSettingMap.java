// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.setting;

import java.util.BitSet;

public final class BooleanSettingMap<S extends BooleanSetting>
{
    private final BooleanSettingMapFactory<S> factory;
    private final BitSet bits;
    
    BooleanSettingMap(final BooleanSettingMapFactory<S> factory, final BitSet bits) {
        this.factory = factory;
        this.bits = bits;
    }
    
    public boolean get(final S setting) {
        return this.bits.get(setting.ordinal());
    }
    
    public boolean set(final S setting, final boolean state) {
        if (state == this.get(setting)) {
            return state;
        }
        if (state) {
            this.bits.set(setting.ordinal());
        }
        else {
            this.bits.clear(setting.ordinal());
        }
        return !state;
    }
    
    public boolean toggle(final S setting) {
        this.bits.flip(setting.ordinal());
        return this.get(setting);
    }
    
    public boolean isDifferentFromDefault() {
        return this.factory.isDifferentFromDefault(this.bits);
    }
    
    public byte[] encode() {
        return this.bits.toByteArray();
    }
    
    public String encodeToString() {
        return SettingMapFactory.ENCODING.encode(this.encode());
    }
    
    @Override
    public String toString() {
        return this.bits.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BooleanSettingMap<?> that = (BooleanSettingMap<?>)o;
        return this.factory.equals(that.factory) && this.bits.equals(that.bits);
    }
    
    @Override
    public int hashCode() {
        return this.bits.hashCode();
    }
}
