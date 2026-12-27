class Solution {
    class Node {
        Node[] children = new Node[26];
        List<String> suggestions = new ArrayList<>();
    }

    Node root = new Node();

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);

        // Build Trie
        for(String word: products) {

            Node curr = root;

            for(char ch: word.toCharArray()) {

                int idx = ch - 'a';

                if(curr.children[idx] == null) {
                    curr.children[idx] = new Node();
                }

                curr = curr.children[idx];

                if(curr.suggestions.size() < 3) {
                    curr.suggestions.add(word);
                }
            }
        }

        // Search Trie
        List<List<String>> ans = new ArrayList<>();
        Node curr = root;

        for(char ch: searchWord.toCharArray()) {

            int idx = ch - 'a';

            if(curr != null) {
                curr = curr.children[idx];
            }

            if(curr == null) {
                ans.add(new ArrayList<>());
            } else {
                ans.add(curr.suggestions);
            }
        }

        return ans;   
    }
}