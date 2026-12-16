// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.platform;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.proto.SparkProtos;

public interface PlatformInfo
{
    public static final int DATA_VERSION = 2;
    
    Type getType();
    
    String getName();
    
    String getVersion();
    
    String getMinecraftVersion();
    
    default int getSparkVersion() {
        return 2;
    }
    
    default Data toData() {
        return new Data(this.getType(), this.getName(), this.getVersion(), this.getMinecraftVersion(), this.getSparkVersion());
    }
    
    public enum Type
    {
        SERVER(SparkProtos.PlatformMetadata.Type.SERVER), 
        CLIENT(SparkProtos.PlatformMetadata.Type.CLIENT), 
        PROXY(SparkProtos.PlatformMetadata.Type.PROXY);
        
        private final SparkProtos.PlatformMetadata.Type type;
        
        private Type(final SparkProtos.PlatformMetadata.Type type) {
            this.type = type;
        }
        
        public SparkProtos.PlatformMetadata.Type toProto() {
            return this.type;
        }
    }
    
    public static final class Data
    {
        private final Type type;
        private final String name;
        private final String version;
        private final String minecraftVersion;
        private final int sparkVersion;
        
        public Data(final Type type, final String name, final String version, final String minecraftVersion, final int sparkVersion) {
            this.type = type;
            this.name = name;
            this.version = version;
            this.minecraftVersion = minecraftVersion;
            this.sparkVersion = sparkVersion;
        }
        
        public Type getType() {
            return this.type;
        }
        
        public String getName() {
            return this.name;
        }
        
        public String getVersion() {
            return this.version;
        }
        
        public String getMinecraftVersion() {
            return this.minecraftVersion;
        }
        
        public int getSparkVersion() {
            return this.sparkVersion;
        }
        
        public SparkProtos.PlatformMetadata toProto() {
            final SparkProtos.PlatformMetadata.Builder proto = SparkProtos.PlatformMetadata.newBuilder().setType(this.type.toProto()).setName(this.name).setVersion(this.version).setSparkVersion(this.sparkVersion);
            if (this.minecraftVersion != null) {
                proto.setMinecraftVersion(this.minecraftVersion);
            }
            return ((GeneratedMessageLite.Builder<SparkProtos.PlatformMetadata, BuilderType>)proto).build();
        }
    }
}
