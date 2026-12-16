// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.io.Serializable;
import java.util.ArrayList;

public class DebugMetaInterface implements SentryInterface
{
    public static final String DEBUG_META_INTERFACE = "debug_meta";
    private ArrayList<DebugImage> debugImages;
    
    public DebugMetaInterface() {
        this.debugImages = new ArrayList<DebugImage>();
    }
    
    public ArrayList<DebugImage> getDebugImages() {
        return this.debugImages;
    }
    
    public void addDebugImage(final DebugImage debugImage) {
        this.debugImages.add(debugImage);
    }
    
    @Override
    public String getInterfaceName() {
        return "debug_meta";
    }
    
    @Override
    public int hashCode() {
        return this.debugImages.hashCode();
    }
    
    @Override
    public String toString() {
        return "DebugMetaInterface{debugImages=" + this.debugImages + '}';
    }
    
    public static class DebugImage implements Serializable
    {
        private static final String DEFAULT_TYPE = "proguard";
        private final String uuid;
        private final String type;
        
        public DebugImage(final String uuid) {
            this(uuid, "proguard");
        }
        
        public DebugImage(final String uuid, final String type) {
            this.uuid = uuid;
            this.type = type;
        }
        
        public String getUuid() {
            return this.uuid;
        }
        
        public String getType() {
            return this.type;
        }
        
        @Override
        public String toString() {
            return "DebugImage{uuid='" + this.uuid + '\'' + ", type='" + this.type + '\'' + '}';
        }
    }
}
