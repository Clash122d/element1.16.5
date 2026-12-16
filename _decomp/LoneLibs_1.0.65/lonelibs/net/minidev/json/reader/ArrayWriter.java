// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.minidev.json.reader;

import java.io.IOException;
import lonelibs.net.minidev.json.JSONValue;
import lonelibs.net.minidev.json.JSONStyle;

public class ArrayWriter implements JsonWriterI<Object>
{
    @Override
    public <E> void writeJSONString(final E value, final Appendable out, final JSONStyle compression) throws IOException {
        compression.arrayStart(out);
        boolean needSep = false;
        for (final Object o : (Object[])(Object)value) {
            if (needSep) {
                compression.objectNext(out);
            }
            else {
                needSep = true;
            }
            JSONValue.writeJSONString(o, out, compression);
        }
        compression.arrayStop(out);
    }
}
