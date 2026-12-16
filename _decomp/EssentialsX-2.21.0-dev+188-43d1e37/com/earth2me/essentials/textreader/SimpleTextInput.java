// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import java.util.Map;
import java.util.Collections;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class SimpleTextInput implements IText
{
    private final transient List<String> lines;
    
    public SimpleTextInput(final String input) {
        (this.lines = new ArrayList<String>()).addAll(Arrays.asList(input.split("\\n")));
    }
    
    public SimpleTextInput(final List<String> input) {
        (this.lines = new ArrayList<String>()).addAll(input);
    }
    
    public SimpleTextInput() {
        this.lines = new ArrayList<String>();
    }
    
    public void addLine(final String line) {
        this.lines.add(line);
    }
    
    @Override
    public List<String> getLines() {
        return this.lines;
    }
    
    @Override
    public List<String> getChapters() {
        return Collections.emptyList();
    }
    
    @Override
    public Map<String, Integer> getBookmarks() {
        return Collections.emptyMap();
    }
}
