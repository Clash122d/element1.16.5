// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import java.util.Objects;
import java.nio.file.StandardWatchEventKinds;
import java.util.Set;
import me.lucko.helper.config.ConfigurationNode;
import me.lucko.helper.config.loader.ConfigurationLoader;
import java.util.function.Function;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import me.lucko.helper.config.reactive.Disposable;
import me.lucko.helper.config.reactive.Subscriber;
import java.util.Iterator;
import java.nio.file.WatchKey;
import java.util.HashSet;
import java.nio.file.ClosedWatchServiceException;
import java.nio.file.FileSystem;
import java.util.concurrent.ForkJoinPool;
import java.nio.file.FileSystems;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.nio.file.WatchService;
import java.util.concurrent.ThreadFactory;
import java.nio.file.WatchEvent;

public class WatchServiceListener implements AutoCloseable
{
    private static final WatchEvent.Kind<?>[] DEFAULT_WATCH_EVENTS;
    private static final int PARALLEL_THRESHOLD = 100;
    private static final ThreadFactory DEFAULT_THREAD_FACTORY;
    private final WatchService watchService;
    private volatile boolean open;
    private final Thread executor;
    final Executor taskExecutor;
    private final ConcurrentHashMap<Path, DirectoryListenerRegistration> activeListeners;
    private static final ThreadLocal<IOException> exceptionHolder;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static WatchServiceListener create() throws IOException {
        return new WatchServiceListener(WatchServiceListener.DEFAULT_THREAD_FACTORY, FileSystems.getDefault(), ForkJoinPool.commonPool());
    }
    
    private WatchServiceListener(final ThreadFactory factory, final FileSystem fileSystem, final Executor taskExecutor) throws IOException {
        this.open = true;
        this.activeListeners = new ConcurrentHashMap<Path, DirectoryListenerRegistration>();
        this.watchService = fileSystem.newWatchService();
        this.executor = factory.newThread(() -> {
            while (this.open) {
                WatchKey key;
                try {
                    key = this.watchService.take();
                }
                catch (final InterruptedException | ClosedWatchServiceException e) {
                    break;
                }
                final Path watched = (Path)key.watchable();
                final DirectoryListenerRegistration registration = this.activeListeners.get(watched);
                if (registration != null) {
                    final HashSet<Object> seenContexts = new HashSet<Object>();
                    key.pollEvents().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final WatchEvent<?> event = iterator.next();
                        if (!key.isValid()) {
                            break;
                        }
                        else if (!seenContexts.add(event.context())) {
                            continue;
                        }
                        else {
                            registration.submit(event);
                            if (registration.closeIfEmpty()) {
                                key.cancel();
                                break;
                            }
                            else {
                                continue;
                            }
                        }
                    }
                    if (!key.reset()) {
                        final DirectoryListenerRegistration oldListeners = this.activeListeners.remove(watched);
                        oldListeners.onClose();
                    }
                    else {
                        continue;
                    }
                }
            }
            return;
        });
        this.taskExecutor = taskExecutor;
        this.executor.start();
    }
    
    private DirectoryListenerRegistration getRegistration(final Path directory) throws IOException {
        final DirectoryListenerRegistration reg = this.activeListeners.computeIfAbsent(directory, dir -> {
            try {
                return new DirectoryListenerRegistration(dir.register(this.watchService, WatchServiceListener.DEFAULT_WATCH_EVENTS), this.taskExecutor);
            }
            catch (final IOException ex) {
                WatchServiceListener.exceptionHolder.set(ex);
                return null;
            }
        });
        if (reg == null) {
            throw WatchServiceListener.exceptionHolder.get();
        }
        return reg;
    }
    
    public Disposable listenToFile(Path file, final Subscriber<WatchEvent<?>> callback) throws IOException, IllegalArgumentException {
        file = file.toAbsolutePath();
        if (Files.isDirectory(file, new LinkOption[0])) {
            throw new IllegalArgumentException("Path " + file + " must be a file");
        }
        final Path fileName = file.getFileName();
        return this.getRegistration(file.getParent()).subscribe(fileName, callback);
    }
    
    public Disposable listenToDirectory(Path directory, final Subscriber<WatchEvent<?>> callback) throws IOException, IllegalArgumentException {
        directory = directory.toAbsolutePath();
        if (!Files.isDirectory(directory, new LinkOption[0]) && Files.exists(directory, new LinkOption[0])) {
            throw new IllegalArgumentException("Path " + directory + " must be a directory");
        }
        return this.getRegistration(directory).subscribe(callback);
    }
    
    public <N extends ConfigurationNode> ConfigurationReference<N> listenToConfiguration(final Function<Path, ConfigurationLoader<? extends N>> loaderFunc, final Path path) throws IOException {
        return ConfigurationReference.createWatching(loaderFunc, path, this);
    }
    
    @Override
    public void close() throws IOException {
        this.open = false;
        this.watchService.close();
        this.activeListeners.forEachValue(100L, DirectoryListenerRegistration::onClose);
        this.activeListeners.clear();
        try {
            this.executor.join();
        }
        catch (final InterruptedException e) {
            throw new IOException("Failed to await termination of executor thread!");
        }
    }
    
    static {
        DEFAULT_WATCH_EVENTS = new WatchEvent.Kind[] { StandardWatchEventKinds.OVERFLOW, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY };
        DEFAULT_THREAD_FACTORY = new PrefixedNameThreadFactory("Configurate-WatchService", true);
        exceptionHolder = new ThreadLocal<IOException>();
    }
    
    public static class Builder
    {
        private ThreadFactory threadFactory;
        private FileSystem fileSystem;
        private Executor taskExecutor;
        
        private Builder() {
        }
        
        public Builder setThreadFactory(final ThreadFactory factory) {
            this.threadFactory = Objects.requireNonNull(factory, "factory");
            return this;
        }
        
        public Builder setTaskExecutor(final Executor executor) {
            this.taskExecutor = Objects.requireNonNull(executor, "executor");
            return this;
        }
        
        public Builder setFileSystem(final FileSystem system) {
            this.fileSystem = system;
            return this;
        }
        
        public WatchServiceListener build() throws IOException {
            if (this.threadFactory == null) {
                this.threadFactory = WatchServiceListener.DEFAULT_THREAD_FACTORY;
            }
            if (this.fileSystem == null) {
                this.fileSystem = FileSystems.getDefault();
            }
            if (this.taskExecutor == null) {
                this.taskExecutor = ForkJoinPool.commonPool();
            }
            return new WatchServiceListener(this.threadFactory, this.fileSystem, this.taskExecutor, null);
        }
    }
}
