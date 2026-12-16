// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.HashMap;
import java.util.Objects;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.Map;

public class ImageMapAccessPermissionType
{
    public static final ImageMapAccessPermissionType GET;
    public static final ImageMapAccessPermissionType ADJUST_PLAYBACK;
    public static final ImageMapAccessPermissionType MARKER;
    public static final ImageMapAccessPermissionType EDIT;
    public static final ImageMapAccessPermissionType EDIT_CLONE;
    public static final ImageMapAccessPermissionType ALL;
    public static final ImageMapAccessPermissionType BASE;
    private static final Map<String, ImageMapAccessPermissionType> TYPES;
    private final String name;
    private final Set<ImageMapAccessPermissionType> inheritance;
    
    public static void register(final ImageMapAccessPermissionType type) {
        ImageMapAccessPermissionType.TYPES.put(type.name(), type);
    }
    
    public static ImageMapAccessPermissionType valueOf(final String name) {
        final ImageMapAccessPermissionType type = ImageMapAccessPermissionType.TYPES.get(name);
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException(name + " is not a registered ImageMapAccessPermissionType");
    }
    
    public static Map<String, ImageMapAccessPermissionType> values() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends ImageMapAccessPermissionType>)ImageMapAccessPermissionType.TYPES);
    }
    
    public ImageMapAccessPermissionType(final String name, final ImageMapAccessPermissionType... inheritance) {
        if (name == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        this.name = name;
        this.inheritance = Collections.unmodifiableSet((Set<? extends ImageMapAccessPermissionType>)new HashSet<ImageMapAccessPermissionType>(Arrays.asList(inheritance)));
    }
    
    public String name() {
        return this.name;
    }
    
    public boolean containsPermission(final ImageMapAccessPermissionType type) {
        if (this.equals(type)) {
            return true;
        }
        for (final ImageMapAccessPermissionType inheritedType : this.inheritance) {
            if (!inheritedType.equals(this) && inheritedType.containsPermission(type)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImageMapAccessPermissionType type = (ImageMapAccessPermissionType)o;
        return this.name.equals(type.name) && this.inheritance.equals(type.inheritance);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.inheritance);
    }
    
    static {
        GET = new ImageMapAccessPermissionType("GET", new ImageMapAccessPermissionType[0]);
        ADJUST_PLAYBACK = new ImageMapAccessPermissionType("ADJUST_PLAYBACK", new ImageMapAccessPermissionType[] { ImageMapAccessPermissionType.GET });
        MARKER = new ImageMapAccessPermissionType("MARKER", new ImageMapAccessPermissionType[] { ImageMapAccessPermissionType.GET });
        EDIT = new ImageMapAccessPermissionType("EDIT", new ImageMapAccessPermissionType[] { ImageMapAccessPermissionType.MARKER });
        EDIT_CLONE = new ImageMapAccessPermissionType("EDIT_CLONE", new ImageMapAccessPermissionType[] { ImageMapAccessPermissionType.EDIT });
        ALL = new ImageMapAccessPermissionType("ALL", new ImageMapAccessPermissionType[] { ImageMapAccessPermissionType.EDIT_CLONE });
        BASE = new ImageMapAccessPermissionType(new ImageMapAccessPermissionType[0]) {
            @Override
            public boolean containsPermission(final ImageMapAccessPermissionType type) {
                return ImageMapAccessPermissionType.TYPES.containsKey(type.name());
            }
        };
        TYPES = new HashMap<String, ImageMapAccessPermissionType>();
        register(ImageMapAccessPermissionType.GET);
        register(ImageMapAccessPermissionType.ADJUST_PLAYBACK);
        register(ImageMapAccessPermissionType.MARKER);
        register(ImageMapAccessPermissionType.EDIT);
        register(ImageMapAccessPermissionType.EDIT_CLONE);
        register(ImageMapAccessPermissionType.ALL);
    }
}
