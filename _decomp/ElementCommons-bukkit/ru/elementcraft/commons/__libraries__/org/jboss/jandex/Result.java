// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Iterator;
import java.io.File;

public final class Result
{
    private final Index index;
    private final int annotations;
    private final int instances;
    private final int classes;
    private final int usages;
    private final int bytes;
    private final String name;
    private final File outputFile;
    
    Result(final Index index, final String name, final int bytes, final File outputFile) {
        this.index = index;
        this.annotations = index.annotations.size();
        this.instances = this.countInstances(index);
        this.classes = index.classes.size();
        int usages = 0;
        for (final ClassInfo[] usagesForOneClass : index.users.values()) {
            usages += usagesForOneClass.length;
        }
        this.usages = usages;
        this.bytes = bytes;
        this.name = name;
        this.outputFile = outputFile;
    }
    
    private int countInstances(final Index index) {
        int c = 0;
        for (final AnnotationInstance[] list : index.annotations.values()) {
            c += list.length;
        }
        return c;
    }
    
    public Index getIndex() {
        return this.index;
    }
    
    public int getAnnotations() {
        return this.annotations;
    }
    
    public int getBytes() {
        return this.bytes;
    }
    
    public int getClasses() {
        return this.classes;
    }
    
    public int getInstances() {
        return this.instances;
    }
    
    public String getName() {
        return this.name;
    }
    
    public File getOutputFile() {
        return this.outputFile;
    }
    
    public int getUsages() {
        return this.usages;
    }
}
