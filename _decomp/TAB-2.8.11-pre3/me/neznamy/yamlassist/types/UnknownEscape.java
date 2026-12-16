// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist.types;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.yamlassist.SyntaxError;

public class UnknownEscape extends SyntaxError
{
    private char[] validEscapedCharacters;
    
    public UnknownEscape() {
        this.validEscapedCharacters = new char[] { '\\', 'b', 'f', 'n', 'r', 't', 'u' };
    }
    
    @Override
    public List<String> getSuggestions(final YAMLException exception, final List<String> fileLines) {
        final List<String> suggestions = new ArrayList<String>();
        for (int i = 1; i <= fileLines.size(); ++i) {
            final String line = fileLines.get(i - 1);
            for (int j = 0; j < line.length(); ++j) {
                if (line.charAt(j) == '\\' && !this.isValidEscapedCharacter(line.charAt(j + 1))) {
                    suggestions.add("Remove the \\ from line " + i + " or add another one after it to make the character display properly.");
                    ++j;
                }
            }
        }
        return suggestions;
    }
    
    private boolean isValidEscapedCharacter(final char c) {
        for (final char valid : this.validEscapedCharacters) {
            if (c == valid) {
                return true;
            }
        }
        return false;
    }
}
