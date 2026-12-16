// 
// Decompiled by Procyon v0.6.0
// 

module com.google.gson {
    requires static com.google.errorprone.annotations;
    requires static java.sql;
    requires static jdk.unsupported;
    requires java.base mandated;
    
    exports com.google.gson;
    exports com.google.gson.annotations;
    exports com.google.gson.reflect;
    exports com.google.gson.stream;
    
}
