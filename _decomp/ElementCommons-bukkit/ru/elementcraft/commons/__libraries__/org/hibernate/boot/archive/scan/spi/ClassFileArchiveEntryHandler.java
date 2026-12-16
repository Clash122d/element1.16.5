// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.ClassDescriptorImpl;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.Index;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.ClassSummary;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.Indexer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.ScanResultCollector;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.DotName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntryHandler;

public class ClassFileArchiveEntryHandler implements ArchiveEntryHandler
{
    private static final DotName CONVERTER;
    private static final DotName[] MODELS;
    private final ScanResultCollector resultCollector;
    private final Indexer indexer;
    
    public ClassFileArchiveEntryHandler(final ScanResultCollector resultCollector) {
        this.resultCollector = resultCollector;
        this.indexer = new Indexer();
    }
    
    @Override
    public void handleEntry(final ArchiveEntry entry, final ArchiveContext context) {
        final ClassDescriptor classDescriptor = this.toClassDescriptor(entry);
        if (classDescriptor.getCategorization() == ClassDescriptor.Categorization.OTHER) {
            return;
        }
        this.resultCollector.handleClass(classDescriptor, context.isRootUrl());
    }
    
    private ClassDescriptor toClassDescriptor(final ArchiveEntry entry) {
        try (final InputStream inputStream = entry.getStreamAccess().accessInputStream()) {
            final ClassSummary classSummary = this.indexer.indexWithSummary(inputStream);
            final Index index = this.indexer.complete();
            return this.toClassDescriptor(classSummary, index, entry);
        }
        catch (final IOException e) {
            throw new ArchiveException("Could not build ClassInfo", e);
        }
    }
    
    private ClassDescriptor toClassDescriptor(final ClassSummary classSummary, final Index index, final ArchiveEntry entry) {
        ClassDescriptor.Categorization categorization = ClassDescriptor.Categorization.OTHER;
        if (this.isModel(index)) {
            categorization = ClassDescriptor.Categorization.MODEL;
        }
        else if (this.isConverter(index)) {
            categorization = ClassDescriptor.Categorization.CONVERTER;
        }
        return new ClassDescriptorImpl(classSummary.name().toString(), categorization, entry.getStreamAccess());
    }
    
    private boolean isConverter(final Index index) {
        return !index.getAnnotations(ClassFileArchiveEntryHandler.CONVERTER).isEmpty();
    }
    
    private boolean isModel(final Index index) {
        for (final DotName model : ClassFileArchiveEntryHandler.MODELS) {
            if (!index.getAnnotations(model).isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    static {
        CONVERTER = DotName.createSimple(Converter.class.getName());
        MODELS = new DotName[] { DotName.createSimple(Entity.class.getName()), DotName.createSimple(MappedSuperclass.class.getName()), DotName.createSimple(Embeddable.class.getName()) };
    }
}
