// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist.types;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.yamlassist.SyntaxError;

public class MissingSpaceBeforeValue extends SyntaxError
{
    @Override
    public List<String> getSuggestions(final YAMLException exception, final List<String> fileLines) {
        final List<String> suggestions = new ArrayList<String>();
        for (int lineNumber = 1; lineNumber <= fileLines.size(); ++lineNumber) {
            String line;
            for (line = fileLines.get(lineNumber - 1); line.startsWith(" "); line = line.substring(1, line.length())) {}
            if (!line.startsWith("#")) {
                if (!line.isEmpty()) {
                    if (line.startsWith("-") && !line.startsWith("- ")) {
                        suggestions.add("Add a space after the \"-\" at line " + lineNumber + ".");
                    }
                    else if (!line.startsWith("- ") && line.contains(":") && !line.contains(": ") && !line.endsWith(":")) {
                        suggestions.add("Add a space after the \":\" at line " + lineNumber + ".");
                    }
                    else if (!line.contains(":") && !line.contains("-")) {
                        suggestions.add("Remove line " + lineNumber + " or add ':' at the end");
                    }
                }
            }
        }
        return suggestions;
    }
}
