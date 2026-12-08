package com.DSA;

import java.util.LinkedList;
import java.util.List;

//           DEPTH FIRST SEARCH !!
public class TestDsa_14 {

	public static void main(String[] args) {

		int V = 5;
		List<List <Integer>> graph = new LinkedList<>();
		for(int i = 0;i < V ; i++) {
			graph.add(new LinkedList<>());
		}
		graph.get(0).add(1);
		graph.get(0).add(2);
		graph.get(1).add(3);
		graph.get(1).add(4);
		
		boolean [] visited = new boolean[V];
		dfs(0,visited,graph);
	}

	public static void dfs(int node, boolean[] visited, List<List<Integer>> graph) {
		
		visited [node] = true;
		System.out.print(node + " ");
		
		for(int neighbor : graph.get(node)) {
			
			if(!visited[neighbor]) {
				dfs(neighbor,visited,graph);
			}
			
		}
	}
}
