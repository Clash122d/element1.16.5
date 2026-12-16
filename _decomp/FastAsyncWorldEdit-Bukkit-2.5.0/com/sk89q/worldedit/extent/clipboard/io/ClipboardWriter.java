// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.sk89q.jnbt.FloatTag;
import com.sk89q.worldedit.util.Location;
import java.util.List;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.DoubleTag;
import java.util.ArrayList;
import com.sk89q.jnbt.Tag;
import com.sk89q.worldedit.math.Vector3;
import java.io.IOException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.Closeable;

public interface ClipboardWriter extends Closeable
{
    void write(final Clipboard clipboard) throws IOException;
    
    default Tag writeVector(final Vector3 vector) {
        final List<DoubleTag> list = new ArrayList<DoubleTag>();
        list.add(new DoubleTag(vector.getX()));
        list.add(new DoubleTag(vector.getY()));
        list.add(new DoubleTag(vector.getZ()));
        return new ListTag(DoubleTag.class, list);
    }
    
    default Tag writeRotation(final Location location) {
        final List<FloatTag> list = new ArrayList<FloatTag>();
        list.add(new FloatTag(location.getYaw()));
        list.add(new FloatTag(location.getPitch()));
        return new ListTag(FloatTag.class, list);
    }
}
