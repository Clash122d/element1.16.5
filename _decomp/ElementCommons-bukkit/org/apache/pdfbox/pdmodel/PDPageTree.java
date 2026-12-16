// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import java.util.NoSuchElementException;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDPageTree implements COSObjectable, Iterable<PDPage>
{
    private static final Log LOG;
    private final COSDictionary root;
    private final PDDocument document;
    
    public PDPageTree() {
        (this.root = new COSDictionary()).setItem(COSName.TYPE, COSName.PAGES);
        this.root.setItem(COSName.KIDS, new COSArray());
        this.root.setItem(COSName.COUNT, COSInteger.ZERO);
        this.document = null;
    }
    
    public PDPageTree(final COSDictionary root) {
        this(root, null);
    }
    
    PDPageTree(final COSDictionary root, final PDDocument document) {
        if (root == null) {
            throw new IllegalArgumentException("page tree root cannot be null");
        }
        if (COSName.PAGE.equals(root.getCOSName(COSName.TYPE))) {
            final COSArray kids = new COSArray();
            kids.add(root);
            (this.root = new COSDictionary()).setItem(COSName.KIDS, kids);
            this.root.setInt(COSName.COUNT, 1);
        }
        else {
            this.root = root;
        }
        this.document = document;
    }
    
    public static COSBase getInheritableAttribute(final COSDictionary node, final COSName key) {
        final COSBase value = node.getDictionaryObject(key);
        if (value != null) {
            return value;
        }
        final COSBase base = node.getDictionaryObject(COSName.PARENT, COSName.P);
        if (base instanceof COSDictionary) {
            final COSDictionary parent = (COSDictionary)base;
            if (COSName.PAGES.equals(parent.getDictionaryObject(COSName.TYPE))) {
                return getInheritableAttribute(parent, key);
            }
        }
        return null;
    }
    
    @Override
    public Iterator<PDPage> iterator() {
        return new PageIterator(this.root);
    }
    
    private List<COSDictionary> getKids(final COSDictionary node) {
        final List<COSDictionary> result = new ArrayList<COSDictionary>();
        final COSArray kids = node.getCOSArray(COSName.KIDS);
        if (kids == null) {
            return result;
        }
        for (int i = 0, size = kids.size(); i < size; ++i) {
            final COSBase base = kids.getObject(i);
            if (base instanceof COSDictionary) {
                result.add((COSDictionary)base);
            }
            else {
                PDPageTree.LOG.warn("COSDictionary expected, but got " + ((base == null) ? "null" : base.getClass().getSimpleName()));
            }
        }
        return result;
    }
    
    public PDPage get(final int index) {
        final COSDictionary dict = this.get(index + 1, this.root, 0);
        sanitizeType(dict);
        final ResourceCache resourceCache = (this.document != null) ? this.document.getResourceCache() : null;
        return new PDPage(dict, resourceCache);
    }
    
    private static void sanitizeType(final COSDictionary dictionary) {
        final COSName type = dictionary.getCOSName(COSName.TYPE);
        if (type == null) {
            dictionary.setItem(COSName.TYPE, COSName.PAGE);
            return;
        }
        if (!COSName.PAGE.equals(type)) {
            throw new IllegalStateException("Expected 'Page' but found " + type);
        }
    }
    
    private COSDictionary get(final int pageNum, final COSDictionary node, int encountered) {
        if (pageNum < 0) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + pageNum);
        }
        if (this.isPageTreeNode(node)) {
            final int count = node.getInt(COSName.COUNT, 0);
            if (pageNum <= encountered + count) {
                for (final COSDictionary kid : this.getKids(node)) {
                    if (this.isPageTreeNode(kid)) {
                        final int kidCount = kid.getInt(COSName.COUNT, 0);
                        if (pageNum <= encountered + kidCount) {
                            return this.get(pageNum, kid, encountered);
                        }
                        encountered += kidCount;
                    }
                    else {
                        ++encountered;
                        if (pageNum == encountered) {
                            return this.get(pageNum, kid, encountered);
                        }
                        continue;
                    }
                }
                throw new IllegalStateException("1-based index not found: " + pageNum);
            }
            throw new IndexOutOfBoundsException("1-based index out of bounds: " + pageNum);
        }
        else {
            if (encountered == pageNum) {
                return node;
            }
            throw new IllegalStateException("1-based index not found: " + pageNum);
        }
    }
    
    private boolean isPageTreeNode(final COSDictionary node) {
        return node != null && (node.getCOSName(COSName.TYPE) == COSName.PAGES || node.containsKey(COSName.KIDS));
    }
    
    public int indexOf(final PDPage page) {
        final SearchContext context = new SearchContext(page);
        if (this.findPage(context, this.root)) {
            return context.index;
        }
        return -1;
    }
    
    private boolean findPage(final SearchContext context, final COSDictionary node) {
        for (final COSDictionary kid : this.getKids(node)) {
            if (context.found) {
                break;
            }
            if (this.isPageTreeNode(kid)) {
                this.findPage(context, kid);
            }
            else {
                context.visitPage(kid);
            }
        }
        return context.found;
    }
    
    public int getCount() {
        return this.root.getInt(COSName.COUNT, 0);
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.root;
    }
    
    public void remove(final int index) {
        final COSDictionary node = this.get(index + 1, this.root, 0);
        this.remove(node);
    }
    
    public void remove(final PDPage page) {
        this.remove(page.getCOSObject());
    }
    
    private void remove(COSDictionary node) {
        final COSDictionary parent = (COSDictionary)node.getDictionaryObject(COSName.PARENT, COSName.P);
        final COSArray kids = (COSArray)parent.getDictionaryObject(COSName.KIDS);
        if (kids.removeObject(node)) {
            do {
                node = (COSDictionary)node.getDictionaryObject(COSName.PARENT, COSName.P);
                if (node != null) {
                    node.setInt(COSName.COUNT, node.getInt(COSName.COUNT) - 1);
                }
            } while (node != null);
        }
    }
    
    public void add(final PDPage page) {
        COSDictionary node = page.getCOSObject();
        node.setItem(COSName.PARENT, this.root);
        final COSArray kids = (COSArray)this.root.getDictionaryObject(COSName.KIDS);
        kids.add(node);
        do {
            node = (COSDictionary)node.getDictionaryObject(COSName.PARENT, COSName.P);
            if (node != null) {
                node.setInt(COSName.COUNT, node.getInt(COSName.COUNT) + 1);
            }
        } while (node != null);
    }
    
    public void insertBefore(final PDPage newPage, final PDPage nextPage) {
        final COSDictionary nextPageDict = nextPage.getCOSObject();
        final COSDictionary parentDict = (COSDictionary)nextPageDict.getDictionaryObject(COSName.PARENT);
        final COSArray kids = (COSArray)parentDict.getDictionaryObject(COSName.KIDS);
        boolean found = false;
        for (int i = 0; i < kids.size(); ++i) {
            final COSDictionary pageDict = (COSDictionary)kids.getObject(i);
            if (pageDict.equals(nextPage.getCOSObject())) {
                kids.add(i, newPage.getCOSObject());
                newPage.getCOSObject().setItem(COSName.PARENT, parentDict);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("attempted to insert before orphan page");
        }
        this.increaseParents(parentDict);
    }
    
    public void insertAfter(final PDPage newPage, final PDPage prevPage) {
        final COSDictionary prevPageDict = prevPage.getCOSObject();
        final COSDictionary parentDict = (COSDictionary)prevPageDict.getDictionaryObject(COSName.PARENT);
        final COSArray kids = (COSArray)parentDict.getDictionaryObject(COSName.KIDS);
        boolean found = false;
        for (int i = 0; i < kids.size(); ++i) {
            final COSDictionary pageDict = (COSDictionary)kids.getObject(i);
            if (pageDict.equals(prevPage.getCOSObject())) {
                kids.add(i + 1, newPage.getCOSObject());
                newPage.getCOSObject().setItem(COSName.PARENT, parentDict);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("attempted to insert before orphan page");
        }
        this.increaseParents(parentDict);
    }
    
    private void increaseParents(COSDictionary parentDict) {
        do {
            final int cnt = parentDict.getInt(COSName.COUNT);
            parentDict.setInt(COSName.COUNT, cnt + 1);
            parentDict = (COSDictionary)parentDict.getDictionaryObject(COSName.PARENT);
        } while (parentDict != null);
    }
    
    static {
        LOG = LogFactory.getLog(PDPageTree.class);
    }
    
    private final class PageIterator implements Iterator<PDPage>
    {
        private final Queue<COSDictionary> queue;
        private Set<COSDictionary> set;
        
        private PageIterator(final COSDictionary node) {
            this.queue = new ArrayDeque<COSDictionary>();
            this.set = new HashSet<COSDictionary>();
            this.enqueueKids(node);
            this.set = null;
        }
        
        private void enqueueKids(final COSDictionary node) {
            if (PDPageTree.this.isPageTreeNode(node)) {
                final List<COSDictionary> kids = PDPageTree.this.getKids(node);
                for (final COSDictionary kid : kids) {
                    if (this.set.contains(kid)) {
                        PDPageTree.LOG.error("This page tree node has already been visited");
                    }
                    else {
                        if (kid.containsKey(COSName.KIDS)) {
                            this.set.add(kid);
                        }
                        this.enqueueKids(kid);
                    }
                }
            }
            else {
                this.queue.add(node);
            }
        }
        
        @Override
        public boolean hasNext() {
            return !this.queue.isEmpty();
        }
        
        @Override
        public PDPage next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            final COSDictionary next = this.queue.poll();
            sanitizeType(next);
            final ResourceCache resourceCache = (PDPageTree.this.document != null) ? PDPageTree.this.document.getResourceCache() : null;
            return new PDPage(next, resourceCache);
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    private static final class SearchContext
    {
        private final COSDictionary searched;
        private int index;
        private boolean found;
        
        private SearchContext(final PDPage page) {
            this.index = -1;
            this.searched = page.getCOSObject();
        }
        
        private void visitPage(final COSDictionary current) {
            ++this.index;
            this.found = (this.searched == current);
        }
    }
}
