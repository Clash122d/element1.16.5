// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

public class SelectionPolygonEvent implements CUIEvent
{
    protected final int[] vertices;
    
    public SelectionPolygonEvent(final int... vertices) {
        this.vertices = vertices;
    }
    
    @Override
    public String getTypeId() {
        return "poly";
    }
    
    @Override
    public String[] getParameters() {
        final String[] ret = new String[this.vertices.length];
        int i = 0;
        for (final int vertex : this.vertices) {
            ret[i++] = String.valueOf(vertex);
        }
        return ret;
    }
}
