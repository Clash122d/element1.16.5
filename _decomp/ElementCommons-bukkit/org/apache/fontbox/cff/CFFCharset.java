// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.HashMap;
import java.util.Map;

public abstract class CFFCharset
{
    private final boolean isCIDFont;
    private final Map<Integer, Integer> sidOrCidToGid;
    private final Map<Integer, Integer> gidToSid;
    private final Map<String, Integer> nameToSid;
    private final Map<Integer, Integer> gidToCid;
    private final Map<Integer, String> gidToName;
    
    CFFCharset(final boolean isCIDFont) {
        this.sidOrCidToGid = new HashMap<Integer, Integer>(250);
        this.gidToSid = new HashMap<Integer, Integer>(250);
        this.nameToSid = new HashMap<String, Integer>(250);
        this.gidToCid = new HashMap<Integer, Integer>();
        this.gidToName = new HashMap<Integer, String>(250);
        this.isCIDFont = isCIDFont;
    }
    
    public boolean isCIDFont() {
        return this.isCIDFont;
    }
    
    public void addSID(final int gid, final int sid, final String name) {
        if (this.isCIDFont) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        this.sidOrCidToGid.put(sid, gid);
        this.gidToSid.put(gid, sid);
        this.nameToSid.put(name, sid);
        this.gidToName.put(gid, name);
    }
    
    public void addCID(final int gid, final int cid) {
        if (!this.isCIDFont) {
            throw new IllegalStateException("Not a CIDFont");
        }
        this.sidOrCidToGid.put(cid, gid);
        this.gidToCid.put(gid, cid);
    }
    
    int getSIDForGID(final int sid) {
        if (this.isCIDFont) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        final Integer gid = this.gidToSid.get(sid);
        if (gid == null) {
            return 0;
        }
        return gid;
    }
    
    int getGIDForSID(final int sid) {
        if (this.isCIDFont) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        final Integer gid = this.sidOrCidToGid.get(sid);
        if (gid == null) {
            return 0;
        }
        return gid;
    }
    
    public int getGIDForCID(final int cid) {
        if (!this.isCIDFont) {
            throw new IllegalStateException("Not a CIDFont");
        }
        final Integer gid = this.sidOrCidToGid.get(cid);
        if (gid == null) {
            return 0;
        }
        return gid;
    }
    
    int getSID(final String name) {
        if (this.isCIDFont) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        final Integer sid = this.nameToSid.get(name);
        if (sid == null) {
            return 0;
        }
        return sid;
    }
    
    public String getNameForGID(final int gid) {
        if (this.isCIDFont) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        return this.gidToName.get(gid);
    }
    
    public int getCIDForGID(final int gid) {
        if (!this.isCIDFont) {
            throw new IllegalStateException("Not a CIDFont");
        }
        final Integer cid = this.gidToCid.get(gid);
        if (cid != null) {
            return cid;
        }
        return 0;
    }
}
