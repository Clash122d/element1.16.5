// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist.types;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.yamlassist.SyntaxError;

public class TABIndent extends SyntaxError
{
    @Override
    public List<String> getSuggestions(final YAMLException exception, final List<String> fileLines) {
        final List<String> suggestions = new ArrayList<String>();
        for (int i = 1; i <= fileLines.size(); ++i) {
            if (fileLines.get(i - 1).contains("\t")) {
                suggestions.add("Replace \\t (TAB) with 4 spaces on line " + i + ".");
            }
        }
        return suggestions;
    }
}
