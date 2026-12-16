// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Arrays;
import java.util.Map;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.function.BiConsumer;

public class UsernameTrie<V>
{
    private final Node<V> root;
    
    public UsernameTrie(final V rootValue) {
        this.root = new Node<V>(new char[0], (Maybe)Maybe.just(rootValue), (Node<V>)null);
    }
    
    public UsernameTrie() {
        this.root = new Node<V>(new char[0], (Maybe)Maybe.nothing(), (Node<V>)null);
    }
    
    public Maybe<V> insert(final String username, final V value) {
        return this.insert(username.toCharArray(), value);
    }
    
    public synchronized Maybe<V> insert(final char[] username, final V value) {
        final Node<V> node = ((Node<Object>)this.root).lookup(username);
        final Maybe<V> oldValue = (Maybe<V>)((Node<Object>)node).value;
        ((Node<Object>)node).value = (Maybe<Object>)Maybe.just(value);
        return oldValue;
    }
    
    public Maybe<V> delete(final String username) {
        return this.delete(username.toCharArray());
    }
    
    public synchronized Maybe<V> delete(final char[] username) {
        final Node<V> node = ((Node<Object>)this.root).lookup(username);
        final Maybe<V> oldValue = (Maybe<V>)((Node<Object>)node).value;
        ((Node<Object>)node).value = Maybe.nothing();
        ((Node<Object>)node).cleanUp();
        return oldValue;
    }
    
    public Maybe<V> get(final String username) {
        return this.get(username.toCharArray());
    }
    
    public synchronized Maybe<V> get(final char[] username) {
        final Node<V> node = ((Node<Object>)this.root).lookup(username);
        final Maybe<V> value = (Maybe<V>)((Node<Object>)node).value;
        ((Node<Object>)node).cleanUp();
        return value;
    }
    
    public void traverse(final String prefix, final BiConsumer<String, ? super V> consumer) {
        this.traverse(prefix.toCharArray(), (chars, v) -> consumer.accept(new String(chars), v));
    }
    
    public synchronized void traverse(final char[] prefix, final BiConsumer<char[], ? super V> consumer) {
        final Node<V> node = ((Node<Object>)this.root).lookup(prefix);
        ((Node<Object>)node).traverse(consumer);
        ((Node<Object>)node).cleanUp();
    }
    
    private static class Node<V>
    {
        private static final Comparator<Character> CHAR_COMPARATOR;
        private final char[] segment;
        private Maybe<V> value;
        private TreeMap<Character, Node<V>> children;
        private Node<V> parent;
        
        private Node(final char[] segment, final Maybe<V> value, final Node<V> parent) {
            this(segment, value, null, parent);
        }
        
        private Node(final char[] segment, final Maybe<V> value, final TreeMap<Character, Node<V>> children, final Node<V> parent) {
            assert segment != null : "segment cannot be null";
            assert value != null : "value cannot be null";
            this.segment = segment;
            this.value = value;
            this.children = children;
            this.parent = parent;
        }
        
        private boolean isEmpty() {
            if (this.value.isPresent()) {
                return false;
            }
            if (this.children == null) {
                return true;
            }
            for (final Node<V> child : this.children.values()) {
                if (child != null && !child.isEmpty()) {
                    return false;
                }
            }
            return true;
        }
        
        private void cleanUp() {
            if (this.parent != null) {
                if (this.isEmpty()) {
                    this.parent.children.remove(this.segment[0]);
                    this.parent.cleanUp();
                }
                else if (!this.value.isPresent()) {
                    for (final Character sibling : this.parent.children.keySet()) {
                        if (!sibling.equals(this.segment[0])) {
                            return;
                        }
                    }
                    if (this.children == null || this.children.isEmpty()) {
                        return;
                    }
                    if (this.children.size() > 1) {
                        return;
                    }
                    final Map.Entry<Character, Node<V>> entry = this.children.firstEntry();
                    final Node<V> theNode = entry.getValue();
                    final char[] newSegment = ArrayHelper.concat(this.segment, theNode.segment);
                    final Node<V> longNode = new Node<V>(newSegment, theNode.value, theNode.children, this.parent);
                    this.parent.children.put(newSegment[0], longNode);
                    this.parent.cleanUp();
                }
            }
        }
        
