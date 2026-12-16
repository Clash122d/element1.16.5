// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.key;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import org.intellij.lang.annotations.Pattern;
import net.kyori.examination.Examinable;

public interface Key extends Comparable<Key>, Examinable
{
    public static final String MINECRAFT_NAMESPACE = "minecraft";
    
    default Key key(@Pattern("([a-z0-9_\\-.]+:)?[a-z0-9_\\-./]+") final String string) {
        return key(string, ':');
    }
    
    default Key key(final String string, final char character) {
        final int index = string.indexOf(character);
        final String namespace = (index >= 1) ? string.substring(0, index) : "minecraft";
        final String value = (index >= 0) ? string.substring(index + 1) : string;
        return key(namespace, value);
    }
    
    default Key key(final Namespaced namespaced, @Pattern("[a-z0-9_\\-./]+") final String value) {
        return key(namespaced.namespace(), value);
    }
    
    default Key key(@Pattern("[a-z0-9_\\-.]+") final String namespace, @Pattern("[a-z0-9_\\-./]+") final String value) {
        return new KeyImpl(namespace, value);
    }
    
    String namespace();
    
    String value();
    
    String asString();
    
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("namespace", this.namespace()), ExaminableProperty.of("value", this.value()) });
    }
    
    default int compareTo(final Key that) {
        final int value = this.value().compareTo(that.value());
        if (value != 0) {
            return KeyImpl.clampCompare(value);
        }
        return KeyImpl.clampCompare(this.namespace().compareTo(that.namespace()));
    }
}
