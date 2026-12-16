// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.provider;

import java.util.Locale;
import java.util.Optional;
import com.viaversion.viaversion.util.Key;
import java.util.HashMap;
import java.util.Map;
import com.viaversion.viaversion.api.platform.providers.Provider;

public class PaintingProvider implements Provider
{
    private final Map<String, Integer> paintings;
    
    public PaintingProvider() {
        this.paintings = new HashMap<String, Integer>();
        this.add("kebab");
        this.add("aztec");
        this.add("alban");
        this.add("aztec2");
        this.add("bomb");
        this.add("plant");
        this.add("wasteland");
        this.add("pool");
        this.add("courbet");
        this.add("sea");
        this.add("sunset");
        this.add("creebet");
        this.add("wanderer");
        this.add("graham");
        this.add("match");
        this.add("bust");
        this.add("stage");
        this.add("void");
        this.add("skullandroses");
        this.add("wither");
        this.add("fighters");
        this.add("pointer");
        this.add("pigscene");
        this.add("burningskull");
        this.add("skeleton");
        this.add("donkeykong");
    }
    
    private void add(final String motive) {
        this.paintings.put(Key.namespaced(motive), this.paintings.size());
    }
    
    public Optional<Integer> getIntByIdentifier(final String motive) {
        return Optional.ofNullable(this.paintings.get(Key.namespaced(motive.toLowerCase(Locale.ROOT))));
    }
}
