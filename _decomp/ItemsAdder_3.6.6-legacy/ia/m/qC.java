// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.com.alibaba.fastjson2.JSON;
import lonelibs.com.alibaba.fastjson2.JSONWriter$Feature;
import lonelibs.com.alibaba.fastjson2.JSONObject;
import lonelibs.com.alibaba.fastjson2.JSONArray;
import java.util.function.Consumer;
import java.io.InputStream;
import java.io.Reader;
import lonelibs.com.alibaba.fastjson2.JSONReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import dev.lone.itemsadder.Main;

public class qC
{
    protected String RU;
    protected Object RX;
    private Exception RY;
    
    public qC(final String ru) {
        this.RY = null;
        final InputStream resource = Main.iU().getResource(ru);
        if (resource == null) {
            this.RY = new IOException("OriginalAsset: No vanilla model file: '" + ru);
            return;
        }
        try {
            this.RU = ru;
            final JSONReader of = JSONReader.of((Reader)new InputStreamReader(resource, StandardCharsets.UTF_8));
            this.RX = of.readAny();
            of.close();
        }
        catch (final Exception ry) {
            this.RY = ry;
        }
    }
    
    public static void a(final String s, final Consumer<qC> consumer, final Consumer<qC> consumer2) {
        final qC qc = new qC(s);
        if (qc.op()) {
            consumer2.accept(qc);
        }
        else {
            consumer.accept(qc);
        }
    }
    
    public String oo() {
        return this.RU;
    }
    
    public boolean op() {
        return this.RY != null;
    }
    
    public Exception oq() {
        return this.RY;
    }
    
    public JSONArray or() {
        return (JSONArray)this.RX;
    }
    
    public JSONObject os() {
        return (JSONObject)this.RX;
    }
    
    public JSONObject cu(final String s) {
        return this.os().getJSONObject(s);
    }
    
    public JSONArray cv(final String s) {
        return this.os().getJSONArray(s);
    }
    
    public JSONObject ot() {
        return (JSONObject)JSON.copy(this.RX, new JSONWriter$Feature[0]);
    }
}
