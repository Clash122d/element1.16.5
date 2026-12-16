// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.composer;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.Mark;
import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.MarkedYAMLException;

public class ComposerException extends MarkedYAMLException
{
    private static final long serialVersionUID = 2146314636913113935L;
    
    protected ComposerException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        super(context, contextMark, problem, problemMark);
    }
}
