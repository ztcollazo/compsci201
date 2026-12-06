public class HuffmanDecoding {
    private static final String[] LETTERS = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};

    public class TreeNode {
        String letter;
        TreeNode left;
        TreeNode right;

        TreeNode(String letter) {
            this(letter, null, null);
        }

        TreeNode(String letter, TreeNode left, TreeNode right) {
            this.letter = letter;
            this.left = left;
            this.right = right;
        }
    }

    public String decode(String archive, String[] dictionary) {
        TreeNode root = new TreeNode("");
        TreeNode current = root;

        for (int i = 0; i < dictionary.length; i++) {
            for (char l : dictionary[i].toCharArray()) {
                if (l == '0') {
                    if (current.left == null) {
                        current.left = new TreeNode("");
                    }
                    current = current.left;
                } else {
                    if (current.right == null) {
                        current.right = new TreeNode("");
                    }
                    current = current.right;
                }
            }

            current.letter = LETTERS[i];
            current = root;
        }

        StringBuilder result = new StringBuilder();

        for (char l : archive.toCharArray()) {
            if (l == '0') {
                current = current.left;
            } else {
                current = current.right;
            }

            if (current.letter != "") {
                result.append(current.letter);
                current = root;
            }
        }

        return result.toString();
    }
}