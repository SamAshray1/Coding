/*
Structure	Characteristics	Typical use
ArrayList	Dynamic array	Ordered data
LinkedList	Doubly linked list	Queue/deque operations
HashSet	Unique elements	Removing duplicates
TreeSet	Sorted unique elements	Sorted data
HashMap	Key-value pairs	Fast lookup
TreeMap	Sorted keys	Ordered key-value data
PriorityQueue	Heap-based	Priority processing

 */
 
 import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Collections {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();

        List<String> linkedList = new LinkedList<>();
        // Or as a Queue/Deque:
        Deque<String> deque = new LinkedList<>();

        Queue<Integer> minHeap = new PriorityQueue<>();
        // For a Max-Heap:
        Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        Set<String> set = new HashSet<>();

        Set<Integer> sortedSet = new TreeSet<>();

        Map<String, Integer> map = new HashMap<>();

        Map<String, Integer> sortedMap = new TreeMap<>();

    }
    
}
