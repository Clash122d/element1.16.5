// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.build.AllowSysOut;

public class GenerationTargetToStdout implements GenerationTarget
{
    private final String delimiter;
    
    public GenerationTargetToStdout(final String delimiter) {
        this.delimiter = delimiter;
    }
    
    public GenerationTargetToStdout() {
        this(null);
    }
    
    @Override
    public void prepare() {
    }
    
    @AllowSysOut
    @Override
    public void accept(String command) {
        if (this.delimiter != null) {
            command += this.delimiter;
        }
        System.out.println(command);
    }
    
    @Override
    public void release() {
    }
}
