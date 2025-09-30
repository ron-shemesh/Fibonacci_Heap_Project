/**
 * FibonacciHeap
 *
 * An implementation of Fibonacci heap over positive integers.
 *
 */
public class FibonacciHeap
{
	public HeapNode min;
	// comment (comments...)
	public int links = 0; // a field to count the current number of links made in heap
	public int cuts = 0; // a field to count the current number of cuts made in heap
	public int trees = 0; // a field to count the current number of trees in this heap
	public int heap_size = 0; // a field to count the current number of nodes in this heap




	/**
	 *
	 * Constructor to initialize an empty heap.
	 *
	 */
	public FibonacciHeap()
	{
		min = null;
		//rest of the fields are set to be zero
		// should be replaced by student code
	}

	/**
	 *
	 * Constructor to initialize an actual heap, given its minimum item.
	 *
	 */
	public FibonacciHeap(HeapNode min_node) //comment i created this builder
	{
		min = min_node;
		trees += 1;
		heap_size += rank + 1;


	}


	/**
	 * 
	 * pre: key > 0
	 *
	 * Insert (key,info) into the heap and return the newly generated HeapNode.
	 *
	 */
	public HeapNode insert(int key, String info) 
	{    //comment I did this , comments through code
		HeapNode node_to_insert = new HeapNode(key, info);
		if (heap_size == 0) { //case 0 - insert to an empty heap
			this.min = node_to_insert;
			this.trees += 1;
			this.heap_size += 1;
			return this.min;
		}
		this.perform_insert(node_to_insert);
		this.heap_size++;
		return this.min;
		//comment : consistently insert to the right of the minimum

	}
	public HeapNode perform_insert(HeapNode node_to_insert){ //exchange pointers(push node to insert between the min and its previous next
		node_to_insert.mark = false;
		if (this.trees == 1) { //comment - case 1 -minimum has next pointer to itself so its alone on this level
			this.min.next = node_to_insert;
			node_to_insert.prev = this.min;
			node_to_insert.next = this.min;
			this.min.prev = node_to_insert;
			this.trees++:
			if (node_to_insert.key < this.min) { this.min = node_to_insert;}; //set as new minimum if inserted one
			return node_to_insert;

		}
		//to complete case 2 - min node isnt alone on its level so has next - exchange pointers(push node to insert between the min and its previous next
		this.min.next.prev = node_to_insert;
		node_to_insert.next = this.min.next;
		this.min.next = node_to_insert;
		node_to_insert.prev = this.min;
		this.trees++:
		if (node_to_insert.key < this.min) { this.min = node_to_insert;}; //set as new minimum if inserted one
		return node_to_insert;
	}


	/**
	 * 
	 * Return the minimal HeapNode, null if empty.
	 *
	 */
	public HeapNode findMin()
	{
		return this.min; // comment i wrote it
	}

	/**
	 * 
	 * Delete the minimal item
	 *
	 */
	public void deleteMin()
	{	// NEEDS TO BE CHANGED ACCORDING TO DLT
		if (this.min == null || this.min.key == null) {System.out.println("tree empty, cant delete"); return;}
		this.perform_delete(this.min, true);
		return;

	}

	/**
	 * 
	 * pre: 0<diff<x.key
	 * 
	 * Decrease the key of x by diff and fix the heap. 
	 * 
	 */
	public void decreaseKey(HeapNode x, int diff) {
		if (x == null || x.key == null) { //case 0 - decreasekey got an empty node or just null as input
			System.out.println("decreasekey node got a null as input or an empty node");
			return;
		}
		x.key -= diff;
		if (x.parent == null) {  // case 1 - if decrease is on the first level
			if (x.key < this.min.key) {
				this.min = x;
				return; //update minimum and return
			}}
		Heapnode curr_parent = node.parent;
		if (x.parent.key > x.key) { //else -the heaps order is now broken (if its not so we already updated the key and were finished)
			this.disconnect_node(x);
			this.perform_insert(x);
			if (curr_parent.mark == false) { curr_parent.mark = true; return;} //parent wasnt marked at first, were finished
			while (curr_parent.mark == true && curr_parent.parent != null){
				next_parent = curr_parent.parent;
				this.disconnect_node(curr_parent);
				this.perform_insert(curr_parent);
				if (next_parent.mark == false && next_parent.parent != null) { next_parent.mark = true; return;} //parent wasnt marked at first, were finished
				curr_parent = next_parent;

			}


		}
	}
	public void disconnect_node(Heapnode node) { //for nodes with parents - doesnt update marks or sizes
		if (node == null) { //case 0 -  got  null as input
			System.out.println("disconnect node got a null as input");
			return;
		}
		if (node.next != node) {//node has another node as next(has brother)
			if (node.parent.child == node) { //node was the defined child of his parent
				node.parent.child = node.next;// disconnect from parent
			}
			node.next.prev = node.prev;// disconnect from brothers
			node.prev.next = node.next;
			node.parent = null;
		}
		else { //node is alone on this level
			node.parent.child = null;
			node.parent = null;
		}
		cuts++;
		node.parent.rank -= 1;
		//either way, node is now cut from parent - we need to check parent in the function we called disconnect from(didnt handle marks)
	}

