// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag;

import com.saicone.rtag.util.EasyLookup;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagList;
import java.util.List;
import com.saicone.rtag.tag.TagCompound;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

public class RtagMirror
{
    protected static final Class<?> TAG_BASE;
    protected static final Class<?> TAG_COMPOUND;
    protected static final Class<?> TAG_LIST;
    public static final RtagMirror INSTANCE;
    
    public RtagMirror() {
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public RtagMirror(final Rtag ignored) {
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public Rtag getRtag() {
        if (this instanceof Rtag) {
            return (Rtag)this;
        }
        return null;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public void setRtag(final Rtag rtag) {
    }
    
    public Object newTag(final Object object) {
        if (RtagMirror.TAG_BASE.isInstance(object)) {
            return object;
        }
        if (object instanceof Map) {
            return TagCompound.newTag(this, (Map<String, Object>)object);
        }
        if (object instanceof List) {
            return TagList.newTag(this, (List<Object>)object);
        }
        return TagBase.newTag(this, object);
    }
    
    public Object clone(final Object tag) {
        if (!RtagMirror.TAG_BASE.isInstance(tag)) {
            return (tag == null) ? null : this.newTag(tag);
        }
        if (RtagMirror.TAG_COMPOUND.isInstance(tag)) {
            return TagCompound.clone(tag);
        }
        if (RtagMirror.TAG_LIST.isInstance(tag)) {
            return TagList.clone(tag);
        }
        return TagBase.clone(tag);
    }
    
    public Object getTagValue(final Object tag) {
        if (RtagMirror.TAG_COMPOUND.isInstance(tag)) {
            return TagCompound.getValue(this, tag);
        }
        if (RtagMirror.TAG_LIST.isInstance(tag)) {
            return TagList.getValue(this, tag);
        }
        return TagBase.getValue(this, tag);
    }
    
    static {
        TAG_BASE = EasyLookup.classById("NBTBase");
        TAG_COMPOUND = EasyLookup.classById("NBTTagCompound");
        TAG_LIST = EasyLookup.classById("NBTTagList");
        INSTANCE = new RtagMirror();
    }
}
