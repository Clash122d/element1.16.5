// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist.types;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.yamlassist.SyntaxError;

public class MissingQuote extends SyntaxError
{
    @Override
    public List<String> getSuggestions(final YAMLException exception, final List<String> fileLines) {
        final List<String> suggestions = new ArrayList<String>();
        for (int line = 1; line <= fileLines.size(); ++line) {
            String text = fileLines.get(line - 1);
            if (!text.startsWith("#")) {
                if (text.replace(" ", "").length() != 0) {
                    text = this.removeIndent(text);
                    String suggestion = null;
                    if (text.startsWith("- ")) {
                        text = text.substring(text.split("- ")[0].length() + 2);
                        suggestion = this.checkElement(text, line);
                    }
                    else if (text.contains(": ")) {
                        text = text.substring(text.split(": ")[0].length() + 2);
                        suggestion = this.checkElement(text, line);
                    }
                    if (suggestion != null) {
                        suggestions.add(suggestion);
                    }
                }
            }
        }
        return suggestions;
    }
    
    private String checkElement(final String value, final int lineNumber) {
        String result = null;
        if ((result = this.checkElement(value, lineNumber, "'")) != null) {
            return result;
        }
        if ((result = this.checkElement(value, lineNumber, "\"")) != null) {
            return result;
        }
        return null;
    }
    
    private String checkElement(final String value, final int lineNumber, final String c) {
        if (value.equals(c)) {
            return "Add " + c + " at the end of line " + lineNumber;
        }
        if (value.startsWith(c) && !value.endsWith(c)) {
            return "Add " + c + " at the end of line " + lineNumber;
        }
        if (value.endsWith(c) && !value.startsWith(c)) {
            return "Add " + c + " at the beginning of value at line " + lineNumber;
        }
        if (value.endsWith(c + c) && !value.equals(c + c)) {
            return "Remove one " + c + " from the end of line " + lineNumber;
        }
        return null;
    }
    
    private String removeIndent(final String text) {
        String result;
        for (result = text; result.startsWith(" "); result = result.substring(1)) {}
        while (result.endsWith(" ")) {
            result = result.substring(0, result.length() - 1);
        }
        return result;
    }
}
