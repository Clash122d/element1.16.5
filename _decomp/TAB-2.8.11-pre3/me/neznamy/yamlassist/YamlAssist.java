// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist;

import me.neznamy.yamlassist.types.BadIndentation;
import me.neznamy.yamlassist.types.UnknownEscape;
import me.neznamy.yamlassist.types.TABIndent;
import me.neznamy.yamlassist.types.QuoteWrapRequired;
import me.neznamy.yamlassist.types.MissingSpaceBeforeValue;
import me.neznamy.yamlassist.types.MissingQuote;
import me.neznamy.yamlassist.types.InvalidList;
import me.neznamy.yamlassist.types.DoubleMapping;
import java.util.HashMap;
import java.io.BufferedReader;
import java.util.Iterator;
import java.io.IOException;
import org.yaml.snakeyaml.error.YAMLException;
import java.util.Collection;
import java.io.Reader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import org.yaml.snakeyaml.Yaml;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.util.Map;

public class YamlAssist
{
    private static Map<Class<? extends SyntaxError>, SyntaxError> registeredSyntaxErrors;
    
    public static List<String> getSuggestions(final File file) {
        final List<String> suggestions = new ArrayList<String>();
        try {
            if (file == null) {
                throw new IllegalArgumentException("File cannot be null");
            }
            if (!file.exists()) {
                throw new IllegalStateException("File does not exist");
            }
            final FileInputStream input = new FileInputStream(file);
            try {
                new Yaml().load((Reader)new InputStreamReader(input, Charset.defaultCharset()));
            }
            catch (final YAMLException exception) {
                for (final SyntaxError possibleError : YamlAssist.registeredSyntaxErrors.values()) {
                    suggestions.addAll(possibleError.getSuggestions(exception, readAllLines(file)));
                }
            }
            input.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return suggestions;
    }
    
    public static void registerSyntaxError(final SyntaxError error) {
        YamlAssist.registeredSyntaxErrors.put(error.getClass(), error);
    }
    
    private static List<String> readAllLines(final File file) throws IOException {
        final List<String> list = new ArrayList<String>();
        final BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charset.defaultCharset()));
        String line;
        while ((line = br.readLine()) != null) {
            list.add(line);
        }
        br.close();
        return list;
    }
    
    static {
        YamlAssist.registeredSyntaxErrors = new HashMap<Class<? extends SyntaxError>, SyntaxError>();
        registerSyntaxError(new DoubleMapping());
        registerSyntaxError(new InvalidList());
        registerSyntaxError(new MissingQuote());
        registerSyntaxError(new MissingSpaceBeforeValue());
        registerSyntaxError(new QuoteWrapRequired());
        registerSyntaxError(new TABIndent());
        registerSyntaxError(new UnknownEscape());
        registerSyntaxError(new BadIndentation());
    }
}
