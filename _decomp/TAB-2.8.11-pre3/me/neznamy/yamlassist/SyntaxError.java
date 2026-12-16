// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.yamlassist;

import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;

public abstract class SyntaxError
{
    public abstract List<String> getSuggestions(final YAMLException p0, final List<String> p1);
}