	/**
	 * 
	 * Delete the x from the heap.
	 *
	 */
	public void delete(HeapNode x) 
	{
		HeapNode oldMin = this.min;
		decreaseKey(node, node.key+1);
		if (this.min == oldMin) {
			perform_delete(node, True);
		}
		else{
			perform_delete(node,false)
			this.min = oldMin;
		}
	}

	public void perform_delete(HeapNode node, boolean isMin){
		// check if tree has only one node
		if (heap_size == 0 || heap_size == 1 && node.child == null){
			this.min = null;
			this.heap_size = 0;
			return;
		}

		// if node has children - add them as roots
		while (node.child != null){
			HeapNode disconnect_child = node.child;
			this.disconnect_node(disconnect_child);
			perform_insert(disconnect_child);
		}

		// when node to delete has no children, if node has siblings - remove it from roots
		if (node.prev != node){
			// check whether its ok that node will still have matzbiim to next and prev
			node.prev.next = node.next;
			node.next.prev = node.prev;
			this.min = node.next;
		}
		else{ // set it to null
			this.min = null;
			this.heap_size = 0;
			return;
		}
		if (isMin) // if the node to delete was min - perform consolidate
			this.consolidate();
		return;

	}

	/**
	 * 
	 * Return the total number of links.
	 * 
	 */
	public int totalLinks()
	{
		return this.links; // comment i wrote it
	}


	/**
	 * 
	 * Return the total number of cuts.
	 * 
	 */
	public int totalCuts()
	{
		return this.cuts; // comment i wrote it
	}


	/**
	 * 
	 * Meld the heap with heap2
	 *
	 */
	public void meld(FibonacciHeap heap2) {
		if (heap2.heap_size == 0){ //case 0 - meld with empty heap
			return;
			}
		if (this.trees == 0){
			this.min = heap2.min;
			this.trees = heap2.trees;
			this.heap_size = heap2.heap_size;
			heap2 = new FibonacciHeap();
			return;
		}
		if (heap2.trees == 1) { //case 1- heap 2 has a single tree
			this.insert(heap2.min.key, heap2.min.info); //updates field within insert between
			this.heap_size = heap2.heap_size;
			heap2 = new FibonacciHeap();
			return;
		}

		//case 2 - heap2 has more then 1 trees on top
		HeapNode min_heap2 = heap2.min; // save pointer for heap 2 minimum
		if (this.trees == 1) {
			this.min.next = heap2.min.next;
			heap2.min.next.prev = this.min;
			this.min.prev = heap2.min;
			heap2.min.next = this.min;
		}
		else {
			HeapNode temp_next = this.min.next;
			this.min.next = heap2.min.next;
			heap2.min.next.prev = this.min;
			temp_next.prev = heap2.min;
			heap2.min.next = temp_next;
		}
		this.heap_size += heap2.heap_size;
		heap2 = new FibonacciHeap();
		if (this.min.key > min_heap2.key)
			this.min = min_heap2;
		return;

	}

	/**
	 * 
	 * Return the number of elements in the heap
	 *   
	 */
	public int size()
	{
		return this.heap_size; // comment i wrote it
	}


	/**
	 * 
	 * Return the number of trees in the heap.
	 * 
	 */
	public int numTrees()
	{
		return this.trees; // comment i wrote it
	}

	/**
	 * Class implementing a node in a Fibonacci Heap.
	 *  
	 */
	public static class HeapNode{
		public int key;
		public String info;
		public HeapNode child;
		public HeapNode next;
		public HeapNode prev;
		public HeapNode parent;
		public int rank;
		public boolean mark;

		public HeapNode(int num, String str){ //comment I created this builder
			key = num;
			info = str;
			next = this; //pointer to itself
			prev = this; //pointer to itself
			child = null;
			parent = null;
			rank = 0;
			mark = false;
		}
	}
}
