// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist.types;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.yamlassist.SyntaxError;

public class BadIndentation extends SyntaxError
{
    @Override
    public List<String> getSuggestions(final YAMLException exception, final List<String> fileLines) {
        return this.checkForIndent(fileLines);
    }
    
    private List<String> checkForIndent(final List<String> lines) {
        final List<String> suggestions = new ArrayList<String>();
        for (int lineNumber = 0; lineNumber < lines.size(); ++lineNumber) {
            String line = lines.get(lineNumber);
            line = line.split("#")[0];
            if (!line.isEmpty()) {
                if (!this.isComment(line)) {
                    final int currentLineIndent = this.getIndentCount(line);
                    String prevLine = (lineNumber == 0) ? "" : lines.get(lineNumber - 1);
                    int remove = 1;
                    while (this.isComment(prevLine)) {
                        final int id = lineNumber - remove++;
                        if (id == -1) {
                            prevLine = "";
                            break;
                        }
                        prevLine = lines.get(id);
                    }
                    prevLine = prevLine.split("#")[0];
                    final int prevLineIndent = this.getIndentCount(prevLine);
                    if (prevLine.replace(" ", "").endsWith(":")) {
                        if (currentLineIndent - prevLineIndent > 2) {
                            suggestions.add("Remove " + (currentLineIndent - prevLineIndent - 2) + " space(s) from line " + (lineNumber + 1));
                            ++lineNumber;
                            continue;
                        }
                        if (currentLineIndent - prevLineIndent == 1) {
                            suggestions.add("Add 1 space to line " + (lineNumber + 1));
                            ++lineNumber;
                            continue;
                        }
                        if (prevLineIndent - currentLineIndent == 1) {
                            if (line.replace(" ", "").startsWith("-")) {
                                suggestions.add("Add 1 or 3 spaces to line " + (lineNumber + 1));
                                ++lineNumber;
                                continue;
                            }
                            suggestions.add("Remove 1 space from line " + (lineNumber + 1));
                            ++lineNumber;
                            continue;
                        }
                    }
                    else if (currentLineIndent > prevLineIndent) {
                        suggestions.add("Remove " + (currentLineIndent - prevLineIndent) + " space(s) from line " + (lineNumber + 1));
                        ++lineNumber;
                        continue;
                    }
                    if (currentLineIndent % 2 == 1) {
                        suggestions.add("Add or remove one space at line " + (lineNumber + 1));
                        ++lineNumber;
                    }
                }
            }
        }
        return suggestions;
    }
    
    private int getIndentCount(final String line) {
        if (this.isComment(line)) {
            return 0;
        }
        int i;
        for (i = 0; line.charAt(i) == ' '; ++i) {}
        while (line.charAt(i) == '\t') {
            i += 4;
        }
        return i;
    }
    
    private boolean isComment(final String line) {
        return line.split("#")[0].replace(" ", "").length() == 0;
    }
}
