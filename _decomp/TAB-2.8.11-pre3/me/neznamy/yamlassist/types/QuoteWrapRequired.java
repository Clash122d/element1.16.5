// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist.types;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.yamlassist.SyntaxError;

public class QuoteWrapRequired extends SyntaxError
{
    private char[] invalidStartCharacters;
    
    public QuoteWrapRequired() {
        this.invalidStartCharacters = new char[] { '\0', '%', '-', '.', '[', '{', ']', '}', ',', '?', ':', '*', '&', '!', '|', '>' };
    }
    
    @Override
    public List<String> getSuggestions(final YAMLException exception, final List<String> fileLines) {
        final List<String> suggestions = new ArrayList<String>();
        for (int lineNumber = 1; lineNumber <= fileLines.size(); ++lineNumber) {
            String line;
            for (line = fileLines.get(lineNumber - 1); line.startsWith(" "); line = line.substring(1, line.length())) {}
            if (!line.startsWith("#")) {
                if (!line.isEmpty()) {
                    final String value = this.getValue(line);
                    for (final char invalid : this.invalidStartCharacters) {
                        if (value.startsWith(invalid + "")) {
                            suggestions.add("Wrap value in line " + lineNumber + " into quotes.");
                        }
                    }
                }
            }
        }
        return suggestions;
    }
    
    private String getValue(final String line) {
        if (line.startsWith("- ")) {
            return line.substring(line.split("- ")[0].length() + 2);
        }
        if (line.contains(": ")) {
            return line.substring(line.split(": ")[0].length() + 2);
        }
        return line;
    }
}
