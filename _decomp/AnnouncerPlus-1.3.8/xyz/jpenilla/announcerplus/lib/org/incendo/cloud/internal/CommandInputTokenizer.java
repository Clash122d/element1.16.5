// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal;

import java.util.StringTokenizer;
import java.util.LinkedList;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class CommandInputTokenizer
{
    private static final String DELIMITER = " ";
    private static final String EMPTY = "";
    private final StringTokenizerFactory stringTokenizerFactory;
    private final String input;
    
    public CommandInputTokenizer(final String input) {
        this.stringTokenizerFactory = new StringTokenizerFactory();
        this.input = input;
    }
    
    public LinkedList<String> tokenize() {
        final StringTokenizer stringTokenizer = this.stringTokenizerFactory.createStringTokenizer();
        final LinkedList<String> tokens = new LinkedList<String>();
        while (stringTokenizer.hasMoreElements()) {
            tokens.add(stringTokenizer.nextToken());
        }
        if (this.input.endsWith(" ")) {
            tokens.add("");
        }
        return tokens;
    }
    
    private final class StringTokenizerFactory
    {
        private StringTokenizer createStringTokenizer() {
            return new StringTokenizer(CommandInputTokenizer.this.input, " ");
        }
    }
}
