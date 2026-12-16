// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.util;

import java.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheLoader;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheBuilder;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.util.concurrent.ConcurrentMap;
import com.sekwah.advancedportals.shadowed.guava.cache.LoadingCache;

public final class StackTraceElements
{
    private static final StackTraceElement[] EMPTY_STACK_TRACE;
    private static final InMemoryStackTraceElement[] EMPTY_INMEMORY_STACK_TRACE;
    static final LoadingCache<Class<?>, LineNumbers> lineNumbersCache;
    private static final ConcurrentMap<InMemoryStackTraceElement, InMemoryStackTraceElement> elementCache;
    private static final ConcurrentMap<String, String> stringCache;
    private static final String UNKNOWN_SOURCE = "Unknown Source";
    
    public static Object forMember(final Member member) {
        if (member == null) {
            return SourceProvider.UNKNOWN_SOURCE;
        }
        final Class<?> declaringClass = member.getDeclaringClass();
        final LineNumbers lineNumbers = StackTraceElements.lineNumbersCache.getUnchecked(declaringClass);
        final String fileName = lineNumbers.getSource();
        final Integer lineNumberOrNull = lineNumbers.getLineNumber(member);
        final int lineNumber = (lineNumberOrNull == null) ? lineNumbers.getFirstLine() : lineNumberOrNull;
        final Class<? extends Member> memberType = Classes.memberType(member);
        final String memberName = (memberType == Constructor.class) ? "<init>" : member.getName();
        return new StackTraceElement(declaringClass.getName(), memberName, fileName, lineNumber);
    }
    
    public static Object forType(final Class<?> implementation) {
        final LineNumbers lineNumbers = StackTraceElements.lineNumbersCache.getUnchecked(implementation);
        final int lineNumber = lineNumbers.getFirstLine();
        final String fileName = lineNumbers.getSource();
        return new StackTraceElement(implementation.getName(), "class", fileName, lineNumber);
    }
    
    public static void clearCache() {
        StackTraceElements.elementCache.clear();
        StackTraceElements.stringCache.clear();
    }
    
    public static InMemoryStackTraceElement[] convertToInMemoryStackTraceElement(final StackTraceElement[] stackTraceElements) {
        if (stackTraceElements.length == 0) {
            return StackTraceElements.EMPTY_INMEMORY_STACK_TRACE;
        }
        final InMemoryStackTraceElement[] inMemoryStackTraceElements = new InMemoryStackTraceElement[stackTraceElements.length];
        for (int i = 0; i < stackTraceElements.length; ++i) {
            inMemoryStackTraceElements[i] = weakIntern(new InMemoryStackTraceElement(stackTraceElements[i]));
        }
        return inMemoryStackTraceElements;
    }
    
    public static StackTraceElement[] convertToStackTraceElement(final InMemoryStackTraceElement[] inMemoryStackTraceElements) {
        if (inMemoryStackTraceElements.length == 0) {
            return StackTraceElements.EMPTY_STACK_TRACE;
        }
        final StackTraceElement[] stackTraceElements = new StackTraceElement[inMemoryStackTraceElements.length];
        for (int i = 0; i < inMemoryStackTraceElements.length; ++i) {
            final String declaringClass = inMemoryStackTraceElements[i].getClassName();
            final String methodName = inMemoryStackTraceElements[i].getMethodName();
            final int lineNumber = inMemoryStackTraceElements[i].getLineNumber();
            stackTraceElements[i] = new StackTraceElement(declaringClass, methodName, "Unknown Source", lineNumber);
        }
        return stackTraceElements;
    }
    
    private static InMemoryStackTraceElement weakIntern(InMemoryStackTraceElement inMemoryStackTraceElement) {
        final InMemoryStackTraceElement cached = StackTraceElements.elementCache.get(inMemoryStackTraceElement);
        if (cached != null) {
            return cached;
        }
        inMemoryStackTraceElement = new InMemoryStackTraceElement(weakIntern(inMemoryStackTraceElement.getClassName()), weakIntern(inMemoryStackTraceElement.getMethodName()), inMemoryStackTraceElement.getLineNumber());
        StackTraceElements.elementCache.put(inMemoryStackTraceElement, inMemoryStackTraceElement);
        return inMemoryStackTraceElement;
    }
    
    private static String weakIntern(final String s) {
        final String cached = StackTraceElements.stringCache.get(s);
        if (cached != null) {
            return cached;
        }
        StackTraceElements.stringCache.put(s, s);
        return s;
    }
    
    private StackTraceElements() {
    }
    
    static {
        EMPTY_STACK_TRACE = new StackTraceElement[0];
        EMPTY_INMEMORY_STACK_TRACE = new InMemoryStackTraceElement[0];
        lineNumbersCache = CacheBuilder.newBuilder().weakKeys().softValues().build((CacheLoader<? super Class<?>, LineNumbers>)new CacheLoader<Class<?>, LineNumbers>() {
            @Override
            public LineNumbers load(final Class<?> key) {
                try {
                    return new LineNumbers(key);
                }
                catch (final IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        elementCache = new ConcurrentHashMap<InMemoryStackTraceElement, InMemoryStackTraceElement>();
        stringCache = new ConcurrentHashMap<String, String>();
    }
    
    public static class InMemoryStackTraceElement
    {
        private final String declaringClass;
        private final String methodName;
        private final int lineNumber;
        
        InMemoryStackTraceElement(final StackTraceElement ste) {
            this(ste.getClassName(), ste.getMethodName(), ste.getLineNumber());
        }
        
        InMemoryStackTraceElement(final String declaringClass, final String methodName, final int lineNumber) {
            this.declaringClass = declaringClass;
            this.methodName = methodName;
            this.lineNumber = lineNumber;
        }
        
        String getClassName() {
            return this.declaringClass;
        }
        
        String getMethodName() {
            return this.methodName;
        }
        
        int getLineNumber() {
            return this.lineNumber;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InMemoryStackTraceElement)) {
                return false;
            }
            final InMemoryStackTraceElement e = (InMemoryStackTraceElement)obj;
            return e.declaringClass.equals(this.declaringClass) && e.lineNumber == this.lineNumber && this.methodName.equals(e.methodName);
        }
        
        @Override
        public int hashCode() {
            int result = 31 * this.declaringClass.hashCode() + this.methodName.hashCode();
            result = 31 * result + this.lineNumber;
            return result;
        }
        
        @Override
        public String toString() {
            final String declaringClass = this.declaringClass;
            final String methodName = this.methodName;
            return new StringBuilder(14 + String.valueOf(declaringClass).length() + String.valueOf(methodName).length()).append(declaringClass).append(".").append(methodName).append("(").append(this.lineNumber).append(")").toString();
        }
    }
}
