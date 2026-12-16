// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;

public final class ArgumentList extends ArrayList<TypeArgumentMarker> implements TypeArgumentListMarker
{
    public ArgumentList(final int initialSize) {
        super(initialSize);
    }
    
    public /* bridge */ int getSize() {
        return super.size();
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    public /* bridge */ boolean contains(final TypeArgumentMarker p0) {
        return super.contains(p0);
    }
    
    @Override
    public final /* bridge */ boolean contains(final Object element) {
        return element instanceof TypeArgumentMarker && this.contains((TypeArgumentMarker)element);
    }
    
    public /* bridge */ int indexOf(final TypeArgumentMarker p0) {
        return super.indexOf(p0);
    }
    
    @Override
    public final /* bridge */ int indexOf(final Object element) {
        if (!(element instanceof TypeArgumentMarker)) {
            return -1;
        }
        return this.indexOf((TypeArgumentMarker)element);
    }
    
    public /* bridge */ int lastIndexOf(final TypeArgumentMarker p0) {
        return super.lastIndexOf(p0);
    }
    
    @Override
    public final /* bridge */ int lastIndexOf(final Object element) {
        if (!(element instanceof TypeArgumentMarker)) {
            return -1;
        }
        return this.lastIndexOf((TypeArgumentMarker)element);
    }
    
    public /* bridge */ boolean remove(final TypeArgumentMarker p0) {
        return super.remove(p0);
    }
    
    @Override
    public final /* bridge */ boolean remove(final Object element) {
        return element instanceof TypeArgumentMarker && this.remove((TypeArgumentMarker)element);
    }
}
