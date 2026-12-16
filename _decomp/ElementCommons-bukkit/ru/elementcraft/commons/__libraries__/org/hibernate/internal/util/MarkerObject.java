// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.io.Serializable;

public class MarkerObject implements Serializable
{
    private String name;
    
    public MarkerObject(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}
