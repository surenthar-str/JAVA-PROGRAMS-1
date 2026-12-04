public class Permissions {

    static class Permissions {
        static final int ENTER = 1;
        static final int LOCK = 2;
        static final int GUEST = 4;
        static final int FREEZE = 8;

        static int grant(int current, int flag) {
            return current | flag;
        }

        static int revoke(int current, int flag) {
            return current & ~flag;
        }

        static boolean has(int current, int flag) {
            return (current & flag) != 0;
        }

        static int toggle(int current, int flag) {
            return current ^ flag;
        }

        static String describe(int current) {
            String result = "";

            if (has(current, ENTER)) result += "ENTER|";
            if (has(current, LOCK)) result += "LOCK|";
            if (has(current, GUEST)) result += "GUEST|";
            if (has(current, FREEZE)) result += "FREEZE|";

            if (result.isEmpty()) return "No permissions";
            return result.substring(0, result.length() - 1);
        }
    }

    public static void main(String[] args) {
        int permissions = 0;

        permissions = Permissions.grant(permissions, Permissions.ENTER);
        permissions = Permissions.grant(permissions, Permissions.GUEST);
        System.out.println("After granting ENTER and GUEST: "
                + Permissions.describe(permissions));

        permissions = Permissions.toggle(permissions, Permissions.LOCK);
        System.out.println("After toggling LOCK: "
                + Permissions.describe(permissions));

        permissions = Permissions.revoke(permissions, Permissions.ENTER);
        System.out.println("After revoking ENTER: "
                + Permissions.describe(permissions));
    }
}
