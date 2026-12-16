// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.snakeyaml.parser;

import com.earth2me.essentials.libs.snakeyaml.error.Mark;
import com.earth2me.essentials.libs.snakeyaml.error.MarkedYAMLException;

public class ParserException extends MarkedYAMLException
{
    private static final long serialVersionUID = -2349253802798398038L;
    
    public ParserException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        super(context, contextMark, problem, problemMark, null, null);
    }
}
