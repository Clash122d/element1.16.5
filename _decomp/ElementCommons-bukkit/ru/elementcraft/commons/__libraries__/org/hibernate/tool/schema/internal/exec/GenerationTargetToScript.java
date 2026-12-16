// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptTargetOutput;

public class GenerationTargetToScript implements GenerationTarget
{
    private final ScriptTargetOutput scriptTarget;
    private final String delimiter;
    
    public GenerationTargetToScript(final ScriptTargetOutput scriptTarget, final String delimiter) {
        if (scriptTarget == null) {
            throw new SchemaManagementException("ScriptTargetOutput cannot be null");
        }
        this.scriptTarget = scriptTarget;
        this.delimiter = delimiter;
    }
    
    @Override
    public void prepare() {
        this.scriptTarget.prepare();
    }
    
    @Override
    public void accept(String command) {
        if (this.delimiter != null) {
            command += this.delimiter;
        }
        this.scriptTarget.accept(command);
    }
    
    @Override
    public void release() {
        this.scriptTarget.release();
    }
}
