// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.intervaltree;

import java.util.NoSuchElementException;
import java.util.Collections;
import java.util.Stack;
import java.util.Set;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.NavigableSet;

public class TreeNode<T extends Comparable<? super T>, S> implements Iterable<Interval<T, S>>
{
    protected NavigableSet<Interval<T, S>> increasing;
    protected NavigableSet<Interval<T, S>> decreasing;
    protected TreeNode<T, S> left;
    protected TreeNode<T, S> right;
    protected final T midpoint;
    protected int height;
    
    public TreeNode(final Interval<T, S> interval) {
        this.decreasing = new TreeSet<Interval<T, S>>(Interval.sweepRightToLeft);
        this.increasing = new TreeSet<Interval<T, S>>(Interval.sweepLeftToRight);
        this.decreasing.add(interval);
        this.increasing.add(interval);
        this.midpoint = interval.getMidpoint();
        this.height = 1;
    }
    
    public static <T extends Comparable<? super T>, S> TreeNode<T, S> addInterval(final IntervalTree<T, S> tree, final TreeNode<T, S> root, final Interval<T, S> interval) {
        if (root == null) {
            ++tree.size;
            return new TreeNode<T, S>(interval);
        }
        if (interval.contains(root.midpoint)) {
            if (root.decreasing.add(interval)) {
                ++tree.size;
            }
            root.increasing.add(interval);
            return root;
        }
        if (interval.isLeftOf(root.midpoint)) {
            root.left = (TreeNode<T, S>)addInterval((IntervalTree<Comparable, Object>)tree, (TreeNode<Comparable, Object>)root.left, (Interval<Comparable, Object>)interval);
            root.height = Math.max(height((TreeNode<Comparable, Object>)root.left), height((TreeNode<Comparable, Object>)root.right)) + 1;
        }
        else {
            root.right = (TreeNode<T, S>)addInterval((IntervalTree<Comparable, Object>)tree, (TreeNode<Comparable, Object>)root.right, (Interval<Comparable, Object>)interval);
            root.height = Math.max(height((TreeNode<Comparable, Object>)root.left), height((TreeNode<Comparable, Object>)root.right)) + 1;
        }
        return root.balanceOut();
    }
    
    public int height() {
        return this.height;
    }
    
    private static int height(final TreeNode node) {
        return (node == null) ? 0 : node.height();
    }
    
    private TreeNode<T, S> balanceOut() {
        final int balance = height(this.left) - height(this.right);
        if (balance < -1) {
            if (height(this.right.left) > height(this.right.right)) {
                this.right = this.right.rightRotate();
                return this.leftRotate();
            }
            return this.leftRotate();
        }
        else {
            if (balance <= 1) {
                return this;
            }
            if (height(this.left.right) > height(this.left.left)) {
                this.left = this.left.leftRotate();
                return this.rightRotate();
            }
            return this.rightRotate();
        }
    }
    
    private TreeNode<T, S> leftRotate() {
        final TreeNode<T, S> head = this.right;
        this.right = head.left;
        head.left = this;
        this.height = Math.max(height(this.right), height(this.left)) + 1;
        head.left = head.assimilateOverlappingIntervals(this);
        return head;
    }
    
    private TreeNode<T, S> rightRotate() {
        final TreeNode<T, S> head = this.left;
        this.left = head.right;
        head.right = this;
        this.height = Math.max(height(this.right), height(this.left)) + 1;
        head.right = head.assimilateOverlappingIntervals(this);
        return head;
    }
    
    private TreeNode<T, S> assimilateOverlappingIntervals(final TreeNode<T, S> from) {
        final ArrayList<Interval<T, S>> tmp = new ArrayList<Interval<T, S>>();
        if (this.midpoint.compareTo(from.midpoint) < 0) {
            for (final Interval<T, S> next : from.increasing) {
                if (next.isRightOf(this.midpoint)) {
                    break;
                }
                tmp.add(next);
            }
        }
        else {
            for (final Interval<T, S> next : from.decreasing) {
                if (next.isLeftOf(this.midpoint)) {
                    break;
                }
                tmp.add(next);
            }
        }
        from.increasing.removeAll(tmp);
        from.decreasing.removeAll(tmp);
        this.increasing.addAll((Collection<?>)tmp);
        this.decreasing.addAll((Collection<?>)tmp);
        if (from.increasing.size() == 0) {
            return deleteNode(from);
        }
        return from;
    }
    
    public static <T extends Comparable<? super T>, S> Set<Interval<T, S>> query(final TreeNode<T, S> root, final T point, final Set<Interval<T, S>> res) {
        if (root == null) {
            return res;
        }
        if (point.compareTo(root.midpoint) <= 0) {
            for (final Interval<T, S> next : root.increasing) {
                if (next.isRightOf(point)) {
                    break;
                }
                res.add(next);
            }
            return (Set<Interval<T, S>>)query((TreeNode<Comparable, Object>)root.left, point, (Set<Interval<Comparable, Object>>)res);
        }
        for (final Interval<T, S> next : root.decreasing) {
            if (next.isLeftOf(point)) {
                break;
            }
            res.add(next);
        }
        return (Set<Interval<T, S>>)query((TreeNode<Comparable, Object>)root.right, point, (Set<Interval<Comparable, Object>>)res);
    }
    
