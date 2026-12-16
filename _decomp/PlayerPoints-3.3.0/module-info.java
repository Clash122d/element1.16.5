// 
// Decompiled by Procyon v0.6.0
// 

module org.slf4j.nop {
    requires java.base mandated;
    requires org.slf4j;
    
    exports org.slf4j.nop;
    
    opens org.slf4j.nop to org.slf4j;
    
    provides org.slf4j.spi.SLF4JServiceProvider with org.slf4j.nop.NOPServiceProvider;
}
