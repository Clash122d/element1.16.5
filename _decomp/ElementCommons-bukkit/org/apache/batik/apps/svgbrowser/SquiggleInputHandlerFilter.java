// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.io.File;
import javax.swing.filechooser.FileFilter;

public class SquiggleInputHandlerFilter extends FileFilter
{
    protected SquiggleInputHandler handler;
    
    public SquiggleInputHandlerFilter(final SquiggleInputHandler handler) {
        this.handler = handler;
    }
    
    @Override
    public boolean accept(final File f) {
        return f.isDirectory() || this.handler.accept(f);
    }
    
    @Override
    public String getDescription() {
        final StringBuffer sb = new StringBuffer();
        final String[] extensions = this.handler.getHandledExtensions();
        final int n = (extensions != null) ? extensions.length : 0;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(extensions[i]);
        }
        if (n > 0) {
            sb.append(' ');
        }
        sb.append(this.handler.getDescription());
        return sb.toString();
    }
}
