// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.representer;

import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Node;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Tag;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;

public class JsonRepresenter extends Representer
{
    public JsonRepresenter(final DumperOptions options) {
        super(options);
        this.representers.put(byte[].class, new RepresentByteArray());
        this.multiRepresenters.put(Date.class, new RepresentDate());
        if (options.getDefaultScalarStyle() != DumperOptions.ScalarStyle.JSON_SCALAR_STYLE) {
            throw new IllegalStateException("JSON requires ScalarStyle.JSON_SCALAR_STYLE");
        }
        if (options.getNonPrintableStyle() != DumperOptions.NonPrintableStyle.ESCAPE) {
            throw new IllegalStateException("JSON requires NonPrintableStyle.ESCAPE");
        }
    }
    
    protected class RepresentDate extends SafeRepresenter.RepresentDate
    {
        @Override
        public Tag getDefaultTag() {
            return Tag.STR;
        }
    }
    
    protected class RepresentByteArray implements Represent
    {
        @Override
        public Node representData(final Object data) {
            final char[] binary = Base64Coder.encode((byte[])data);
            return JsonRepresenter.this.representScalar(Tag.STR, String.valueOf(binary));
        }
    }
}
