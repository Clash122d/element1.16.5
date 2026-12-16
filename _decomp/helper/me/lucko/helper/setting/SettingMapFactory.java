// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.setting;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.util.Arrays;
import java.util.Objects;
import com.google.common.io.BaseEncoding;

public final class SettingMapFactory<S extends Setting<V>, V extends Setting.State>
{
    static final BaseEncoding ENCODING;
    final S[] settings;
    final V[] states;
    private final byte[] defaultStates;
    
    public static <S extends Enum<S> & Setting<V>, V extends Enum<V> & Setting.State> SettingMapFactory<S, V> create(final Class<S> settingsEnum, final Class<V> statesEnum) {
        Objects.requireNonNull(settingsEnum, "settingsEnum");
        Objects.requireNonNull(statesEnum, "statesEnum");
        return create(settingsEnum.getEnumConstants(), statesEnum.getEnumConstants());
    }
    
    public static <S extends Setting<V>, V extends Setting.State> SettingMapFactory<S, V> create(final S[] settings, final V[] states) {
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(states, "states");
        if (settings.length > 255) {
            throw new IllegalArgumentException("number of settings cannot be greater than 255");
        }
        if (states.length > 256) {
            throw new IllegalArgumentException("number of states cannot be greater than 256");
        }
        for (int i = 0; i < states.length; ++i) {
            final V state = states[i];
            if (state.ordinal() != i) {
                throw new IllegalArgumentException("The ordinal of state " + state + " does not equal its array index. ordinal=" + state.ordinal() + ", index=" + i);
            }
        }
        final byte[] defaultStates = new byte[settings.length];
        for (int j = 0; j < settings.length; ++j) {
            final S setting = settings[j];
            if (setting.ordinal() != j) {
                throw new IllegalArgumentException("The ordinal of setting " + setting + " does not equal its array index. ordinal=" + setting.ordinal() + ", index=" + j);
            }
            defaultStates[j] = (byte)((Setting<Setting.State>)setting).defaultState().ordinal();
        }
        return new SettingMapFactory<S, V>(settings, states, defaultStates);
    }
    
    private SettingMapFactory(final S[] settings, final V[] states, final byte[] defaultStates) {
        this.settings = settings;
        this.states = states;
        this.defaultStates = defaultStates;
    }
    
    public S[] getSettings() {
        return Arrays.copyOf(this.settings, this.settings.length);
    }
    
    public V[] getStates() {
        return Arrays.copyOf(this.states, this.states.length);
    }
    
    boolean isDifferentFromDefault(final byte[] states) {
        return !Arrays.equals(this.defaultStates, states);
    }
    
    byte[] encode(final byte[] states) {
        int n = 0;
        for (int i = 0; i < states.length; ++i) {
            final byte state = states[i];
            final byte defaultState = this.defaultStates[i];
            if (state != defaultState) {
                ++n;
            }
        }
        if (n == 0) {
            return new byte[0];
        }
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeByte((int)(byte)n);
        for (int j = 0; j < states.length; ++j) {
            final byte state2 = states[j];
            final byte defaultState2 = this.defaultStates[j];
            if (state2 != defaultState2) {
                final byte settingOrdinal = (byte)j;
                out.writeByte((int)settingOrdinal);
                out.writeByte((int)state2);
            }
        }
        return out.toByteArray();
    }
    
    public SettingMap<S, V> newMap() {
        return new SettingMap<S, V>(this, Arrays.copyOf(this.defaultStates, this.defaultStates.length));
    }
    
    public SettingMap<S, V> decode(final byte[] buf) {
        if (buf.length == 0) {
            return this.newMap();
        }
        final ByteArrayDataInput in = ByteStreams.newDataInput(buf);
        final int n = Byte.toUnsignedInt(in.readByte());
        final byte[] states = Arrays.copyOf(this.defaultStates, this.defaultStates.length);
        for (int i = 0; i < n; ++i) {
            final int settingOrdinal = Byte.toUnsignedInt(in.readByte());
            final byte stateByte = in.readByte();
            states[settingOrdinal] = stateByte;
        }
        return new SettingMap<S, V>(this, states);
    }
    
    public SettingMap<S, V> decode(final String encodedString) {
        return this.decode(SettingMapFactory.ENCODING.decode((CharSequence)encodedString));
    }
    
    static {
        ENCODING = BaseEncoding.base64().omitPadding();
    }
}
