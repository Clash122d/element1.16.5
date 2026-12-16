// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.util;

import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$FieldVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$Label;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$MethodVisitor;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$Type;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.lang.reflect.Member;
import java.io.InputStream;
import java.io.IOException;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$ClassVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$ClassReader;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import java.util.Map;
import java.util.logging.Logger;

final class LineNumbers
{
    private static final Logger logger;
    private static volatile boolean alreadyLoggedReadingFailure;
    private static final int ASM_API_LEVEL = 589824;
    private final Class<?> type;
    private final Map<String, Integer> lines;
    private String source;
    private int firstLine;
    
    public LineNumbers(final Class<?> type) throws IOException {
        this.lines = (Map<String, Integer>)Maps.newHashMap();
        this.firstLine = Integer.MAX_VALUE;
        this.type = type;
        if (!type.isArray()) {
            InputStream in = null;
            try {
                in = type.getResourceAsStream("/" + type.getName().replace('.', '/') + ".class");
            }
            catch (final IllegalStateException ex) {}
            if (in != null) {
                try {
                    new $ClassReader(in).accept(new LineNumberReader(), 4);
                }
                catch (final Exception ignored) {
                    if (!LineNumbers.alreadyLoggedReadingFailure) {
                        LineNumbers.alreadyLoggedReadingFailure = true;
                        LineNumbers.logger.log(Level.WARNING, "Failed loading line numbers. ASM is probably out of date. Further failures won't be logged.", ignored);
                    }
                }
                finally {
                    try {
                        in.close();
                    }
                    catch (final IOException ex2) {}
                }
            }
        }
    }
    
    public String getSource() {
        return this.source;
    }
    
    public Integer getLineNumber(final Member member) {
        Preconditions.checkArgument(this.type == member.getDeclaringClass(), "Member %s belongs to %s, not %s", member, member.getDeclaringClass(), this.type);
        return this.lines.get(this.memberKey(member));
    }
    
    public int getFirstLine() {
        return (this.firstLine == Integer.MAX_VALUE) ? 1 : this.firstLine;
    }
    
    private String memberKey(final Member member) {
        Preconditions.checkNotNull(member, (Object)"member");
        if (member instanceof Field) {
            return member.getName();
        }
        if (member instanceof Method) {
            return member.getName() + $Type.getMethodDescriptor((Method)member);
        }
        if (member instanceof Constructor) {
            final StringBuilder sb = new StringBuilder().append("<init>(");
            for (final Class<?> param : ((Constructor)member).getParameterTypes()) {
                sb.append($Type.getDescriptor(param));
            }
            return sb.append(")V").toString();
        }
        throw new IllegalArgumentException("Unsupported implementation class for Member, " + member.getClass());
    }
    
    static {
        logger = Logger.getLogger(LineNumbers.class.getName());
    }
    
    private class LineNumberReader extends $ClassVisitor
    {
        private int line;
        private String pendingMethod;
        private String name;
        
        LineNumberReader() {
            super(589824);
            this.line = -1;
        }
        
        @Override
        public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
            this.name = name;
        }
        
        @Override
        public $MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            if ((access & 0x2) != 0x0) {
                return null;
            }
            this.pendingMethod = name + desc;
            this.line = -1;
            return new LineNumberMethodVisitor();
        }
        
        @Override
        public void visitSource(final String source, final String debug) {
            LineNumbers.this.source = source;
        }
        
        public void visitLineNumber(final int line, final $Label start) {
            if (line < LineNumbers.this.firstLine) {
                LineNumbers.this.firstLine = line;
            }
            this.line = line;
            if (this.pendingMethod != null) {
                LineNumbers.this.lines.put(this.pendingMethod, line);
                this.pendingMethod = null;
            }
        }
        
        @Override
        public $FieldVisitor visitField(final int access, final String name, final String desc, final String signature, final Object value) {
            return null;
        }
        
        @Override
        public $AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
            return new LineNumberAnnotationVisitor();
        }
        
        public $AnnotationVisitor visitParameterAnnotation(final int parameter, final String desc, final boolean visible) {
            return new LineNumberAnnotationVisitor();
        }
        
        class LineNumberMethodVisitor extends $MethodVisitor
        {
            LineNumberMethodVisitor() {
                super(589824);
            }
            
            @Override
            public $AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
                return new LineNumberAnnotationVisitor();
            }
            
            @Override
            public $AnnotationVisitor visitAnnotationDefault() {
                return new LineNumberAnnotationVisitor();
            }
            
            @Override
            public void visitFieldInsn(final int opcode, final String owner, final String name, final String desc) {
                if (opcode == 181 && LineNumberReader.this.name.equals(owner) && !LineNumbers.this.lines.containsKey(name) && LineNumberReader.this.line != -1) {
                    LineNumbers.this.lines.put(name, LineNumberReader.this.line);
                }
            }
            
            @Override
            public void visitLineNumber(final int line, final $Label start) {
                LineNumberReader.this.visitLineNumber(line, start);
            }
        }
        
        class LineNumberAnnotationVisitor extends $AnnotationVisitor
        {
            LineNumberAnnotationVisitor(final LineNumberReader this$1) {
                super(589824);
            }
            
            @Override
            public $AnnotationVisitor visitAnnotation(final String name, final String desc) {
                return this;
            }
            
            @Override
            public $AnnotationVisitor visitArray(final String name) {
                return this;
            }
            
            public void visitLocalVariable(final String name, final String desc, final String signature, final $Label start, final $Label end, final int index) {
            }
        }
    }
}
