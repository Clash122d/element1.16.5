// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonTransientException;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelCreationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.HashMap;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityPersisterConcurrentMap;

public class MappingModelCreationProcess
{
    private final String EOL;
    private final EntityPersisterConcurrentMap entityPersisterMap;
    private final RuntimeModelCreationContext creationContext;
    private String currentlyProcessingRole;
    private List<PostInitCallbackEntry> postInitCallbacks;
    private final Map<NavigableRole, ForeignKeyDescriptor> keyDescriptorMap;
    private final Map<NavigableRole, List<Consumer<ForeignKeyDescriptor>>> keyDescriptorWaitingConsumerMap;
    
    public static void process(final EntityPersisterConcurrentMap entityPersisterMap, final RuntimeModelCreationContext creationContext) {
        final MappingModelCreationProcess process = new MappingModelCreationProcess(entityPersisterMap, creationContext);
        process.execute();
    }
    
    private MappingModelCreationProcess(final EntityPersisterConcurrentMap entityPersisterMap, final RuntimeModelCreationContext creationContext) {
        this.EOL = System.lineSeparator();
        this.keyDescriptorMap = new HashMap<NavigableRole, ForeignKeyDescriptor>();
        this.keyDescriptorWaitingConsumerMap = new HashMap<NavigableRole, List<Consumer<ForeignKeyDescriptor>>>();
        this.entityPersisterMap = entityPersisterMap;
        this.creationContext = creationContext;
    }
    
    public RuntimeModelCreationContext getCreationContext() {
        return this.creationContext;
    }
    
    public EntityPersister getEntityPersister(final String name) {
        return this.entityPersisterMap.get(name);
    }
    
    public SqmFunctionRegistry getSqmFunctionRegistry() {
        return this.creationContext.getFunctionRegistry();
    }
    
    private void execute() {
        for (final EntityPersister entityPersister : this.entityPersisterMap.values()) {
            if (entityPersister instanceof InFlightEntityMappingType) {
                ((InFlightEntityMappingType)entityPersister).linkWithSuperType(this);
            }
        }
        for (final EntityPersister entityPersister : this.entityPersisterMap.values()) {
            this.currentlyProcessingRole = entityPersister.getEntityName();
            if (entityPersister instanceof InFlightEntityMappingType) {
                ((InFlightEntityMappingType)entityPersister).prepareMappingModel(this);
            }
        }
        this.executePostInitCallbacks();
    }
    
    private void executePostInitCallbacks() {
        MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("Starting post-init callbacks", new Object[0]);
        final Map<PostInitCallbackEntry, Exception> exceptions = new HashMap<PostInitCallbackEntry, Exception>();
        while (this.postInitCallbacks != null && !this.postInitCallbacks.isEmpty()) {
            final ArrayList<PostInitCallbackEntry> copy = new ArrayList<PostInitCallbackEntry>(this.postInitCallbacks);
            boolean anyCompleted = false;
            PostInitCallbackEntry callbackEntry = null;
            for (int i = 0; i < copy.size(); ++i) {
                callbackEntry = copy.get(i);
                try {
                    final boolean completed = callbackEntry.process();
                    if (completed) {
                        anyCompleted = true;
                        this.postInitCallbacks.remove(callbackEntry);
                        exceptions.remove(callbackEntry);
                    }
                }
                catch (final Exception e) {
                    if (e instanceof NonTransientException) {
                        MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("Mapping-model creation encountered non-transient error : %s", e);
                        throw e;
                    }
                    exceptions.put(callbackEntry, e);
                    final String format = "Mapping-model creation encountered (possibly) transient error : %s";
                    if (MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.isTraceEnabled()) {
                        MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.tracef(e, "Mapping-model creation encountered (possibly) transient error : %s", e);
                    }
                    else {
                        MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("Mapping-model creation encountered (possibly) transient error : %s", e);
                    }
                }
            }
            if (!anyCompleted) {
                final StringBuilder buff = new StringBuilder("PostInitCallback queue could not be processed...");
                this.postInitCallbacks.forEach(callbackEntry -> buff.append(this.EOL).append("        - ").append(callbackEntry));
                buff.append(this.EOL);
                final IllegalStateException illegalStateException = new IllegalStateException(buff.toString());
                for (final Map.Entry<PostInitCallbackEntry, Exception> entry : exceptions.entrySet()) {
                    illegalStateException.addSuppressed(entry.getValue());
                }
                throw illegalStateException;
            }
        }
    }
    
