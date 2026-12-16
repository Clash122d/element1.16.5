// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.composer;

import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.MarkedYAMLException;

public class ComposerException extends MarkedYAMLException
{
    private static final long serialVersionUID = 2146314636913113935L;
    
    protected ComposerException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        super(context, contextMark, problem, problemMark);
    }
    
    protected ComposerException(final String problem, final Mark problemMark) {
        this(null, null, problem, problemMark);
    }
}