        private void ensureChildrenNotNull() {
            if (this.children == null) {
                this.children = new TreeMap<Character, Node<V>>(Node.CHAR_COMPARATOR);
            }
        }
        
        private Node<V> lookup(final char[] segment) {
            assert segment != null : "lookup segment cannot be null";
            if (segment.length == 0) {
                return this;
            }
            this.ensureChildrenNotNull();
            final char childKey = segment[0];
            Node<V> child = this.children.get(childKey);
            if (child == null) {
                child = new Node<V>(segment, Maybe.nothing(), this);
                this.children.put(childKey, child);
                return child;
            }
            char[] childSegment;
            int i;
            for (childSegment = child.segment, i = 0; i < childSegment.length && i < segment.length && childSegment[i] == segment[i]; ++i) {}
            if (i != Math.min(childSegment.length, segment.length)) {
                final char[] commonPrefix = Arrays.copyOfRange(childSegment, 0, i);
                final char[] suffixChildSegment = Arrays.copyOfRange(childSegment, i, childSegment.length);
                final char[] suffixSegment = Arrays.copyOfRange(segment, i, segment.length);
                final Node<V> replacingChild = new Node<V>(commonPrefix, Maybe.nothing(), new TreeMap<Character, Node<V>>(Node.CHAR_COMPARATOR), this);
                final Node<V> grandChild1 = new Node<V>(suffixChildSegment, child.value, child.children, replacingChild);
                final Node<V> grandChild2 = new Node<V>(suffixSegment, Maybe.nothing(), null, replacingChild);
                replacingChild.children.put(suffixChildSegment[0], grandChild1);
                replacingChild.children.put(suffixSegment[0], grandChild2);
                this.children.put(childKey, replacingChild);
                return grandChild2;
            }
            if (childSegment.length == segment.length) {
                return child;
            }
            if (childSegment.length < segment.length) {
                final char[] suffix = Arrays.copyOfRange(segment, childSegment.length, segment.length);
                return child.lookup(suffix);
            }
            assert childSegment.length > segment.length;
            final char[] suffix = Arrays.copyOfRange(childSegment, segment.length, childSegment.length);
            final Node<V> replacingChild2 = new Node<V>(segment, Maybe.nothing(), this);
            final Node<V> grandChild3 = new Node<V>(suffix, child.value, child.children, replacingChild2);
            replacingChild2.ensureChildrenNotNull();
            replacingChild2.children.put(suffix[0], grandChild3);
            this.children.put(childKey, replacingChild2);
            return replacingChild2;
        }
        
        private int length() {
            return ((this.parent == null) ? 0 : this.parent.length()) + this.segment.length;
        }
        
        private char[] fullString() {
            int last = this.length();
            final char[] result = new char[last];
            for (Node<V> node = this; node != null; node = node.parent) {
                final char[] segment = node.segment;
                final int segmentLength = segment.length;
                System.arraycopy(segment, 0, result, last - segmentLength, segmentLength);
                last -= segmentLength;
            }
            return result;
        }
        
        private void traverse(final BiConsumer<char[], ? super V> consumer) {
            if (this.value.isPresent()) {
                consumer.accept(this.fullString(), this.value.get());
            }
            if (this.children != null) {
                for (final Node<V> child : this.children.values()) {
                    if (child != null) {
                        child.traverse(consumer);
                    }
                }
            }
        }
        
        static {
            CHAR_COMPARATOR = ((character1, character2) -> {
                final char c1 = character1;
                final char c2 = character2;
                if (Character.isLetter(c1) && Character.isLetter(c2)) {
                    final char l1 = Character.toLowerCase(c1);
                    final char l2 = Character.toLowerCase(c2);
                    if (l1 == l2) {
                        return Character.compare(c1, c2);
                    }
                    else {
                        return Character.compare(l1, l2);
                    }
                }
                else if (Character.isLetter(c1)) {
                    return 1;
                }
                else if (Character.isLetter(c2)) {
                    return -1;
                }
                else {
                    return Character.compare(c1, c2);
                }
            });
        }
    }
}
