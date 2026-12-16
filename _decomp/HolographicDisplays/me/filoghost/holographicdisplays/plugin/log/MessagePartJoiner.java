// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.log;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import java.util.Iterator;
import java.util.List;

class MessagePartJoiner
{
    private final StringBuilder output;
    private String previousMessagePart;
    private boolean appendedFirstSentenceSeparator;
    
    MessagePartJoiner(final List<String> messageParts) {
        this.output = new StringBuilder();
        for (final String messagePart : messageParts) {
            this.append(messagePart);
        }
    }
    
    private void append(final String messagePart) {
        this.appendSeparator();
        this.appendMessagePart(messagePart);
        this.previousMessagePart = messagePart;
    }
    
    private void appendMessagePart(final String messagePart) {
        if (this.previousMessagePart == null || Strings.hasSentenceEnding(this.previousMessagePart)) {
            this.output.append(Strings.capitalizeFirst(messagePart));
        }
        else {
            this.output.append(messagePart);
        }
    }
    
    private void appendSeparator() {
        if (this.previousMessagePart == null) {
            return;
        }
        if (Strings.hasSentenceEnding(this.previousMessagePart)) {
            this.output.append(" ");
            this.appendedFirstSentenceSeparator = false;
        }
        else if (!this.appendedFirstSentenceSeparator) {
            this.output.append(": ");
            this.appendedFirstSentenceSeparator = true;
        }
        else {
            this.output.append(", ");
        }
    }
    
    StringBuilder getOutput() {
        return this.output;
    }
}
