// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi;

import java.util.Optional;
import ru.cwcode.tkach.minedi.constructor.BeanConstructorImpl;
import ru.cwcode.tkach.minedi.processing.EventHandlerImpl;
import java.util.LinkedList;
import ru.cwcode.tkach.minedi.scanner.ClassScanner;
import ru.cwcode.tkach.minedi.scanner.JarClassScanner;
import java.io.File;
import ru.cwcode.tkach.minedi.condition.ConditionParser;
import ru.cwcode.tkach.minedi.logging.Log;
import ru.cwcode.tkach.minedi.extension.Extension;
import java.util.List;
import ru.cwcode.tkach.minedi.constructor.BeanConstructors;
import ru.cwcode.tkach.minedi.processing.EventHandler;

public class DiApplication
{
    private final DiContainer container;
    private final EventHandler eventHandler;
    private final BeanConstructors beanConstructors;
    private final List<Extension> extensions;
    private final Log logger;
    private final ConditionParser conditionParser;
    boolean isLoaded;
    
    public DiApplication(final Log logger, final File jarfile, final String packageName) {
        this(logger, JarClassScanner.builder().jar(jarfile).packageName(packageName).filter(s -> !s.endsWith("Integration.class")).build());
    }
    
    public DiApplication(final Log logger, final ClassScanner scanner) {
        this.extensions = new LinkedList<Extension>();
        this.conditionParser = new ConditionParser();
        this.isLoaded = false;
        this.logger = logger;
        this.eventHandler = new EventHandlerImpl(this);
        this.container = new DiContainer(scanner, this);
        this.beanConstructors = new BeanConstructors(this);
        this.beanConstructors.getConstructors().addFirst(new BeanConstructorImpl());
    }
    
    public void registerExtension(final Extension extension) {
        this.extensions.add(extension);
        extension.onRegister(this);
    }
    
    public <T> Optional<T> get(final Class<T> clazz) {
        return this.container.get(clazz);
    }
    
    public <T> void register(final T bean, final Class<T> as) {
        this.container.registerSingleton(bean, as);
    }
    
    public void register(final Object bean) {
        this.container.registerSingleton(bean, bean.getClass());
    }
    
    public void start() {
        if (!this.isLoaded) {
            this.load();
        }
        this.logger.info("Starting MineDI");
        this.container.registerBeans();
        this.extensions.forEach(extension -> extension.onStart(this));
    }
    
    public void load() {
        this.logger.info("Loading MineDI");
        this.container.scanClasses();
    }
    
    public DiContainer getContainer() {
        return this.container;
    }
    
    public EventHandler getEventHandler() {
        return this.eventHandler;
    }
    
    public BeanConstructors getBeanConstructors() {
        return this.beanConstructors;
    }
    
    public List<Extension> getExtensions() {
        return this.extensions;
    }
    
    public Log getLogger() {
        return this.logger;
    }
    
    public ConditionParser getConditionParser() {
        return this.conditionParser;
    }
    
    public boolean isLoaded() {
        return this.isLoaded;
    }
}
