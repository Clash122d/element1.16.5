// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.NoSuchElementException;
import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.ArrayDeque;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.Set;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFieldTree implements Iterable<PDField>
{
    private static final Log LOG;
    private final PDAcroForm acroForm;
    
    public PDFieldTree(final PDAcroForm acroForm) {
        if (acroForm == null) {
            throw new IllegalArgumentException("root cannot be null");
        }
        this.acroForm = acroForm;
    }
    
    @Override
    public Iterator<PDField> iterator() {
        return new FieldIterator(this.acroForm);
    }
    
    static {
        LOG = LogFactory.getLog(PDFieldTree.class);
    }
    
    private static final class FieldIterator implements Iterator<PDField>
    {
        private final Queue<PDField> queue;
        private final Set<COSDictionary> set;
        
        private FieldIterator(final PDAcroForm form) {
            this.queue = new ArrayDeque<PDField>();
            this.set = Collections.newSetFromMap(new IdentityHashMap<COSDictionary, Boolean>());
            final List<PDField> fields = form.getFields();
            for (final PDField field : fields) {
                this.enqueueKids(field);
            }
        }
        
        @Override
        public boolean hasNext() {
            return !this.queue.isEmpty();
        }
        
        @Override
        public PDField next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            return this.queue.poll();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
        
        private void enqueueKids(final PDField node) {
            this.queue.add(node);
            this.set.add(node.getCOSObject());
            if (node instanceof PDNonTerminalField) {
                final List<PDField> kids = ((PDNonTerminalField)node).getChildren();
                for (final PDField kid : kids) {
                    if (this.set.contains(kid.getCOSObject())) {
                        PDFieldTree.LOG.error("Child of field '" + node.getFullyQualifiedName() + "' already exists elsewhere, ignored to avoid recursion");
                    }
                    else {
                        this.enqueueKids(kid);
                    }
                }
            }
        }
    }
}
