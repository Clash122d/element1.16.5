// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.com.alibaba.fastjson2.JSONWriter$Feature;
import java.util.Iterator;
import java.util.Map;
import lonelibs.com.alibaba.fastjson2.JSON;
import org.apache.commons.io.FileUtils;
import java.nio.charset.StandardCharsets;
import java.io.File;
import lonelibs.com.alibaba.fastjson2.JSONObject;

public class fI
{
    JSONObject xz;
    
    public fI(final String s) {
        this.xz = new JSONObject();
        for (File file : G.C("minecraft/lang/" + s + ".json")) {
            try {
                this.xz.putAll((Map)JSON.parseObject(FileUtils.readFileToString(file, StandardCharsets.UTF_8.toString())));
            }
            catch (final Throwable t) {
                ru.a("Error opening minecraft lang file. Please make sure it's valid. File: " + file.getAbsolutePath(), t);
            }
        }
    }
    
    public void p(final String s, final String s2) {
        this.xz.put((Object)s, (Object)s2);
    }
    
    public String ih() {
        if (R.cT) {
            return JSON.toJSONString((Object)this.xz, new JSONWriter$Feature[] { JSONWriter$Feature.MapSortField, JSONWriter$Feature.PrettyFormat });
        }
        return JSON.toJSONString((Object)this.xz);
    }
}
