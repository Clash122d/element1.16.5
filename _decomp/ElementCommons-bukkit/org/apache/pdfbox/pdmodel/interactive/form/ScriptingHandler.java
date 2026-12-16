// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript;

public interface ScriptingHandler
{
    String keyboard(final PDActionJavaScript p0, final String p1);
    
    String format(final PDActionJavaScript p0, final String p1);
    
    boolean validate(final PDActionJavaScript p0, final String p1);
    
    String calculate(final PDActionJavaScript p0, final String p1);
}
