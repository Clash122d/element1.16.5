// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections.scanners;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.ClassFile;

@Deprecated
class AbstractScanner implements Scanner
{
    protected final Scanner scanner;
    
    AbstractScanner(final Scanner scanner) {
        this.scanner = scanner;
    }
    
    @Override
    public String index() {
        return this.scanner.index();
    }
    
    @Override
    public List<Map.Entry<String, String>> scan(final ClassFile cls) {
        return this.scanner.scan(cls);
    }
}
