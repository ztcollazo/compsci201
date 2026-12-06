public class DNAMaxNucleotide {
    public String max(String[] strands, String nuc) {
        String max = "";
        int count = 0;
        for (String strand : strands) {
            int c = 0;

            for (int i = 0; i < strand.length(); i++) {
                if (strand.charAt(i) == nuc.charAt(0)) {
                    c++;
                }
            }

            if (c > 0 && (c > count || (c == count && strand.length() > max.length()))) {
                count = c;
                max = strand;
            }
        }

        return max;
    }
}