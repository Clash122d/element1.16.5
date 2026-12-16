// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.ErrorReporter;

public interface IdeErrorReporter extends ErrorReporter
{
    void warning(final String p0, final String p1, final int p2, final int p3);
    
    void error(final String p0, final String p1, final int p2, final int p3);
}
