package Opps;

    public class child extends Inheritance {
        String friend;
        String car;
        String brother;

        public child(int n, String friend, String car, String brother) {
            super(n);
            this.friend = friend;
            this.car = car;
            this.brother = brother;
        }

        public child(int n) {
            super(n);
        }

        static void main() {
            child ch1 = new child(10);
            System.out.println(ch1.n);
//            System.out.println(ch1.wealth);
//            ch1.n=10;
        }
}
