// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import java.util.List;

public class Replacer
{
    private final String[] chunks;
    private final String quote;
    private final String delimiter;
    private final List<Replacement> replacements;
    
    public Replacer(final String format, final String quote, final String delimiter) {
        this.replacements = new ArrayList<Replacement>();
        this.delimiter = delimiter;
        this.chunks = StringHelper.splitFull(quote, format);
        this.quote = quote;
    }
    
    public Replacer replace(final String placeholder, final String replacement) {
        for (final Replacement old : this.replacements) {
            if (old.placeholder.equals(placeholder)) {
                old.replacement = replacement;
                return this;
            }
        }
        this.replacements.add(new Replacement(placeholder, replacement));
        return this;
    }
    
    public String result() {
        int i = 0;
        for (i = 0; i < this.chunks.length; i += 2) {
            final StringBuilder chunk = new StringBuilder(this.chunks[i]);
            for (int position = 0; position < chunk.length(); ++position) {
                for (final Replacement replacement : this.replacements) {
                    final int result = replacement.apply(chunk, position);
                    if (result >= 0) {
                        position += result - 1;
                        break;
                    }
                }
            }
            this.chunks[i] = chunk.toString();
        }
        for (i = 1; i < this.chunks.length; i += 2) {
            if (this.chunks[i].isEmpty()) {
                if (this.delimiter.equals(this.quote)) {
                    this.chunks[i] = this.quote + this.quote;
                }
                if (this.delimiter.equals(this.quote + this.quote)) {
                    this.chunks[i] = this.quote + this.quote + this.quote + this.quote;
                }
                else {
                    this.chunks[i] = this.quote;
                }
            }
            else if (!this.delimiter.isEmpty() && !this.delimiter.equals(this.quote)) {
                this.chunks[i] = this.chunks[i].replace((CharSequence)this.delimiter, "\\" + this.delimiter);
            }
        }
        return String.join(this.delimiter, (CharSequence[])this.chunks);
    }
    
    static class Replacement
    {
        String placeholder;
        String replacement;
        
        Replacement(final String placeholder, final String replacement) {
            this.placeholder = placeholder;
            this.replacement = replacement;
        }
        
        int apply(final StringBuilder string, final int position) {
            if (position + this.placeholder.length() > string.length()) {
                return -1;
            }
            for (int index = 0; index < this.placeholder.length(); ++index) {
                if (string.charAt() != this.placeholder.charAt(index)) {
                    return -1;
                }
            }
            string.replace(position, position + this.placeholder.length(), this.replacement);
            return this.replacement.length();
        }
    }
}
