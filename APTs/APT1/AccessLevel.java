public class AccessLevel {
    public String canAccess(int[] rights, int minPermission) {
        String access = "";
        for (int right : rights) {
            if (right >= minPermission) {
                access += "A";
            } else {
                access += "D";
            }
        }
        return access;
    }
}
