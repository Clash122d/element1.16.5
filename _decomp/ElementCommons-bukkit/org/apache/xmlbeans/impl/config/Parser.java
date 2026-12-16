// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.config;

import java.util.Optional;
import com.github.javaparser.ast.body.TypeDeclaration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ParseResult;
import java.io.IOException;
import java.util.function.Predicate;
import com.github.javaparser.utils.SourceRoot;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import java.io.File;

class Parser
{
    final File[] javaFiles;
    final File[] classpath;
    
    public Parser(final File[] javaFiles, final File[] classpath) {
        this.javaFiles = ((javaFiles != null) ? javaFiles.clone() : new File[0]);
        this.classpath = ((classpath != null) ? classpath.clone() : new File[0]);
    }
    
    public ClassOrInterfaceDeclaration loadSource(final String className) {
        final String fileName = className.replace('.', '/') + ".java";
        for (final File f : this.javaFiles) {
            final String filePath = f.getPath();
            if (filePath.replace('\\', '/').endsWith(fileName)) {
                final String rootPath = filePath.substring(0, filePath.length() - fileName.length());
                final String startPackage = (className.indexOf(46) == -1) ? "" : className.substring(0, className.lastIndexOf(46));
                final String simpleName = startPackage.isEmpty() ? className : className.substring(startPackage.length() + 1);
                final SourceRoot sourceRoot = new SourceRoot(new File(rootPath).toPath());
                try {
                    final ParseResult<CompilationUnit> pcu = (ParseResult<CompilationUnit>)sourceRoot.tryToParse(startPackage, simpleName + ".java");
                    final ClassOrInterfaceDeclaration cls = pcu.getResult().flatMap(cu -> cu.getTypes().stream().filter(matchType(className)).map(t -> (ClassOrInterfaceDeclaration)t).findFirst()).orElse(null);
                    return cls;
                }
                catch (final IOException e) {
                    return null;
                }
            }
        }
        return null;
    }
    
    private static Predicate<TypeDeclaration<?>> matchType(final String className) {
        return t -> t instanceof ClassOrInterfaceDeclaration && t.getFullyQualifiedName().map(fqn -> fqn.equals(className)).orElse(false);
    }
}
