import java.util.*;

public class MemberCheck {
    public String[] whosDishonest(String[] club1, String[] club2, String[] club3) {
        ArrayList<String> total = new ArrayList<>();
        total.addAll(new HashSet<>(Arrays.asList(club1)));
        total.addAll(new HashSet<>(Arrays.asList(club2)));
        total.addAll(new HashSet<>(Arrays.asList(club3)));

        HashMap<String, Integer> map = new HashMap<>();
        for (String str : total) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        return map.entrySet().stream().filter((e) -> e.getValue() > 1).map(Map.Entry::getKey).sorted().toArray(String[]::new);
    }

    public static void main(String[] args) {
        MemberCheck m = new MemberCheck();
        System.out.println(String.join(" ", m.whosDishonest(new String[]{"HUGH", "BOBBY", "DAVID", "JOHN", "GEORGE", "GEORGE", "BOBBY", "WILL", "JAMES", "HUGH", "HUGH", "SANDRA", "SANDRA", "PAM", "GEORGE", "JAMES", "JOHN"}, new String[]{"DAVID", "PEG", "ROBERT", "HUGH", "WILL", "ELIZABETH", "LIZ", "WILL", "PEG", "WILL", "DAVID", "BOB", "HUGH", "JAMES", "BOBBY", "ROBERT", "BOBBY", "WILL", "BOB"}, new String[]{"DAVID", "WILL", "BOB", "HUGH", "PAM" })));
        System.out.println(String.join(" ", m.whosDishonest(new String[]{"AHHOZY","AHHAPLL","ASNV"}, new String[]{"AHDLTOE","AHUKPJ","AHDENCTPP","AHDENCJ","AHDLNZC","AHDLTOGG","AHHAPMBG",
            "ALE","AHBHA","AHUKP","AHDQMILLP","AHDENEDY","AHDENEE","AHHOHVCX","AHISK",
            "AHW","AQDB","AHUP","AQDBNPU","AGWZUV","AHHOSUW","AHXS","AHDENCP","AHDQM",
            "AHDLTURV","AHBHVV","AHDQMILL","AHDQMD","AHH","AHDLTU","AHISFNO","AHURF",
            "AH","AHHAPNQ","AQPL","AHDXL","AHDLTUGX","AHDLT","AHUKRC","AHDLTUGX",
            "AQDTXYX","AGWZS"}, new String[]{"AHHAPMFF","AHURA","AHHOZ","AHISKH","AHUPR","AHHAPM","AHUKRHIN","AHHAP",
            "AHDLTMO","AHDLTUJ","AHDQY","AHUK","AHDENEDY","AHWK","AHHOZGJJ","AHXS",
            "AHDLTUREL","AHHOZQNL","AHHOSUWOS"})));
    }
}