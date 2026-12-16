// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate;

import java.io.IOException;
import java.util.Iterator;
import java.io.Writer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;

public class AggregateTranslator extends CharSequenceTranslator
{
    private final List<CharSequenceTranslator> translators;
    
    public AggregateTranslator(final CharSequenceTranslator... translators) {
        this.translators = new ArrayList<CharSequenceTranslator>();
        if (translators != null) {
            final Stream<CharSequenceTranslator> filter = Stream.of(translators).filter(Objects::nonNull);
            final List<CharSequenceTranslator> translators2 = this.translators;
            Objects.requireNonNull(translators2);
            filter.forEach(translators2::add);
        }
    }
    
    @Override
    public int translate(final CharSequence input, final int index, final Writer writer) throws IOException {
        for (final CharSequenceTranslator translator : this.translators) {
            final int consumed = translator.translate(input, index, writer);
            if (consumed != 0) {
                return consumed;
            }
        }
        return 0;
    }
}
