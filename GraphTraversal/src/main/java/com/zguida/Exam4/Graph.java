package com.zguida.Exam4;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;


public class Graph<E> {
	public List<Vertex> vertices = new ArrayList<>();
	
	class Vertex {
		private E elem;
		private List<Edge> neighbors = new ArrayList<>();
		
		public Vertex (E elem) {
			this.elem = elem;
		}

		public E getKey() {
			return elem;
		}
		
		@Override
		public boolean equals(Object other) {
			if (!(other instanceof Graph.Vertex))
				return false;
			
			if (elem.equals(((Vertex)other).elem)) {
				return true;
			}
			return false;		
		}
		
		@Override 
		public String toString() {
			return elem.toString();
		}
	}

	
	private class Edge implements Comparable<Edge> {
		private Vertex s;
		private Vertex d;
		private int weight;

		public Edge(Vertex s, Vertex d, int weight) {
			this.s = s;
			this.d = d;
			this.weight = weight;
		}

		public boolean equals(Object edge) {
			return s.equals(((Edge) edge).s) && d.equals(((Edge) edge).d);
		}

		@Override
		public int compareTo(Graph<E>.Edge o) {
			return (int) (weight - o.weight);
		}
	}

	public Graph(List<Vertex> vertices) {
		for (Vertex vertex : vertices) {
			addVertex(new Vertex(vertex.getKey()));
		}
	}
	
	public Graph(List<E> vertices, E[][] edges) {
		for (E ver : vertices) {
			addVertex(new Vertex(ver));
		}
		createAdjacencyLists(edges);
	}

	public boolean addVertex(Vertex vertex) {
		if (!vertices.contains(vertex)) {
			vertices.add(vertex);
			return true;
		} else {
			return false;
		}

	}

	public boolean addEdge(Edge edge) {
		
		List<Edge> neighbors = edge.s.neighbors;
		if (!neighbors.contains(edge)) {
			neighbors.add(edge);
			return true;
		} else {
			return false;
		}
	}

	private Vertex findVertex(E key) {
		for(Vertex v : vertices) {
			if (v.elem.equals(key)) {
				return v;
			}
		}
		return null;
	}
	private void createAdjacencyLists(E[][] edges) {
		for (int i = 0; i < edges.length; i++) {
			addEdge(new Edge(findVertex(edges[i][0]), findVertex(edges[i][1]), (int)edges[i][2]));
		}
	}

	public void printEdges() {
		for (int i = 0; i < vertices.size(); i++) {
			System.out.print("Vertex: " + vertices.get(i).toString() + ":");
			List<Edge> neighbors = vertices.get(i).neighbors;
			for (Edge edge : neighbors) {
				System.out.print("(" + edge.s + ", " + edge.d + ", " + edge.weight + ")");
			}
			System.out.println();
		}
	}

	public List<Vertex> getChildNodes(Vertex vertex) {
		List<Vertex> childNodes = new ArrayList<>();
		List<Edge> neighbors = vertex.neighbors;
		for (Edge edge : neighbors) {
			childNodes.add(edge.d);
		}
		return childNodes;
	}
	
	public List<Vertex> dfs(Vertex root, ArrayList<Vertex> visited, ArrayDeque<Vertex> stack) {
		visited.add(root);
		for (Vertex child: getChildNodes(root)) {
			if(visited.contains(child)|| stack.contains(child)) {
				continue;
			}
			stack.push(child);
		}
		if (!stack.isEmpty()) {
			dfs(stack.pop(),visited, stack);
		}
		
		return visited;
	}

	/* TODO: Implement the BFS algorithm for a graph. It should return a list 
	** of all the vertices in the breadth-first traversal.
	*/
	public List<Vertex> bfs(){
		List<Vertex> visited = new ArrayList<>();
		Deque<Vertex> queue = new ArrayDeque<>();
		Vertex root = vertices.get(0);
		queue.push(root);
		visited.add(root);
		while (!queue.isEmpty()) {
			Vertex current = queue.pop();
			for (Vertex child: getChildNodes(current)) {
				if (visited.contains(child)) {
					continue;
				}
				visited.add(child);
				queue.push(child);
			}
		}
		return visited;
	}
	

	/* TODO: Create a spanning tree using Kruskal's Algorithm and return it. 
	** The spanning tree will be a new graph
	*/
	public Graph<E> findMinimumSpanningTree() {
		Graph<E> MST = new Graph<>(vertices);
		ArrayList<Graph<E>.Edge> edge_list = new ArrayList<>();
		for (Vertex V : vertices) {
			for(Edge E : V.neighbors) {
				edge_list.add(E);
			}
		}
		Collections.sort(edge_list);
		for (Edge edge : edge_list) {
			if (!MST.dfs(MST.findVertex(edge.s.elem), new ArrayList<Graph<E>.Vertex>(), new ArrayDeque<Graph<E>.Vertex>()).contains(MST.findVertex(edge.d.elem))) {
				MST.addEdge(new Edge(MST.findVertex(edge.s.elem), MST.findVertex(edge.d.elem), edge.weight));
			}
		}
		return MST;
	}
}
