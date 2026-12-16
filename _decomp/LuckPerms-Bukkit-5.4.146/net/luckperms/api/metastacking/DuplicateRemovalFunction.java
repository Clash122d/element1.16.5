// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.metastacking;

import java.util.ListIterator;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

public interface DuplicateRemovalFunction
{
    public static final DuplicateRemovalFunction RETAIN_ALL = new DuplicateRemovalFunction() {
        @Override
        public <T> void processDuplicates(final List<T> list) {
        }
        
        @Override
        public String toString() {
            return "DuplicateRemovalFunction#RETAIN_ALL";
        }
    };
    public static final DuplicateRemovalFunction FIRST_ONLY = new DuplicateRemovalFunction() {
        @Override
        public <T> void processDuplicates(final List<T> list) {
            final Set<T> seen = new HashSet<T>(list.size());
            final ListIterator<T> it = list.listIterator();
            while (it.hasNext()) {
                final T next = it.next();
                if (!seen.add(next)) {
                    it.remove();
                }
            }
        }
        
        @Override
        public String toString() {
            return "DuplicateRemovalFunction#FIRST_ONLY";
        }
    };
    public static final DuplicateRemovalFunction LAST_ONLY = new DuplicateRemovalFunction() {
        @Override
        public <T> void processDuplicates(final List<T> list) {
            final Set<T> seen = new HashSet<T>(list.size());
            final ListIterator<T> it = list.listIterator(list.size());
            while (it.hasPrevious()) {
                final T next = it.previous();
                if (!seen.add(next)) {
                    it.remove();
                }
            }
        }
        
        @Override
        public String toString() {
            return "DuplicateRemovalFunction#LAST_ONLY";
        }
    };
    
     <T> void processDuplicates(final List<T> p0);
}