    public static <T extends Comparable<? super T>, S> TreeNode<T, S> removeInterval(final IntervalTree<T, S> tree, final TreeNode<T, S> root, final Interval<T, S> interval) {
        if (root == null) {
            return null;
        }
        if (interval.contains(root.midpoint)) {
            if (root.decreasing.remove(interval)) {
                --tree.size;
            }
            root.increasing.remove(interval);
            if (root.increasing.size() == 0) {
                return deleteNode(root);
            }
        }
        else if (interval.isLeftOf(root.midpoint)) {
            root.left = (TreeNode<T, S>)removeInterval((IntervalTree<Comparable, Object>)tree, (TreeNode<Comparable, Object>)root.left, (Interval<Comparable, Object>)interval);
        }
        else {
            root.right = (TreeNode<T, S>)removeInterval((IntervalTree<Comparable, Object>)tree, (TreeNode<Comparable, Object>)root.right, (Interval<Comparable, Object>)interval);
        }
        return root.balanceOut();
    }
    
    private static <T extends Comparable<? super T>, S> TreeNode<T, S> deleteNode(final TreeNode<T, S> root) {
        if (root.left == null && root.right == null) {
            return null;
        }
        if (root.left == null) {
            return root.right;
        }
        TreeNode<T, S> node = root.left;
        final Stack<TreeNode<T, S>> stack = new Stack<TreeNode<T, S>>();
        while (node.right != null) {
            stack.push(node);
            node = node.right;
        }
        if (!stack.isEmpty()) {
            stack.peek().right = (TreeNode<T, S>)node.left;
            node.left = root.left;
        }
        node.right = root.right;
        final TreeNode<T, S> newRoot = node;
        while (!stack.isEmpty()) {
            node = stack.pop();
            if (!stack.isEmpty()) {
                stack.peek().right = (TreeNode<T, S>)newRoot.assimilateOverlappingIntervals(node);
            }
            else {
                newRoot.left = newRoot.assimilateOverlappingIntervals(node);
            }
        }
        return newRoot.balanceOut();
    }
    
    static <T extends Comparable<? super T>, S> void rangeQueryLeft(TreeNode<T, S> node, final Interval<T, S> query, final Set<Interval<T, S>> result) {
        while (node != null) {
            if (query.contains(node.midpoint)) {
                result.addAll(node.increasing);
                if (node.right != null) {
                    for (final Interval<T, S> next : node.right) {
                        result.add(next);
                    }
                }
                node = node.left;
            }
            else {
                for (final Interval<T, S> next : node.decreasing) {
                    if (next.isLeftOf(query)) {
                        break;
                    }
                    result.add(next);
                }
                node = node.right;
            }
        }
    }
    
    static <T extends Comparable<? super T>, S> void rangeQueryRight(TreeNode<T, S> node, final Interval<T, S> query, final Set<Interval<T, S>> result) {
        while (node != null) {
            if (query.contains(node.midpoint)) {
                result.addAll(node.increasing);
                if (node.left != null) {
                    for (final Interval<T, S> next : node.left) {
                        result.add(next);
                    }
                }
                node = node.right;
            }
            else {
                for (final Interval<T, S> next : node.increasing) {
                    if (next.isRightOf(query)) {
                        break;
                    }
                    result.add(next);
                }
                node = node.left;
            }
        }
    }
    
    @Override
    public TreeNodeIterator iterator() {
        return new TreeNodeIterator();
    }
    
    class TreeNodeIterator implements Iterator<Interval<T, S>>
    {
        Stack<TreeNode<T, S>> stack;
        TreeNode<T, S> subtreeRoot;
        TreeNode<T, S> currentNode;
        Interval<T, S> currentInterval;
        Iterator<Interval<T, S>> iterator;
        
        TreeNodeIterator() {
            this.stack = new Stack<TreeNode<T, S>>();
            this.subtreeRoot = TreeNode.this;
            this.iterator = Collections.emptyIterator();
        }
        
        @Override
        public boolean hasNext() {
            return this.subtreeRoot != null || !this.stack.isEmpty() || this.iterator.hasNext();
        }
        
        @Override
        public Interval<T, S> next() {
            if (!this.iterator.hasNext()) {
                while (this.subtreeRoot != null) {
                    this.stack.push(this.subtreeRoot);
                    this.subtreeRoot = this.subtreeRoot.left;
                }
                if (this.stack.isEmpty()) {
                    throw new NoSuchElementException();
                }
                this.currentNode = this.stack.pop();
                this.iterator = this.currentNode.increasing.iterator();
                this.subtreeRoot = this.currentNode.right;
            }
            return this.currentInterval = this.iterator.next();
        }
        
        @Override
        public void remove() {
            this.iterator.remove();
        }
    }
}
