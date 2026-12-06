import java.util.*;

public class FriendScore {
    class Friend {
        int index;
        List<Friend> friends = new ArrayList<>();

        Friend(int index) {
            this.index = index;
        }
    }

    public int highestScore(String[] friends) {
        Friend[] all = new Friend[friends.length];
        for (int i = 0; i < friends.length; i++) {
            all[i] = new Friend(i);
        }

        for (int i = 0; i < friends.length; i++) {
            for (int j = 0; j < friends[i].length(); j++) {
                if (friends[i].charAt(j) == 'Y') {
                    all[i].friends.add(all[j]);
                }
            }
        }

        int max = 0;
        for (int i = 0; i < all.length; i++) {
            HashSet<Integer> twoFriends = new HashSet<>();
            for (Friend friend : all[i].friends) {
                twoFriends.add(friend.index);
                for (Friend twoFriend : friend.friends) {
                    if (twoFriend.index != i) twoFriends.add(twoFriend.index);
                }
            }

            int total = twoFriends.size();
            if (total > max) {
                max = total;
            }
        }

        return max;
    }
}