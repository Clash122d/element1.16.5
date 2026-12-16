// 
// Decompiled by Procyon v0.6.0
// 

module java.xml.bind {
    requires java.base mandated;
    requires transitive java.activation;
    requires transitive java.xml;
    requires java.logging;
    requires java.desktop;
    
    exports javax.xml.bind;
    exports javax.xml.bind.annotation;
    exports javax.xml.bind.annotation.adapters;
    exports javax.xml.bind.attachment;
    exports javax.xml.bind.helpers;
    exports javax.xml.bind.util;
    
    uses javax.xml.bind.JAXBContextFactory;
    
}
