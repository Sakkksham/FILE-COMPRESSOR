import java.util.*;

class HuffmanTree {
    private HuffmanNode root;
    private Map<Character, String> codes = new HashMap<>();

    HuffmanTree(Map<Character, Integer> freqMap) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.freq));
        for (var entry : freqMap.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            pq.add(new HuffmanNode(left.freq + right.freq, left, right));
        }

        root = pq.poll();
        buildCodes(root, "");
    }

    private void buildCodes(HuffmanNode node, String code) {
        if (node.isLeaf()) {
            codes.put(node.ch, code.length() > 0 ? code : "0");
            return;
        }
        buildCodes(node.left, code + "0");
        buildCodes(node.right, code + "1");
    }

    Map<Character, String> getCodes() {
        return codes;
    }

    HuffmanNode getRoot() {
        return root;
    }
}
