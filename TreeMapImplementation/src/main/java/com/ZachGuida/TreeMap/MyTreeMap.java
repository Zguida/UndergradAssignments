package com.ZachGuida.TreeMap;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MyTreeMap<K extends Comparable<K>,V> implements Map<K,V>, Iterable<K>{
    private Node root = null;
    private int size = 0;
    private int iteratorType = 1;

    private class Node {
        private K key;
        private V value;
        private Node left = null;
        private Node right = null;
    
        public Node(K key, V value){
            this.key = key;
            this.value = value; 
        }
    }

    public MyTreeMap (int iteratorType){
        this.iteratorType = iteratorType;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings ("unchecked")
    @Override
    public boolean containsKey(Object key) {
        Node current = root;
        while (current.key != key && current!= null){
            if (((K)key).compareTo(current.key) < 0){
                current = current.left;
            }else{
                current = current.right;
            }
        }
            return current.key == key;
    }

    @Override
    public boolean containsValue(Object value) {
        for (K identifier : this) {
            if (this.get(identifier) == value)
                return true;
        }
        return false;
    }
    
    @SuppressWarnings ("unchecked")
    @Override
    public V get(Object key) {
        Node current = root;
        if (root == null || !containsKey(key)){
            return null;
        }
        while (current.key != key){
            if (((K)key).compareTo(current.key) < 0){
                current = current.left;
            }else{
                current = current.right;
            }
        }
        return current.value;
    }

    @Override
    public V put(K key, V value) {
        if (root == null){
            Node newNode = new Node(key, value);
            root = newNode;
            size++;
            return value;
        }
        Node parent = null;
        Node current = root;
        Node newNode = new Node(key, value);
        while(current != null){
            if (key.compareTo(current.key) < 0){
                parent = current;
                current = current.left;
            }else if (key.compareTo(current.key) > 0){
                parent = current;
                current = current.right;
            }
        }
        if (key.compareTo(parent.key) < 0){
            parent.left = newNode;
        }else if (key.compareTo(parent.key) > 0){
            parent.right = newNode;
        }
        size++;
        return value;
    
    }

    /**
     * When removing a node from the tree this method is used to replace child nodes
     * 
     * @param Node
     * @return
     */
    public void putNode(Node savedNode){
        Node parent = null;
        Node current = root;

        if (savedNode == null){
            return;
        }
        while(current != null){
            if (savedNode.key.compareTo(current.key) < 0){
                parent = current;
                current = current.left;
            }else if (savedNode.key.compareTo(current.key) > 0){
                parent = current;
                current = current.right;
            }
        }
        if (savedNode.key.compareTo(parent.key) < 0){
            parent.left = savedNode;
        }else if (savedNode.key.compareTo(parent.key) > 0){
            parent.right = savedNode;
        }       
    }

    @SuppressWarnings ("unchecked")
    @Override
    public V remove(Object key) {
        Node current = root;
        Node parent = root;
        Node rightSave = root.right;
        Node leftSave = root.left;

        while (current.key != key){
            if (((K)key).compareTo(current.key) < 0){
                parent = current;
                current = current.left;
            }else if (((K)key).compareTo(current.key) > 0){
                parent = current;
                current = current.right;
            }
            rightSave = current.right;
            leftSave = current.left;
        }
        if (key == root.key){
            root = rightSave;
            root.left = leftSave;
        }else {
            if  (parent.left == current){
                parent.left = leftSave;
                putNode(rightSave);
            }else{
                parent.right = rightSave;
                putNode(leftSave);
            }
        }
        size--;
        return parent.value;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'putAll'");
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public Set<K> keySet() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'keySet'");
    }

    @Override
    public Collection<V> values() {
        List<V> values = new ArrayList<>();
        for (K identifier : this) {
            values.add(this.get(identifier));
        }
        return values;
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entrySet'");
    }

    public Iterator<K> iterator(){
        return new inOrderIterator(iteratorType);
    }

    private class inOrderIterator implements Iterator<K>{

        private List<K> list = new LinkedList<>();

        public inOrderIterator(int type){
            if (type == 1){
                inOrder(root);
            }else if (type == 2){
                postOrder(root);
            }else if (type == 3){
                preOrder(root);
            }
        }
        private void inOrder(Node node){
            if (node == null){
                return;
            }
            inOrder(node.left);
            list.add(node.key);
            inOrder(node.right);

        }
        private void preOrder(Node node){
            if (node != null){
                list.add(node.key);
                preOrder(node.left);
                preOrder(node.right);
            }
        }
        private void postOrder(Node node){
            if (node != null){
                postOrder(node.left);
                postOrder(node.right);
                list.add(node.key);
            }
        }
        @Override
        public boolean hasNext() {
            return list.size() != 0;
        }

        @Override
        public K next() {
            K save = list.get(0);
            list.remove(0);
            return save;
        }
    }
}
