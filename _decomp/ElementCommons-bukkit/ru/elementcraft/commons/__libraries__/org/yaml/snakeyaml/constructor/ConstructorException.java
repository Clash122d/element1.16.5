// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.constructor;

import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.MarkedYAMLException;

public class ConstructorException extends MarkedYAMLException
{
    private static final long serialVersionUID = -8816339931365239910L;
    
    protected ConstructorException(final String context, final Mark contextMark, final String problem, final Mark problemMark, final Throwable cause) {
        super(context, contextMark, problem, problemMark, cause);
    }
    
    protected ConstructorException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        this(context, contextMark, problem, problemMark, (Throwable)null);
    }
}
