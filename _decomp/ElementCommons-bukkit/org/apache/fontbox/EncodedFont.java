// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox;

import java.io.IOException;
import org.apache.fontbox.encoding.Encoding;

public interface EncodedFont
{
    Encoding getEncoding() throws IOException;
}
