// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections.scanners;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.ClassFile;

@Deprecated
public class SubTypesScanner extends AbstractScanner
{
    @Deprecated
    public SubTypesScanner() {
        super(Scanners.SubTypes);
    }
    
    @Deprecated
    public SubTypesScanner(final boolean excludeObjectClass) {
        super(excludeObjectClass ? Scanners.SubTypes : Scanners.SubTypes.filterResultsBy(s -> true));
    }
    
    @Override
    public List<Map.Entry<String, String>> scan(final ClassFile cls) {
        return this.scanner.scan(cls);
    }
}
