// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.shared.Validation;
import java.util.List;

public class Schematic
{
    private final List<String> schematics;
    
    public String first() {
        return this.schematics.get(0);
    }
    
    public String join(final CharSequence separator) {
        return String.join(separator, this.schematics);
    }
    
    public boolean isOnlyFirst() {
        return this.schematics.size() == 1;
    }
    
    public Schematic(final List<String> schematics) {
        Validation.isTrue(!schematics.isEmpty(), "Schematics must not be empty");
        this.schematics = schematics;
    }
    
    public List<String> getSchematics() {
        return Collections.unmodifiableList((List<? extends String>)this.schematics);
    }
}
