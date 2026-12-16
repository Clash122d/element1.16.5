// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.setting;

import java.util.Arrays;
import java.util.Objects;
import java.util.BitSet;

public final class BooleanSettingMapFactory<S extends BooleanSetting>
{
    private final S[] settings;
    private final BitSet defaultBits;
    
    public static <S extends Enum<S> & BooleanSetting> BooleanSettingMapFactory<S> create(final Class<S> settingsEnum) {
        Objects.requireNonNull(settingsEnum, "settingsEnum");
        return create(settingsEnum.getEnumConstants());
    }
    
    public static <S extends BooleanSetting> BooleanSettingMapFactory<S> create(final S[] settings) {
        Objects.requireNonNull(settings, "settings");
        final BitSet defaultBits = new BitSet();
        for (int i = 0; i < settings.length; ++i) {
            final S setting = settings[i];
            if (setting.ordinal() != i) {
                throw new IllegalArgumentException("The ordinal of setting " + setting + " does not equal its array index. ordinal=" + setting.ordinal() + ", index=" + i);
            }
            if (setting.defaultState()) {
                defaultBits.set(i);
            }
        }
        return new BooleanSettingMapFactory<S>(settings, defaultBits);
    }
    
    private BooleanSettingMapFactory(final S[] settings, final BitSet defaultBits) {
        this.settings = settings;
        this.defaultBits = defaultBits;
    }
    
    public S[] getSettings() {
        return Arrays.copyOf(this.settings, this.settings.length);
    }
    
    boolean isDifferentFromDefault(final BitSet bits) {
        return !this.defaultBits.equals(bits);
    }
    
    public BooleanSettingMap<S> newMap() {
        return new BooleanSettingMap<S>(this, BitSet.valueOf(this.defaultBits.toLongArray()));
    }
    
    public BooleanSettingMap<S> decode(final byte[] buf) {
        final BitSet bits = BitSet.valueOf(buf);
        if (bits.length() > this.settings.length) {
            bits.clear(this.settings.length, bits.length());
        }
        return new BooleanSettingMap<S>(this, bits);
    }
    
    public BooleanSettingMap<S> decode(final String encodedString) {
        return this.decode(SettingMapFactory.ENCODING.decode((CharSequence)encodedString));
    }
}
