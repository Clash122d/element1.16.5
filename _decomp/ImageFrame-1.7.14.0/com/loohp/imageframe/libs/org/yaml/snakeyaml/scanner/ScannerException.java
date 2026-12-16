// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.yaml.snakeyaml.scanner;

import com.loohp.imageframe.libs.org.yaml.snakeyaml.error.Mark;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.error.MarkedYAMLException;

public class ScannerException extends MarkedYAMLException
{
    private static final long serialVersionUID = 4782293188600445954L;
    
    public ScannerException(final String context, final Mark contextMark, final String problem, final Mark problemMark, final String note) {
        super(context, contextMark, problem, problemMark, note);
    }
    
    public ScannerException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        this(context, contextMark, problem, problemMark, (String)null);
    }
}
