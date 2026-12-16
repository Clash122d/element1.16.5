// 
// Decompiled by Procyon v0.6.0
// 

module org.slf4j {
    requires java.base mandated;
    
    exports org.slf4j;
    exports org.slf4j.spi;
    exports org.slf4j.event;
    exports org.slf4j.helpers;
    
    uses me.jet315.antiafkpro.libs.org.slf4j.spi.SLF4JServiceProvider;
    
}
