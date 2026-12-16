// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import com.google.common.base.Preconditions;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Iterator;
import com.google.common.collect.Streams;
import java.util.ServiceLoader;
import javax.annotation.Nullable;
import java.util.concurrent.locks.Lock;

public class DefaultCommandManagerService implements CommandManagerService
{
    private static final DefaultCommandManagerService INSTANCE;
    private final Lock sealLock;
    private CommandManagerService defaultService;
    @Nullable
    private CommandManagerService sealedDefaultService;
    
    public static DefaultCommandManagerService getInstance() {
        return DefaultCommandManagerService.INSTANCE;
    }
    
    private static CommandManagerService getDefaultService() {
        final ServiceLoader<CommandManagerService> loader = ServiceLoader.load(CommandManagerService.class, CommandManagerService.class.getClassLoader());
        return Streams.stream((Iterator)loader.iterator()).findFirst().orElseThrow(() -> new IllegalStateException("No default service available."));
    }
    
    private DefaultCommandManagerService(final CommandManagerService defaultService) {
        this.sealLock = new ReentrantLock();
        this.defaultService = defaultService;
    }
    
    private CommandManagerService sealDelegate() {
        if (this.sealedDefaultService == null) {
            this.sealLock.lock();
            try {
                if (this.sealedDefaultService == null) {
                    this.sealedDefaultService = this.defaultService;
                }
            }
            finally {
                this.sealLock.unlock();
            }
        }
        return this.sealedDefaultService;
    }
    
    public void setDefaultService(final CommandManagerService defaultService) {
        this.sealLock.lock();
        try {
            Preconditions.checkState(this.sealedDefaultService == null, (Object)"Piston default service is sealed");
            this.defaultService = defaultService;
        }
        finally {
            this.sealLock.unlock();
        }
    }
    
    @Override
    public String id() {
        return this.sealDelegate().id();
    }
    
    @Override
    public CommandManager newCommandManager() {
        return this.sealDelegate().newCommandManager();
    }
    
    @Override
    public Command.Builder newCommand(final String name) {
        return this.sealDelegate().newCommand(name);
    }
    
    static {
        INSTANCE = new DefaultCommandManagerService(getDefaultService());
    }
}
