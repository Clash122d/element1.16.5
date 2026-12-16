// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.scanner;

import ru.cwcode.tkach.minedi.utils.ReflectionUtils;
import java.util.Set;
import java.util.function.Predicate;
import java.io.File;

public class JarClassScanner implements ClassScanner
{
    File jar;
    String packageName;
    Predicate<String> filter;
    
    @Override
    public Set<Class<?>> scan() {
        return ReflectionUtils.getClasses(this.jar, this.packageName, this.filter);
    }
    
    JarClassScanner(final File jar, final String packageName, final Predicate<String> filter) {
        this.jar = jar;
        this.packageName = packageName;
        this.filter = filter;
    }
    
    public static JarClassScannerBuilder builder() {
        return new JarClassScannerBuilder();
    }
    
    public static class JarClassScannerBuilder
    {
        private File jar;
        private String packageName;
        private Predicate<String> filter;
        
        JarClassScannerBuilder() {
        }
        
        public JarClassScannerBuilder jar(final File jar) {
            this.jar = jar;
            return this;
        }
        
        public JarClassScannerBuilder packageName(final String packageName) {
            this.packageName = packageName;
            return this;
        }
        
        public JarClassScannerBuilder filter(final Predicate<String> filter) {
            this.filter = filter;
            return this;
        }
        
        public JarClassScanner build() {
            return new JarClassScanner(this.jar, this.packageName, this.filter);
        }
        
        @Override
        public String toString() {
            return "JarClassScanner.JarClassScannerBuilder(jar=" + String.valueOf(this.jar) + ", packageName=" + this.packageName + ", filter=" + String.valueOf(this.filter);
        }
    }
}
