import java.util.*;

class Node {
    String name;
    int value;
    List<Node> neighbors;
    
    public Node(String name, int value) {
        this.name = name;
        this.value = value;
        this.neighbors = new ArrayList<>();
    }
    
    public void addNeighbor(Node neighbor) {
        this.neighbors.add(neighbor);
    }
}

public class DFSGraphSearch {
    public static Node searchDFS(Node startNode, int targetValue, Set<Node> visited, StringBuilder log) {
        // 1. node saat ini ke himpunan yang telah dikunjungi
        visited.add(startNode);
        log.append("Mengunjungi node ").append(startNode.name).append(" (nilai: ").append(startNode.value).append(")\n");
        
        // 2. memeeriksa apakah nilai node saat ini adalah nilai target (Target n = 70)
        if (startNode.value == targetValue) {
            log.append("\n🎉 TARGET DITEMUKAN! Node: ").append(startNode.name).append(" dengan nilai: ").append(startNode.value).append("\n");
            return startNode;
        }
        
        // 3. Jelajahi tetangga
        log.append("   Mencari tetangga dari ").append(startNode.name).append(": ");
        for (Node neighbor : startNode.neighbors) {
            log.append(neighbor.name).append(" ");
        }
        log.append("\n");
        
        for (Node neighbor : startNode.neighbors) {
            if (!visited.contains(neighbor)) {
                Node result = searchDFS(neighbor, targetValue, visited, log);
                if (result != null) {
                    return result;
                }
            }
        }
        
        return null;
    }

    public static void main(String[] args) {
        // 1. Inisialisasi Node dan Nilai
        Node a1 = new Node("a1", 10);
        Node a2 = new Node("a2", 20);
        Node a3 = new Node("a3", 30);
        Node a4 = new Node("a4", 40);
        Node a5 = new Node("a5", 50);
        Node a6 = new Node("a6", 60);
        Node a7 = new Node("a7", 70);
        Node a8 = new Node("a8", 80);

        // 2. Tentukan Hubungan Antar Node
        a1.addNeighbor(a2);
        a1.addNeighbor(a3);
        
        a2.addNeighbor(a4);
        a2.addNeighbor(a5);
        
        a3.addNeighbor(a6);
        
        a4.addNeighbor(a7);
        
        a5.addNeighbor(a8);
        
        a6.addNeighbor(a8);

        int target = 70;
        
        System.out.println("--- Algoritma Depth-First Search (DFS) ---");
        System.out.println("Node Awal: a1 (10)");
        System.out.println("Nilai Target (n): " + target + "\n");
        
        StringBuilder log = new StringBuilder();
        Set<Node> visited = new HashSet<>();
        Node foundNode = searchDFS(a1, target, visited, log);
        
        System.out.println("--- LOG PROSES PENCARIAN UNTUK HASIL---");
        System.out.println(log.toString());
        
        if (foundNode == null) {
            System.out.println("Target angka tidak ditemukan.");
        }
    }
}