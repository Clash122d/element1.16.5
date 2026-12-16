// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.yic.xc_libs.redis.jedis.BuilderFactory;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.Map;
import java.util.List;

public class LibraryInfo
{
    private final String libraryName;
    private final String engine;
    private final List<Map<String, Object>> functions;
    private final String libraryCode;
    public static final Builder<LibraryInfo> LIBRARY_BUILDER;
    
    public LibraryInfo(final String libraryName, final String engineName, final List<Map<String, Object>> functions) {
        this(libraryName, engineName, functions, null);
    }
    
    public LibraryInfo(final String libraryName, final String engineName, final List<Map<String, Object>> functions, final String code) {
        this.libraryName = libraryName;
        this.engine = engineName;
        this.functions = functions;
        this.libraryCode = code;
    }
    
    public String getLibraryName() {
        return this.libraryName;
    }
    
    public String getEngine() {
        return this.engine;
    }
    
    public List<Map<String, Object>> getFunctions() {
        return this.functions;
    }
    
    public String getLibraryCode() {
        return this.libraryCode;
    }
    
    static {
        LIBRARY_BUILDER = new Builder<LibraryInfo>() {
            @Override
            public LibraryInfo build(final Object data) {
                final List<Object> objectList = (List<Object>)data;
                final String libname = BuilderFactory.STRING.build(objectList.get(1));
                final String engine = BuilderFactory.STRING.build(objectList.get(3));
                final List<Object> rawFunctions = objectList.get(5);
                final List<Map<String, Object>> functions = rawFunctions.stream().map(o -> BuilderFactory.ENCODED_OBJECT_MAP.build(o)).collect((Collector<? super Object, ?, List<Map<String, Object>>>)Collectors.toList());
                if (objectList.size() <= 6) {
                    return new LibraryInfo(libname, engine, functions);
                }
                final String code = BuilderFactory.STRING.build(objectList.get(7));
                return new LibraryInfo(libname, engine, functions, code);
            }
        };
    }
}
