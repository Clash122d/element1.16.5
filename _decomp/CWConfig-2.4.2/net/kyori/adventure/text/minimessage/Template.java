// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.adventure.text.Component;
import net.kyori.examination.Examinable;

public interface Template extends Examinable
{
    default Template of(final String key, final String value) {
        return new StringTemplate(key, value);
    }
    
    default Template of(final String key, final Component value) {
        return new ComponentTemplate(key, value);
    }
    
    public static class StringTemplate implements Template
    {
        private final String key;
        private final String value;
        
        StringTemplate(final String key, final String value) {
            this.key = key;
            this.value = value;
        }
        
        public String key() {
            return this.key;
        }
        
        public String value() {
            return this.value;
        }
        
        @Override
        public final String toString() {
            return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("key", this.key), ExaminableProperty.of("value", this.value) });
        }
    }
    
    public static class ComponentTemplate implements Template
    {
        private final String key;
        private final Component value;
        
        public ComponentTemplate(final String key, final Component value) {
            this.key = key;
            this.value = value;
        }
        
        public String key() {
            return this.key;
        }
        
        public Component value() {
            return this.value;
        }
        
        @Override
        public final String toString() {
            return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("key", this.key), ExaminableProperty.of("value", this.value) });
        }
    }
}