    public <T extends ModelPart> T processSubPart(final String localName, final SubPartMappingProducer<T> subPartMappingProducer) {
        assert this.currentlyProcessingRole != null;
        final String initialRole = this.currentlyProcessingRole;
        this.currentlyProcessingRole = this.currentlyProcessingRole + "#" + localName;
        try {
            return subPartMappingProducer.produceSubMapping(this.currentlyProcessingRole, this);
        }
        finally {
            this.currentlyProcessingRole = initialRole;
        }
    }
    
    public void registerInitializationCallback(final String description, final PostInitCallback callback) {
        if (this.postInitCallbacks == null) {
            this.postInitCallbacks = new ArrayList<PostInitCallbackEntry>();
        }
        this.postInitCallbacks.add(new PostInitCallbackEntry(description, callback));
    }
    
    public void registerForeignKeyPostInitCallbacks(final String description, final PostInitCallback callback) {
        this.registerInitializationCallback(description, callback);
    }
    
    public void withForeignKey(final ModelPart keyOwner, final Consumer<ForeignKeyDescriptor> consumer) {
        this.withForeignKey(keyOwner.getNavigableRole(), consumer);
    }
    
    private void withForeignKey(final NavigableRole navigableRole, final Consumer<ForeignKeyDescriptor> consumer) {
        final ForeignKeyDescriptor keyDescriptor = this.keyDescriptorMap.get(navigableRole);
        if (keyDescriptor != null) {
            consumer.accept(keyDescriptor);
        }
        else {
            final List<Consumer<ForeignKeyDescriptor>> existingConsumers = this.keyDescriptorWaitingConsumerMap.get(navigableRole);
            List<Consumer<ForeignKeyDescriptor>> consumers;
            if (existingConsumers != null) {
                consumers = existingConsumers;
            }
            else {
                consumers = new ArrayList<Consumer<ForeignKeyDescriptor>>();
                this.keyDescriptorWaitingConsumerMap.put(navigableRole, consumers);
            }
            consumers.add(consumer);
        }
    }
    
    public void registerForeignKey(final ModelPart keyOwner, final ForeignKeyDescriptor keyDescriptor) {
        final NavigableRole navigableRole = keyOwner.getNavigableRole();
        this.keyDescriptorMap.put(navigableRole, keyDescriptor);
        final List<Consumer<ForeignKeyDescriptor>> waitingConsumers = this.keyDescriptorWaitingConsumerMap.remove(navigableRole);
        if (waitingConsumers != null) {
            for (int i = 0; i < waitingConsumers.size(); ++i) {
                waitingConsumers.get(i).accept(keyDescriptor);
            }
        }
    }
    
    private static class PostInitCallbackEntry
    {
        private final String description;
        private final PostInitCallback callback;
        
        public PostInitCallbackEntry(final String description, final PostInitCallback callback) {
            this.description = description;
            this.callback = callback;
        }
        
        private boolean process() {
            MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("Starting PostInitCallbackEntry : %s", this.description);
            return this.callback.process();
        }
        
        @Override
        public String toString() {
            return "PostInitCallbackEntry - " + this.description;
        }
    }
    
    @FunctionalInterface
    public interface PostInitCallback
    {
        boolean process();
    }
    
    @FunctionalInterface
    public interface SubPartMappingProducer<T>
    {
        T produceSubMapping(final String p0, final MappingModelCreationProcess p1);
    }
}
