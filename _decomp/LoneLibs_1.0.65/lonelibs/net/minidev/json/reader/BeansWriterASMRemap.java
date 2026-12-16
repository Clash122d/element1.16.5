// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.minidev.json.reader;

import lonelibs.net.minidev.asm.Accessor;
import java.io.IOException;
import lonelibs.net.minidev.json.JSONObject;
import lonelibs.net.minidev.asm.FieldFilter;
import lonelibs.net.minidev.asm.BeansAccess;
import lonelibs.net.minidev.json.JSONUtil;
import lonelibs.net.minidev.json.JSONStyle;
import java.util.HashMap;
import java.util.Map;

public class BeansWriterASMRemap implements JsonWriterI<Object>
{
    private Map<String, String> rename;
    
    public BeansWriterASMRemap() {
        this.rename = new HashMap<String, String>();
    }
    
    public void renameField(final String source, final String dest) {
        this.rename.put(source, dest);
    }
    
    private String rename(final String key) {
        final String k2 = this.rename.get(key);
        if (k2 != null) {
            return k2;
        }
        return key;
    }
    
    @Override
    public <E> void writeJSONString(final E value, final Appendable out, final JSONStyle compression) throws IOException {
        try {
            final Class<?> cls = value.getClass();
            boolean needSep = false;
            final BeansAccess fields = BeansAccess.get(cls, JSONUtil.JSON_SMART_FIELD_FILTER);
            out.append('{');
            for (final Accessor field : fields.getAccessors()) {
                final Object v = fields.get(value, field.getIndex());
                if (v != null || !compression.ignoreNull()) {
                    if (needSep) {
                        out.append(',');
                    }
                    else {
                        needSep = true;
                    }
                    String key = field.getName();
                    key = this.rename(key);
                    JSONObject.writeJSONKV(key, v, out, compression);
                }
            }
            out.append('}');
        }
        catch (final IOException e) {
            throw e;
        }
    }
}
