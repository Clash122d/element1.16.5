// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.parser;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.Mark;
import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.MarkedYAMLException;

public class ParserException extends MarkedYAMLException
{
    private static final long serialVersionUID = -2349253802798398038L;
    
    public ParserException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        super(context, contextMark, problem, problemMark, null, null);
    }
}
