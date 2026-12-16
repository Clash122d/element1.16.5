// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler;

import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.sampler.node.MergeMode;
import java.util.function.Supplier;
import me.lucko.spark.common.command.sender.CommandSender;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.SparkPlatform;
import java.util.concurrent.CompletableFuture;
import java.util.Collection;
import me.lucko.spark.common.ws.ViewerSocket;

public interface Sampler
{
    void start();
    
    void stop(final boolean p0);
    
    void attachSocket(final ViewerSocket p0);
    
    Collection<ViewerSocket> getAttachedSockets();
    
    long getStartTime();
    
    long getAutoEndTime();
    
    boolean isRunningInBackground();
    
    SamplerMode getMode();
    
    CompletableFuture<Sampler> getFuture();
    
    SparkSamplerProtos.SamplerData toProto(final SparkPlatform p0, final ExportProps p1);
    
    public static final class ExportProps
    {
        private CommandSender.Data creator;
        private String comment;
        private Supplier<MergeMode> mergeMode;
        private Supplier<ClassSourceLookup> classSourceLookup;
        private SparkSamplerProtos.SocketChannelInfo channelInfo;
        
        public CommandSender.Data creator() {
            return this.creator;
        }
        
        public String comment() {
            return this.comment;
        }
        
        public Supplier<MergeMode> mergeMode() {
            return this.mergeMode;
        }
        
        public Supplier<ClassSourceLookup> classSourceLookup() {
            return this.classSourceLookup;
        }
        
        public SparkSamplerProtos.SocketChannelInfo channelInfo() {
            return this.channelInfo;
        }
        
        public ExportProps creator(final CommandSender.Data creator) {
            this.creator = creator;
            return this;
        }
        
        public ExportProps comment(final String comment) {
            this.comment = comment;
            return this;
        }
        
        public ExportProps mergeMode(final Supplier<MergeMode> mergeMode) {
            this.mergeMode = mergeMode;
            return this;
        }
        
        public ExportProps classSourceLookup(final Supplier<ClassSourceLookup> classSourceLookup) {
            this.classSourceLookup = classSourceLookup;
            return this;
        }
        
        public ExportProps channelInfo(final SparkSamplerProtos.SocketChannelInfo channelInfo) {
            this.channelInfo = channelInfo;
            return this;
        }
    }
}
