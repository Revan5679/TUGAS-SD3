import java.util.*;


public class BFSGraphSearch {
    public static Node searchBFS(Node startNode, int targetValue, StringBuilder log) {
        // 1. Inisialisasi Queue dan Set yang telah dikunjungi
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        
        // 2. Tambahkan node awal ke Queue dan Set yang telah dikunjungi
        queue.add(startNode);
        visited.add(startNode);
        
        log.append("Antrian Awal: [").append(startNode.name).append("]\n");

        while (!queue.isEmpty()) {
            // 3. Ambil (dequeue) node dari antrian (FIFO)
            Node currentNode = queue.poll();
            log.append("Mengunjungi node ").append(currentNode.name).append(" (nilai: ").append(currentNode.value).append(")\n");
            
            // 4. Periksa apakah nilai node saat ini adalah nilai target (Target n = 70)
            if (currentNode.value == targetValue) {
                log.append("\n🎉 TARGET DITEMUKAN! Node: ").append(currentNode.name).append(" dengan nilai: ").append(currentNode.value).append("\n");
                return currentNode;
            }
            
            // 5. Tambahkan tetangga yang belum dikunjungi ke antrian dan Set yang telah dikunjungi
            log.append("   Menambah tetangga yang belum dikunjungi ke antrian: ");
            for (Node neighbor : currentNode.neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    log.append(neighbor.name).append(" ");
                }
            }
            log.append("\n");
        }
        
        return null;
    }

    public static void main(String[] args) {
        Node a1 = new Node("a1", 10);
        Node a2 = new Node("a2", 20);
        Node a3 = new Node("a3", 30);
        Node a4 = new Node("a4", 40);
        Node a5 = new Node("a5", 50);
        Node a6 = new Node("a6", 60);
        Node a7 = new Node("a7", 70);
        Node a8 = new Node("a8", 80);

        a1.addNeighbor(a2);
        a1.addNeighbor(a3);
        
        a2.addNeighbor(a4);
        a2.addNeighbor(a5);
        
        a3.addNeighbor(a6);
        
        a4.addNeighbor(a7);
        
        a5.addNeighbor(a8);
        
        a6.addNeighbor(a8);

        int target = 70;
        
        System.out.println("--- Algoritma Breadth-First Search (BFS) ---");
        System.out.println("Node Awal: a1 (10)");
        System.out.println("Nilai Target (n): " + target + "\n");
        
        StringBuilder log = new StringBuilder();
        Node foundNode = searchBFS(a1, target, log);
        
        System.out.println("--- LOG PROSES PENCARIAN ---");
        System.out.println(log.toString());
        
        if (foundNode == null) {
            System.out.println("Target tidak ditemukan.");
        }
    }
}