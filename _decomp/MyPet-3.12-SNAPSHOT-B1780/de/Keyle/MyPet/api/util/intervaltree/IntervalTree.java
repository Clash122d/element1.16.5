// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.intervaltree;

import java.util.Stack;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.AbstractSet;

public class IntervalTree<T extends Comparable<? super T>, S> extends AbstractSet<Interval<T, S>>
{
    TreeNode<T, S> root;
    int size;
    
    @Override
    public boolean add(final Interval<T, S> interval) {
        if (interval.isEmpty()) {
            return false;
        }
        final int sizeBeforeOperation = this.size;
        this.root = TreeNode.addInterval(this, this.root, interval);
        return this.size == sizeBeforeOperation;
    }
    
    public Set<Interval<T, S>> query(final T point) {
        return TreeNode.query(this.root, point, new HashSet<Interval<T, S>>());
    }
    
    public Set<Interval<T, S>> query(final Interval<T, S> interval) {
        final Set<Interval<T, S>> result = new HashSet<Interval<T, S>>();
        if (this.root == null || interval.isEmpty()) {
            return result;
        }
        TreeNode<T, S> node = this.root;
        while (node != null) {
            if (interval.contains(node.midpoint)) {
                result.addAll(node.increasing);
                TreeNode.rangeQueryLeft(node.left, interval, result);
                TreeNode.rangeQueryRight(node.right, interval, result);
                break;
            }
            if (interval.isLeftOf(node.midpoint)) {
                for (final Interval<T, S> next : node.increasing) {
                    if (!interval.intersects(next)) {
                        break;
                    }
                    result.add(next);
                }
                node = node.left;
            }
            else {
                for (final Interval<T, S> next : node.decreasing) {
                    if (!interval.intersects(next)) {
                        break;
                    }
                    result.add(next);
                }
                node = node.right;
            }
        }
        return result;
    }
    
    public boolean remove(final Interval<T, S> interval) {
        if (interval.isEmpty() || this.root == null) {
            return false;
        }
        final int sizeBeforeOperation = this.size;
        this.root = TreeNode.removeInterval(this, this.root, interval);
        return this.size == sizeBeforeOperation;
    }
    
    @Override
    public Iterator<Interval<T, S>> iterator() {
        if (this.root == null) {
            return Collections.emptyIterator();
        }
        final TreeNode.TreeNodeIterator it = this.root.iterator();
        return new Iterator<Interval<T, S>>() {
            @Override
            public void remove() {
                if (it.currentNode.increasing.size() == 1) {
                    IntervalTree.this.root = TreeNode.removeInterval(IntervalTree.this, IntervalTree.this.root, (Interval<T, S>)it.currentInterval);
                    TreeNode<T, S> node = IntervalTree.this.root;
                    it.stack = new Stack<TreeNode<T, S>>();
                    while (node != it.subtreeRoot) {
                        if (it.currentNode.midpoint.compareTo((Object)node.midpoint) < 0) {
                            it.stack.push((TreeNode<T, S>)node);
                            node = node.left;
                        }
                        else {
                            node = node.right;
                        }
                    }
                }
                else {
                    it.remove();
                }
            }
            
            @Override
            public boolean hasNext() {
                return it.hasNext();
            }
            
            @Override
            public Interval<T, S> next() {
                return it.next();
            }
        };
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public void clear() {
        this.size = 0;
        this.root = null;
    }
    
    @Override
    public boolean contains(final Object o) {
        if (this.root == null || o == null) {
            return false;
        }
        if (!(o instanceof Interval)) {
            return false;
        }
        final Interval<T, S> query = (Interval<T, S>)o;
        TreeNode<T, S> node = this.root;
        while (node != null) {
            if (query.contains(node.midpoint)) {
                return node.increasing.contains(query);
            }
            if (query.isLeftOf(node.midpoint)) {
                node = node.left;
            }
            else {
                node = node.right;
            }
        }
        return false;
    }
}
