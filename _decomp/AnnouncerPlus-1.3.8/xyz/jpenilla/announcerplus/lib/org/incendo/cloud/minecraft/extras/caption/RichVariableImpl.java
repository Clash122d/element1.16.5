// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import org.immutables.value.Generated;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "RichVariable", generator = "Immutables")
final class RichVariableImpl implements RichVariable
{
    private final String key;
    private final Component component;
    
    private RichVariableImpl(final String key, final Component component) {
        this.key = Objects.requireNonNull(key, "key");
        this.component = Objects.requireNonNull(component, "component");
    }
    
    private RichVariableImpl(final RichVariableImpl original, final String key, final Component component) {
        this.key = key;
        this.component = component;
    }
    
    @Override
    public String key() {
        return this.key;
    }
    
    @Override
    public Component component() {
        return this.component;
    }
    
    public final RichVariableImpl withKey(final String value) {
        final String newValue = Objects.requireNonNull(value, "key");
        if (this.key.equals(newValue)) {
            return this;
        }
        return new RichVariableImpl(this, newValue, this.component);
    }
    
    public final RichVariableImpl withComponent(final Component value) {
        if (this.component == value) {
            return this;
        }
        final Component newValue = Objects.requireNonNull(value, "component");
        return new RichVariableImpl(this, this.key, newValue);
    }
    
    @Override
    public boolean equals(final Object another) {
        return this == another || (another instanceof RichVariableImpl && this.equalTo(0, (RichVariableImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final RichVariableImpl another) {
        return this.key.equals(another.key) && this.component.equals(another.component);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.key.hashCode();
        h += (h << 5) + this.component.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "RichVariable{key=" + this.key + ", component=" + this.component + "}";
    }
    
    public static RichVariableImpl of(final String key, final Component component) {
        return new RichVariableImpl(key, component);
    }
    
    public static RichVariableImpl copyOf(final RichVariable instance) {
        if (instance instanceof RichVariableImpl) {
            return (RichVariableImpl)instance;
        }
        return of(instance.key(), instance.component());
    }
}
