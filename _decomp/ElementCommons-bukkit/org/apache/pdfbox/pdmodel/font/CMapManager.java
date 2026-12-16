// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.Collections;
import java.util.HashMap;
import java.io.InputStream;
import java.io.IOException;
import org.apache.fontbox.cmap.CMapParser;
import org.apache.fontbox.cmap.CMap;
import java.util.Map;

final class CMapManager
{
    static Map<String, CMap> cMapCache;
    
    private CMapManager() {
    }
    
    public static CMap getPredefinedCMap(final String cMapName) throws IOException {
        final CMap cmap = CMapManager.cMapCache.get(cMapName);
        if (cmap != null) {
            return cmap;
        }
        final CMapParser parser = new CMapParser();
        final CMap targetCmap = parser.parsePredefined(cMapName);
        CMapManager.cMapCache.put(targetCmap.getName(), targetCmap);
        return targetCmap;
    }
    
    public static CMap parseCMap(final InputStream cMapStream) throws IOException {
        CMap targetCmap = null;
        if (cMapStream != null) {
            final CMapParser parser = new CMapParser();
            targetCmap = parser.parse(cMapStream);
        }
        return targetCmap;
    }
    
    static {
        CMapManager.cMapCache = Collections.synchronizedMap(new HashMap<String, CMap>());
    }
}
